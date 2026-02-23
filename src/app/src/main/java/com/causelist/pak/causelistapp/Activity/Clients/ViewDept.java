package com.causelist.pak.causelistapp.Activity.Clients;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ViewDeptAdb;
import com.causelist.pak.causelistapp.Modal.DepartmentType;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ViewDept extends AppCompatActivity implements ClickListener, View.OnClickListener {
    APIService mAPIService;
    RecyclerView recyclerView;
    LinearLayoutManager mLayoutManager = new LinearLayoutManager(this);
    ProgressBar mLoadingCourt;
    ImageButton mAddNewCourt;
    TextView mText;
    int clientID;
    private ArrayList<DepartmentType> data = new ArrayList<>();
    ViewDeptAdb adapter;
    Intent intent;
    ImageButton mHome, mBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.court_list_name);
        clientID = getIntent().getIntExtra("ClientDeptId", 0);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

        initViewDept();
        makeViewDeptRequest();
    }

    public void initViewDept() {
        recyclerView = (RecyclerView) findViewById(R.id.rv_court_list);
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        mLoadingCourt = (ProgressBar) findViewById(R.id.bp_court_show);
        mAddNewCourt = (ImageButton) findViewById(R.id.ib_add_new_court);
        mAddNewCourt.setVisibility(View.GONE);
        mText = (TextView) findViewById(R.id.tv_court_name);
        mText.setText("Department");
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    public void makeViewDeptRequest() {
        mLoadingCourt.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        mAPIService = RetrofitClient.getClient(this).create(APIService.class);
        Call<DepartmentType[]> listOfDept = mAPIService.createDepartmentType(clientID);
        listOfDept.enqueue(new Callback<DepartmentType[]>() {
            @Override
            public void onResponse(Call<DepartmentType[]> call, Response<DepartmentType[]> response) {
                mLoadingCourt.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null) {
                    data.clear();
                    data.addAll(Arrays.asList(response.body()));
                    adapter = new ViewDeptAdb(data, getApplicationContext(), ViewDept.this);
                    recyclerView.setAdapter(adapter);
                    if (data.size() == 0) {
                        Toasts.noRecords(ViewDept.this);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(ViewDept.this);
                            break;
                        case 500:
                            Toasts.serverError(ViewDept.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ViewDept.this);
                            break;
                        default:
                            Toasts.defaultError(ViewDept.this);
                            break;
                    }

                }

            }

            @Override
            public void onFailure(Call<DepartmentType[]> call, Throwable t) {
                mLoadingCourt.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ViewDept.this);

            }
        });
    }

    @Override
    public void ItemClick(int position, int id) {
        mLoadingCourt.setVisibility(View.VISIBLE);
        mAPIService = RetrofitClient.getClient(this).create(APIService.class);
        Call<ResponseBody> sendNotifications = mAPIService.sendNotification(id);
        sendNotifications.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mLoadingCourt.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null) {
                    Toasts.caseStatus(ViewDept.this);
                } else {
                    Toasts.statusFailure(ViewDept.this);
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mLoadingCourt.setVisibility(View.GONE);
                Toasts.failureToast(ViewDept.this);
                Log.e("tag", t.toString());
            }
        });

//        Toast.makeText(ViewDept.this, "Interface id is " + id, Toast.LENGTH_LONG).show();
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
