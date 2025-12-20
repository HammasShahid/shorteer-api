package com.hammasshahid.shorteer.urls;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/urls")
@RequiredArgsConstructor
public class UrlsController {
    private final UrlService urlService;

    @PostMapping("/shorten")
    public CreateUrlResponse shortenUrl(@Validated @RequestBody UrlRequest request) {
        return urlService.shortenUrl(request.getUrl());
    }
}
