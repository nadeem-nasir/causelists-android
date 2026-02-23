package com.causelist.pak.causelistapp.Activity.Corporate_Client;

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

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.CorporateListAdapter;
import com.causelist.pak.causelistapp.Modal.CorporateDepartmentList;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 7/21/2018.
 */

public class DeptNames extends AppCompatActivity implements View.OnClickListener {
    APIService mApiService;
    ImageButton mAddNewCity;
    TextView mTextView;
    ProgressBar mPbCity;
    CorporateListAdapter corporateListAdapter;
    private RecyclerView recyclerView;
    ImageButton mGoBack, mHome;
    Intent intent;
    ArrayList<CorporateDepartmentList> data = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        initialize();
        makeDepartmentListRequest();
    }

    private void initialize() {

        mTextView = (TextView) findViewById(R.id.test_purpose);
        mTextView.setText("Department List");
        recyclerView = (RecyclerView) findViewById(R.id.rv_city_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        mPbCity = (ProgressBar) findViewById(R.id.bp_city_show);
        mAddNewCity = (ImageButton) findViewById(R.id.ib_add_new_city);
        mAddNewCity.setVisibility(View.GONE);
        mGoBack = (ImageButton) findViewById(R.id.ib_go_back);
        mGoBack.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);

    }

    public void makeDepartmentListRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mPbCity.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

        retrofit2.Call<CorporateDepartmentList[]> myDeptList = mApiService.listDepartment();
        myDeptList.enqueue(new Callback<CorporateDepartmentList[]>() {
            @Override
            public void onResponse(retrofit2.Call<CorporateDepartmentList[]> call, Response<CorporateDepartmentList[]> response) {
                Log.e("Success", "" + response.code());
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    data.clear();
                    mPbCity.setVisibility(View.GONE);
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

                    data.addAll(Arrays.asList(response.body()));
                    corporateListAdapter = new CorporateListAdapter(data, getApplicationContext());
                    recyclerView.setAdapter(corporateListAdapter);
                    corporateListAdapter.notifyDataSetChanged();
                    if (data.size() == 0) {
                        Toasts.noRecords(DeptNames.this);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(DeptNames.this);
                            break;
                        case 500:
                            Toasts.serverError(DeptNames.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(DeptNames.this);
                            break;
                        default:
                            Toasts.defaultError(DeptNames.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(retrofit2.Call<CorporateDepartmentList[]> call, Throwable t) {
                mPbCity.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(DeptNames.this);
                Log.e("failure", "" + t.toString());
            }
        });


    }

    @Override
    protected void onResume() {
        super.onResume();
        if (corporateListAdapter != null) {
            data.clear();
            makeDepartmentListRequest();
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.ib_go_back:
                intent = new Intent(DeptNames.this, ClientDashboard.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }
}
