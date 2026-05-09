package com.school.file.controller;

import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.StatObjectArgs;
import io.minio.StatObjectResponse;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/file")
public class FileProxyController {

    @Resource
    private MinioClient minioClient;

    @Value("${minio.bucket-name}")
    private String bucketName;

    private static final Map<String, String> MIME_MAP = new HashMap<>();

    static {
        MIME_MAP.put("jpg", "image/jpeg");
        MIME_MAP.put("jpeg", "image/jpeg");
        MIME_MAP.put("png", "image/png");
        MIME_MAP.put("gif", "image/gif");
        MIME_MAP.put("webp", "image/webp");
        MIME_MAP.put("svg", "image/svg+xml");
        MIME_MAP.put("bmp", "image/bmp");
        MIME_MAP.put("pdf", "application/pdf");
        MIME_MAP.put("mp4", "video/mp4");
    }

    @GetMapping("/**")
    public void proxyFile(HttpServletRequest request, HttpServletResponse response) {
        String fullPath = request.getRequestURI();
        String objectName = fullPath.replace("/api/file/", "");

        if (objectName == null || objectName.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET");
        response.setHeader("X-Content-Type-Options", "nosniff");

        try {
            String ext = "";
            int dotIndex = objectName.lastIndexOf('.');
            if (dotIndex > 0) {
                ext = objectName.substring(dotIndex + 1).toLowerCase();
            }
            String contentType = MIME_MAP.getOrDefault(ext, "application/octet-stream");
            response.setContentType(contentType);

            StatObjectResponse stat = minioClient.statObject(
                    StatObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .build()
            );
            response.setContentLengthLong(stat.size());
            response.setHeader("Cache-Control", "public, max-age=604800");

            try (InputStream inputStream = minioClient.getObject(
                    GetObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .build()
            )) {
                OutputStream outputStream = response.getOutputStream();
                byte[] buffer = new byte[8192];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                outputStream.flush();
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
