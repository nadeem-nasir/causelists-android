package com.causelist.pak.causelistapp.Activity.Clients;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.City.AddNewCityActivity;
import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ShowClientkListAdapter;
import com.causelist.pak.causelistapp.Modal.ClientName;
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
 * Created by mubas on 1/19/2018.
 */

public class ShowClientList extends AppCompatActivity implements View.OnClickListener, ClickListener {
    APIService mApiService;
    ImageButton mGotoAddCleint;

    ProgressBar mPbClient, mSecond;

    LinearLayoutManager mLayoutManager = new LinearLayoutManager(this);
    private RecyclerView.Adapter adapter;
    private RecyclerView mClientList;
    private ArrayList<ClientName> data = new ArrayList<>();
    TextView clientsNames;
    ImageButton mBack, mHome;
    Intent intent;
    //scrolling
    private boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalPages, currentPage = 10, pageNumber = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initializeData();
        makeClientRequest(mPbClient);
    }//reference from xml to java

    public void initializeData() {
        mClientList = (RecyclerView) findViewById(R.id.rv_city_list);
        mClientList.setLayoutManager(mLayoutManager);
        mClientList.setItemAnimator(new DefaultItemAnimator());

        //creating a pagination test
        mClientList.addOnScrollListener(new RecyclerView.OnScrollListener() {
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
                        makeClientRequest(mSecond);
                    }
                }
            }
        });
        clientsNames = (TextView) findViewById(R.id.test_purpose);
        clientsNames.setText("All Clients");
        mPbClient = (ProgressBar) findViewById(R.id.bp_city_show);
        mSecond = (ProgressBar) findViewById(R.id.bp_city_show_second);
        mGotoAddCleint = (ImageButton) findViewById(R.id.ib_add_new_city);
        mGotoAddCleint.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    //list of all client showing them on rv
    public void makeClientRequest(final View view) {
        view.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<ClientName[]> listOfClients = mApiService.clientList(pageNumber, currentPage);
        listOfClients.enqueue(new Callback<ClientName[]>() {
            @Override
            public void onResponse(Call<ClientName[]> call, Response<ClientName[]> response) {
                view.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    data.addAll(Arrays.asList(response.body()));
                    adapter = new ShowClientkListAdapter(data, getApplicationContext(), ShowClientList.this);
                    mClientList.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    for (int i = 0; i < data.size(); i++) {
                        totalPages = data.get(i).getTotalCount();
                    }
                    pageNumber++;
                    if (data.size() == 0) {
                        Toasts.noRecords(ShowClientList.this);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(ShowClientList.this);
                            break;
                        case 500:
                            Toasts.serverError(ShowClientList.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowClientList.this);
                            break;
                        default:
                            Toasts.defaultError(ShowClientList.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<ClientName[]> call, Throwable t) {
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                view.setVisibility(View.GONE);
                Toasts.failureToast(ShowClientList.this);

            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_add_new_city:
                Intent gotoClient = new Intent(ShowClientList.this, CreateClient.class);
                startActivity(gotoClient);
                break;
            case R.id.ib_go_back:
                intent = new Intent(ShowClientList.this, MainDashboardIcon.class);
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
            makeClientRequest(mPbClient);

        }
    }

    @Override
    public void ItemClick(final int position, int id) {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mPbClient.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        Call<Void> mydeleteClient = mApiService.newdeleteClient(id);
        mydeleteClient.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mPbClient.setVisibility(View.GONE);
                if (response.code() == 404 || response.code() == 204) {
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    data.remove(position);
                    adapter.notifyItemRemoved(position);
                    adapter.notifyDataSetChanged();
                    totalPages--;
                    Toasts.deleteToast(ShowClientList.this);
                } else {
                    switch (response.code()) {
                        case 500:
                            Toasts.serverError(ShowClientList.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowClientList.this);
                            break;
                        default:
                            Toasts.defaultError(ShowClientList.this);
                            break;
                    }

                }
            }


            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mPbClient.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ShowClientList.this);
            }
        });


//        Toast.makeText(getApplicationContext(), " " + "posit " + position + " id" + id, Toast.LENGTH_LONG).show();

    }
}
