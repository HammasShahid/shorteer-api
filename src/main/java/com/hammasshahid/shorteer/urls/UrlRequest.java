package com.hammasshahid.shorteer.urls;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UrlRequest {
    @NotBlank(message = "Please provide a URL.")
    private String url;
}
