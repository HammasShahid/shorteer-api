CREATE TABLE shorteer.url_clicks (
	id BIGINT AUTO_INCREMENT NOT NULL,
	url_id BIGINT NOT NULL,
	clicked_at DATETIME DEFAULT (NOW()) NOT NULL,

	CONSTRAINT PK_url_clicks PRIMARY KEY (id),
	CONSTRAINT FK_url_clicks_url_id FOREIGN KEY (url_id) REFERENCES urls (id)
);