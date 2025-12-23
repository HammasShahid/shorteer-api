package com.hammasshahid.shorteer.urls;

import java.time.LocalDate;

public record DailyClickAnalyticsDto(
        LocalDate date,
        Integer clicks
) {
}
