package com.causelist.pak.causelistapp.Activity.LoginStuff;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Admin extends AppCompatActivity implements View.OnClickListener {

    EditText mEmail, mNumberOfMonths;
    ProgressBar mProgressBar;
    Button mBtnSave;
    String email, months;
    int numberOfMonths;
    APIService mAPiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.content_admin);
        initialise();
    }

    public void initialise() {
        mEmail = (EditText) findViewById(R.id.et_admin_email);
        mEmail.setOnClickListener(this);
        mNumberOfMonths = (EditText) findViewById(R.id.et_admin_number_of_month);
        mNumberOfMonths.setOnClickListener(this);
        mProgressBar = (ProgressBar) findViewById(R.id.progressbar);
        mBtnSave = (Button) findViewById(R.id.btn_admin_save);
        mBtnSave.setOnClickListener(this);
    }

    public void validation() {
        email = mEmail.getText().toString().trim();
        months = mNumberOfMonths.getText().toString().trim();
        if (email.length() == 0) {
            mEmail.setError("Required");
        } else if (months.length() == 0) {
            mNumberOfMonths.setError("Required");
        } else {
            makeAdminRequest();
        }

    }

    private void clearViews() {
        mEmail.setText("");
        mNumberOfMonths.setText("");
    }

    private void makeAdminRequest() {
        mAPiService = RetrofitClient.getClient(Admin.this).create(APIService.class);
        mProgressBar.setVisibility(View.VISIBLE);
        AdminModel adminModel = new AdminModel();
        adminModel.setEmailOrPhone(email);
        if (months.length() != 0) {
            numberOfMonths = Integer.valueOf(months);
        }
        adminModel.setNumberOfMonth(numberOfMonths);
        Call<ResponseBody> callAdim = mAPiService.adminUse(adminModel);
        callAdim.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mProgressBar.setVisibility(View.GONE);
                Log.e("adminSuccess", response.code() + "");
                if (response.code() == 200) {
                    Toasts.toast(Admin.this, GlobalVariable.email);
                    clearViews();
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(Admin.this);
                            break;
                        case 500:
                            Toasts.serverError(Admin.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(Admin.this);
                            break;
                        default:
                            Toasts.defaultError(Admin.this);
                            break;

                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                Log.e("adminFailure", t.toString() + "");
                Toasts.failureToast(Admin.this);
            }
        });

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {

            case R.id.et_admin_email:
                mEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_admin_number_of_month:
                mNumberOfMonths.setFocusableInTouchMode(true);
                break;
            case R.id.btn_admin_save:
                validation();
                break;
        }

    }
}
