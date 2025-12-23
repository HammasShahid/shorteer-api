package com.hammasshahid.shorteer.urls;

import java.time.LocalDate;

public interface DailyClickAnalyticsProjection {
    LocalDate getDate();

    Integer getClicks();
}
