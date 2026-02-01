package com.hammasshahid.shorteer.urls;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RedirectController {
    private final UrlRepository urlRepository;

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirectToOriginal(@PathVariable String shortUrl) {
        Url url = urlRepository.findByShortenedUrl(shortUrl).orElseThrow(UrlNotFoundException::new);

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Location", url.getOriginalUrl());

        return ResponseEntity.status(HttpStatus.FOUND).headers(httpHeaders).build();
    }
}
