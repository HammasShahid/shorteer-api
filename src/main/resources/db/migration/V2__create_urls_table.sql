CREATE TABLE shorteer.urls (
	id BIGINT AUTO_INCREMENT NOT NULL,
	original_url VARCHAR(500) NOT NULL,
	shortened_url VARCHAR(50) NOT NULL,
	clicks INT DEFAULT 0 NOT NULL,
	user_id BIGINT NOT NULL,
	created_at DATETIME DEFAULT (NOW()) NOT NULL,

	CONSTRAINT PK_urls PRIMARY KEY (id),
	CONSTRAINT UQ_users_shortened_url UNIQUE KEY (shortened_url),
	CONSTRAINT FK_urls_users_id FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);