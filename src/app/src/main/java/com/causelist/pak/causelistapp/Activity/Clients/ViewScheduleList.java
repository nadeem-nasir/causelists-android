package com.causelist.pak.causelistapp.Activity.Clients;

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
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ShowSchedule;
import com.causelist.pak.causelistapp.Modal.MyScheduleList;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ViewScheduleList extends AppCompatActivity implements View.OnClickListener {
    int getClientID;
    APIService mApiService;
    TextView mySchedule;
    ImageButton hideButton;
    ProgressBar loadingListSchedule;
    RecyclerView allSchedule;
    private RecyclerView.Adapter adapter;
    private ArrayList<MyScheduleList> scheduleData = new ArrayList<>();
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        getClientID = getIntent().getIntExtra("myClientId", 0);
        initScheduleList();
        makeScheduleRequest();
    }

    //refernce from cml to java
    public void initScheduleList() {
        mySchedule = (TextView) findViewById(R.id.test_purpose);
        mySchedule.setText("Schedule");
        hideButton = (ImageButton) findViewById(R.id.ib_add_new_city);
        hideButton.setVisibility(View.GONE);
        loadingListSchedule = (ProgressBar) findViewById(R.id.bp_city_show);
        allSchedule = (RecyclerView) findViewById(R.id.rv_city_list);
        allSchedule.setLayoutManager(new LinearLayoutManager(this));
        allSchedule.setItemAnimator(new DefaultItemAnimator());
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    //all schudle list and showing them on rv
    public void makeScheduleRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<MyScheduleList[]> myScheduleList = mApiService.scheduleList(getClientID);
        loadingListSchedule.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        myScheduleList.enqueue(new Callback<MyScheduleList[]>() {
            @Override
            public void onResponse(Call<MyScheduleList[]> call, Response<MyScheduleList[]> response) {
                loadingListSchedule.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null) {
                    scheduleData.addAll(Arrays.asList(response.body()));
                    adapter = new ShowSchedule(scheduleData, getApplicationContext());
                    allSchedule.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    if (scheduleData.size() == 0) {
                        Toasts.noRecords(ViewScheduleList.this);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(ViewScheduleList.this);
                            break;
                        case 500:
                            Toasts.serverError(ViewScheduleList.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ViewScheduleList.this);
                            break;
                        default:
                            Toasts.defaultError(ViewScheduleList.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<MyScheduleList[]> call, Throwable t) {
                loadingListSchedule.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ViewScheduleList.this);

            }
        });


    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_go_back:
                intent = new Intent(this, ShowClientList.class);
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