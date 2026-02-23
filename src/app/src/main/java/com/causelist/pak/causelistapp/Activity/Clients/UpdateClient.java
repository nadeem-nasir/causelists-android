package com.causelist.pak.causelistapp.Activity.Clients;

import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.TextInputLayout;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.ClerckEmail;
import com.causelist.pak.causelistapp.Modal.ClientAddress;
import com.causelist.pak.causelistapp.Modal.ClientPhone;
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
 * Created by mubas on 1/19/2018.
 */

public class UpdateClient extends AppCompatActivity implements View.OnClickListener {
    EditText mUpdateClientName, mUpdateClientPhone, mUpdateClientEmail, mUpdateClientAddress, mUpdateSecondPhone, mUpdateClientDesp;
    ProgressBar mUpdatingClient;
    Button mBtnUpdateClient;
    String UpdateclientName, UpdateclientPhone, UpdateclientEmail, UpdateclientAddress, UpdateclientSeconPhone, UpdateclientDesp;
    String getClientName, getClientPhone, getClientEmail, getClientAddress, getClientDesp, getSecondPhone;
    int getId, getClientTypeID = 1;
    APIService mApiService;
    TextView mUpdateClerk;
    RadioButton mPrivateClientUpdate, mCooperativeClient;
    ImageButton mBack, mHome;
    Intent intent;
    TextInputLayout address, secondPhone, desp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_client);
        getId = getIntent().getIntExtra("ClientId", 0);
        getClientName = getIntent().getStringExtra("ClientName");
        getClientPhone = getIntent().getStringExtra("ClientPhone");
        getClientEmail = getIntent().getStringExtra("ClientEmail");
        getClientAddress = getIntent().getStringExtra("ClientAddress");
        getClientTypeID = getIntent().getIntExtra("ClientTypeID", 0);
        initUpdateClient();
        settingText();
    }

    private boolean isValidMobile(String email) {
//        String PHONE_PATTERN = "^0[1-9]*$";
        String PHONE_PATTERN = "^0[0-9]{5,15}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    //coming values from adapter and showing them into views
    public void settingText() {
        if (getClientTypeID == 0) {
        } else {
            if (getClientTypeID == 1) {
                mCooperativeClient.setChecked(true);
            } else {
                mPrivateClientUpdate.setChecked(true);
            }
        }
        if (getClientName != null) {
            mUpdateClientName.setText(getClientName);
        }
        if (getClientPhone != null) {
            mUpdateClientPhone.setText(getClientPhone);
        }
        if (getClientEmail != null) {
            mUpdateClientEmail.setText(getClientEmail);
        }
        if (getClientAddress != null) {
            mUpdateClientAddress.setText(getClientAddress);
        }
    }

    //getting values from radio button
    public void raddioButtonValue() {
        if (mPrivateClientUpdate.isChecked()) {
            getClientTypeID = 2;
            Log.e("Private", "update " + getClientTypeID);

        } else {
            getClientTypeID = 1;
            Log.e("corporate", "update " + getClientTypeID);
        }
    }

    //getting reference from xml to java
    public void initUpdateClient() {
        mPrivateClientUpdate = (RadioButton) findViewById(R.id.rb_private_client);
        mCooperativeClient = (RadioButton) findViewById(R.id.rb_cooperate_client);
        mUpdateClientName = (EditText) findViewById(R.id.et_client_name);
        mUpdateClientName.setOnClickListener(this);
        mUpdateClientPhone = (EditText) findViewById(R.id.et_client_phone);
        mUpdateClientPhone.setOnClickListener(this);
        mUpdateSecondPhone = (EditText) findViewById(R.id.et_client_second_phone);
        mUpdateSecondPhone.setVisibility(View.GONE);
        mUpdateClientEmail = (EditText) findViewById(R.id.et_client_email);
        mUpdateClientEmail.setOnClickListener(this);
        mUpdatingClient = (ProgressBar) findViewById(R.id.bp_client_show);
        address = (TextInputLayout) findViewById(R.id.ti_client_address);
        address.setVisibility(View.GONE);
        secondPhone = (TextInputLayout) findViewById(R.id.ti_second_phone);
        secondPhone.setVisibility(View.GONE);
        desp = (TextInputLayout) findViewById(R.id.ti_client_desp);
        desp.setVisibility(View.GONE);
        mUpdateClientAddress = (EditText) findViewById(R.id.et_client_address);
        mUpdateClientAddress.setOnClickListener(this);
        mUpdateClientAddress.setVisibility(View.GONE);
        mUpdateClientDesp = (EditText) findViewById(R.id.et_client_desp);
        mUpdateClientDesp.setVisibility(View.GONE);
        mBtnUpdateClient = (Button) findViewById(R.id.btn_client_save);
        mBtnUpdateClient.setText("Update Client");
        mBtnUpdateClient.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mUpdateClerk = (TextView) findViewById(R.id.update_text);
        mUpdateClerk.setText("Update Client");
    }

    //getting text from views and validation
    public void validation() {
        UpdateclientName = mUpdateClientName.getText().toString().trim();
        UpdateclientPhone = mUpdateClientPhone.getText().toString().trim();
        UpdateclientEmail = mUpdateClientEmail.getText().toString().trim();
        UpdateclientAddress = mUpdateClientAddress.getText().toString().trim();
        if (mUpdateClientName.length() == 0) {
            mUpdateClientName.setError(" Required");
            mUpdateClientName.requestFocus();
        } else if (UpdateclientPhone.length() != 0 && !isValidMobile(UpdateclientPhone)) {
            mUpdateClientPhone.setError("Phone number in this format 03001000000");
            mUpdateClientPhone.requestFocus();
        } else {
            raddioButtonValue();
            if (getClientTypeID > 0) {
                makeUpdateClient();
            }
        }
    }

    //null text on views
    public void resetText() {
        mUpdateClientName.setText("");
        mUpdateClientPhone.setText("");
        mUpdateClientEmail.setText("");
        mUpdateClientAddress.setText("");
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.et_client_name:
                mUpdateClientName.setFocusableInTouchMode(true);
                break;
            case R.id.et_client_phone:
                mUpdateClientPhone.setFocusableInTouchMode(true);
                break;

            case R.id.et_client_email:
                mUpdateClientEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_client_address:
                mUpdateClientAddress.setFocusableInTouchMode(true);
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

        }
    }

    //request for updating clerck
    public void makeUpdateClient() {
        mUpdatingClient.setVisibility(View.VISIBLE);
        MyNewClient myUpdateClient = new MyNewClient();
        ClientPhone myUpdateclientPhone = new ClientPhone();
        myUpdateclientPhone.getPhoneId();
        myUpdateclientPhone.setPhoneNumber(UpdateclientPhone);
        ClerckEmail myUpdateclientEmail = new ClerckEmail();
        myUpdateclientEmail.getEmailId();
        myUpdateclientEmail.setEmailValue(UpdateclientEmail);
        ClientAddress myUPdateclientAddress = new ClientAddress();
        myUPdateclientAddress.getAddressId();
        myUPdateclientAddress.setAddressCompleteDetail(UpdateclientAddress);
        myUpdateClient.setClientId(getId);
        myUpdateClient.setClientTypeId(getClientTypeID);
        myUpdateClient.setClientName(UpdateclientName);
        myUpdateClient.setClientPhone(myUpdateclientPhone);
        myUpdateClient.setClientEmail(myUpdateclientEmail);
        myUpdateClient.setClientAddress(myUPdateclientAddress);
        myUpdateClient.setClientDescriptions(getClientDesp);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<Void> myupdateClient = mApiService.updateClient(myUpdateClient);
        myupdateClient.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mUpdatingClient.setVisibility(View.GONE);
                if (response.code() == 200) {
                    resetText();
                    Toasts.updateToast(UpdateClient.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(UpdateClient.this);
                            break;
                        case 500:
                            Toasts.serverError(UpdateClient.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UpdateClient.this);
                            break;
                        default:
                            Toasts.defaultError(UpdateClient.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mUpdatingClient.setVisibility(View.GONE);
                Toasts.failureToast(UpdateClient.this);
            }
        });
    }
}
