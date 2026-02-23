package com.causelist.pak.causelistapp.Activity.PublicDashBoard;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.DashboardTodayAdb;
import com.causelist.pak.causelistapp.Adapter.DayData;
import com.causelist.pak.causelistapp.Modal.DashboardToday;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 5/7/2018.
 */

public class LawyerSearch extends AppCompatActivity implements View.OnClickListener {
    EditText mPublicSearch;
    Button mBtnPublicSearch;
    String mSearchText;
    APIService mApiService;
    RecyclerView mRecyclerView;
    ProgressBar mProgressBar;
    private ArrayList<TodayCase1> TodayCaseData = new ArrayList<TodayCase1>();
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.public_search);
//        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        PublicSearchInit();
    }

    //reference from xml to java
    public void PublicSearchInit() {
        mPublicSearch = (EditText) findViewById(R.id.et_public_search);
        mPublicSearch.setOnClickListener(this);
        mBtnPublicSearch = (Button) findViewById(R.id.btn_public_search);
        mBtnPublicSearch.setOnClickListener(this);
        mRecyclerView = (RecyclerView) findViewById(R.id.rv_public_list);
        mProgressBar = (ProgressBar) findViewById(R.id.bp_searched_case);
//        recyclerView = (RecyclerView) findViewById(R.id.rv_city_list);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        mRecyclerView.setItemAnimator(new DefaultItemAnimator());
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);

    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.et_public_search:
                mPublicSearch.setFocusableInTouchMode(true);
                break;
            case R.id.btn_public_search:
                validation();
//                Toast.makeText(PublicSearch.this, "Send Api call", Toast.LENGTH_LONG).show();
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }

    //getting text  from views and validation
    public void validation() {
        mSearchText = mPublicSearch.getText().toString();
        if (mSearchText.length() == 0) {
            mPublicSearch.setError("Required");
            mPublicSearch.requestFocus();
        } else {
            makePublicSearchRequest();
        }


    }

    //search with phone number by public and lawyer
    public void makePublicSearchRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mProgressBar.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        retrofit2.Call<TodayCase1[]> getPublicSearch = mApiService.publicDashboard(mSearchText);
        getPublicSearch.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(retrofit2.Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
//                Log.e("Response", " " + response.code() + response.body());
                mProgressBar.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200) {
                    TodayCaseData.clear();
                    mPublicSearch.setText("");
                    TodayCaseData.addAll(Arrays.asList(response.body()));

                    DayData myadb = new DayData(TodayCaseData);
                    mRecyclerView.setAdapter(myadb);
                    myadb.notifyDataSetChanged();
                    if (TodayCaseData.size() == 0) {
//                        Log.e("null", "" + TodayCaseData.size());
                        Toasts.noRecords(LawyerSearch.this);
                    }
                }

            }

            @Override
            public void onFailure(retrofit2.Call<TodayCase1[]> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(LawyerSearch.this);
            }
        });
    }

}
