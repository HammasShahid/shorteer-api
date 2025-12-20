package com.hammasshahid.shorteer.urls;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UrlMapper {
    CreateUrlResponse toDto(Url url);
}
