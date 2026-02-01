package com.hammasshahid.shorteer.urls;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface UrlClickRepository extends JpaRepository<UrlClick, Long> {
    @Query("""
                SELECT
                    DATE(uc.clickedAt) AS date,
                    COUNT(uc) AS clicks
                FROM UrlClick uc
                WHERE uc.url = :url
                AND uc.clickedAt BETWEEN :from AND :to
                GROUP BY DATE(uc.clickedAt)
                ORDER BY DATE(uc.clickedAt)
            """)
    List<DailyClickAnalyticsProjection> findDailyClicks(
            @Param("url") Url url,
            @Param("from") LocalDateTime fromDate,
            @Param("to") LocalDateTime toDate
    );

    @Query("""
                SELECT
                    DATE(uc.clickedAt) AS date,
                    COUNT(uc) AS clicks
                FROM UrlClick uc
                JOIN uc.url u
                WHERE u.user.id = :userId AND
                    uc.clickedAt between :from AND :to
                GROUP BY DATE(uc.clickedAt)
                ORDER BY DATE(uc.clickedAt)
            """)
    List<TotalDailyClickAnalyticsProjection> findTotalDailyClicks(
            @Param("userId") Long userId,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );
}
