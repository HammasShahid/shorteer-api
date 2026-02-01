package com.hammasshahid.shorteer.urls;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public final class UrlUtils {
    public static Map<LocalDate, Integer> fillZeroClickDays(
            Map<LocalDate, Integer> dailyClicksMap,
            LocalDate fromDate,
            LocalDate toDate
    ) {
        Map<LocalDate, Integer> result = new LinkedHashMap<>();
        for (LocalDate date = fromDate; !date.isAfter(toDate); date = date.plusDays(1)) {
            result.put(date, dailyClicksMap.getOrDefault(date, 0));
        }
        return result;
    }
}
