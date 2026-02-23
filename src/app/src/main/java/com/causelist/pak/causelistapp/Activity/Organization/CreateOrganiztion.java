package com.causelist.pak.causelistapp.Activity.Organization;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.City.AddNewCityActivity;
import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.CreateOrgMod;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 3/17/2018.
 */

public class CreateOrganiztion extends AppCompatActivity implements View.OnClickListener {
    EditText mCreateOrg;
    Button btnCreateOrg;
    ProgressBar bpCreateorg;
    String mCreateOrgText;

    APIService mApiService;
    SharedPreferences clerckpref;
    String Token, myfail, mycreate;
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_organiztion);
//        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        myfail = this.getResources().getString(R.string.failed_msg);
        mycreate = this.getResources().getString(R.string.create_msg);

        initOrg();
    }

    //reference from xml to java
    public void initOrg() {
        mCreateOrg = (EditText) findViewById(R.id.et_create_org);
        btnCreateOrg = (Button) findViewById(R.id.btn_create_org);
        btnCreateOrg.setOnClickListener(this);
        bpCreateorg = (ProgressBar) findViewById(R.id.bp_create_org);
        clerckpref = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        Token = clerckpref.getString("Token", null);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    //getting text from view and validation
    public void validationOrg() {
        mCreateOrgText = mCreateOrg.getText().toString().trim();
        if (mCreateOrgText.length() == 0) {
            mCreateOrg.setError("Required");
            mCreateOrg.requestFocus();
        } else {

            makeOrgRequest();
        }

    }

    //add new org
    private void makeOrgRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        CreateOrgMod myOrg = new CreateOrgMod();
        myOrg.setOrganizationId(0);
        myOrg.setOrganizationName(mCreateOrgText);
        myOrg.setOrganizationSortId(0);
        bpCreateorg.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        retrofit2.Call<CreateOrgMod> myCreateOrg = mApiService.createOrganization(myOrg);
        myCreateOrg.enqueue(new Callback<CreateOrgMod>() {
            @Override
            public void onResponse(retrofit2.Call<CreateOrgMod> call, Response<CreateOrgMod> response) {
                bpCreateorg.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 201) {
                    Toasts.successToast(CreateOrganiztion.this);
                    mCreateOrg.setText("");
//                    Log.e("org", "" + response.code());
                }
                else{
                    switch (response.code()){
                        case 404:
                            Toasts.notFound(CreateOrganiztion.this);
                            break;
                        case 500:
                            Toasts.serverError(CreateOrganiztion.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(CreateOrganiztion.this);
                            break;
                        default:
                            Toasts.defaultError(CreateOrganiztion.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(retrofit2.Call<CreateOrgMod> call, Throwable t) {
                Toasts.failureToast(CreateOrganiztion.this);
                bpCreateorg.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            }
        });
    }

    @Override
    public void onClick(View view) {
        int position = view.getId();
        switch (position) {
            case R.id.btn_create_org:
//                Toast.makeText(getApplicationContext(), "Click", Toast.LENGTH_LONG).show();
                validationOrg();
                break;
            case R.id.ib_go_home:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, OrganizationList.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }
}