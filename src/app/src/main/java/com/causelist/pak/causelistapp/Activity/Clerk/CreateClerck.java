package com.causelist.pak.causelistapp.Activity.Clerk;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.ActionBar;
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
 * Created by mubas on 1/17/2018.
 */

public class CreateClerck extends AppCompatActivity implements View.OnClickListener {

    EditText mClerkName, mClerkPhone, mClerkEmail, mClerkPassword, mConfirmPassword;
    String clerkName, myclerkPhone, myclerkEmail, clerkPassword, cfmPassword;
    Button mBtnSaveClerk;
    APIService mApiService;
    ProgressBar mLoadingClerk;
    ImageButton mBack, mHome;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_clerk);
        initClerk();
    }

    //reference from xml to java
    public void initClerk() {
        ActionBar actionBar = getSupportActionBar();
        mClerkName = (EditText) findViewById(R.id.et_clerk_name);
        mClerkName.setOnClickListener(this);
        mClerkPhone = (EditText) findViewById(R.id.et_clerk_phone);
        mClerkPhone.setOnClickListener(this);
        mClerkEmail = (EditText) findViewById(R.id.et_clerk_email);
        mClerkEmail.setOnClickListener(this);
        mClerkPassword = (EditText) findViewById(R.id.et_clerk_pwd);
        mClerkPassword.setOnClickListener(this);
        mConfirmPassword = (EditText) findViewById(R.id.et_clerk_cfm_pwd);
        mConfirmPassword.setOnClickListener(this);
        mBtnSaveClerk = (Button) findViewById(R.id.btn_clerk_save);
        mBtnSaveClerk.setOnClickListener(this);
        mLoadingClerk = (ProgressBar) findViewById(R.id.bp_clerck_show);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);

    }


    private boolean isValidEmail(String email) {
        String EMAIL_PATTERN = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    private boolean isValidMobile(String email) {
//        String PHONE_PATTERN = "^0[1-9]*$";
        String PHONE_PATTERN = "^0[0-9]{5,15}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }


    //pattern for password like password lenght must be six
    private boolean isValidPassword(String pass) {
        if (pass != null && pass.length() >= 6) {
            return true;
        }
        return false;
    }

    //getting text and implemeting validation
    public void validation() {
        clerkName = mClerkName.getText().toString().trim();
        myclerkPhone = mClerkPhone.getText().toString().trim();
        myclerkEmail = mClerkEmail.getText().toString().trim();
        clerkPassword = mClerkPassword.getText().toString().trim();
        cfmPassword = mConfirmPassword.getText().toString().trim();
        if (mClerkName.length() == 0) {
            mClerkName.setError(" Required");
            mClerkName.requestFocus();
        } else if (myclerkPhone.length() == 0) {
            mClerkPhone.setError("Required");
            mClerkPhone.requestFocus();
        } else if (myclerkPhone.length() >0 && !isValidMobile(myclerkPhone)) {
            mClerkPhone.setError("Phone number format 03001000000");
        } else if (!isValidEmail(myclerkEmail)) {
            mClerkEmail.setError("Required");
            mClerkEmail.requestFocus();
        } else if (!isValidPassword(clerkPassword)) {
            mClerkPassword.setError("Required");
            mClerkPassword.requestFocus();
        } else if (!cfmPassword.equals(clerkPassword)) {
            mConfirmPassword.setError("Password does not match");
            mConfirmPassword.requestFocus();
        } else {
            makeClerckRequest();
        }
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_clerk_name:
                mClerkName.setFocusableInTouchMode(true);
                break;
            case R.id.et_clerk_phone:
                mClerkPhone.setFocusableInTouchMode(true);
                break;
            case R.id.et_clerk_email:
                mClerkEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_clerk_pwd:
                mClerkPassword.setFocusableInTouchMode(true);
                break;
            case R.id.et_clerk_cfm_pwd:
                mConfirmPassword.setFocusableInTouchMode(true);
                break;
            case R.id.btn_clerk_save:
                validation();
                break;
            case R.id.ib_go_back:
                intent = new Intent(CreateClerck.this, ShowClerckList.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_home:
                intent = new Intent(CreateClerck.this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }

    //request for creating new clerck
    public void makeClerckRequest() {
        NewClerck myClerck = new NewClerck();
        ClerckPhone clerckPhone = new ClerckPhone();
        ClerckEmail clerckEmail = new ClerckEmail();
        clerckEmail.setEmailId(0);
        clerckEmail.setEmailValue(myclerkEmail);
        clerckPhone.setPhoneId(0);
        clerckPhone.setPhoneNumber(myclerkPhone);
        myClerck.setUserChannel(1);
        myClerck.setClerckId(0);
        myClerck.setClerckName(clerkName);
        myClerck.setClerckEmail(clerckEmail);
        myClerck.setClerckPhone(clerckPhone);
        myClerck.setPassword(clerkPassword);
        myClerck.setConfirmPassword(cfmPassword);
        mLoadingClerk.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<NewClerck> creatingNewClerck = mApiService.newClerk(myClerck);
        creatingNewClerck.enqueue(new Callback<NewClerck>() {
            @Override
            public void onResponse(Call<NewClerck> call, Response<NewClerck> response) {
                mLoadingClerk.setVisibility(View.GONE);
                if (response.code() == 201) {
                    reSetText();
                    Toasts.successToast(CreateClerck.this);
                } else {

                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(CreateClerck.this);

                            break;
                        case 500:
                            Toasts.serverError(CreateClerck.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(CreateClerck.this);
                            break;
                        case 406:
                            Toasts.uniqueEmail(CreateClerck.this);
                            break;
                        default:
                            Toasts.defaultError(CreateClerck.this);
                            break;


                    }
                }

            }

            @Override
            public void onFailure(Call<NewClerck> call, Throwable t) {
                mLoadingClerk.setVisibility(View.GONE);
                Toasts.failureToast(CreateClerck.this);
            }
        });

    }

    //setting null text on views
    public void reSetText() {
        mClerkName.setText("");
        mClerkPhone.setText("");
        mClerkEmail.setText("");
        mClerkPassword.setText("");
        mConfirmPassword.setText("");
    }
}
