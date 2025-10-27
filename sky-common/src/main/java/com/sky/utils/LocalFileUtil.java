package com.sky.utils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
@Slf4j
public class LocalFileUtil {
    @Value("${sky.local-storage.base-path:/uploads}")
    private String basePath;

    /**
     * 文件上传到本地存储
     *
     * @param bytes 文件字节数组
     * @param objectName 文件名
     * @return 文件访问路径
     */
    public String upload(byte[] bytes, String objectName) {
        try {
            // 创建存储目录
            Path uploadPath = Paths.get(basePath);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 构建完整文件路径
            Path filePath = uploadPath.resolve(objectName);

            // 写入文件到本地存储
            Files.write(filePath, bytes);

            // 构建文件访问URL（根据实际部署环境调整）
            String fileUrl = "/files/" + objectName;

            log.info("文件上传到本地存储: {}", fileUrl);
            return fileUrl;

        } catch (IOException e) {
            log.error("本地文件上传失败: {}", e.getMessage());
            throw new RuntimeException("文件上传失败", e);
        }
    }
}
