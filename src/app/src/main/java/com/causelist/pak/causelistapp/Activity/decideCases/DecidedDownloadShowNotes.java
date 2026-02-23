package com.causelist.pak.causelistapp.Activity.decideCases;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Activity.pendingCases.PendingCases;
import com.causelist.pak.causelistapp.Adapter.DownloadNotes;
import com.causelist.pak.causelistapp.Modal.CompleteDownload;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 5/9/2018.
 */

public class DecidedDownloadShowNotes extends AppCompatActivity
        implements ActivityCompat.OnRequestPermissionsResultCallback, View.OnClickListener {
    Intent intent;
    ImageButton mHome, mBack;
    TextView DownLoadText;
    ProgressBar mProgressBar;
    RecyclerView mRecylerViewDownload;
    ImageButton mHideBtn;
    int comingCaseId;
    final static int PERMISSIONS_REQUEST_READ_PHONE_STATE = 111;
    private static final int REQUEST_WRITE_PERMISSION = 786;

    APIService mAPiService;
    public ArrayList<CompleteDownload> myDownloadedData = new ArrayList<>();
    public ArrayList<CompleteDownload> myInnerData = new ArrayList<>();


    //request fganted


    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        comingCaseId = getIntent().getIntExtra("caseID", 0);
        init();
        makeRequest();
        boolean hasPermission = (ContextCompat.checkSelfPermission(DecidedDownloadShowNotes.this,
                Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED);
        if (!hasPermission) {
            ActivityCompat.requestPermissions(DecidedDownloadShowNotes.this,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                    REQUEST_WRITE_PERMISSION);
        }


    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    //reference from xml to java
    public void init() {
        DownLoadText = (TextView) findViewById(R.id.test_purpose);
        DownLoadText.setText("Case Notes");
        mHideBtn = (ImageButton) findViewById(R.id.ib_add_new_city);
        mHideBtn.setVisibility(View.GONE);
        mProgressBar = (ProgressBar) findViewById(R.id.bp_city_show);
        mRecylerViewDownload = (RecyclerView) findViewById(R.id.rv_city_list);
        mRecylerViewDownload.setLayoutManager(new LinearLayoutManager(this));
        mRecylerViewDownload.setItemAnimator(new DefaultItemAnimator());
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);

        Toolbar mToolBar = (Toolbar) findViewById(R.id.case_city_toolbar);
        setSupportActionBar(mToolBar);
        // add back arrow to toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            final Drawable upArrow = getResources().getDrawable(R.drawable.back_arrow);
            upArrow.setColorFilter(getResources().getColor(R.color.white), PorterDuff.Mode.SRC_ATOP);
            getSupportActionBar().setHomeAsUpIndicator(upArrow);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }



    }

    //url of all notes check download notes and inner adapter
    public void makeRequest() {
        mProgressBar.setVisibility(View.VISIBLE);
        mAPiService = RetrofitClient.getClient(this).create(APIService.class);
        final Call<CompleteDownload[]> myDownload = mAPiService.dwomloadImages(comingCaseId);
        myDownload.enqueue(new Callback<CompleteDownload[]>() {
            @Override
            public void onResponse(Call<CompleteDownload[]> call, Response<CompleteDownload[]> response) {
                mProgressBar.setVisibility(View.GONE);
                if (response.code() == 200) {
                    myDownloadedData.clear();
                    myDownloadedData.addAll(Arrays.asList(response.body()));
                    DownloadNotes myNotes = new DownloadNotes(myDownloadedData, getApplicationContext());
                    mRecylerViewDownload.setAdapter(myNotes);
                    myNotes.notifyDataSetChanged();
                    if (myDownloadedData.size() == 0) {
                        Toasts.noRecords(DecidedDownloadShowNotes.this);
                    }
                }
                else{
switch (response.code()){
                    case 404:
                        Toasts.notFound(DecidedDownloadShowNotes.this);
                        break;
                    case 500:
                        Toasts.serverError(DecidedDownloadShowNotes.this);
                        break;
                    case 401:
                        Toasts.unAuthorized(DecidedDownloadShowNotes.this);
                        break;
                    default:
                        Toasts.defaultError(DecidedDownloadShowNotes.this);
                        break;
                }
            }}

            @Override
            public void onFailure(Call<CompleteDownload[]> call, Throwable t) {
                mProgressBar.setVisibility(View.GONE);
               Toasts.failureToast(DecidedDownloadShowNotes.this);

            }
        });


    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {

        switch (requestCode) {

            case REQUEST_WRITE_PERMISSION:
                if (requestCode == REQUEST_WRITE_PERMISSION && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    mRecylerViewDownload.setVisibility(View.VISIBLE);
                } else {
                    Toasts.toast(DecidedDownloadShowNotes.this, GlobalVariable.permission);
                    mRecylerViewDownload.setVisibility(View.GONE);
                }
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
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