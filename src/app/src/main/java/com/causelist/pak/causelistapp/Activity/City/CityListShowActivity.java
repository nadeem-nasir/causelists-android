package com.causelist.pak.causelistapp.Activity.City;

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

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.CItyListAdapter;
import com.causelist.pak.causelistapp.Modal.CityModel;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/5/2018.
 */

public class CityListShowActivity extends AppCompatActivity implements View.OnClickListener {
    APIService mApiService;
    ImageButton mAddNewCity, mGoBack, mHome;
    ProgressBar mPbCity;
    private RecyclerView.Adapter adapter;
    private RecyclerView recyclerView;
    private ArrayList<CityModel> data = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initializeData();
        makeRequest();
    }

    //getting reference in java from xml
    public void initializeData() {
        recyclerView = (RecyclerView) findViewById(R.id.rv_city_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        mPbCity = (ProgressBar) findViewById(R.id.bp_city_show);
        mAddNewCity = (ImageButton) findViewById(R.id.ib_add_new_city);
        mAddNewCity.setOnClickListener(this);
        mGoBack = (ImageButton) findViewById(R.id.ib_go_back);
        mGoBack.setOnClickListener(this);
        mGoBack.setVisibility(View.VISIBLE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
    }


    //sending request to server for getting list of city
    public void makeRequest() {
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

        mPbCity.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<CityModel[]> getCity = mApiService.getCities();
        getCity.enqueue(new Callback<CityModel[]>() {
            @Override
            public void onResponse(Call<CityModel[]> call, Response<CityModel[]> response) {
                mPbCity.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null) {
//                    Log.e("Check", response.toString());
//                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    data.addAll(Arrays.asList(response.body()));
                    adapter = new CItyListAdapter(data, getApplicationContext());
                    recyclerView.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    if (data.size() == 0) {
                        Toasts.noRecords(CityListShowActivity.this);
                    }
                } else {
//                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    //handeling errors
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(CityListShowActivity.this);
                            break;
                        case 500:
                            Toasts.serverError(CityListShowActivity.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(CityListShowActivity.this);
                            break;
                        default:
                            Toasts.defaultError(CityListShowActivity.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<CityModel[]> call, Throwable t) {
                mPbCity.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(CityListShowActivity.this);
            }
        });
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_add_new_city:
                Intent addNewCity = new Intent(getApplicationContext(), AddNewCityActivity.class);
                addNewCity.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(addNewCity);

                break;
            case R.id.ib_go_back:
                Intent goBack = new Intent(CityListShowActivity.this, MainDashboardIcon.class);
                goBack.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(goBack);
                break;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            data.clear();
            makeRequest();
        }
    }
}
