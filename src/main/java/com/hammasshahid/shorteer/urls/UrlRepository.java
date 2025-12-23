package com.hammasshahid.shorteer.urls;

import com.hammasshahid.shorteer.users.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UrlRepository extends JpaRepository<Url, Long> {
    List<Url> findAllByUser(User user);

    Optional<Url> findByShortenedUrl(String shortenedUrl);
}
