package com.hammasshahid.shorteer.urls;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateUrlResponse {
    private Long id;
    private String originalUrl;
    private String shortenedUrl;
}
