package com.causelist.pak.causelistapp.Activity.decideCases;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ShowTodayCaseADB;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Callback;
import retrofit2.Response;

public class DecidedCases extends AppCompatActivity implements View.OnClickListener {
    APIService mApiService;
    ImageButton mAddCassse;
    private RecyclerView.Adapter myadapter;
    private RecyclerView mlistofTodayCasses;
    private ArrayList<TodayCase1> decidedCasesData = new ArrayList<>();
    ProgressBar mLoadingTodayCase, mSecond;
    TextView mNameofTodayCases;
    LinearLayoutManager mLayoutManager = new LinearLayoutManager(this);
    //scrolling
    private boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalPages, currentPage = 10, pageNumber = 1;
    Intent intent;
    ImageButton mHome, mBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.court_list_name);
        init();
    }

    public void init() {
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mNameofTodayCases = (TextView) findViewById(R.id.tv_court_name);
        mNameofTodayCases.setText("Decided cases");
        mLoadingTodayCase = (ProgressBar) findViewById(R.id.bp_court_show);
        mSecond = (ProgressBar) findViewById(R.id.bp_city_show_second);
        mlistofTodayCasses = (RecyclerView) findViewById(R.id.rv_court_list);
        mlistofTodayCasses.setLayoutManager(mLayoutManager);
        mlistofTodayCasses.setItemAnimator(new DefaultItemAnimator());
        mAddCassse = (ImageButton) findViewById(R.id.ib_add_new_court);
        mAddCassse.setVisibility(View.GONE);
        makeDecideRequest(mLoadingTodayCase);

        Toolbar mToolBar = (Toolbar) findViewById(R.id.decided_toolbar);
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


        //creating a pagination test
        mlistofTodayCasses.addOnScrollListener(new RecyclerView.OnScrollListener() {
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
                currentItems = mLayoutManager.getChildCount();
                totalItems = mLayoutManager.getItemCount();
                scrolledOutItems = mLayoutManager.findFirstVisibleItemPosition();

                if (totalPages == totalItems) {
                    isScrolling = false;
                } else {
                    if (isScrolling && (currentItems + scrolledOutItems == totalItems)) {
                        isScrolling = false;
                        mSecond.setVisibility(View.GONE);
                        makeDecideRequest(mSecond);
                    }
                }
            }
        });

    }

    @Override
    public void onClick(View v) {
        int positon = v.getId();
        switch (positon) {
            case R.id.ib_go_back:
                Intent gotoDashboard = new Intent(DecidedCases.this, MainDashboardIcon.class);
                startActivity(gotoDashboard);
                break;
        }

    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    public void makeDecideRequest(final View view) {
        view.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        retrofit2.Call<TodayCase1[]> allDecideCase = mApiService.decidedCasesList(pageNumber, currentPage);
        allDecideCase.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(retrofit2.Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
                view.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    decidedCasesData.addAll(Arrays.asList(response.body()));
                    myadapter = new DecidedCasesADB(decidedCasesData, DecidedCases.this);
                    mlistofTodayCasses.setAdapter(myadapter);
                    myadapter.notifyDataSetChanged();
                    for (int i = 0; i < decidedCasesData.size(); i++) {
                        totalPages = decidedCasesData.get(i).getTotalCount();
                    }
                    pageNumber++;
                    if (decidedCasesData.size() == 0) {
                        Toasts.notFound(DecidedCases.this);
                    }
                } else {
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(DecidedCases.this);
                            break;
                        case 500:
                            Toasts.serverError(DecidedCases.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(DecidedCases.this);
                            break;
                        default:
                            Toasts.defaultError(DecidedCases.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(retrofit2.Call<TodayCase1[]> call, Throwable t) {
                mLoadingTodayCase.setVisibility(View.GONE);
                Toasts.failureToast(DecidedCases.this);
            }
        });

    }
}
