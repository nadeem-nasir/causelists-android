package com.causelist.pak.causelistapp.Activity.Clients;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Spinner;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.DepartmentType;
import com.causelist.pak.causelistapp.Modal.FinalCreatedSchudle;
import com.causelist.pak.causelistapp.Modal.ScheduleType;
import com.causelist.pak.causelistapp.Modal.SpinnerPojo;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/23/2018.
 */

public class CreateSechedule extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    APIService mAPIService;
    String mSechudle, mDept;
    EditText mSchudleType, mDeptType;
    Spinner mDropdownSchudleType, mDropdownDeptType;
    Button mBtnAddDepartment;
    ProgressBar mLoadingSchudle;
    int getClientId, deptTypeID, mySchudleTypeId;

    ArrayList<ScheduleType> data = new ArrayList<>();
    ArrayList<String> data12 = new ArrayList<>();
    ArrayList<DepartmentType> data1 = new ArrayList<>();
    ArrayList<SpinnerPojo> myDeptType1 = new ArrayList<>();
    ArrayList<FinalCreatedSchudle> myPostSchudle = new ArrayList<>();

    Intent intent;
    ImageButton mBack, mHome;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_schedule);
        getClientId = getIntent().getIntExtra("myClientId", 0);
        initSechudle();
        creatingSchudleType();
        createClientType();
    }

    //reference from xml to java
    public void initSechudle() {
        mSchudleType = (EditText) findViewById(R.id.et_select_schudle_type);
        mSchudleType.setOnClickListener(this);
        mLoadingSchudle = (ProgressBar) findViewById(R.id.bp_laoding_schudle);
        mDeptType = (EditText) findViewById(R.id.et_select_dept_type);
        mDeptType.setOnClickListener(this);
        mDropdownSchudleType = (Spinner) findViewById(R.id.sp_dropdown_schdule_type);
        mDropdownSchudleType.setOnItemSelectedListener(this);
        mDropdownDeptType = (Spinner) findViewById(R.id.sp_dropdown_dept_type);
        mDropdownDeptType.setOnItemSelectedListener(this);
        mBtnAddDepartment = (Button) findViewById(R.id.btn_add_schudle);
        mBtnAddDepartment.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    //values of spinners
    public void setAdapter(ArrayList<SpinnerPojo> schudleTypeList) {
        ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(this,
                android.R.layout.simple_list_item_1, schudleTypeList);
        adp1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        mDropdownSchudleType.setAdapter(adp1);
    }

    //values of spinners
    public void setAdapter1(ArrayList<String> myDeptType) {
        ArrayAdapter<String> adb1 = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, myDeptType);
        adb1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        mDropdownDeptType.setAdapter(adb1);
    }

    //list of all schedule
    public void creatingSchudleType() {
        mAPIService = RetrofitClient.getClient(this).create(APIService.class);
        Call<ScheduleType[]> myScheduleType = mAPIService.createScheduleType();
        mLoadingSchudle.setVisibility(View.VISIBLE);
        myScheduleType.enqueue(new Callback<ScheduleType[]>() {
            @Override
            public void onResponse(Call<ScheduleType[]> call, Response<ScheduleType[]> response) {
                mLoadingSchudle.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null) {
                    data.addAll(Arrays.asList(response.body()));
                    ArrayList<SpinnerPojo> schudleTypeList = new ArrayList<SpinnerPojo>();
                    for (int i = 0; i < response.body().length; i++) {
                        schudleTypeList.add(new SpinnerPojo(((ScheduleType) (response.body()[i])).getCaseScheduleTypeId(),
                                ((ScheduleType) (response.body()[i])).getCaseScheduleTypeName()));
                    }
                    if (schudleTypeList != null) {
                        setAdapter(schudleTypeList);
                    }
                }
            }

            @Override
            public void onFailure(Call<ScheduleType[]> call, Throwable t) {
                mLoadingSchudle.setVisibility(View.GONE);
                Toasts.failureToast(CreateSechedule.this);
            }
        });
    }

    //list of all Dept
    public void createClientType() {
        mAPIService = RetrofitClient.getClient(this).create(APIService.class);
        Call<DepartmentType[]> myDeptType = mAPIService.createDepartmentType(getClientId);
        mLoadingSchudle.setVisibility(View.VISIBLE);
        myDeptType.enqueue(new Callback<DepartmentType[]>() {
            @Override
            public void onResponse(Call<DepartmentType[]> call, Response<DepartmentType[]> response) {
                if (response.body() != null && response.code() == 200) {

                    data1.addAll(Arrays.asList(response.body()));
                    for (int i = 0; i < response.body().length; i++) {
                        data12.add(((response.body()[i])).getDepartmentName());
                        myDeptType1.add(new SpinnerPojo(((DepartmentType) (response.body()[i])).getClientDepartmentId(),
                                ((DepartmentType) (response.body()[i])).getDepartmentName()));
                    }
                    if (data12 != null) {
                        setAdapter1(data12);
                    }
                }
            }

            @Override
            public void onFailure(Call<DepartmentType[]> call, Throwable t) {
                mLoadingSchudle.setVisibility(View.GONE);
                Toasts.failureToast(CreateSechedule.this);

            }
        });

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.et_select_schudle_type:
//                mSchudleType.setFocusableInTouchMode(true);
                break;
            case R.id.et_select_dept_type:
//                mDeptType.setFocusableInTouchMode(true);
                break;
            case R.id.btn_add_schudle:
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

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Spinner mySipp1 = (Spinner) parent;
        Spinner mySipp2 = (Spinner) parent;
        mSchudleType.clearFocus();
        mDeptType.clearFocus();
        mSchudleType.setError(null);
        mDeptType.setError(null);

        if (mySipp1.getId() == R.id.sp_dropdown_schdule_type) {
            SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
            mySchudleTypeId = spinnerPojo.getCityID();
            String mySchName = spinnerPojo.getCityName();
            mSchudleType.setText(mySchName);
        }
        if (mySipp2.getId() == R.id.sp_dropdown_dept_type) {
            SpinnerPojo spinnerPojo;
            spinnerPojo = (SpinnerPojo) myDeptType1.get(position);
            deptTypeID = spinnerPojo.getCityID();
            String DeptType = spinnerPojo.getCityName();
            mDeptType.setText(DeptType);
        }


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    //adding new schedule
    public void makeSchudleRequest() {
        mAPIService = RetrofitClient.getClient(this).create(APIService.class);
        final FinalCreatedSchudle schudle = new FinalCreatedSchudle();
        schudle.setCaseScheduleId(0);
        schudle.setCaseScheduleTypeId(mySchudleTypeId);
        schudle.setCaseDepartmentId(deptTypeID);
        schudle.setCaseScheduleClientId(getClientId);
        myPostSchudle.add(schudle);
        mLoadingSchudle.setVisibility(View.VISIBLE);
        Call<ResponseBody> myFinalSchudle = mAPIService.clientSchudle(myPostSchudle);
        myFinalSchudle.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mLoadingSchudle.setVisibility(View.GONE);
                if (response.code() == 201 && response.isSuccessful()) {
                    resetText();
                    Toasts.successToast(CreateSechedule.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(CreateSechedule.this);
                            break;
                        case 500:
                            Toasts.serverError(CreateSechedule.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(CreateSechedule.this);
                            break;
                        default:
                            Toasts.defaultError(CreateSechedule.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mLoadingSchudle.setVisibility(View.GONE);
                Toasts.failureToast(CreateSechedule.this);
            }
        });
    }

    //getting text from views and validating them
    public void validation() {
        mSechudle = mSchudleType.getText().toString().trim();
        mDept = mDeptType.getText().toString().trim();
        if (mSechudle.length() == 0) {
            mSchudleType.setError("Required");
            mSchudleType.requestFocus();

        } else if (mDept.length() == 0) {
            mDeptType.setError("Required");
            mDeptType.requestFocus();

        } else {
            mSchudleType.clearFocus();
            mDeptType.clearFocus();
            makeSchudleRequest();
        }
    }

    //null text on views
    public void resetText() {
        mSchudleType.setText("");
//        mDeptType.setText("");
    }

}