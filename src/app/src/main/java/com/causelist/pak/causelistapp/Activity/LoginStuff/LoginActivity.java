package com.causelist.pak.causelistapp.Activity.LoginStuff;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.Corporate_Client.ClientDashboard;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.ForgetPassword;
import com.causelist.pak.causelistapp.Modal.Login;
import com.causelist.pak.causelistapp.Modal.LoginMod;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.LoginRetrofit;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class LoginActivity extends AppCompatActivity implements View.OnClickListener {

    public static final String MyPREFERENCES = "MyPrefs";
    SharedPreferences sharedPreferences;
    APIService mApiService;
    ProgressBar mLoginLoadingData;
    EditText mLoginEmail, mLoginPassword;
    Button mBtnLogin;
    String LoginEmail, LoginPassword, ForgetPasswordEmail;
    TextView mBecomeMember, mForgetPassword;
    String accessToken;
    String completeAccessToken;
    Boolean IsLawyer, IsCorporate;
    ProgressDialog dialog;
    LoginRetrofit loginRetrofit;

    public static String refreshTokenValue;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        loginIntialize();//refercing view from xml
        sharedPreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
    }

    //references from xml to java
    public void loginIntialize() {
        mLoginLoadingData = (ProgressBar) findViewById(R.id.bp_login_loading_data);
        mLoginEmail = (EditText) findViewById(R.id.et_login_email);
        mLoginEmail.setOnClickListener(this);
//        mLoginEmail.setText("mubashirabbas234@gmail.com");
        mLoginPassword = (EditText) findViewById(R.id.et_login_password);
        mLoginPassword.setOnClickListener(this);
//        mLoginPassword.setText("rana123rana");
        mForgetPassword = (TextView) findViewById(R.id.tv_forget_pwd);
        mForgetPassword.setOnClickListener(this);
        mBtnLogin = (Button) findViewById(R.id.btn_login);
        mBtnLogin.setOnClickListener(this);
        mBecomeMember = (TextView) findViewById(R.id.tv_signup);
        mBecomeMember.setOnClickListener(this);
    }

    public void resetText() {
        mLoginEmail.setText("");
        mLoginPassword.setText("");
    }

    //getting text from view and validation
    public void gettingTextFromView() {
        LoginEmail = mLoginEmail.getText().toString().trim();
        LoginPassword = mLoginPassword.getText().toString().trim();
        if (LoginEmail.length() == 0) {
            mLoginLoadingData.setVisibility(View.GONE);
            mLoginEmail.setError("Required");
            mLoginEmail.requestFocus();
        } else if (LoginPassword.length() == 0) {
            mLoginPassword.setError("Required");
            mLoginLoadingData.setVisibility(View.GONE);
            mLoginPassword.requestFocus();
        } else {
            makeRequest();
        }
    }

    @Override
    public void onClick(View view) {
        int position = view.getId();
        switch (position) {
            case R.id.et_login_email:
                mLoginEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_login_password:
                mLoginPassword.setFocusableInTouchMode(true);
                break;
            case R.id.tv_signup:
                Intent signupIntent = new Intent(LoginActivity.this, SignupActivity.class);

                startActivity(signupIntent);
                finish();
                break;
            case R.id.tv_forget_pwd:
                //dialog for changing the password
                final Dialog forgetPasswordDialog = new Dialog(LoginActivity.this);
                forgetPasswordDialog.setContentView(R.layout.dialog_forget_password);
                Button mCancel = (Button) forgetPasswordDialog.findViewById(R.id.alert_forget_cancel);
                final EditText mForgetEmail = (EditText) forgetPasswordDialog.findViewById(R.id.et_dialog_email);
                final Button mOk = (Button) forgetPasswordDialog.findViewById(R.id.alert_forget_ok);
                mCancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        forgetPasswordDialog.cancel();
                    }
                });
                mOk.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        ForgetPasswordEmail = mForgetEmail.getText().toString();
                        if (ForgetPasswordEmail.length() == 0) {
                            mForgetEmail.setError("Required");
                            mForgetEmail.requestFocus();

                        } else {
                            ReuestForgetPassword();
                            forgetPasswordDialog.cancel();
                        }
                    }
                });
                forgetPasswordDialog.show();
                break;
            case R.id.btn_login:
                gettingTextFromView();
                break;
        }
    }

    //changing password through server
    public void ReuestForgetPassword() {
        ForgetPassword forgetPassword = new ForgetPassword();
        forgetPassword.setEmail(ForgetPasswordEmail);
        mLoginLoadingData.setVisibility(View.VISIBLE);
        forgetPassword.setClientId("causelistsListcauselistsListcauselistsListClientId");
        forgetPassword.setClientSecret("causelistsListcauselistsListcauselistsListSecret");
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<ResponseBody> myForgetPassword = mApiService.forgotPassword(forgetPassword);
        myForgetPassword.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mLoginLoadingData.setVisibility(View.GONE);
                if (response.code() == 200 && response.isSuccessful()) {
                    Toast.makeText(LoginActivity.this, "Please check your email to reset your password", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(LoginActivity.this, "Email not sent", Toast.LENGTH_LONG).show();

                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mLoginLoadingData.setVisibility(View.GONE);
                Toasts.failureToast(LoginActivity.this);
            }
        });
    }


    public void makeRequest() {
        mApiService = LoginRetrofit.getClient(this).create(APIService.class);
        Login login = new Login();
        login.setEmail(LoginEmail);
        login.setPassword(LoginPassword);
        login.setGrantType("password");
        login.setClientId("causelistsListcauselistsListcauselistsListClientId");
        login.setClientSecret("causelistsListcauselistsListcauselistsListSecret");
        mLoginLoadingData.setVisibility(View.VISIBLE);
        Call<LoginMod> loginRequest = mApiService.Login(login);
        loginRequest.enqueue(new Callback<LoginMod>() {
            @Override
            public void onResponse(Call<LoginMod> call, Response<LoginMod> response) {
                mLoginLoadingData.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
//                    Log.e("corporate client", response.code() + "" + response.body().getData().getRefresh_token());

                    if (response.body().getCode().equals("801")) {
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        mLoginLoadingData.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), response.body().getMessage(), Toast.LENGTH_LONG).show();
                    }
                    if (response.body().getData() != null && response.body().getData().getRefresh_token() != null) {
                        refreshTokenValue = response.body().getData().getRefresh_token();
                        accessToken = response.body().getData().getAccess_token();
                        completeAccessToken = "Bearer " + accessToken;
                        String expireTime = response.body().getData().getExpires_in();
                        Log.e("expireTime", "" + expireTime);

                        SharedPreferences.Editor tokenValues = sharedPreferences.edit();
                        tokenValues.putString("RefreshToken", refreshTokenValue);
                        tokenValues.putString("AccessToken", completeAccessToken);

                        tokenValues.commit();

//                        finish();
                        navigation();
                        resetText();

                    } else {
                        Toast.makeText(LoginActivity.this, "Invalid login attempt", Toast.LENGTH_LONG).show();
                    }


                }

            }


            @Override
            public void onFailure(Call<LoginMod> call, Throwable t) {
                mLoginLoadingData.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(LoginActivity.this);
            }
        });

    }

    public void navigation() {

        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<LawyerAccounts> account = mApiService.mylawyerAccount();
        account.enqueue(new Callback<LawyerAccounts>() {
            @Override
            public void onResponse(Call<LawyerAccounts> call, Response<LawyerAccounts> response) {
                if (response.code() == 200 && response.body() != null) {
                    mLoginLoadingData.setVisibility(View.GONE);
                    if (response.body().getIsCurrentUserLawyersOrClerk()) {

                        SharedPreferences.Editor checkLawyer = sharedPreferences.edit();
                        checkLawyer.putBoolean("hasLogin", true);
                        checkLawyer.putBoolean("IsLawyer", true);
                        checkLawyer.putBoolean("IsCorporate", false);
                        checkLawyer.apply();

                        Intent gotolawyer = new Intent(LoginActivity.this, MainDashboardIcon.class);
                        startActivity(gotolawyer);
                        finish();
                        Log.e("law", " " + response.code());

                    } else {
                        SharedPreferences.Editor checkCorporate = sharedPreferences.edit();
                        checkCorporate.putBoolean("hasLogin", true);
                        checkCorporate.putBoolean("IsLawyer", false);
                        checkCorporate.putBoolean("isCorporateClient", true);
                        checkCorporate.apply();


                        Intent gotoCorporateClient = new Intent(LoginActivity.this, ClientDashboard.class);
                        startActivity(gotoCorporateClient);
                        finish();
                        Log.e("cor", " " + response.code());
                    }

                } else {
                    mLoginLoadingData.setVisibility(View.GONE);
                    Toast.makeText(LoginActivity.this, "Invalid login attempt", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<LawyerAccounts> call, Throwable t) {
                Log.e("success", t.toString());
            }
        });

    }


}


