package com.causelist.pak.causelistapp.Activity.decideCases;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.ImageButton;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Activity.pendingCases.PendingCases;
import com.causelist.pak.causelistapp.Adapter.ShowHistory;
import com.causelist.pak.causelistapp.Modal.HearingHistory;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 2/16/2018.
 */


public class DecidedCaseHistory extends AppCompatActivity implements View.OnClickListener {
    private ArrayList<HearingHistory> historydata = new ArrayList<>();
    private RecyclerView.Adapter historyAdapter;
    APIService mApiService;
    SharedPreferences clerckpref;
    LinearLayoutManager manager = new LinearLayoutManager(this);
    Intent intent;
    ImageButton mHome, mBack;
    String Token;
    RecyclerView mlistofHistory;
    ProgressBar mLoadingHistory, mSecond;
    int comingId;
    //scrolling
    private boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalPages, currentPage = 20, pageNumber = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        clerckpref = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        Token = clerckpref.getString("Token", null);
        comingId = getIntent().getIntExtra("caseId", 0);
        initHistory();
        makeHistoryRequest(mLoadingHistory);
    }

    //getting reference from xml to java
    public void initHistory() {
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.GONE);
        mlistofHistory = (RecyclerView) findViewById(R.id.re_list_history);
        mlistofHistory.setLayoutManager(manager);
        mlistofHistory.setItemAnimator(new DefaultItemAnimator());

        //creating a pagination test
        mlistofHistory.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
                    isScrolling = true;
                }
            }

            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                currentItems = manager.getChildCount();
                totalItems = manager.getItemCount();
                scrolledOutItems = manager.findFirstVisibleItemPosition();

                if (totalPages == totalItems) {
                    isScrolling = false;
                } else {
                    if (isScrolling && (currentItems + scrolledOutItems == totalItems)) {
                        isScrolling = false;
                        mSecond.setVisibility(View.GONE);
                        makeHistoryRequest(mSecond);
                    }
                }
            }
        });
        Toolbar mToolBar = (Toolbar) findViewById(R.id.history_toolbar);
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

        mLoadingHistory = (ProgressBar) findViewById(R.id.bp_history_show);
        mSecond = (ProgressBar) findViewById(R.id.bp_city_show_second);
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    //history of cases with and show on rv
    public void makeHistoryRequest(final View view) {
        view.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        retrofit2.Call<HearingHistory[]> getCourt = (retrofit2.Call<HearingHistory[]>) mApiService.myHistory(comingId, pageNumber, currentPage);
        getCourt.enqueue(new Callback<HearingHistory[]>() {
            @Override
            public void onResponse(retrofit2.Call<HearingHistory[]> call, Response<HearingHistory[]> response) {
                view.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null) {
                    historyAdapter = new ShowHistory(historydata, getApplicationContext());
                    historydata.addAll(Arrays.asList(response.body()));
                    for (int i = 0; i < historydata.size(); i++) {
                        totalPages = historydata.get(i).getTotalCount();
                    }
                    pageNumber++;
                    mlistofHistory.setAdapter(historyAdapter);
                    historyAdapter.notifyDataSetChanged();
                    if (historydata.size() == 0) {
                        Toasts.noRecords(DecidedCaseHistory.this);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(DecidedCaseHistory.this);
                            break;
                        case 500:
                            Toasts.serverError(DecidedCaseHistory.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(DecidedCaseHistory.this);
                            break;
                        default:
                            Toasts.defaultError(DecidedCaseHistory.this);
                            break;
                    }
                }

            }

            @Override
            public void onFailure(retrofit2.Call<HearingHistory[]> call, Throwable t) {
                view.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(DecidedCaseHistory.this);
//                Log.e("Hisfail", t.toString());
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
            case R.id.ib_go_home:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }
}