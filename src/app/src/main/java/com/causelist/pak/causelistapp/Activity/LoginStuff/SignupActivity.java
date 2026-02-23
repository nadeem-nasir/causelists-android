package com.causelist.pak.causelistapp.Activity.LoginStuff;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.SignUp;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SignupActivity extends AppCompatActivity implements View.OnClickListener {

    public static final String TAG = null;
    String Name, Email, MobileNumber, SecurityCode, Password, ConfirmPassword;
    APIService mApiService;
    EditText mName, mEmail, mMobileNumber, mSecurityCode, mPassword, mConfirmPassword;
    Button mSignUp;
    ProgressBar mLoadingData;
    TextView mLogin;

    RadioButton mCorporateClient, mLawyer;
    int userType;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
//        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        signUpIntilize();
//        setUserType();
    }

    //reference from xml to java
    public void signUpIntilize() {
        mCorporateClient = (RadioButton) findViewById(R.id.rb_cooperate_client);
        mLawyer = (RadioButton) findViewById(R.id.rb_lawyer);
        mLawyer.setChecked(true);
        mLoadingData = (ProgressBar) findViewById(R.id.bp_loading_data);
        mName = (EditText) findViewById(R.id.et_register_name);
        mName.setOnClickListener(this);
        mEmail = (EditText) findViewById(R.id.et_register_email);
        mEmail.setOnClickListener(this);
        mMobileNumber = (EditText) findViewById(R.id.et_register_mob_number);
        mMobileNumber.setOnClickListener(this);
        mSecurityCode = (EditText) findViewById(R.id.et_register_security_code);
        mSecurityCode.setVisibility(View.GONE);
        mSecurityCode.setOnClickListener(this);
        mPassword = (EditText) findViewById(R.id.et_register_pwd);
        mPassword.setOnClickListener(this);
        mConfirmPassword = (EditText) findViewById(R.id.et_register_cfm_pwd);
        mConfirmPassword.setOnClickListener(this);
        mSignUp = (Button) findViewById(R.id.btn_regiter_signup);
        mSignUp.setOnClickListener(this);
        mLogin = (TextView) findViewById(R.id.tv_login);
        mLogin.setOnClickListener(this);
    }

    public void setUserType() {
        if (mLawyer.isChecked()) {
            userType = 1;
            Log.e("lawyer", "id" + userType);
        } else {
            userType = 2;
            Log.e("corporate Client", "id" + userType);

        }
    }


    @Override
    public void onClick(View view) {
        int position = view.getId();
        switch (position) {
            case R.id.btn_regiter_signup:
                setUserType();
                validation();
                break;
            case R.id.tv_login:
                Intent gotoLogin = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(gotoLogin);
                finish();
                break;
            case R.id.et_register_name:
                mName.setFocusableInTouchMode(true);
                break;
            case R.id.et_register_email:
                mEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_register_mob_number:
                mMobileNumber.setFocusableInTouchMode(true);
                break;
//            case R.id.et_register_security_code:
//                mSecurityCode.setFocusableInTouchMode(true);
//                break;
            case R.id.et_register_pwd:
                mPassword.setFocusableInTouchMode(true);
                break;
            case R.id.et_register_cfm_pwd:
                mConfirmPassword.setFocusableInTouchMode(true);
                break;
        }
    }

    //email pattern
    private boolean isValidEmail(String email) {
        String EMAIL_PATTERN = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    //password pattern
    private boolean isValidPassword(String pass) {
        if (pass != null && pass.length() > 6) {
            return true;
        }
        return false;
    }

    private boolean isValidName(String name) {
        if (name != null) {
            return true;
        }
        return false;
    }

    //values from views and validation
    public void validation() {
        Name = mName.getText().toString().trim();
        Email = mEmail.getText().toString().trim();
        MobileNumber = mMobileNumber.getText().toString().trim();
        SecurityCode = mSecurityCode.getText().toString().trim();
        Password = mPassword.getText().toString().trim();
        ConfirmPassword = mConfirmPassword.getText().toString().trim();

        if (!isValidName(Name)) {
            mName.setError("Required");
            mName.requestFocus();
        } else if (!isValidName(Email)) {
            mEmail.setError("Required");
            mEmail.requestFocus();
        } else if (!isValidName(MobileNumber)) {
            mMobileNumber.setError("Required");
            mMobileNumber.requestFocus();
        }
//        else if (!isValidName(SecurityCode)) {
//            mSecurityCode.setError("Required");
//            mSecurityCode.requestFocus();
//        }
        else if (!isValidPassword(Password)) {
            mPassword.setError("Required");
            mPassword.requestFocus();
        } else if (!ConfirmPassword.equals(Password)) {
            mConfirmPassword.setError("Required");
            mConfirmPassword.requestFocus();
        } else {
            makeRequest();
        }
    }

    public void makeRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        SignUp signUp = new SignUp();
        signUp.setName(Name);
        signUp.setUserTypes(userType);
        signUp.setEmail(Email);
        signUp.setPassword(Password);
        signUp.setConfirmPassword(ConfirmPassword);
        signUp.setSecurityCode(SecurityCode);
        signUp.setMobilePhoneNumber(MobileNumber);

        mLoadingData.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        Call<ResponseBody> attemptSignUp = mApiService.saveSignUp(signUp);
        attemptSignUp.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mLoadingData.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//                response.code();
                if (response.code() == 200) {
                    Toast.makeText(getApplicationContext(), "Account Created: " + Name, Toast.LENGTH_LONG).show();
                    textReset();
                    Intent gotoLogin = new Intent(SignupActivity.this, LoginActivity.class);
                    startActivity(gotoLogin);
                    finish();
//                    Log.e("Tag", "in response account  created" + response.code());
                } else {

                    try {
                        JSONArray errorList = new JSONArray(response.errorBody().string());
                        for (int i = 0; i < errorList.length(); i++) {
                            JSONObject errorMessage = errorList.getJSONObject(i);
                            Toast.makeText(SignupActivity.this, errorMessage.getString("errorMessage"), Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }


                }
            }


            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Toasts.failureToast(SignupActivity.this);
                mLoadingData.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//                Log.e("Tag", "Error in call" + t);
            }
        });

    }

    public void textReset() {
        mName.setText("");
        mEmail.setText("");
        mMobileNumber.setText("");
        mSecurityCode.setText("");
        mPassword.setText("");
        mConfirmPassword.setText("");
    }

}


