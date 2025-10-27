package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
@Component
@ConfigurationProperties(prefix = "sky.local-storage")
@Data
public class LocalStorageProperties {
    private String basePath = "/uploads";
}
