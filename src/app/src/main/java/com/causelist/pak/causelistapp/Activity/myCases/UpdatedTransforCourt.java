package com.causelist.pak.causelistapp.Activity.myCases;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Spinner;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ChangeCourtADB;
import com.causelist.pak.causelistapp.Adapter.UmarMod;
import com.causelist.pak.causelistapp.Modal.ChangeCourtMod;
import com.causelist.pak.causelistapp.Modal.CreateCourtName;
import com.causelist.pak.causelistapp.Modal.DailyCaseListShow;
import com.causelist.pak.causelistapp.Modal.SpinnerPojo;
import com.causelist.pak.causelistapp.Modal.UpdateTransforCOurtModel;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.OnItemClick;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 3/14/2018.
 */

public class UpdatedTransforCourt extends AppCompatActivity implements View.OnClickListener, OnItemClick {
    Intent intent;
    ImageButton mHome, mBack;
    APIService mApiService;
    int currentCourtId, newCourtId;
    String courtName, getCurrentCourt, getSelectedCourt;
    EditText mCurrentCourt, mSelectedCourt;
    Spinner spCurrentCourt, spSelectedCourt;
    RecyclerView mCourtOfSelected;
    Button btnChangeCourt;
    ProgressBar mLoadingCourt;
    private ArrayList<CreateCourtName> availablecourtName = new ArrayList<>();
    private ArrayList<ChangeCourtMod> availablecourtName1 = new ArrayList<>();
    ArrayList<SpinnerPojo> courtNameSpinner = new ArrayList<SpinnerPojo>();
    private ArrayList<DailyCaseListShow> data = new ArrayList<>();
    private List<UmarMod> addCaseId = new ArrayList<>();
    int comingCaseId, comingCourtId;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.updated_activity_create_court);
        comingCaseId = getIntent().getIntExtra("caseId", 0);
        comingCourtId = getIntent().getIntExtra("courtId", 0);
        changeCourtInit();
        makeSpinnerValueRequest();
    }

    //setting null text on views
    public void reset() {
        mCurrentCourt.setText("");
        mSelectedCourt.setText("");
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    //reference from xml to java
    public void changeCourtInit() {
        Toolbar mToolBar = (Toolbar) findViewById(R.id.home_toolbar);
        setSupportActionBar(mToolBar);
        // add back arrow to toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            final Drawable upArrow = getResources().getDrawable(R.drawable.back_arrow);
            upArrow.setColorFilter(getResources().getColor(R.color.white), PorterDuff.Mode.SRC_ATOP);
            getSupportActionBar().setHomeAsUpIndicator(upArrow);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        mCurrentCourt = (EditText) findViewById(R.id.et_curent_selected_court);
        mCurrentCourt.setOnClickListener(this);
        mSelectedCourt = (EditText) findViewById(R.id.et_selected_court);
        mSelectedCourt.setOnClickListener(this);
        spCurrentCourt = (Spinner) findViewById(R.id.sp_current_selected_court);
        spSelectedCourt = (Spinner) findViewById(R.id.sp_selected_court);
        spSelectedCourt.setVisibility(View.GONE);
        btnChangeCourt = (Button) findViewById(R.id.btn_change_court);
        btnChangeCourt.setOnClickListener(this);
        mLoadingCourt = (ProgressBar) findViewById(R.id.bp_change_court_show);
        mCourtOfSelected = (RecyclerView) findViewById(R.id.rv_change_court);
        mCourtOfSelected.setLayoutManager(new LinearLayoutManager(this));
        mCourtOfSelected.setItemAnimator(new DefaultItemAnimator());
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);

        spCurrentCourt.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                mCurrentCourt.clearFocus();
                mCurrentCourt.setError(null);
                mSelectedCourt.setFocusableInTouchMode(true);
                mSelectedCourt.clearFocus();
                mSelectedCourt.setError(null);
                SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
                currentCourtId = spinnerPojo.getCityID();
                courtName = spinnerPojo.getCityName();
                mCurrentCourt.setText(courtName);
            }

            //name of courts and showing them on spinner
            public void makeItemRequest() {
                mApiService = RetrofitClient.getClient(getApplicationContext()).create(APIService.class);
                Call<ChangeCourtMod[]> myCourtList = mApiService.changeCourt(currentCourtId);
                myCourtList.enqueue(new Callback<ChangeCourtMod[]>() {
                    @Override
                    public void onResponse(Call<ChangeCourtMod[]> call, Response<ChangeCourtMod[]> response) {
                        if (response.code() == 200) {
                            availablecourtName1.clear();
                            availablecourtName1.addAll(Arrays.asList(response.body()));
                            ChangeCourtADB myCourt = new ChangeCourtADB(availablecourtName1, getApplicationContext(), UpdatedTransforCourt.this);
                            mCourtOfSelected.setAdapter(myCourt);
                            myCourt.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onFailure(Call<ChangeCourtMod[]> call, Throwable t) {
                        Toasts.failureToast(UpdatedTransforCourt.this);
                    }
                });
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // TODO Auto-generated method stub
            }
        });
        spSelectedCourt.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                mSelectedCourt.setError(null);
                mSelectedCourt.clearFocus();
                spSelectedCourt.setSelection(position);

                SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
                newCourtId = spinnerPojo.getCityID();
                courtName = spinnerPojo.getCityName();
                mSelectedCourt.setText(courtName);
            }


            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // TODO Auto-generated method stub

            }
        });


    }

    //name of all cities and showing them on spinner
    public void makeSpinnerValueRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mLoadingCourt.setVisibility(View.VISIBLE);
        Call<CreateCourtName[]> myClerkAndClient = mApiService.getCourt(1, 1000);
        myClerkAndClient.enqueue(new Callback<CreateCourtName[]>() {
            @Override
            public void onResponse(Call<CreateCourtName[]> call, Response<CreateCourtName[]> response) {
//                Log.e("courts", "" + response.body());
                mLoadingCourt.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
//                    availablecourtName.clear();
                    availablecourtName.addAll(Arrays.asList(response.body()));
                    for (int i = 0; i < response.body().length; i++) {
//                        courtNameSpinner.clear();
                        courtNameSpinner.add(new SpinnerPojo(
                                ((CreateCourtName) (response.body()[i])).getCourtId(),
                                ((CreateCourtName) (response.body()[i])).getCourtName()));
                    }
                    setAdapter1(courtNameSpinner);
//                    Log.e("Client", "Client code and body is " + response.code() + response.body());
                }
            }

            @Override
            public void onFailure(Call<CreateCourtName[]> call, Throwable t) {
                mLoadingCourt.setVisibility(View.GONE);
                Toasts.failureToast(UpdatedTransforCourt.this);
//                Log.e("error", t.toString());
            }
        });
    }


    private void setAdapter1(ArrayList<SpinnerPojo> courtNameSpinner) {
        ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getApplicationContext(),
                R.layout.spinner_item, courtNameSpinner);
//        adp1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCurrentCourt.setAdapter(adp1);
        spSelectedCourt.setAdapter(adp1);
        for (int i = 0; i < courtNameSpinner.size(); i++) {
//                    ArrayList<Integer> check=new ArrayList<>();
//                    check.add(clerckTypeList.get(i).getCityID());
//                    int selectedIndex=check.indexOf(courtId);
            if (courtNameSpinner.get(i).getCityID() == comingCourtId) {
                spCurrentCourt.setSelection(i, true);
            }
        }
    }

    @Override
    public void onClick(View view) {
        int position = view.getId();
        switch (view.getId()) {

            case R.id.et_curent_selected_court:
                mCurrentCourt.setFocusableInTouchMode(false);
                break;
            case R.id.et_selected_court:
                currentCourtId = 0;
                mSelectedCourt.setFocusableInTouchMode(true);
                break;
            case R.id.btn_change_court:
                validation();

//                Toast.makeText(getApplicationContext(), "update", Toast.LENGTH_LONG).show();
                break;
            case R.id.ib_go_home:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, ShowTodayCase.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;

        }
    }

    //getting text from views and validation
    public void validation() {
        getCurrentCourt = mCurrentCourt.getText().toString().trim();
        getSelectedCourt = mSelectedCourt.getText().toString().trim();
        if (getCurrentCourt.length() == 0) {
            mCurrentCourt.setError("Required");
            mCurrentCourt.requestFocus();

        } else if (getSelectedCourt.length() == 0) {
            mSelectedCourt.setError("Required");
            mCurrentCourt.requestFocus();
        } else {
            makeUpdateCourtRequest();
        }
    }

    //transforing courts name from one to another like lahore to islamabad
    public void makeUpdateCourtRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        UpdateTransforCOurtModel updateTransforCOurtModel = new UpdateTransforCOurtModel();
        mLoadingCourt.setVisibility(View.VISIBLE);
        if (currentCourtId != 0) {

            updateTransforCOurtModel.setCourtId(currentCourtId);
            updateTransforCOurtModel.setNewCourtName("");
            Call<ResponseBody> transoforCourt = mApiService.updatedTransforCourt(updateTransforCOurtModel, comingCaseId);
            transoforCourt.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    mLoadingCourt.setVisibility(View.GONE);
                    Toasts.toast(UpdatedTransforCourt.this, GlobalVariable.court_tranfor);
                    currentCourtId = 0;
                    reset();
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    mLoadingCourt.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    Toasts.failureToast(UpdatedTransforCourt.this);
                }
            });

        } else {
            updateTransforCOurtModel.setCourtId(0);
            updateTransforCOurtModel.setNewCourtName(getSelectedCourt);
            Call<ResponseBody> transoforCourt = mApiService.updatedTransforCourt(updateTransforCOurtModel, comingCaseId);
            transoforCourt.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    mLoadingCourt.setVisibility(View.GONE);
                    Toasts.toast(UpdatedTransforCourt.this, GlobalVariable.court_tranfor);
                    reset();
//                Log.e("success", "" + response.code());
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    mLoadingCourt.setVisibility(View.GONE);
                    Toasts.failureToast(UpdatedTransforCourt.this);
                }
            });
        }

    }

    //incoming values from adapter
    @Override
    public void onClick(UmarMod value) {
        addCaseId.add(value);
        addCaseId.size();
    }
}