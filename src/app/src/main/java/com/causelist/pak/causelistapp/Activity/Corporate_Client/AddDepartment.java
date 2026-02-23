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
import com.causelist.pak.causelistapp.Modal.AddCorporateClient;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 7/20/2018.
 */

public class AddDepartment extends AppCompatActivity implements View.OnClickListener {
    EditText mDeptName, mDeptDesp, mContactPerson;
    String deptName, deptDesp, contactPerson;
    Button mBtnAddDept;
    APIService mApiService;
    ProgressBar mProgressbar;
    TextView mTextView;
    int comingDeptId, comingClientId;
    ImageButton mGoBack, mHome;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_corporate_clients);
        initialize();

        comingDeptId = getIntent().getIntExtra("deptID", 0);
        comingClientId = getIntent().getIntExtra("clientID", 0);
        deptName = getIntent().getStringExtra("deptName");
        deptDesp = getIntent().getStringExtra("deptDesp");
        contactPerson = getIntent().getStringExtra("contactPerson");

        if (comingDeptId != 0) {
            mTextView.setText("Update department");
            mBtnAddDept.setText("Update department");

            if (deptName != null) {
                mDeptName.setText(deptName);
            }
            if (deptDesp != null) {
                mDeptDesp.setText(deptDesp);
            }
            if (contactPerson != null) {
                mContactPerson.setText(contactPerson);
            }
        }
    }

    public void initialize() {
        mTextView = (TextView) findViewById(R.id.new_text);
        mDeptName = (EditText) findViewById(R.id.et_dept_name);
        mDeptName.setOnClickListener(this);
        mDeptDesp = (EditText) findViewById(R.id.et_dept_desp);
        mDeptDesp.setOnClickListener(this);
        mContactPerson = (EditText) findViewById(R.id.et_dept_contact_person);
        mContactPerson.setOnClickListener(this);
        mBtnAddDept = (Button) findViewById(R.id.btn_add_dept);
        mBtnAddDept.setOnClickListener(this);
        mProgressbar = (ProgressBar) findViewById(R.id.bp_adding_new_city);
        mGoBack = (ImageButton) findViewById(R.id.ib_go_back);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mGoBack.setOnClickListener(this);
        mHome.setVisibility(View.GONE);

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        switch (id) {

            case R.id.et_dept_name:
                mDeptName.setFocusableInTouchMode(true);
                break;
            case R.id.et_dept_desp:
                mDeptDesp.setFocusableInTouchMode(true);
                break;
            case R.id.et_dept_contact_person:
                mContactPerson.setFocusableInTouchMode(true);
                break;
            case R.id.btn_add_dept:
                validation();
                break;
            case R.id.ib_go_back:
                intent = new Intent(AddDepartment.this, ClientDashboard.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }

    }

    public void validation() {
        deptName = mDeptName.getText().toString().trim();
        deptDesp = mDeptDesp.getText().toString().trim();
        contactPerson = mContactPerson.getText().toString().trim();
        if (deptName.length() == 0) {
            mDeptName.setError("Required");
            mDeptName.requestFocus();
        } else {
            makeAddDeptRequest();
        }
    }

    public void reset() {
        mDeptName.setText("");
        mDeptDesp.setText("");
        mContactPerson.setText("");

    }

    private void makeAddDeptRequest() {

        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mProgressbar.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        AddCorporateClient addCorporateClient = new AddCorporateClient();
        if (comingDeptId != 0) {

            addCorporateClient.setCorporateDepartmentId(comingDeptId);
            addCorporateClient.setCorporateClientId(comingClientId);
            addCorporateClient.setCorporateDepartmentName(deptName);
            addCorporateClient.setCorporateDepartmentDescription(deptDesp);
            addCorporateClient.setCorporateDepartmentContactPerson(contactPerson);
            Call<ResponseBody> updateDept = mApiService.updateDepartment(addCorporateClient);
            updateDept.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    Log.e("success", "response" + response.code());
                    mProgressbar.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

                    if (response.code() == 200) {
                        reset();
                        Toasts.successToast(AddDepartment.this);
                    } else {
                        switch (response.code()) {
                            case 404:
                                Toasts.notFound(AddDepartment.this);
                                break;
                            case 500:
                                Toasts.serverError(AddDepartment.this);
                                break;
                            case 401:
                                Toasts.unAuthorized(AddDepartment.this);
                                break;
                            default:
                                Toasts.defaultError(AddDepartment.this);
                                break;
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    mProgressbar.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Toasts.failureToast(AddDepartment.this);
                    Log.e("failure", "response" + t.toString());
                }
            });

        } else {
            addCorporateClient.setCorporateClientId(0);
            addCorporateClient.setCorporateDepartmentId(0);
            addCorporateClient.setCorporateDepartmentName(deptName);
            addCorporateClient.setCorporateDepartmentDescription(deptDesp);
            addCorporateClient.setCorporateDepartmentContactPerson(contactPerson);

            Call<AddCorporateClient> newDept = mApiService.createDepartment(addCorporateClient);
            newDept.enqueue(new Callback<AddCorporateClient>() {
                @Override
                public void onResponse(Call<AddCorporateClient> call, Response<AddCorporateClient> response) {
                    mProgressbar.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    if (response.code() == 201) {
                        reset();
                        Toasts.successToast(AddDepartment.this);
                    } else {

                        switch (response.code()) {
                            case 404:
                                Toasts.notFound(AddDepartment.this);
                                break;
                            case 500:
                                Toasts.serverError(AddDepartment.this);
                                break;
                            case 401:
                                Toasts.unAuthorized(AddDepartment.this);
                                break;
                            default:
                                Toasts.defaultError(AddDepartment.this);
                                break;
                        }

                    }
                }

                @Override
                public void onFailure(Call<AddCorporateClient> call, Throwable t) {
                    mProgressbar.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Toasts.failureToast(AddDepartment.this);
                    Log.e("failure", "" + t.toString());
                }
            });
        }


    }


}
