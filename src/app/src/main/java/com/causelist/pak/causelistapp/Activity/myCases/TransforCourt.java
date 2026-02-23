package com.causelist.pak.causelistapp.Activity.myCases;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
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
import com.causelist.pak.causelistapp.Adapter.ChangeCourtADB;
import com.causelist.pak.causelistapp.Adapter.UmarMod;
import com.causelist.pak.causelistapp.Modal.ChangeCourtMod;
import com.causelist.pak.causelistapp.Modal.CourtName;
import com.causelist.pak.causelistapp.Modal.CreateCourtName;
import com.causelist.pak.causelistapp.Modal.DailyCaseListShow;
import com.causelist.pak.causelistapp.Modal.SpinnerPojo;
import com.causelist.pak.causelistapp.Modal.UpdateChangeCourt;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.OnItemClick;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 3/14/2018.
 */

public class TransforCourt extends AppCompatActivity implements View.OnClickListener, OnItemClick {

    APIService mApiService;
    int currentCourtId, newCourtId, caseId;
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
    int comingCaseId;
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_court);
        comingCaseId = getIntent().getIntExtra("caseId", 0);
        Log.e("id", "" + caseId);
        changeCourtInit();
        makeSpinnerValueRequest();
    }

    //setting null text on views
    public void reset() {
        mCurrentCourt.setText("");
        mSelectedCourt.setText("");
    }

    //reference from xml to java
    public void changeCourtInit() {
        mCurrentCourt = (EditText) findViewById(R.id.et_curent_selected_court);
        mCurrentCourt.setOnClickListener(this);
        mSelectedCourt = (EditText) findViewById(R.id.et_selected_court);
        mSelectedCourt.setOnClickListener(this);
        spCurrentCourt = (Spinner) findViewById(R.id.sp_current_selected_court);
        spSelectedCourt = (Spinner) findViewById(R.id.sp_selected_court);
        btnChangeCourt = (Button) findViewById(R.id.btn_change_court);
        btnChangeCourt.setOnClickListener(this);
        mLoadingCourt = (ProgressBar) findViewById(R.id.bp_change_court_show);
        mCourtOfSelected = (RecyclerView) findViewById(R.id.rv_change_court);
        mCourtOfSelected.setVisibility(View.VISIBLE);
        mCourtOfSelected.setLayoutManager(new LinearLayoutManager(this));
        mCourtOfSelected.setItemAnimator(new DefaultItemAnimator());
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);

        spCurrentCourt.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                mCurrentCourt.clearFocus();
                mCurrentCourt.setError(null);
                mSelectedCourt.clearFocus();
                mSelectedCourt.setError(null);
                SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
                currentCourtId = spinnerPojo.getCityID();
                courtName = spinnerPojo.getCityName();
                mCurrentCourt.setText(courtName);
                makeItemRequest();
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
                            ChangeCourtADB myCourt = new ChangeCourtADB(availablecourtName1, getApplicationContext(), TransforCourt.this);
                            mCourtOfSelected.setAdapter(myCourt);
                            myCourt.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onFailure(Call<ChangeCourtMod[]> call, Throwable t) {
                        Toasts.failureToast(TransforCourt.this);
                        mLoadingCourt.setVisibility(View.GONE);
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
//                    Log.e("newCourt", "new court id is " + newCourtId);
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
                    availablecourtName.addAll(Arrays.asList(response.body()));
                    for (int i = 0; i < response.body().length; i++) {
                        courtNameSpinner.add(new SpinnerPojo(
                                ((CreateCourtName) (response.body()[i])).getCourtId(),
                                ((CreateCourtName) (response.body()[i])).getCourtName()));
                    }
                    if (courtNameSpinner != null) {
                        setAdapter1(courtNameSpinner);
                    }
                }
            }

            @Override
            public void onFailure(Call<CreateCourtName[]> call, Throwable t) {
                mLoadingCourt.setVisibility(View.GONE);
                Toasts.failureToast(TransforCourt.this);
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
    }

    @Override
    public void onClick(View view) {
        int position = view.getId();
        switch (view.getId()) {

            case R.id.et_curent_selected_court:
                mCurrentCourt.setFocusableInTouchMode(true);
                break;
            case R.id.et_selected_court:
                mSelectedCourt.setFocusableInTouchMode(true);
                break;
            case R.id.btn_change_court:
                validation();
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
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
            Toasts.toast(this, getCurrentCourt + getSelectedCourt);
            makeUpdateCoourtRequest();
        }
    }

    //transforing courts name from one to another like lahore to islamabad
    public void makeUpdateCoourtRequest() {
        CourtName updateCurrentCourt = new CourtName();
        updateCurrentCourt.setCourtId(currentCourtId);

        CourtName updateNewCourt = new CourtName();
        updateNewCourt.setCourtId(newCourtId);
        UpdateChangeCourt updateChangeCourt = new UpdateChangeCourt();

        updateChangeCourt.setCurrentSelectedCourt(updateCurrentCourt);
        updateChangeCourt.setNewSelectedCourt(updateNewCourt);
        updateChangeCourt.setSelectedCaseList(addCaseId);
        mLoadingCourt.setVisibility(View.VISIBLE);
        Call<Void> myUpdation = mApiService.updateCourt(updateChangeCourt);
        myUpdation.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mLoadingCourt.setVisibility(View.GONE);
                if (response.code() == 200) {
                    availablecourtName.clear();
                    reset();
                    Toasts.updateToast(TransforCourt.this);
                } else {
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(TransforCourt.this);
                            break;
                        case 500:
                            Toasts.serverError(TransforCourt.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(TransforCourt.this);
                            break;
                        default:
                            Toasts.defaultError(TransforCourt.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mLoadingCourt.setVisibility(View.GONE);
                Toasts.failureToast(TransforCourt.this);
            }
        });


    }

    //incoming values from adapter
    @Override
    public void onClick(UmarMod value) {
        addCaseId.add(value);
        addCaseId.size();

    }
}