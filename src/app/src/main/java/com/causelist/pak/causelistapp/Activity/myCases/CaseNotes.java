package com.causelist.pak.causelistapp.Activity.myCases;

import android.annotation.TargetApi;
import android.content.ClipData;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

//import com.example.mubas.lawyerapp.Modal.TestImage;

/**
 * Created by mubas on 2/13/2018.
 */

public class CaseNotes extends AppCompatActivity implements View.OnClickListener {

    Intent intent;
    ImageButton mHome, mBack;
    EditText mDesp;
    Button mSelectFile;
    Button mSendFile;
    ImageView mSelectedImage;
    int PICK_IMAGE_MULTIPLE = 100;
    private static final int MY_PERMISSION_REQUEST = 1;
    ProgressBar mUploadingNotes;
    Intent imageIntent;
    String description;
    int comingCaseId, total;
    APIService mApiService;
    Uri uri;
    ArrayList<String> fileUris = new ArrayList<>();
    List<MultipartBody.Part> parts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_notes);
        if (ContextCompat.checkSelfPermission(CaseNotes.this,
                android.Manifest.permission.READ_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED
                ) {
            ActivityCompat.requestPermissions(CaseNotes.this, new String[]
                    {android.Manifest.permission.READ_EXTERNAL_STORAGE}, PICK_IMAGE_MULTIPLE
            );
        }
        initSelectFile();
        comingCaseId = getIntent().getIntExtra("caseId", 0);
    }
    //refernce from xml to java

    public void initSelectFile() {
        mSelectFile = (Button) findViewById(R.id.btn_select_notes);
        mSelectFile.setOnClickListener(this);
        mSelectFile.setVisibility(View.GONE);
        mSendFile = (Button) findViewById(R.id.btn_upload_case);
        mSendFile.setOnClickListener(this);
        mSelectedImage = (ImageView) findViewById(R.id.choose_image);
        mSelectedImage.setVisibility(View.GONE);
        mDesp = (EditText) findViewById(R.id.et_notes_desp);
        mDesp.setOnClickListener(this);
        mUploadingNotes = (ProgressBar) findViewById(R.id.bp_upload_notes);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        Toolbar mToolBar = (Toolbar) findViewById(R.id.home_toolbar);
        setSupportActionBar(mToolBar);
        // add back arrow to toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            final Drawable upArrow = getResources().getDrawable(R.drawable.back_arrow);
            upArrow.setColorFilter(getResources().getColor(R.color.white), PorterDuff.Mode.SRC_ATOP);
            getSupportActionBar().setHomeAsUpIndicator(upArrow);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public void onClick(View v) {

        int position = v.getId();
        switch (position) {
            case R.id.btn_select_notes:
                break;
            case R.id.btn_upload_case:
                validation();
                break;
            case R.id.et_notes_desp:
                mDesp.setFocusableInTouchMode(true);
                break;

            case R.id.ib_go_back:
                intent = new Intent(this, ShowTodayCase.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_home:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;

        }
    }

    //selecting multiple images
    public void uploadSingleImage(String imageUri) {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        if (imageUri != null) {
            File file = new File(imageUri);
            RequestBody descriptionPart = null;
            int noteId = 0;
            if (description != null) {
                descriptionPart = RequestBody.create(MultipartBody.FORM, description);
            }
            RequestBody caseIdPart = RequestBody.create(MultipartBody.FORM, String.valueOf(comingCaseId));
            RequestBody noteIdPart = RequestBody.create(MultipartBody.FORM, String.valueOf(noteId));
            MultipartBody.Part filePart = null;
            filePart = MultipartBody.Part.createFormData("noteFiles", file.getName(),
                    RequestBody.create(MediaType.parse("*/*"), file));
            mUploadingNotes.setVisibility(View.VISIBLE);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

            Call<ResponseBody> uploadSingle = mApiService.FileSingleImage(descriptionPart, noteIdPart, caseIdPart, filePart);
            uploadSingle.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    mUploadingNotes.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    if (response.code() == 201) {
                        Toasts.toast(CaseNotes.this, "Notes uploaded");
                        mDesp.setText("");
//                        Log.e("success", "" + response.code());
//                        Log.e("bodyResponse", "" + response.body());
                    } else {
                        switch (response.code()) {
                            case 404:
                                Toasts.notFound(CaseNotes.this);
                                break;
                            case 500:
                                Toasts.serverError(CaseNotes.this);
                                break;
                            case 401:
                                Toasts.unAuthorized(CaseNotes.this);
                                break;
                            default:
                                Toasts.toast(CaseNotes.this, "Notes not uploaded");
                                break;
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {

                    mUploadingNotes.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Toasts.failureToast(CaseNotes.this);
                }
            });


        }
    }

    //getting text from views and validate
    public void validation() {
        description = mDesp.getText().toString();
//        if (description.length() == 0) {
//            mDesp.setError("Required");
//
//        } else {
        pickImage();
//        }
    }
//selecting images from phone gallery

    public void pickImage() {
        imageIntent = new Intent();
        imageIntent.setType("*/*");
//        imageIntent.setType("application/pdf,application/msword,image/*");
        imageIntent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
        imageIntent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(imageIntent, PICK_IMAGE_MULTIPLE);
    }

    //result
    @TargetApi(Build.VERSION_CODES.KITKAT)
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_MULTIPLE && data != null && resultCode == RESULT_OK) {
// for multiple paths
            if (data != null) {
                ClipData clipData = data.getClipData();
                if (clipData != null) {
                    for (int i = 0; i < clipData.getItemCount(); i++) {
                        total = clipData.getItemCount();
                        if (total >= 2) {
                            ClipData.Item item = clipData.getItemAt(i);
                            uri = item.getUri();

//                            Log.e("pathvalue", "hey" + Path);
                            fileUris.add(getRealPathFromUri(this, uri));
                        }
                    }
                    uploadImage(fileUris);
                } else {
                    uri = data.getData();
//path of single images
                    uploadSingleImage(getRealPathFromUri(this, uri));
                }
            }
        }

    }

    public MultipartBody.Part prepareFilePart(String noteFiles, String fileUris) {
        MultipartBody.Part uploadedFile = null;
        if (fileUris != null) {
            File file = new File(fileUris);
            RequestBody requestBody = RequestBody.create(MediaType.parse("*/*"), file);
            uploadedFile = MultipartBody.Part.createFormData("noteFiles", file.getName(), requestBody);
        }
//        else {
//            Toast.makeText(CaseNotes.this, "Unsupported type", Toast.LENGTH_LONG).show();
//        }
        return uploadedFile;
    }

    public void uploadImage(List<String> imageUri) {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        if (imageUri != null) {
//selecting  multiple images
            for (int i = 0; i < imageUri.size(); i++) {
                parts.add(prepareFilePart("notesFiles" + i, imageUri.get(i)));
            }
            imageUri.clear();
//            Log.e("parts", "" + parts + imageUri);
            RequestBody descriptionPart = null;
            int noteId = 0;
            if (description != null) {
                descriptionPart = RequestBody.create(MultipartBody.FORM, description);
            }
            RequestBody caseIdPart = RequestBody.create(MultipartBody.FORM, String.valueOf(comingCaseId));
            RequestBody noteIdPart = RequestBody.create(MultipartBody.FORM, String.valueOf(noteId));
            mUploadingNotes.setVisibility(View.VISIBLE);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            Call<ResponseBody> upload = mApiService.FileUploadService(descriptionPart, noteIdPart, caseIdPart, parts);
            upload.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    mUploadingNotes.setVisibility(View.GONE);
                    if (response.code() == 201) {
                        Toasts.toast(CaseNotes.this, "Notes uploaded");
                        mDesp.setText("");
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        parts.clear();
//                        Log.e("success", "" + response.code());
//                        Log.e("bodyResponse", "" + response.body());
                    } else {
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

                        switch (response.code()) {


                            case 404:
                                Toasts.notFound(CaseNotes.this);
                                break;
                            case 500:
                                Toasts.serverError(CaseNotes.this);
                                break;
                            case 401:
                                Toasts.unAuthorized(CaseNotes.this);
                                break;
                            default:
                                Toasts.defaultError(CaseNotes.this);
                                break;
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {

                    mUploadingNotes.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Toasts.failureToast(CaseNotes.this);
                }
            });


        } else {
            Toasts.toast(CaseNotes.this, GlobalVariable.file_name);
        }
    }

    //getting real path instead of uri or converting uri to absolute path
    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static String getRealPathFromUri(Context context, Uri uri) {


        final boolean isKitKat = Build.VERSION.SDK_INT >=
                Build.VERSION_CODES.KITKAT;

        // DocumentProvider
        if (isKitKat && DocumentsContract.isDocumentUri(context, uri)) {

            // ExternalStorageProvider
            if (isExternalStorageDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];

                if ("primary".equalsIgnoreCase(type)) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                }
            }
            // DownloadsProvider
            else if (isDownloadsDocument(uri)) {

                final String id = DocumentsContract.getDocumentId(uri);
                final Uri contentUri = ContentUris.withAppendedId(
                        Uri.parse("content://downloads/public_downloads"), Long.valueOf(id));

                return getDataColumn(context, contentUri, null, null);
            }
            // MediaProvider
            else if (isMediaDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];

                Uri contentUri = null;
                if ("image".equals(type)) {
                    contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(type)) {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(type)) {
                    contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }

                final String selection = "_id=?";
                final String[] selectionArgs = new String[]{
                        split[1]
                };

                return getDataColumn(context, contentUri, selection, selectionArgs);
            }
        }
        // MediaStore (and general)
        else if ("content".equalsIgnoreCase(uri.getScheme())) {

            // Return the remote address
            if (isGooglePhotosUri(uri))
                return uri.getLastPathSegment();

            return getDataColumn(context, uri, null, null);
        }
        // File
        else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }

        return null;
    }

    public static String getDataColumn(Context context, Uri uri, String selection,
                                       String[] selectionArgs) {

        Cursor cursor = null;
        final String column = "_data";
        final String[] projection = {
                column
        };

        try {
            cursor = context.getContentResolver().query(uri, projection, selection, selectionArgs,
                    null);
            if (cursor != null && cursor.moveToFirst()) {
                final int index = cursor.getColumnIndexOrThrow(column);
                return cursor.getString(index);
            }
        } finally {
            if (cursor != null)
                cursor.close();
        }
        return null;
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is ExternalStorageProvider.
     */
    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is DownloadsProvider.
     */
    public static boolean isDownloadsDocument(Uri uri) {
        return
                "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is MediaProvider.
     */
    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is Google Photos.
     */
    public static boolean isGooglePhotosUri(Uri uri) {
        return
                "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

//        Cursor cursor = null;
//        try {
//            String[] proj = {MediaStore.Images.Media.DATA};
//            cursor = context.getContentResolver().query(contentUri, proj, null, null, null);
//            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
//            cursor.moveToFirst();
//            return cursor.getString(column_index);
//        } finally {
//            if (cursor != null) {
//                cursor.close();
//            }
//        }


    //permissions granted
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {

            case MY_PERMISSION_REQUEST:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                } else {
                    Toasts.toast(CaseNotes.this,GlobalVariable.permission);

                }
                return;
        }
    }


}