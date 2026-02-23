package com.causelist.pak.causelistapp.Activity.Dashboard;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.DayData;
import com.causelist.pak.causelistapp.Adapter.ShowTodayCaseADB;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

import retrofit2.Callback;
import retrofit2.Response;


public class ThreeAfterTomorow extends Fragment {
    APIService mApiService;
    RecyclerView mTodayCase;
    View mhidedLayout;
    ArrayList<TodayCase1> myTodayCaseList = new ArrayList<TodayCase1>();
    ProgressBar mLoadingThreeCase;
    TextView mNoRecord;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_clerck_list_name, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        mTodayCase = (RecyclerView) getView().findViewById(R.id.rv_clerck_list);
        mTodayCase.setLayoutManager(new LinearLayoutManager(getContext()));
        mTodayCase.setItemAnimator(new DefaultItemAnimator());
        RelativeLayout mNewClerck = (RelativeLayout) getView().findViewById(R.id.clerck_names);
        mNewClerck.setVisibility(View.GONE);
        mLoadingThreeCase = (ProgressBar) getView().findViewById(R.id.bp_clerck_show);
        mhidedLayout = (View) getView().findViewById(R.id.hide_in_today_case);
        mhidedLayout.setVisibility(View.GONE);
        mNoRecord = (TextView) getView().findViewById(R.id.tv_hint);
        makeThreeCase();
    }

    //names of case after 3days and showing them rv
    public void makeThreeCase() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Calendar calendar = Calendar.getInstance();
//getting current date
        calendar.add(Calendar.DAY_OF_YEAR, 3);
        Date Today = calendar.getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = simpleDateFormat.format(Today);
        mLoadingThreeCase.setVisibility(View.VISIBLE);
        retrofit2.Call<TodayCase1[]> myTodayCases = mApiService.myTodayCase(formattedDate);
        myTodayCases.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(retrofit2.Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
                mLoadingThreeCase.setVisibility(View.GONE);
                if (response.code() == 200) {
                    myTodayCaseList.addAll(Arrays.asList(response.body()));
                    ClickListener listener = new ClickListener() {
                        @Override
                        public void ItemClick(int position, int id) {
                            Toasts.toast(getContext(), "" + position + id);
                        }
                    };
                    ShowTodayCaseADB myadb=new ShowTodayCaseADB(myTodayCaseList,getContext(),listener);
                    mTodayCase.setAdapter(myadb);
                    myadb.notifyDataSetChanged();
                    if (myTodayCaseList.size() == 0) {
                        mNoRecord.setVisibility(View.VISIBLE);
                    }
                } else {
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(getContext());
                            break;
                        case 500:
                            Toasts.serverError(getContext());
                            break;
                        case 401:
                            Toasts.unAuthorized(getContext());
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
            }

            @Override
            public void onFailure(retrofit2.Call<TodayCase1[]> call, Throwable t) {
                Toasts.failureToast(getContext());
                mLoadingThreeCase.setVisibility(View.GONE);


            }
        });

    }
}