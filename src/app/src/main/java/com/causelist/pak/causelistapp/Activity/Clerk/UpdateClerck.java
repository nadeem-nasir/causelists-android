package com.causelist.pak.causelistapp.Activity.Clerk;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.ClerckEmail;
import com.causelist.pak.causelistapp.Modal.ClerckPhone;
import com.causelist.pak.causelistapp.Modal.NewClerck;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/18/2018.
 */

public class UpdateClerck extends AppCompatActivity implements View.OnClickListener {


    APIService mApiservice;

    EditText mUPdateClerckName, mUPdateClerckEmail, mUPdateClerckPhone;
    ProgressBar mUpdatingClerck;
    Button mBtnUpdateClerck;
    String getClerckName, getClerckEmail, getClerckPhone, getClerckPwd, getClerckCfmPwd,
            UpdatedName, UpdatedEmail, UpdatedPhone;
    int getClerckId;
    ImageButton mBack, mHome;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aupdate_clerk);
        initUpdateClerck();
        getClerckName = getIntent().getStringExtra("ClerkName");
        getClerckEmail = getIntent().getStringExtra("ClerkEmail");
        getClerckId = getIntent().getIntExtra("ClerkId", 0);
        getClerckPhone = getIntent().getStringExtra("ClerkPhone");
        getClerckPwd = getIntent().getStringExtra("ClerkPassword");
        getClerckCfmPwd = getIntent().getStringExtra("ClerkConfirmPassword");
        settingTextOnViews();

    }

    //setting text on views coming from adpter
    public void settingTextOnViews() {
        if (getClerckName != null) {
            mUPdateClerckName.setText(getClerckName);
        }
        if (getClerckEmail != null) {
            mUPdateClerckEmail.setText(getClerckEmail);
        }
        if (getClerckPhone != null) {
            mUPdateClerckPhone.setText(getClerckPhone);
        }
    }

    private boolean isValidMobile(String email) {
//        String PHONE_PATTERN = "^0[1-9]*$";
        String PHONE_PATTERN = "^0[0-9]{5,15}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public void gettingTextFromViews() {
        UpdatedName = mUPdateClerckName.getText().toString().trim();
        UpdatedEmail = mUPdateClerckEmail.getText().toString().trim();
        UpdatedPhone = mUPdateClerckPhone.getText().toString().trim();
        if (UpdatedName.length() == 0) {
            mUpdatingClerck.setVisibility(View.GONE);
            mUPdateClerckName.setError("Required");
            mUPdateClerckName.requestFocus();
        } else if (UpdatedEmail.length() == 0) {
            mUpdatingClerck.setVisibility(View.GONE);
            mUPdateClerckEmail.setError("Required");
            mUPdateClerckEmail.requestFocus();
        } else if (UpdatedPhone.length() == 0) {
            mUPdateClerckPhone.setError("Required");
            mUPdateClerckPhone.requestFocus();

        } else if (UpdatedPhone.length() != 0 && !isValidMobile(UpdatedPhone)) {
            mUPdateClerckPhone.setError("Phone number in this format 03001000000");
        } else {
            makeUpdateClerckRequest();
        }
    }

    //reference from xml to java
    public void initUpdateClerck() {
        mUPdateClerckName = (EditText) findViewById(R.id.et_update_clerk_name);
        mUPdateClerckName.setOnClickListener(this);
        mUPdateClerckEmail = (EditText) findViewById(R.id.et_update_clerk_email);
        mUPdateClerckEmail.setOnClickListener(this);
        mUPdateClerckPhone = (EditText) findViewById(R.id.et_update_clerk_phone);
        mUPdateClerckPhone.setOnClickListener(this);
        mUpdatingClerck = (ProgressBar) findViewById(R.id.bp_clerck_update_show);
        mBtnUpdateClerck = (Button) findViewById(R.id.btn_clerk_update);
        mBtnUpdateClerck.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int viewId = v.getId();
        switch (viewId) {
            case R.id.et_update_clerk_name:
                mUPdateClerckName.setFocusableInTouchMode(true);
                break;
            case R.id.et_update_clerk_email:
                mUPdateClerckEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_update_clerk_phone:
                mUPdateClerckPhone.setFocusableInTouchMode(true);
                break;
            case R.id.btn_clerk_update:
                gettingTextFromViews();
                break;
            case R.id.ib_go_back:
                intent = new Intent(UpdateClerck.this, ShowClerckList.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_home:
                intent = new Intent(UpdateClerck.this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;

        }
    }

    //setting null text on views
    public void ResetText() {
        mUPdateClerckName.setText("");
        mUPdateClerckEmail.setText("");
        mUPdateClerckPhone.setText("");
    }

    //updating clerck name on server
    public void makeUpdateClerckRequest() {
        mApiservice = RetrofitClient.getClient(this).create(APIService.class);
        NewClerck myUpdatedClerck = new NewClerck();
        ClerckPhone updateClerckPhone = new ClerckPhone();
        updateClerckPhone.getPhoneId();
        updateClerckPhone.setPhoneNumber(UpdatedPhone);
        ClerckEmail updateClerckEmail = new ClerckEmail();
        updateClerckEmail.getEmailId();
        updateClerckEmail.setEmailValue(UpdatedEmail);
        myUpdatedClerck.setClerckId(getClerckId);
        myUpdatedClerck.setClerckEmail(updateClerckEmail);
        myUpdatedClerck.setClerckPhone(updateClerckPhone);
        myUpdatedClerck.setClerckName(UpdatedName);
        myUpdatedClerck.setPassword(getClerckPwd);
        myUpdatedClerck.setConfirmPassword(getClerckCfmPwd);
        mUpdatingClerck.setVisibility(View.VISIBLE);
        final Call<Void> UpdateClerck = mApiservice.updateClerck(myUpdatedClerck);
        UpdateClerck.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mUpdatingClerck.setVisibility(View.GONE);
                if (response.code() == 200) {
                    ResetText();
                    Toasts.updateToast(UpdateClerck.this);
                } else {
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(UpdateClerck.this);
                            break;
                        case 500:
                            Toasts.serverError(UpdateClerck.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UpdateClerck.this);
                            break;
                        default:
                            Toasts.defaultError(UpdateClerck.this);
                            break;

                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mUpdatingClerck.setVisibility(View.GONE);
                Toasts.failureToast(UpdateClerck.this);
            }
        });
    }
}