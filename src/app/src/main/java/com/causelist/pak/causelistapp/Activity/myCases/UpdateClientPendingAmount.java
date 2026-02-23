package com.causelist.pak.causelistapp.Activity.myCases;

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
import com.causelist.pak.causelistapp.Modal.PendingAmount;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 3/16/2018.
 */


public class UpdateClientPendingAmount extends AppCompatActivity implements View.OnClickListener {
    TextView mTextView;
    RecyclerView mListOfWithPendingAmount;
    private ArrayList<PendingAmount> data = new ArrayList<>();
    APIService mApiService;
    ProgressBar mLoadingAmount;
    com.causelist.pak.causelistapp.Adapter.UpdatePendingAmount myAmount;
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_city_list);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initPayment();
        makePendingAmountReq();
    }

    //reference from xml to java
    public void initPayment() {
        mTextView = (TextView) findViewById(R.id.change_text);
        mTextView.setText("Update pending amount");
        mListOfWithPendingAmount = (RecyclerView) findViewById(R.id.city_recycler_view);
        mListOfWithPendingAmount.setLayoutManager(new LinearLayoutManager(this));
        mListOfWithPendingAmount.setItemAnimator(new DefaultItemAnimator());
        mLoadingAmount = (ProgressBar) findViewById(R.id.bp_clerck_show);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);

    }

    //name of all clients with due amount and can also update
    public void makePendingAmountReq() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mLoadingAmount.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        final retrofit2.Call<PendingAmount[]> myClerk = mApiService.getPendingAmount();
        myClerk.enqueue(new Callback<PendingAmount[]>() {
            @Override
            public void onResponse(retrofit2.Call<PendingAmount[]> call, Response<PendingAmount[]> response) {
//                Log.e("Aamount", "" + response.code());
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                mLoadingAmount.setVisibility(View.GONE);
                if (response.code() == 200) {
                    data.addAll(Arrays.asList(response.body()));
                    myAmount = new com.causelist.pak.causelistapp.Adapter.UpdatePendingAmount(data, getApplicationContext());
                    mListOfWithPendingAmount.setAdapter(myAmount);
                    myAmount.notifyDataSetChanged();
                    if (data.size() == 0) {
                        Toasts.noRecords(UpdateClientPendingAmount.this);
                    }


                } else {
                    switch (response.code()) {


                        case 404:
                            Toasts.notFound(UpdateClientPendingAmount.this);
                            break;
                        case 500:
                            Toasts.serverError(UpdateClientPendingAmount.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UpdateClientPendingAmount.this);
                            break;
                        default:
                            Toasts.defaultError(UpdateClientPendingAmount.this);
                            break;
                    }
                }

            }

            @Override
            public void onFailure(retrofit2.Call<PendingAmount[]> call, Throwable t) {
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(UpdateClientPendingAmount.this);
                mLoadingAmount.setVisibility(View.GONE);

            }
        });

//        retrofit2.Call<PendingAmount[]> myPendingAmounnt=mApiService.getPendingAmount(Token);
//        myPendingAmounnt.enqueue(new );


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
