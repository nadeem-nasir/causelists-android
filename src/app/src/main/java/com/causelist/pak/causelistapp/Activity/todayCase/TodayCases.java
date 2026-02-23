package com.causelist.pak.causelistapp.Activity.todayCase;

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
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.DailyCaseListAdp;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by ask on 3/5/2018.
 */

public class TodayCases extends AppCompatActivity implements View.OnClickListener {
    APIService mApiService;
    private ArrayList<TodayCase1> data = new ArrayList<>();
    DailyCaseListAdp myAdb;
    TextView myDailyList;
    RecyclerView mListOfDailyCase;
    ProgressBar mLoadingCase;
    Intent intent;
    ImageButton mHome, mBack;
    ImageButton mHideButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        initDailyCase();
        makeDailyCaseReq();
    }

    //reference from xml to java
    public void initDailyCase() {
        mListOfDailyCase = (RecyclerView) findViewById(R.id.rv_city_list);
        mListOfDailyCase.setLayoutManager(new LinearLayoutManager(this));
        mListOfDailyCase.setItemAnimator(new DefaultItemAnimator());
        mLoadingCase = (ProgressBar) findViewById(R.id.bp_city_show);
        myDailyList = (TextView) findViewById(R.id.test_purpose);
        myDailyList.setText("Today cases");
        mHideButton = (ImageButton) findViewById(R.id.ib_add_new_city);
        mHideButton.setVisibility(View.GONE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        Toolbar mToolBar = (Toolbar) findViewById(R.id.case_city_toolbar);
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
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }


    //name of all dailycases and showing them on rv
    public void makeDailyCaseReq() {
        mLoadingCase.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
//current date
        Date c = Calendar.getInstance().getTime();
        System.out.println("Current time => " + c);
        SimpleDateFormat df = new SimpleDateFormat("yyyyy-MM-dd");
        String formattedDate = df.format(c);
//        Log.e("testDate", formattedDate);

//Api call
        Call<TodayCase1[]> myDailyCase = mApiService.myTocauseList(formattedDate);
        myDailyCase.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                mLoadingCase.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
//                    mLoadingCase.setVisibility(View.GONE);
                    myAdb = new DailyCaseListAdp(data, getApplicationContext());
                    data.addAll(Arrays.asList(response.body()));
                    mListOfDailyCase.setAdapter(myAdb);
                    myAdb.notifyDataSetChanged();
                    if (data.size() == 0) {
                        Toasts.noRecords(TodayCases.this);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(TodayCases.this);
                            break;
                        case 500:
                            Toasts.serverError(TodayCases.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(TodayCases.this);
                            break;
                        default:
                            Toasts.defaultError(TodayCases.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<TodayCase1[]> call, Throwable t) {
                Toasts.failureToast(TodayCases.this);
                mLoadingCase.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
        case R.id.ib_go_back:
        intent = new Intent(this, MainDashboardIcon.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        break;}
    }
}