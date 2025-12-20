package com.hammasshahid.shorteer.urls;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UrlDto {
    private Long id;
    private String originalUrl;
    private String shortenedUrl;
    private Integer clicks;
    private LocalDateTime createdAt;
}
