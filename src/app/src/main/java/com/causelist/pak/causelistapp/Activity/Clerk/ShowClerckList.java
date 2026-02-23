package com.causelist.pak.causelistapp.Activity.Clerk;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ShowClerckListAdapter;
import com.causelist.pak.causelistapp.Modal.NewClerck;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/18/2018.
 */

public class ShowClerckList extends AppCompatActivity implements View.OnClickListener {

    private RecyclerView.Adapter adapter;
    private ArrayList<NewClerck> data = new ArrayList<>();
    APIService mApiService;
    ProgressBar mLoadingClerckName;
    ImageButton mNewClerck, mHome, mBack;
    RecyclerView mListOfClerck;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clerck_list_name);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initClerck();
        makeClerckRequest();
    }

    //reference from xml to java
    public void initClerck() {
        mLoadingClerckName = (ProgressBar) findViewById(R.id.bp_clerck_show);
        mNewClerck = (ImageButton) findViewById(R.id.ib_add_new_clerck);
        mNewClerck.setOnClickListener(this);
        mListOfClerck = (RecyclerView) findViewById(R.id.rv_clerck_list);
        mListOfClerck.setLayoutManager(new LinearLayoutManager(this));
        mListOfClerck.setItemAnimator(new DefaultItemAnimator());
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_add_new_clerck:
                Intent gotoNewClerck = new Intent(ShowClerckList.this, CreateClerck.class);
                startActivity(gotoNewClerck);
                finish();
                break;
            case R.id.ib_go_back:
                intent = new Intent(ShowClerckList.this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;

        }
    }

    //getting list of all clerck in showing it on the list
    public void makeClerckRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mLoadingClerckName.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        Call<NewClerck[]> myClerk = mApiService.clerckList();
        myClerk.enqueue(new Callback<NewClerck[]>() {
            @Override
            public void onResponse(Call<NewClerck[]> call, Response<NewClerck[]> response) {
                mLoadingClerckName.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null) {
                    mLoadingClerckName.setVisibility(View.GONE);
//                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    adapter = new ShowClerckListAdapter(data, getApplicationContext());
                    data.addAll(Arrays.asList(response.body()));
                    mListOfClerck.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    if (data.size() == 0) {
//                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

                        Toasts.noRecords(ShowClerckList.this);
                    }
                } else {
//                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    switch (response.code()) {


                        case 404:
                            Toasts.notFound(ShowClerckList.this);
                            break;
                        case 500:
                            Toasts.serverError(ShowClerckList.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowClerckList.this);
                            break;
                        default:
                            Toasts.defaultError(ShowClerckList.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<NewClerck[]> call, Throwable t) {
                mLoadingClerckName.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
               Toasts.failureToast(ShowClerckList.this);

            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            data.clear();
            makeClerckRequest();

        }
    }

}