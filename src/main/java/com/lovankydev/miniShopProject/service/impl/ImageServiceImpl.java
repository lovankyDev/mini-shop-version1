package com.lovankydev.miniShopProject.service.impl;

import com.lovankydev.miniShopProject.entity.Image;
import com.lovankydev.miniShopProject.entity.StaticLocation;
import com.lovankydev.miniShopProject.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ImageServiceImpl implements ImageService {


    @Autowired
    private StaticLocation staticLocation;

    @Override
    public Image saveFileIntoStorage(MultipartFile file) {
        Image image = new Image();

        if (!file.isEmpty()) {
            File newFile = new File(staticLocation.getUserImgLocation() + "/" + file.getOriginalFilename());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(newFile);
                fileOutputStream.write(file.getBytes());
                fileOutputStream.close();
                image.setUrl(file.getOriginalFilename());
            } catch (IOException exception) {
                exception.printStackTrace();
            }
        } else {
            System.out.println(staticLocation.getUserDefaultLocation());
            image.setUrl(staticLocation.getUserDefaultLocation());
        }

        return image;
    }

    @Override
    public List<Image> saveFilesIntoStorage(List<MultipartFile> files) {
        return List.of();
    }

    @Override
    public void deleteFileInStorage(Image image) {
        if (!image.getUrl().equals(staticLocation.getUserDefaultLocation())) {
            File file = new File(staticLocation.getUserImgLocation() + image.getUrl());
            file.delete();
        }
    }
}
