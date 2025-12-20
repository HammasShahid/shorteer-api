package com.hammasshahid.shorteer.urls;

import com.hammasshahid.shorteer.users.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UrlRepository extends JpaRepository<Url, Long> {
    List<Url> findAllByUser(User user);
}
