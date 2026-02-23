package com.causelist.pak.causelistapp.Activity.Corporate_Client;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ContactCasesADB;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 7/23/2018.
 */

public class ViewCases extends AppCompatActivity implements View.OnClickListener {
    APIService mApiService;
    ImageButton mAddCassse;
    ContactCasesADB contactCasesADB;
    private RecyclerView mContactCases;
    private ArrayList<TodayCase1> data = new ArrayList<>();
    ProgressBar mLoadingTodayCase, mSecond;
    TextView mNameofTodayCases;
    LinearLayoutManager mLayoutManager = new LinearLayoutManager(this);
    //scrolling
    private boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalPages, currentPage = 10, pageNumber = 1, deptId;
    Intent intent;
    ImageButton mGoBack, mHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.court_list_name);
        initialize();
        deptId = getIntent().getIntExtra("deptID", 0);
        Log.e("DeptId", "" + deptId);
        makeContactCaseRequest(mLoadingTodayCase);
    }

    private void initialize() {
        mNameofTodayCases = (TextView) findViewById(R.id.tv_court_name);
        mNameofTodayCases.setText("Cases");
        mLoadingTodayCase = (ProgressBar) findViewById(R.id.bp_court_show);
        mSecond = (ProgressBar) findViewById(R.id.bp_city_show_second);
        mContactCases = (RecyclerView) findViewById(R.id.rv_court_list);
        mContactCases.setLayoutManager(mLayoutManager);
        mContactCases.setItemAnimator(new DefaultItemAnimator());
        mGoBack = (ImageButton) findViewById(R.id.ib_go_back);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mGoBack.setOnClickListener(this);
        mHome.setOnClickListener(this);
        mContactCases.addOnScrollListener(new RecyclerView.OnScrollListener() {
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
                        makeContactCaseRequest(mSecond);
                    }
                }
            }
        });


        mAddCassse = (ImageButton) findViewById(R.id.ib_add_new_court);
        mAddCassse.setVisibility(View.GONE);
    }

    public void makeContactCaseRequest(final View view) {
        view.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        final Call<TodayCase1[]> contactCase = mApiService.getContactCases(pageNumber, currentPage, deptId);
        contactCase.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
                Log.e("success_contact", "" + response.code());
                view.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    data.addAll(Arrays.asList(response.body()));
                    for (int i = 0; i < data.size(); i++) {
                        totalPages = data.get(i).getTotalCount();
                    }
                    pageNumber++;
                    contactCasesADB = new ContactCasesADB(data, getApplicationContext());
                    mContactCases.setAdapter(contactCasesADB);
                    contactCasesADB.notifyDataSetChanged();
                    if (data.size() == 0) {
                        Toasts.noRecords(ViewCases.this);
                    } else {
                        switch (response.code()) {
                            case 404:
                                Toasts.notFound(ViewCases.this);
                                break;
                            case 500:
                                Toasts.serverError(ViewCases.this);
                                break;
                            case 401:
                                Toasts.unAuthorized(ViewCases.this);
                                break;
                            default:
                                Toasts.defaultError(ViewCases.this);
                                break;
                        }
                    }
                }
            }

            @Override
            public void onFailure(Call<TodayCase1[]> call, Throwable t) {
                Log.e("failure", "" + t.toString());
                view.setVisibility(View.GONE);
                Toasts.failureToast(ViewCases.this);

            }
        });


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_go_back:
                intent = new Intent(this, DeptNames.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_home:
                intent = new Intent(this, ClientDashboard.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }
}
