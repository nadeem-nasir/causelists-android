package com.causelist.pak.causelistapp.Activity.Corporate_Client;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.ContactListMod;
import com.causelist.pak.causelistapp.Modal.CreateContact;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.ResponseBody;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 7/22/2018.
 */

public class CreateUpdateContact extends AppCompatActivity implements View.OnClickListener {

    EditText mPhoneNumber, mEmail;
    Button mBtnContact;
    ProgressBar mProgressBar;
    String phoneNumber, email;
    int deptId, clientId, contactId;
    APIService mApiService;
    TextView mTextView;
    Intent intent;
    ImageButton mGoBack, mHome;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);
        initialize();

        deptId = getIntent().getIntExtra("deptID", 0);
        clientId = getIntent().getIntExtra("clientID", 0);
        contactId = getIntent().getIntExtra("contactId", 0);
        phoneNumber = getIntent().getStringExtra("phoneNumber");
        email = getIntent().getStringExtra("email");
        if (clientId == 0) {
            mTextView.setText("Update contact");
            mBtnContact.setText("Update contact");
            if (phoneNumber != null) {
                mPhoneNumber.setText(phoneNumber);
            }
            if (email != null) {
                mEmail.setText(email);
            }
        }
    }

    private void initialize() {
        mTextView = (TextView) findViewById(R.id.new_contact);
        mProgressBar = (ProgressBar) findViewById(R.id.bp_adding_new_city);
        mPhoneNumber = (EditText) findViewById(R.id.et_contact_nbr);
        mPhoneNumber.setOnClickListener(this);
        mEmail = (EditText) findViewById(R.id.et_contact_email);
        mEmail.setOnClickListener(this);
        mBtnContact = (Button) findViewById(R.id.btn_contact_save);
        mBtnContact.setOnClickListener(this);
        mGoBack = (ImageButton) findViewById(R.id.ib_go_back);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mGoBack.setOnClickListener(this);
       mHome.setOnClickListener(this);
    }

    private boolean isValidMobile(String email) {
        String PHONE_PATTERN = "^0[0-9]{5,15}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public void validation() {
        phoneNumber = mPhoneNumber.getText().toString().trim();
        email = mEmail.getText().toString().trim();
        if (phoneNumber.length() == 0) {
            mPhoneNumber.setError("Required");
            mPhoneNumber.requestFocus();
        } else if (phoneNumber.length() > 0 && !isValidMobile(phoneNumber)) {
            mPhoneNumber.setError("Phone number format 03001000000");
        } else if (email.length() == 0) {
            mEmail.setError("Required");
            mEmail.requestFocus();
        } else {
            makeAddContactRequest();
        }

    }


    public void reset() {
        mEmail.setText("");
        mPhoneNumber.setText("");
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        switch (id) {
            case R.id.et_contact_nbr:
                mPhoneNumber.setFocusableInTouchMode(true);
                break;
            case R.id.et_contact_email:
                mEmail.setFocusableInTouchMode(true);
                break;
            case R.id.btn_contact_save:
                validation();
                break;
            case R.id.ib_go_back:
                intent = new Intent(CreateUpdateContact.this, DeptNames.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_home:
                intent = new Intent(CreateUpdateContact.this, ClientDashboard.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;

        }

    }

    private void makeAddContactRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        ContactListMod createContactMod = new ContactListMod();
        mProgressBar.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);


        if (clientId == 0) {
            createContactMod.setCorporateDepartmentContactId(contactId);
            createContactMod.setCorporateDepartmentId(deptId);
            createContactMod.setCorporateDepartmentPhone(phoneNumber);
            createContactMod.setCorporateDepartmentEmail(email);
            retrofit2.Call<ResponseBody> updateContact = mApiService.updateContact(createContactMod);
            updateContact.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(retrofit2.Call<ResponseBody> call, Response<ResponseBody> response) {
                    Log.e("SuccessUpdate", "response" + response.code());
                    if (response.code() == 200) {
                        mProgressBar.setVisibility(View.GONE);
                        reset();
                        Toasts.updateToast(CreateUpdateContact.this);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

                    } else {
                        mProgressBar.setVisibility(View.GONE);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        switch (response.code()) {

                            case 404:
                                Toasts.notFound(CreateUpdateContact.this);
                                break;
                            case 500:
                                Toasts.serverError(CreateUpdateContact.this);
                                break;
                            case 401:
                                Toasts.unAuthorized(CreateUpdateContact.this);
                                break;
                            default:
                                Toasts.defaultError(CreateUpdateContact.this);
                                break;
                        }

                    }

                }

                @Override
                public void onFailure(retrofit2.Call<ResponseBody> call, Throwable t) {
                    Log.e("failureUpdate", "response" + t.toString());
                    mProgressBar.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Toasts.failureToast(CreateUpdateContact.this);
                }
            });


        } else {
            CreateContact createContact = new CreateContact();
            createContact.setCorporateClientId(clientId);
            createContact.setCorporateDepartmentId(deptId);
            createContact.setCorporateDepartmentPhone(phoneNumber);
            createContact.setCorporateDepartmentEmail(email);

            retrofit2.Call<CreateContact> addContact = mApiService.adDContact(createContact);
            addContact.enqueue(new Callback<CreateContact>() {
                @Override
                public void onResponse(retrofit2.Call<CreateContact> call, Response<CreateContact> response) {
                    Log.e("Success", "response" + response.code());
                    if (response.code() == 201) {
                        mProgressBar.setVisibility(View.GONE);
                        reset();
                        Toasts.successToast(CreateUpdateContact.this);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    } else {
                        mProgressBar.setVisibility(View.GONE);
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        switch (response.code()) {
                            case 404:
                                Toasts.notFound(CreateUpdateContact.this);
                                break;
                            case 500:
                                Toasts.serverError(CreateUpdateContact.this);
                                break;
                            case 401:
                                Toasts.unAuthorized(CreateUpdateContact.this);
                                break;
                            default:
                                Toasts.defaultError(CreateUpdateContact.this);
                                break;
                        }

                    }
                }

                @Override
                public void onFailure(retrofit2.Call<CreateContact> call, Throwable t) {
                    Log.e("failure", "response" + t.toString());
                    mProgressBar.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Toasts.failureToast(CreateUpdateContact.this);
                }
            });

        }
    }
}