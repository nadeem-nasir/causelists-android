package com.causelist.pak.causelistapp.Activity.Clients;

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
import com.causelist.pak.causelistapp.Modal.NewDept;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/23/2018.
 */

public class CreateDepartment extends AppCompatActivity implements View.OnClickListener {
    EditText mDeptName, mDeptContactPerson, mDeptEmail, mDeptPhone, mDeptDesp;
    Button mCreateDepartment;
    String deptName, deptContactPerson, deptEmail, deptPhone, deptDesp;
    ProgressBar progressBarDept;
    int getDeptClientID;
    APIService mApiService;
    ImageButton mBack, mHome;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_create_dept);
        getDeptClientID = getIntent().getIntExtra("ClientDeptId", 0);
        initDept();
    }

    private boolean isValidMobile(String email) {
//        String PHONE_PATTERN = "^0[1-9]*$";
        String PHONE_PATTERN = "^0[0-9]{5,15}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    //reference from xml to java
    public void initDept() {
        progressBarDept = (ProgressBar) findViewById(R.id.bp_dept_show);
        mDeptName = (EditText) findViewById(R.id.et_dept_name);
        mDeptName.setOnClickListener(this);
        mDeptContactPerson = (EditText) findViewById(R.id.et_contact_person);
        mDeptContactPerson.setOnClickListener(this);
        mDeptEmail = (EditText) findViewById(R.id.et_dept_email);
        mDeptEmail.setOnClickListener(this);
        mDeptPhone = (EditText) findViewById(R.id.et_dept_phone);
        mDeptPhone.setOnClickListener(this);
        mDeptDesp = (EditText) findViewById(R.id.et_dept_desp);
        mDeptDesp.setOnClickListener(this);
        mCreateDepartment = (Button) findViewById(R.id.btn_save_create_department);
        mCreateDepartment.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
    }

    //getting txt from view and validation
    public void DeptValidatio() {
        deptName = mDeptName.getText().toString().trim();
        deptContactPerson = mDeptContactPerson.getText().toString().trim();
        deptEmail = mDeptEmail.getText().toString().trim();
        deptDesp = mDeptDesp.getText().toString().trim();
        deptPhone = mDeptPhone.getText().toString().trim();
        if (mDeptName.length() == 0) {
            progressBarDept.setVisibility(View.GONE);
            mDeptName.setError("Required");
            mDeptName.requestFocus();
        } else if (deptPhone.length() != 0 && !isValidMobile(deptPhone)) {
            mDeptPhone.setError("Phone number in this format 03001000000 ");
            mDeptPhone.requestFocus();
        } else {
            makeDeptRequest();
        }
    }

    //null text on view
    public void reSetTextDept() {
        mDeptName.setText("");
        mDeptContactPerson.setText("");
        mDeptEmail.setText("");
        mDeptPhone.setText("");
        mDeptDesp.setText("");
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.et_dept_name:
                mDeptName.setFocusableInTouchMode(true);
                break;
            case R.id.et_contact_person:
                mDeptContactPerson.setFocusableInTouchMode(true);
                break;
            case R.id.et_dept_email:
                mDeptEmail.setFocusableInTouchMode(true);
                break;
            case R.id.et_dept_desp:
                mDeptDesp.setFocusableInTouchMode(true);
                break;
            case R.id.et_dept_phone:
                mDeptPhone.setFocusableInTouchMode(true);
                break;
            case R.id.btn_save_create_department:
                DeptValidatio();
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

    //adding new department
    public void makeDeptRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        NewDept myDept = new NewDept();
        myDept.setClientDepartmentId(0);
        myDept.setClientId(getDeptClientID);
        myDept.setDepartmentName(deptName);
        myDept.setDepartmentContactPerson(deptContactPerson);
        myDept.setDepartmentEmail(deptEmail);
        myDept.setDepartmentPhone(deptPhone);
        myDept.setDepartmentDescription(deptDesp);
        progressBarDept.setVisibility(View.VISIBLE);
        Call<NewDept> mycreateNewDept = mApiService.createDept(myDept);
        mycreateNewDept.enqueue(new Callback<NewDept>() {
            @Override
            public void onResponse(Call<NewDept> call, Response<NewDept> response) {
                progressBarDept.setVisibility(View.GONE);
                if (response.code() == 201) {
                    reSetTextDept();
                    Toasts.successToast(CreateDepartment.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(CreateDepartment.this);
                            break;
                        case 500:
                            Toasts.serverError(CreateDepartment.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(CreateDepartment.this);
                            break;
                        default:
                            Toasts.defaultError(CreateDepartment.this);
                            break;
                    }
                }
//                Log.e("Department", "response is " + response.body());
            }

            @Override
            public void onFailure(Call<NewDept> call, Throwable t) {
                progressBarDept.setVisibility(View.GONE);
                Toasts.failureToast(CreateDepartment.this);
            }
        });
    }
}

