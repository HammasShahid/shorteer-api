package com.hammasshahid.shorteer.urls;

import java.time.LocalDate;
import java.util.Map;

public record TotalDailyClicksResponse(
        LocalDate from,
        LocalDate to,
        Map<LocalDate, Integer> dailyClicks
) {
}
