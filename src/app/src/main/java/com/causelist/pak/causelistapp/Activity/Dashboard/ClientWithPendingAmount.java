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
import com.causelist.pak.causelistapp.Adapter.PendingAmountClientAdb;
import com.causelist.pak.causelistapp.Modal.PendingAmount;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 3/27/2018.
 */

public class ClientWithPendingAmount extends AppCompatActivity implements View.OnClickListener {
    APIService mApiService;
    ImageButton mHideBtn;
    TextView mLatestCaseText;
    RecyclerView mLatestCases;
    View mhidedLayout;
    ProgressBar mLoadingLatestCases;
    ArrayList<PendingAmount> PendingAMount = new ArrayList<PendingAmount>();
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initLatest();
        makePendingAmountRequest();
    }

    //reference from xml to java
    public void initLatest() {
        mLatestCaseText = (TextView) findViewById(R.id.test_purpose);
        mLatestCaseText.setText("Clients with pending amount");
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

    //name of all  clients with pending amount and showing them on rv
    public void makePendingAmountRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mLoadingLatestCases.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        Call<PendingAmount[]> myCorporateClient = mApiService.myclientWithPendingAmount();
        myCorporateClient.enqueue(new Callback<PendingAmount[]>() {
            @Override
            public void onResponse(Call<PendingAmount[]> call, Response<PendingAmount[]> response) {
                mLoadingLatestCases.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200) {
                    PendingAMount.clear();
                    PendingAMount.addAll(Arrays.asList(response.body()));
                    PendingAmountClientAdb myCCAdb = new PendingAmountClientAdb(PendingAMount, ClientWithPendingAmount.this);
                    mLatestCases.setAdapter(myCCAdb);
                    myCCAdb.notifyDataSetChanged();
                    if (PendingAMount.size() == 0) {
                        Toasts.noRecords(ClientWithPendingAmount.this);
                    }

                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(ClientWithPendingAmount.this);
                            break;
                        case 500:
                            Toasts.serverError(ClientWithPendingAmount.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ClientWithPendingAmount.this);
                            break;
                        default:
                            Toasts.defaultError(ClientWithPendingAmount.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<PendingAmount[]> call, Throwable t) {
                mLoadingLatestCases.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ClientWithPendingAmount.this);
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
