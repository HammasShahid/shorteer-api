package com.hammasshahid.shorteer.urls;

import java.time.LocalDate;
import java.util.List;

public record DailyClickAnalyticsResponse(
        String shortUrl,
        LocalDate from,
        LocalDate to,
        List<DailyClickAnalyticsDto> dailyClicks
) {
}
