package com.hammasshahid.shorteer.urls;

import java.time.LocalDate;

public interface TotalDailyClickAnalyticsProjection {
    LocalDate getDate();

    Integer getClicks();
}
