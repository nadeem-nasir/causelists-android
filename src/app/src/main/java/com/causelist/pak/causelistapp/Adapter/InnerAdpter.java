package com.causelist.pak.causelistapp.Adapter;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.causelist.pak.causelistapp.Modal.CompleteDownload;
import com.causelist.pak.causelistapp.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

import static android.os.Environment.getExternalStorageDirectory;

/**
 * Created by mubas on 1/18/2018.
 */

public class InnerAdpter extends RecyclerView.Adapter<InnerAdpter.MyViewHolder> {
    Context context;
    CompleteDownload data;
    Long queueid;
    public InnerAdpter(CompleteDownload data, Context context) {
        this.data = data;
        this.context = context;
    }

    @Override
    public InnerAdpter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                       int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adb_picture, parent, false);

        InnerAdpter.MyViewHolder myViewHolder = new InnerAdpter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final InnerAdpter.MyViewHolder holder, final int listPosition) {


        ImageView textViewName = holder.txtSchudleDeptName;
        String notes = data.getNotePicture().get(listPosition).getAbsolutePictureUrl();
        if (notes != null) {
            Glide.with(context)
                    .load(notes)
                    .fitCenter()
                    .placeholder(R.drawable.download)
                    .into(textViewName);
        }
    }

    @Override
    public int getItemCount() {
        return data.getNotePicture().size();
    }
    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView txtSchudleDeptName;
        Button myDownload;
        public MyViewHolder(View itemView) {
            super(itemView);
            this.txtSchudleDeptName = (ImageView) itemView.findViewById(R.id.imagges);
            this.myDownload = (Button) itemView.findViewById(R.id.btn_image_download);
            myDownload.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            int adp = getAdapterPosition();

            switch (view.getId()) {
                case R.id.btn_image_download:
                    String notes = data.getNotePicture().get(adp).getAbsolutePictureUrl();
                    File savedImage = new File(getExternalStorageDirectory()
                            + "/CauseList");
                    if (!savedImage.exists()) {
                        savedImage.mkdirs();
                    }
                    DownloadManager downloadManager = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
                    Uri Download_Uri = Uri.parse(notes);
                    DownloadManager.Request request = new DownloadManager.Request(Download_Uri);
                    request.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI);
                    request.allowScanningByMediaScanner();
                    request.setTitle("Download LawyerApp");
                    request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                    request.setDestinationInExternalFilesDir(context, notes, "Myfile.");
                    request.setAllowedOverRoaming(false);
                    request.setDescription("Android Data download using DownloadManager.");
//                    request.setDestinationInExternalFilesDir(view.getContext(), DIRECTORY_DOWNLOADS, notes + "test.jpg");
                    Log.e("imagePath", ""+ savedImage.getAbsolutePath());
                    Log.e("imagePath", "" + getExternalStorageDirectory());
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "test.jpg");
                    queueid = downloadManager.enqueue(request);
                    break;

            }
        }
    }


    private String saveImage(Bitmap image) {
        String savedImagePath = null;

        String imageFileName = "JPEG_" + "FILE_NAME" + ".jpg";
        File storageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)
                + "Notes");
        boolean success = true;
        if (!storageDir.exists()) {
            success = storageDir.mkdirs();
        }
        if (success) {
            File imageFile = new File(storageDir, imageFileName);
            savedImagePath = imageFile.getAbsolutePath();
            try {
                OutputStream fOut = new FileOutputStream(imageFile);
                image.compress(Bitmap.CompressFormat.JPEG, 100, fOut);
                fOut.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Add the image to the system gallery
            galleryAddPic(savedImagePath);
//            Toast.makeText(get, "IMAGE SAVED", Toast.LENGTH_LONG).show();
        }
        return savedImagePath;
    }

    private void galleryAddPic(String imagePath) {
        Intent mediaScanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
        File f = new File(imagePath);
        Uri contentUri = Uri.fromFile(f);
        mediaScanIntent.setData(contentUri);
//        sendBroadcast(mediaScanIntent);
    }

}