package com.causelist.pak.causelistapp.Activity.Dashboard;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.DayData;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 3/27/2018.
 */

public class SensitiveCases extends AppCompatActivity implements View.OnClickListener {

    APIService mApiService;
    ImageButton mHideBtn;
    TextView mLatestCaseText;

    RecyclerView mLatestCases;
    View mhidedLayout;
    ProgressBar mLoadingLatestCases;
    ArrayList<TodayCase1> myTodayCaseList = new ArrayList<TodayCase1>();
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initLatest();
        makeSensitiveReq();


    }

    //refernce from xml to java
    public void initLatest() {
        mLatestCaseText = (TextView) findViewById(R.id.test_purpose);
        mLatestCaseText.setText("Sensitive Cases");
        mLoadingLatestCases = (ProgressBar) findViewById(R.id.bp_city_show);
        mLatestCases = (RecyclerView) findViewById(R.id.rv_city_list);
        mLatestCases.setLayoutManager(new LinearLayoutManager(this));
        mLatestCases.setItemAnimator(new DefaultItemAnimator());
        mHideBtn = (ImageButton) findViewById(R.id.ib_add_new_city);
        mHideBtn.setVisibility(View.GONE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    //name of all sensitive case and showing them on rv
    public void makeSensitiveReq() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mLoadingLatestCases.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        retrofit2.Call<TodayCase1[]> myTodayCases = mApiService.mySensitiveCases();
        myTodayCases.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(retrofit2.Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
                mLoadingLatestCases.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200) {
                    myTodayCaseList.addAll(Arrays.asList(response.body()));
                    DayData myadb = new DayData(myTodayCaseList);
                    mLatestCases.setAdapter(myadb);
                    myadb.notifyDataSetChanged();
                    if (myTodayCaseList.size() == 0) {
                        Toasts.noRecords(SensitiveCases.this);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(SensitiveCases.this);
                            break;
                        case 500:
                            Toasts.serverError(SensitiveCases.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(SensitiveCases.this);
                            break;
                        default:
                            Toasts.defaultError(SensitiveCases.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(retrofit2.Call<TodayCase1[]> call, Throwable t) {
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(SensitiveCases.this);
                mLoadingLatestCases.setVisibility(View.GONE);
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_go_back:
                intent = new Intent(this, DashboardIcon.class);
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
}
