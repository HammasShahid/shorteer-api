package com.hammasshahid.shorteer.urls;

import com.hammasshahid.shorteer.auth.AuthService;
import com.hammasshahid.shorteer.users.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final AuthService authService;
    private final UrlRepository urlRepository;
    private final UrlMapper urlMapper;
    private final UrlClickRepository urlClickRepository;

    @Value("${urls.shortenedLength}")
    private int shortenedUrlLength;

    public CreateUrlResponse shortenUrl(String originalUrl) {
        User currentUser = authService.getCurrentUser();

        Url url = new Url();
        url.setUser(currentUser);
        url.setOriginalUrl(originalUrl);
        url.setShortenedUrl(generateShortUrl());
        url.setClicks(0);

        urlRepository.save(url);

        return urlMapper.toCreateUrlResponse(url);
    }

    private String generateShortUrl() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        int charsLength = chars.length();

        Random random = new Random();

        StringBuilder shortenedUrlBuilder = new StringBuilder(shortenedUrlLength);
        for (int i = 0; i < shortenedUrlLength; i++)
            shortenedUrlBuilder.append(chars.charAt(random.nextInt(charsLength)));

        return shortenedUrlBuilder.toString();
    }

    public List<UrlDto> getUrls() {
        User user = authService.getCurrentUser();

        List<Url> urls = urlRepository.findAllByUser(user);

        return urls
                .stream()
                .map(urlMapper::toDto)
                .toList();
    }

    public DailyClickAnalyticsResponse getUrlAnalytics(String shortenedUrl, LocalDate fromDate, LocalDate toDate) {
        Url url = urlRepository.findByShortenedUrl(shortenedUrl).orElseThrow(UrlNotFoundException::new);
        if (!url.getUser().getId().equals(authService.getCurrentUserId()))
            throw new AccessDeniedException("You are not allowed to access analytics of that url");

        if (fromDate == null)
            fromDate = LocalDate.now().minusDays(30);
        if (toDate == null)
            toDate = LocalDate.now();

        if (fromDate.isAfter(toDate))
            throw new InvalidDateRangeException();

        LocalDateTime from = fromDate.atStartOfDay();
        LocalDateTime to = toDate.plusDays(1).atStartOfDay().minusNanos(1);

        List<DailyClickAnalyticsDto> dailyClickAnalyticsDtoList = urlClickRepository
                .findDailyClicks(url, from, to)
                .stream()
                .map(uc -> new DailyClickAnalyticsDto(uc.getDate(), uc.getClicks()))
                .toList();

        var dailyClickAnalyticsWithZeroDays = fillZeroClickDays(dailyClickAnalyticsDtoList, fromDate, toDate);

        return new DailyClickAnalyticsResponse(shortenedUrl, fromDate, toDate, dailyClickAnalyticsWithZeroDays);
    }

    private List<DailyClickAnalyticsDto> fillZeroClickDays(List<DailyClickAnalyticsDto> analyticsDtoList, LocalDate fromDate, LocalDate toDate) {
        Map<LocalDate, Integer> map = analyticsDtoList
                .stream()
                .collect(
                        Collectors.toMap(
                                DailyClickAnalyticsDto::date,
                                DailyClickAnalyticsDto::clicks
                        )
                );

        List<DailyClickAnalyticsDto> result = new ArrayList<>();
        for (LocalDate date = fromDate; !date.isAfter(toDate); date = date.plusDays(1)) {
            result.add(new DailyClickAnalyticsDto(date, map.getOrDefault(date, 0)));
        }
        return result;
    }
}
