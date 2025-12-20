package com.hammasshahid.shorteer.urls;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UrlMapper {
    CreateUrlResponse toCreateUrlResponse(Url url);

    UrlDto toDto(Url url);
}
