package com.hammasshahid.shorteer.urls;

import com.hammasshahid.shorteer.auth.AuthService;
import com.hammasshahid.shorteer.users.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final AuthService authService;
    private final UrlRepository urlRepository;
    private final UrlMapper urlMapper;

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
}
