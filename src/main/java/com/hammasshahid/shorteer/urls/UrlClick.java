package com.hammasshahid.shorteer.urls;

import com.hammasshahid.shorteer.users.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "url_clicks")
public class UrlClick {
    @ManyToOne
    @JoinColumn(name = "url_id")
    private Url url;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
