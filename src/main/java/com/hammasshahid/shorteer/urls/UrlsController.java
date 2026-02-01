package com.hammasshahid.shorteer.urls;

import com.hammasshahid.shorteer.common.ErrorDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/urls")
@RequiredArgsConstructor
public class UrlsController {
    private final UrlService urlService;

    @GetMapping
    public List<UrlDto> getUrls() {
        return urlService.getUrls();
    }

    @PostMapping("/shorten")
    public CreateUrlResponse shortenUrl(@Validated @RequestBody UrlRequest request) {
        return urlService.shortenUrl(request.getUrl());
    }


    @GetMapping("/{shortenedUrl}/analytics")
    public DailyClickAnalyticsResponse getAnalytics(
            @PathVariable String shortenedUrl,
            @RequestParam(value = "from", required = false) LocalDate fromDate,
            @RequestParam(value = "to", required = false) LocalDate toDate
    ) {
        return urlService.getUrlAnalytics(shortenedUrl, fromDate, toDate);
    }

    @GetMapping("/analytics/total")
    public TotalDailyClicksResponse getTotalClicks(
            @RequestParam(value = "from", required = false) LocalDate from,
            @RequestParam(value = "to", required = false) LocalDate to
    ) {
        return urlService.getTotalDailyClicksBetween(from, to);
    }

    @ExceptionHandler(UrlNotFoundException.class)
    public ResponseEntity<ErrorDto> handleUrlNotFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto("Url not found"));
    }

    @ExceptionHandler(InvalidDateRangeException.class)
    public ResponseEntity<ErrorDto> handleInvalidDateRangeException(InvalidDateRangeException ex) {
        return ResponseEntity.badRequest().body(new ErrorDto("'from' date must be before 'to' date"));
    }
}
