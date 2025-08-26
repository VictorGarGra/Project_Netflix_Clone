package com.example.netflix_clone.Utils;

import android.content.Context;
import android.net.Uri;

import com.google.android.gms.tasks.Task;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.File;

public class ImageProvider {

    StorageReference mStorage;
    FirebaseStorage mFirebaseStorage;

    public ImageProvider(){

        mFirebaseStorage=FirebaseStorage.getInstance();
        mStorage=mFirebaseStorage.getReference();
    }

    public UploadTask save(Context context, File file){

        String timestamp=""+System.currentTimeMillis();
        byte[]imageByte=CompressorBitmapImage.getImage(context, file.getPath(), 500, 500);
        StorageReference storage=mStorage.child("Usuarios-Fotos").child(timestamp);
        mStorage=storage;
        UploadTask task=storage.putBytes(imageByte);
return task;
    }

    public Task<Uri> getDownloadUrl(){
        return mStorage.getDownloadUrl();
    }

}
