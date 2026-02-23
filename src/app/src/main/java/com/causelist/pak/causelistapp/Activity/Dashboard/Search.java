package com.causelist.pak.causelistapp.Activity.Dashboard;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.design.widget.TextInputLayout;
import android.support.v4.app.Fragment;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.DashboardTodayAdb;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Callback;
import retrofit2.Response;


public class Search extends Fragment implements View.OnClickListener {
    APIService mApiService;
    ProgressBar mLoadingTomorrow;
    RecyclerView mTodayCase;
    View mhidedLayout;
    EditText mSearchDate;
    String mEditText;
    ArrayList<TodayCase1> myTodayCaseList = new ArrayList<>();
    TextView mNoRecord;
    TextInputLayout mDashSearch;

    public Search() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_clerck_list_name, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        mDashSearch = (TextInputLayout) getView().findViewById(R.id.ti_dash_search);
        mDashSearch.setVisibility(View.VISIBLE);
        mTodayCase = (RecyclerView) getView().findViewById(R.id.rv_clerck_list);
        mTodayCase.setLayoutManager(new LinearLayoutManager(getContext()));
        mTodayCase.setItemAnimator(new DefaultItemAnimator());
        mLoadingTomorrow = (ProgressBar) getView().findViewById(R.id.bp_clerck_show);
        RelativeLayout mNewClerck = (RelativeLayout) getView().findViewById(R.id.clerck_names);
        mNewClerck.setVisibility(View.GONE);
        mhidedLayout = (View) getView().findViewById(R.id.hide_in_today_case);
        mhidedLayout.setVisibility(View.GONE);
        mSearchDate = (EditText) getView().findViewById(R.id.et_search_date);
        mSearchDate.setVisibility(View.VISIBLE);
        mSearchDate.setOnClickListener(this);
        mNoRecord = (TextView) getView().findViewById(R.id.tv_hint);
    }

    @Override
    public void onClick(View view) {
        int position = view.getId();
        switch (position) {
            case R.id.et_search_date:
//showing calender on click


                final java.util.Calendar calendar1 = java.util.Calendar.getInstance();
                int yy1 = calendar1.get(java.util.Calendar.YEAR);
                int mm1 = calendar1.get(java.util.Calendar.MONTH);
                int dd1 = calendar1.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker1 = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mSearchDate.setText(date);
                        mEditText = mSearchDate.getText().toString();
                        if (mEditText.equals("")) {
                        } else {
                            makeSearchReq();
                        }
                    }
                }, yy1, mm1, dd1);
                datePicker1.show();
                break;


//                final java.util.Calendar calendar2 = java.util.Calendar.getInstance();
//                int yy2 = calendar2.get(java.util.Calendar.YEAR);
//                int mm2 = calendar2.get(java.util.Calendar.MONTH);
//                int dd2 = calendar2.get(java.util.Calendar.DAY_OF_MONTH);
//                DatePickerDialog datePicker2 = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
//                    @Override
//                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
//                        String date = String.valueOf(year) + "/" + String.valueOf(monthOfYear)
//                                + "/" + String.valueOf(dayOfMonth);
//                        mSearchDate.setText(date);
//                        mEditText = mSearchDate.getText().toString();
//                        if (mEditText.equals("")) {
//                        } else {
//                            makeSearchReq();
//                        }
//                    }
//                }, yy2, mm2, dd2);
//                datePicker2.show();
//                break;
        }
    }

    //searching cases date wise and showing them on rv
    public void makeSearchReq() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        mLoadingTomorrow.setVisibility(View.VISIBLE);
        final retrofit2.Call<TodayCase1[]> myTodayCases = mApiService.searchToday(mEditText);
        myTodayCases.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(retrofit2.Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
                mLoadingTomorrow.setVisibility(View.GONE);

                if (response.code() == 200) {
                    myTodayCaseList.clear();
                    myTodayCaseList.addAll(Arrays.asList(response.body()));
                    DashboardTodayAdb myadb = new DashboardTodayAdb(myTodayCaseList);
                    mTodayCase.setAdapter(myadb);
                    myadb.notifyDataSetChanged();
                    mSearchDate.setText("");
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
                mLoadingTomorrow.setVisibility(View.GONE);
            }
        });

    }
}
