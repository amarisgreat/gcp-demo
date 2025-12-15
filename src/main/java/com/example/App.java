package com.example;

import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;

import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {

    public static void main(String[] args) throws Exception {

        String bucketName = "hazard-projections"; 
        String objectName = "uploads/amar2_java.txt";   
        String localFilePath = "/home/amar/amar.txt"; 
        
        String keyPath = System.getenv("HARTREE_GCP_KEY");
        String projectId = System.getenv("HARTREE_PROJECT_ID");

        Storage storage = StorageOptions.newBuilder()
                .setProjectId(projectId)
                .setCredentials(ServiceAccountCredentials.fromStream(new FileInputStream(keyPath)))
                .build()
                .getService();

        byte[] fileBytes = Files.readAllBytes(Path.of(localFilePath));
        BlobId blobId = BlobId.of(bucketName, objectName);
        BlobInfo blobInfo = BlobInfo.newBuilder(blobId).build();

        storage.create(blobInfo, fileBytes);

        System.out.println("Upload successful!");
        System.out.println("gs://" + bucketName + "/" + objectName);
    }
}

