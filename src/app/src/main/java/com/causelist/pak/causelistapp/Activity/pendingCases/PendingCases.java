package com.causelist.pak.causelistapp.Activity.pendingCases;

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
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.PendingCaseAdp;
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

public class PendingCases extends AppCompatActivity implements View.OnClickListener {

    APIService mApiService;
    private ArrayList<TodayCase1> data = new ArrayList<>();
    PendingCaseAdp myAdb;
    TextView myDailyList;
    RecyclerView mListOfDailyCase;
    ProgressBar mLoadingCase;
    Intent intent;
    ImageButton mHome, mBack;
    ImageButton mHideButton;
    String formattedDate;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        initDailyCase();
        makePendingCaseRequest();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }


    //reference from xml to java
    public void initDailyCase() {
        mListOfDailyCase = (RecyclerView) findViewById(R.id.rv_city_list);
        mListOfDailyCase.setLayoutManager(new LinearLayoutManager(this));
        mListOfDailyCase.setItemAnimator(new DefaultItemAnimator());
        mLoadingCase = (ProgressBar) findViewById(R.id.bp_city_show);
        myDailyList = (TextView) findViewById(R.id.test_purpose);
        myDailyList.setText("Pending cases");
        mHideButton = (ImageButton) findViewById(R.id.ib_add_new_city);
        mHideButton.setVisibility(View.GONE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
//current date
        Date c = Calendar.getInstance().getTime();
        System.out.println("Current time => " + c);
        SimpleDateFormat df = new SimpleDateFormat("yyyyy-MM-dd");
        formattedDate = df.format(c);
        Log.e("testDate", "" + formattedDate);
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

    //name of all dailycases and showing them on rv
    public void makePendingCaseRequest() {
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        mLoadingCase.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<TodayCase1[]> myDailyCase = mApiService.pendingCaseNextDate(formattedDate);
        myDailyCase.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                mLoadingCase.setVisibility(View.GONE);
                if (response.code() == 200) {
                    myAdb = new PendingCaseAdp(data, PendingCases.this);
                    data.addAll(Arrays.asList(response.body()));
                    mListOfDailyCase.setAdapter(myAdb);
                    myAdb.notifyDataSetChanged();
                    if (data.size() == 0) {
                        Toasts.noRecords(PendingCases.this);
                    }
                } else {

                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(PendingCases.this);
                            break;
                        case 500:
                            Toasts.serverError(PendingCases.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(PendingCases.this);
                            break;
                        default:
                            Toasts.defaultError(PendingCases.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<TodayCase1[]> call, Throwable t) {
                Toasts.failureToast(PendingCases.this);
                mLoadingCase.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

            }
        });


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }
}
