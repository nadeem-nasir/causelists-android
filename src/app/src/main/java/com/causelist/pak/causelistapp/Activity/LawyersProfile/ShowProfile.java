package com.causelist.pak.causelistapp.Activity.LawyersProfile;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.annotation.NonNull;
import android.support.design.widget.TextInputLayout;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.LawyerAddress;
import com.causelist.pak.causelistapp.Modal.LawyerProfile11;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 2/1/2018.
 */

public class ShowProfile extends AppCompatActivity implements View.OnClickListener {

    Intent intent;
    ImageButton mHome, mBack;
    APIService mApiService;
    TextInputLayout mLayerFb, mLawyerTwitter, mLawyerServices, mLawyerExp, mLawyerQuf, mLawyerAddress, mLawyerCompleteAddress;
    TextView mTvProfileName;
    EditText mProfileName, mProfileExperience, mProfileEmail, mProfilePhone,
            mProfileFbUrl, mProfileTwitterUrl, mProfileServices, mProfileQualificaton,
            mProfileSpecialAddressInfo, mProfileCompleteAddress;
    Button mUpdateProfile;
    String lawyerName, lawyerImage, encoded,
            lawyerExperience, lawyerEmail, lawyerPhone, lawyerFBURl, lawyerTwitterUrl,
            lawyerServices, lawyerQualification, lawyerAddressDeatil, lawyerSpecialInfo;
    ProgressBar mLoadingProfile;
    int lawyerID, SELECT_IMAGE = 1;
    boolean isClerck;
    private static final int MY_PERMISSION_REQUEST = 1;
    ImageView mProfileImage;
    String pictureUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_profile_test);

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

        if (ContextCompat.checkSelfPermission(ShowProfile.this,
                android.Manifest.permission.READ_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED
                ) {
            ActivityCompat.requestPermissions(ShowProfile.this, new String[]
                    {android.Manifest.permission.READ_EXTERNAL_STORAGE}, SELECT_IMAGE
            );
        }
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initProfile();
        makeProfileRequest(mLoadingProfile);

    }

    //reference from xml to java
    public void initProfile() {
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);

        mProfileImage = (ImageView) findViewById(R.id.profile_image);
        mProfileImage.setOnClickListener(this);
        mLayerFb = (TextInputLayout) findViewById(R.id.tv_profile_fb);
        mLawyerTwitter = (TextInputLayout) findViewById(R.id.tv_profile_twitter);
        mLawyerServices = (TextInputLayout) findViewById(R.id.tv_profile_service);
        mLawyerExp = (TextInputLayout) findViewById(R.id.tv_profile_experience);
        mLawyerQuf = (TextInputLayout) findViewById(R.id.tv_profile_qualification);
        mLawyerAddress = (TextInputLayout) findViewById(R.id.tv_profile_speical_address);
        mLawyerCompleteAddress = (TextInputLayout) findViewById(R.id.tv_profile_complete_address);


        mTvProfileName = (TextView) findViewById(R.id.tv_profile_name_image);
        mProfileName = (EditText) findViewById(R.id.et_profile_name);
        mProfileName.setOnClickListener(this);
        mProfileEmail = (EditText) findViewById(R.id.et_profile_email);
        mProfileEmail.setOnClickListener(this);
        mProfilePhone = (EditText) findViewById(R.id.et_profile_phone);
        mProfilePhone.setOnClickListener(this);
        mProfileFbUrl = (EditText) findViewById(R.id.et_profile_fb);
        mProfileFbUrl.setOnClickListener(this);
        mProfileTwitterUrl = (EditText) findViewById(R.id.et_profile_twitter);
        mProfileTwitterUrl.setOnClickListener(this);
        mProfileServices = (EditText) findViewById(R.id.et_profile_service);
        mProfileServices.setOnClickListener(this);
        mLoadingProfile = (ProgressBar) findViewById(R.id.bp_profile_show);
        mProfileExperience = (EditText) findViewById(R.id.et_profile_experience);
        mProfileExperience.setOnClickListener(this);
        mProfileQualificaton = (EditText) findViewById(R.id.et_profile_qualifications);
        mProfileQualificaton.setOnClickListener(this);
        mProfileCompleteAddress = (EditText) findViewById(R.id.et_profile_complete_address);
        mProfileCompleteAddress.setOnClickListener(this);
        mProfileSpecialAddressInfo = (EditText) findViewById(R.id.et_profile_speical_address);
        mProfileSpecialAddressInfo.setOnClickListener(this);
        mUpdateProfile = (Button) findViewById(R.id.btn_profile_update);
        mUpdateProfile.setOnClickListener(this);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public void onClick(View v) {
        int viewposition = v.getId();
        switch (viewposition) {
            case R.id.profile_image:
                pickImage();
                break;
            case R.id.et_profile_name:
                mProfileName.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_email:
                mProfileEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_phone:
                mProfilePhone.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_fb:
                mProfileFbUrl.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_twitter:
                mProfileTwitterUrl.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_service:
                mProfileServices.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_experience:
                mProfileExperience.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_qualifications:
                mProfileQualificaton.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_complete_address:
                mProfileCompleteAddress.setFocusableInTouchMode(true);
                break;
            case R.id.et_profile_speical_address:
                mProfileSpecialAddressInfo.setFocusableInTouchMode(true);
                break;
            case R.id.btn_profile_update:
                validation();
                break;

            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }

    public void resetText() {
        mProfileName.setText("");
        mProfileExperience.setText("");
        mProfileEmail.setText("");
        mProfilePhone.setText("");
        mProfileFbUrl.setText("");
        mProfileTwitterUrl.setText("");
        mProfileServices.setText("");
        mProfileQualificaton.setText("");
        mProfileSpecialAddressInfo.setText("");
        mProfileCompleteAddress.setText("");

    }

    private boolean isValidMobile(String email) {
        String PHONE_PATTERN = "^0[0-9]{5,15}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    //getting text from views and validation
    public void validation() {
        lawyerName = mProfileName.getText().toString().trim();
        lawyerEmail = mProfileEmail.getText().toString().trim();
        lawyerPhone = mProfilePhone.getText().toString().trim();
        lawyerFBURl = mProfileFbUrl.getText().toString().trim();
        lawyerTwitterUrl = mProfileTwitterUrl.getText().toString().trim();
        lawyerServices = mProfileServices.getText().toString().trim();
        lawyerExperience = mProfileExperience.getText().toString().trim();
        lawyerQualification = mProfileQualificaton.getText().toString().trim();
        lawyerAddressDeatil = mProfileCompleteAddress.getText().toString().trim();
        lawyerSpecialInfo = mProfileSpecialAddressInfo.getText().toString().trim();
        if (lawyerPhone.length() != 0 && !isValidMobile(lawyerPhone)) {
            mProfilePhone.setError("Phone number in this format 03001000000");
        } else {

            makeUpdateLawyerProfile();
        }
//        if (lawyerName.length() == 0) {
//
//            mProfileName.setError("Required");
//            mProfileName.requestFocus();
//        } else if (lawyerEmail.length() == 0) {
//            mProfileEmail.setError("Required");
//            mProfileEmail.requestFocus();
//
//        } else if (lawyerPhone.length() == 0) {
//            mProfilePhone.setError("Required");
//            mProfilePhone.requestFocus();
//        } else if (lawyerFBURl.length() == 0) {
//
//            mProfileFbUrl.setError("Required");
//            mProfileFbUrl.requestFocus();
//
//        } else if (lawyerTwitterUrl.length() == 0) {
//            mProfileTwitterUrl.setError("Required");
//            mProfileTwitterUrl.requestFocus();
//        } else if (lawyerServices.length() == 0) {
//            mProfileServices.setError("Required");
//            mProfileServices.requestFocus();
//
//
//        } else if (lawyerExperience.length() == 0) {
//            mProfileExperience.setError("Required");
//            mProfileExperience.requestFocus();
//
//        } else if (lawyerQualification.length() == 0) {
//            mProfileQualificaton.setError("Required");
//            mProfileQualificaton.requestFocus();
//
//        } else if (lawyerAddressDeatil.length() == 0) {
//            mProfileCompleteAddress.setError("Required");
//            mProfileCompleteAddress.requestFocus();
//
//        } else if (lawyerSpecialInfo.length() == 0) {
//            mProfileSpecialAddressInfo.setError("Required");
//            mProfileSpecialAddressInfo.requestFocus();
//
//        }
// else {
//

//            resetText();
//        }

    }

    //lawyers credentianls
    public void makeProfileRequest(final View view) {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        view.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        final Call<LawyerProfile11> myProfile = mApiService.mylawyerProfile();
        myProfile.enqueue(new Callback<LawyerProfile11>() {
            @Override
            public void onResponse(Call<LawyerProfile11> call, Response<LawyerProfile11> response) {
                view.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.isSuccessful() && response.body() != null)
                    lawyerID = response.body().getLawyerId();
                if (response.body() != null) {
                    isClerck = response.body().isClerck();
                    if (isClerck == true) {
                        mLayerFb.setVisibility(View.GONE);
                        mLawyerTwitter.setVisibility(View.GONE);
                        mLawyerServices.setVisibility(View.GONE);
                        mLawyerExp.setVisibility(View.GONE);
                        mLawyerQuf.setVisibility(View.GONE);
                        mLawyerAddress.setVisibility(View.GONE);
                        mLawyerCompleteAddress.setVisibility(View.GONE);
                        mProfileFbUrl.setVisibility(View.GONE);
                        mProfileTwitterUrl.setVisibility(View.GONE);
                        mProfileServices.setVisibility(View.GONE);
                        mProfileQualificaton.setVisibility(View.GONE);
                        mProfileSpecialAddressInfo.setVisibility(View.GONE);
                        mProfileExperience.setVisibility(View.GONE);
                        mProfileCompleteAddress.setVisibility(View.GONE);
                        mUpdateProfile.setVisibility(View.GONE);
                    }
//                    else{
                    if (response.body().getLawyerName() != null) {
                        lawyerName = response.body().getLawyerName();
                        mProfileName.setText(lawyerName);
                        mTvProfileName.setText(lawyerName);
                    }

                    if (response.body().getLawyerProfilePictureUrl() != null) {
                        pictureUrl = response.body().getLawyerProfilePictureUrl();
                        String base64String = response.body().getLawyerProfilePictureUrl();
                        String base64Image = base64String.split(",")[1];
                        byte[] decodedString = Base64.decode(base64Image, Base64.DEFAULT);
                        Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);

                        mProfileImage.setImageBitmap(decodedByte);

//                        mProfileImage.setImageResource(Integer.parseInt(response.body().getLawyerProfilePictureUrl()));

                    }


                    if ((response.body().getLawyerExperience()) != null) {
                        lawyerExperience = String.valueOf(response.body().getLawyerExperience());
                        mProfileExperience.setText(lawyerExperience);
                    }
//                String lawyerAddress = String.valueOf(response.body().getLawyerAddress().getAddressCompleteDetail());
//                mProfileCity.setText(lawyerAddress);
//                lawyerCity = String.valueOf((response.body().getSelectedLawyerCity()));
//                mProfileCity.setText(lawyerCity);
                    if (response.body().getLawyerEmail() != null) {
                        lawyerEmail = String.valueOf(response.body().getLawyerEmail());
                        mProfileEmail.setText(lawyerEmail);
                    }
                    if (response.body().getLawyerPhone() != null) {
                        lawyerPhone = String.valueOf(response.body().getLawyerPhone());
                        mProfilePhone.setText(lawyerPhone);
                    }
                    if (response.body().getLawyerFBUrl() != null) {
                        lawyerFBURl = String.valueOf(response.body().getLawyerFBUrl());
                        mProfileFbUrl.setText(lawyerFBURl);
                    }
                    if (response.body().getLawyerTwitter() != null) {
                        lawyerTwitterUrl = String.valueOf(response.body().getLawyerTwitter());
                        mProfileTwitterUrl.setText(lawyerTwitterUrl);
                    }
                    if (response.body().getLawyerServices() != null) {
                        lawyerServices = String.valueOf(response.body().getLawyerServices());
                        mProfileServices.setText(lawyerServices);
                    }
                    if (response.body().getLawyerQualifications() != null) {
                        lawyerQualification = String.valueOf(response.body().getLawyerQualifications());
                        mProfileQualificaton.setText(lawyerQualification);
                    }
                    if (response.body().getLawyerAddress().getAddressCompleteDetail() != null) {
                        lawyerAddressDeatil = (response.body().getLawyerAddress().getAddressCompleteDetail());
                        mProfileCompleteAddress.setText(lawyerAddressDeatil);
                    }
                    if (response.body().getLawyerAddress().getAddressSpecialInfo() != null) {

                        lawyerSpecialInfo = String.valueOf(response.body().getLawyerAddress().getAddressSpecialInfo());
                        mProfileSpecialAddressInfo.setText(lawyerSpecialInfo);
                    }

                } else {
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(ShowProfile.this);
                            break;
                        case 500:
                            Toasts.serverError(ShowProfile.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowProfile.this);
                            break;
                        default:
                            Toasts.defaultError(ShowProfile.this);
                            break;
                    }
                }

            }

            @Override
            public void onFailure(Call<LawyerProfile11> call, Throwable t) {
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Log.e("getReq", t.toString());
                Toasts.failureToast(ShowProfile.this);
                view.setVisibility(View.GONE);
            }
        });


    }

    //updating the lawyer credentials
    public void makeUpdateLawyerProfile() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        LawyerProfile11 updateLawyerProfile = new LawyerProfile11();
        LawyerAddress lawyerAddress = new LawyerAddress();
        lawyerAddress.setAddressCompleteDetail(lawyerAddressDeatil);
        lawyerAddress.setAddressSpecialInfo(lawyerSpecialInfo);
        updateLawyerProfile.setLawyerId(lawyerID);
        updateLawyerProfile.setLawyerProfilePictureUrl(mProfileImage.toString());
        updateLawyerProfile.setLawyerEmail(lawyerEmail);
        updateLawyerProfile.setLawyerName(lawyerName);
        updateLawyerProfile.setLawyerQualifications(lawyerQualification);
        updateLawyerProfile.setLawyerServices(lawyerServices);
        updateLawyerProfile.setLawyerExperience(lawyerExperience);
        updateLawyerProfile.setLawyerFBUrl(lawyerFBURl);
        updateLawyerProfile.setLawyerTwitter(lawyerTwitterUrl);
        updateLawyerProfile.setLawyerPhone(lawyerPhone);
//        updateLawyerProfile.setLawyerPhone("T456789");
        updateLawyerProfile.setLawyerAddress(lawyerAddress);
        mLoadingProfile.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        Call<Void> updatingProfile = mApiService.updatelawyerProfile(updateLawyerProfile);
        updatingProfile.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mLoadingProfile.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200) {
                    Toasts.updateToast(ShowProfile.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(ShowProfile.this);
                            break;
                        case 500:
                            Toasts.serverError(ShowProfile.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowProfile.this);
                            break;
                        default:
                            Toasts.defaultError(ShowProfile.this);
                            break;
                    }
                }
            }


            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mLoadingProfile.setVisibility(View.GONE);
                Log.e("profile", t.toString());
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ShowProfile.this);
//
            }
        });
    }

    public void pickImage() {
        Intent imageIntent = new Intent();
        imageIntent.setType("image/*");
//        imageIntent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
        imageIntent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(imageIntent, SELECT_IMAGE);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data != null) {
            Uri imageUri = data.getData();
            uploadSingleImage(getRealPathFromUri(this, imageUri));

            mProfileImage.setImageURI(imageUri);
        }
    }

    public static String getRealPathFromUri(Context context, Uri contentUri) {
        Cursor cursor = null;
        try {
            String[] proj = {MediaStore.Images.Media.DATA};
            cursor = context.getContentResolver().query(contentUri, proj, null, null, null);
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            return cursor.getString(column_index);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }


    public void uploadSingleImage(String imageUri) {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mLoadingProfile.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        if (imageUri != null) {
            File file = new File(imageUri);
            RequestBody descriptionPart = null;

            MultipartBody.Part filePart = null;
            filePart = MultipartBody.Part.createFormData("profilePictureFile", file.getName(),
                    RequestBody.create(MediaType.parse("image/*"), file));

            Call<ResponseBody> uploadSingle = mApiService.profileImage(filePart);
            uploadSingle.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    mLoadingProfile.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    if (response.code() == 200) {
                        Toasts.updateToast(ShowProfile.this);
                    } else {
                        switch (response.code()) {
                            case 404:
                                Toasts.notFound(ShowProfile.this);
                                break;
                            case 500:
                                Toasts.serverError(ShowProfile.this);
                                break;
                            case 401:
                                Toasts.unAuthorized(ShowProfile.this);
                                break;
                            default:
                                Toasts.defaultError(ShowProfile.this);
                                break;
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
//                    Log.e("chck", t.toString());
                    mLoadingProfile.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Toasts.failureToast(ShowProfile.this);
//                    Log.e("failure", "" + t.toString());
                }
            });


        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {

            case MY_PERMISSION_REQUEST:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                } else {
                    Toast.makeText(ShowProfile.this, "Allow to uplaod picture", Toast.LENGTH_LONG).show();
                }
                return;
        }
    }


}




