package com.causelist.pak.causelistapp.Activity.Court;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.ImageButton;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.CourtListAdapter;
import com.causelist.pak.causelistapp.Modal.CreateCourtName;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/5/2018.
 */

public class ShowCourtList extends AppCompatActivity implements View.OnClickListener, ClickListener {
    APIService mApiService;
    ImageButton mAddNewCourt;
    private RecyclerView.Adapter adapter;
    private RecyclerView recyclerView;
    private ArrayList<CreateCourtName> data = new ArrayList<>();
    ProgressBar mLoadingCourt, mSecond;
    LinearLayoutManager mLayoutManager = new LinearLayoutManager(this);
    //scrolling
    private boolean isScrolling = true;
    int currentItems, totalItems, scrolledOutItems, totalPages, pageNumber = 1, currentPage = 10;
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.court_list_name);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initializeData();
        makeCourtRequest(mLoadingCourt);
    }

    //reference from xml to java
    public void initializeData() {
        mSecond = (ProgressBar) findViewById(R.id.bp_city_show_second);
        recyclerView = (RecyclerView) findViewById(R.id.rv_court_list);
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        mLoadingCourt = (ProgressBar) findViewById(R.id.bp_court_show);
        mAddNewCourt = (ImageButton) findViewById(R.id.ib_add_new_court);
        mAddNewCourt.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);

        //scrolling

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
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
                        makeCourtRequest(mSecond);
                    }
                }
            }
        });


    }

    //list of all courts and showing them on rv
    public void makeCourtRequest(final View view) {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        view.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        Call<CreateCourtName[]> getCourt = mApiService.getCourt(pageNumber, currentPage);
        getCourt.enqueue(new Callback<CreateCourtName[]>() {
            @Override
            public void onResponse(Call<CreateCourtName[]> call, Response<CreateCourtName[]> response) {
                view.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//                data.clear();
                if (response.code() == 200 && response.isSuccessful()) {
                    adapter = new CourtListAdapter(data, getApplicationContext(), ShowCourtList.this);
                    data.addAll(Arrays.asList(response.body()));
                    recyclerView.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    for (int i = 0; i < data.size(); i++) {
                        totalPages = data.get(i).getTotalCount();
                    }
                    Log.e("pages", "" + totalPages);
                    pageNumber++;
                    if (data.size() == 0) {
                        view.setVisibility(View.GONE);
                        Toasts.noRecords(ShowCourtList.this);
                    }
                } else {
                    switch (response.code()) {
                        case 500:
                            Toasts.serverError(ShowCourtList.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowCourtList.this);
                            break;
                        default:
                            Toasts.defaultError(ShowCourtList.this);
                            break;
                    }
                }

            }

            @Override
            public void onFailure(Call<CreateCourtName[]> call, Throwable t) {
                view.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ShowCourtList.this);
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_add_new_court:
                Intent addNewCity = new Intent(getApplicationContext(), CreateCourtActivity.class);
                startActivity(addNewCity);
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            pageNumber = 1;
            data.clear();
            makeCourtRequest(mLoadingCourt);

        }
    }

    @Override
    public void ItemClick(final int position, int id) {

        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mLoadingCourt.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

        Call<Void> deleteCourt = mApiService.deleteCourt(id);
        deleteCourt.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mLoadingCourt.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

                if (response.code() == 204 || response.code() == 404) {
                    data.remove(position);
                    adapter.notifyItemRemoved(position);
                    adapter.notifyDataSetChanged();
                    totalPages--;
                    Toasts.deleteToast(ShowCourtList.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(ShowCourtList.this);
                            break;
                        case 500:
                            Toasts.serverError(ShowCourtList.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowCourtList.this);
                            break;
                        default:
                            Toasts.defaultError(ShowCourtList.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mLoadingCourt.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ShowCourtList.this);

            }
        });

    }
}
