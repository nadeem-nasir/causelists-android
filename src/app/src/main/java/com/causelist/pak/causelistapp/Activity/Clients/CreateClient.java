package com.causelist.pak.causelistapp.Activity.Clients;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.ClerckEmail;
import com.causelist.pak.causelistapp.Modal.ClientAddress;
import com.causelist.pak.causelistapp.Modal.ClientPhone;
import com.causelist.pak.causelistapp.Modal.ClientPhone2;
import com.causelist.pak.causelistapp.Modal.MyNewClient;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/1/2018.
 */


public class CreateClient extends AppCompatActivity implements View.OnClickListener {
    EditText mCleintName, mCleintPhone, mClientSecondPhone,
            mClientEmail, mClientAddress, mClientDescription;
    Button mBtnSaveClient;
    String clientName, clientPhone, clientSecondPhone,
            clientEmail, clientAddress, clientDescription;
    ProgressBar mLoadingClient;
    RadioButton mPrivateClient, mCooperativeClient;
    RadioGroup mCleintType;
    APIService mApiService;
    int selectedId = 1, clientId = 0;
    ImageButton mBack, mHome;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_client);
        clientIntialize();
    }

    //assiging values on radion button
    public void settingRadioButtonvalue() {
        if (mPrivateClient.isChecked()) {
            selectedId = 2;
            Log.e("Private", "Checking " + selectedId);
        } else {
            selectedId = 1;
            Log.e("corporate", "Checking " + selectedId);
        }
    }

    //getting reference from xml to java
    public void clientIntialize() {
        mCleintType = (RadioGroup) findViewById(R.id.rg_client_type);
        mPrivateClient = (RadioButton) findViewById(R.id.rb_private_client);
        mPrivateClient.setChecked(true);
        mCooperativeClient = (RadioButton) findViewById(R.id.rb_cooperate_client);
        mCleintName = (EditText) findViewById(R.id.et_client_name);
        mCleintName.setOnClickListener(this);
        mCleintPhone = (EditText) findViewById(R.id.et_client_phone);
        mCleintPhone.setOnClickListener(this);
        mClientSecondPhone = (EditText) findViewById(R.id.et_client_second_phone);
        mClientSecondPhone.setOnClickListener(this);
        mClientEmail = (EditText) findViewById(R.id.et_client_email);
        mClientEmail.setOnClickListener(this);
        mLoadingClient = (ProgressBar) findViewById(R.id.bp_client_show);
        mClientAddress = (EditText) findViewById(R.id.et_client_address);
        mClientAddress.setOnClickListener(this);
        mClientDescription = (EditText) findViewById(R.id.et_client_desp);
        mClientDescription.setOnClickListener(this);
        mBtnSaveClient = (Button) findViewById(R.id.btn_client_save);
        mBtnSaveClient.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    private boolean isValidMobile(String email) {
        String PHONE_PATTERN = "^0[0-9]{5,15}$";
//        String PHONE_PATTERN = "^0[1-9]*$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    //getting text and implementing valiadation
    public void validation() {
        clientName = mCleintName.getText().toString().trim();
        clientPhone = mCleintPhone.getText().toString().trim();
        clientSecondPhone = mClientSecondPhone.getText().toString().trim();
        clientEmail = mClientEmail.getText().toString().trim();
        clientAddress = mClientAddress.getText().toString().trim();
        clientDescription = mClientDescription.getText().toString().trim();
        if (mCleintName.length() == 0) {
            mCleintName.setError("Required");
            mCleintName.requestFocus();
        } else if (clientPhone.length() > 0 && !isValidMobile(clientPhone)) {
            mCleintPhone.setError("03001000000");
            mCleintPhone.requestFocus();
        } else if (clientSecondPhone.length() > 0 && !isValidMobile(clientSecondPhone)) {
            mClientSecondPhone.setError("03001000000");
            mClientSecondPhone.requestFocus();
        } else {
            settingRadioButtonvalue();
            if (selectedId > 0) {
                makeClientRequest();
            } else {
                Toasts.toast(CreateClient.this, "Something went wrong");
            }
        }
    }

    //setting null text on views
    public void resetText() {
        mCleintName.setText("");
        mCleintPhone.setText("");
        mClientSecondPhone.setText("");
        mClientEmail.setText("");
        mClientAddress.setText("");
        mClientDescription.setText("");
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_client_name:
                mCleintName.setFocusableInTouchMode(true);
                break;
            case R.id.et_client_phone:
                mCleintPhone.setFocusableInTouchMode(true);
                break;
            case R.id.et_client_second_phone:
                mClientSecondPhone.setFocusableInTouchMode(true);
                break;
            case R.id.et_client_email:
                mClientEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_client_address:
                mClientAddress.setFocusableInTouchMode(true);
                break;
            case R.id.et_client_desp:
                mClientDescription.setFocusableInTouchMode(true);
                break;
            case R.id.btn_client_save:
                validation();
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, ShowClientList.class);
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

    //adding new client
    public void makeClientRequest() {
        mLoadingClient.setVisibility(View.VISIBLE);
        MyNewClient myClient = new MyNewClient();

        myClient.setClientId(clientId);
        myClient.setClientName(clientName);
        myClient.setClientDescriptions(clientDescription);
        myClient.setClientTypeId(selectedId);

        ClientAddress myclientAddress = new ClientAddress();
        myclientAddress.setAddressId(clientId);
        myclientAddress.setAddressCompleteDetail(clientAddress);

        ClerckEmail myclientEmail = new ClerckEmail();
        myclientEmail.setEmailId(clientId);
        myclientEmail.setEmailValue(clientEmail);

        ClientPhone myclientPhone = new ClientPhone();
        myclientPhone.setPhoneId(clientId);
        myclientPhone.setPhoneNumber(clientPhone);
        myClient.setClientPhone(myclientPhone);

        ClientPhone2 myclientPhone2 = new ClientPhone2();
        myclientPhone2.setPhoneId(clientId);
        myclientPhone2.setPhoneNumber(clientSecondPhone);
        myClient.setClientPhone2(myclientPhone2);

        myClient.setClientEmail(myclientEmail);
        myClient.setClientAddress(myclientAddress);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<MyNewClient> creatingClient = mApiService.createClient(myClient);
        creatingClient.enqueue(new Callback<MyNewClient>() {
            @Override
            public void onResponse(Call<MyNewClient> call, Response<MyNewClient> response) {
                mLoadingClient.setVisibility(View.GONE);
                if (response.code() == 201 && response.body() != null) {
                    resetText();
                    Toasts.successToast(CreateClient.this);

                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(CreateClient.this);
                            break;
                        case 500:
                            Toasts.serverError(CreateClient.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(CreateClient.this);
                            break;
                        default:
                            Toasts.defaultError(CreateClient.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<MyNewClient> call, Throwable t) {
                mLoadingClient.setVisibility(View.GONE);
                Toasts.failureToast(CreateClient.this);

            }
        });
    }
}
