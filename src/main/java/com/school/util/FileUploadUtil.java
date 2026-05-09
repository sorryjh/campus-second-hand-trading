package com.school.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class FileUploadUtil {
    
    private static final String IMAGE_DIR = "images/goods/";
    
    public static String upload(MultipartFile file, String basePath) throws IOException {
        if (file == null || file.isEmpty()) {
            return null;
        }
        
        String uploadDir = basePath + IMAGE_DIR + getDateDir();
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null ? originalFilename.substring(originalFilename.lastIndexOf(".")) : ".jpg";
        String filename = UUID.randomUUID().toString() + extension;
        
        File dest = new File(uploadDir + filename);
        file.transferTo(dest);
        
        return "/upload/" + IMAGE_DIR + getDateDir() + filename;
    }
    
    private static String getDateDir() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd/"));
    }
    
    public static boolean delete(String filePath, String basePath) {
        if (filePath == null || filePath.isEmpty()) {
            return false;
        }
        
        File file = new File(basePath + filePath);
        return file.exists() && file.delete();
    }
}
