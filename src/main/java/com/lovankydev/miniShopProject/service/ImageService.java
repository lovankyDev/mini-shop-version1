package com.lovankydev.miniShopProject.service;

import com.lovankydev.miniShopProject.entity.Image;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ImageService {

    public Image saveFileIntoStorage(MultipartFile file);

    public List<Image> saveFilesIntoStorage(List<MultipartFile> files);

    public void deleteFileInStorage (Image image);
}
