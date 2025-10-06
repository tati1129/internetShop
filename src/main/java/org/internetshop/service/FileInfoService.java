package org.internetshop.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public class FileInfoService {
    public String upload(MultipartFile file) throws IOException {
        return "Файл успешно сохранен";
    }
}
