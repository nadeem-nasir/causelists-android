package com.causelist.pak.causelistapp.Activity.Organization;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ListofOrg;
import com.causelist.pak.causelistapp.Modal.CreateOrgMod;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 3/17/2018.
 */

public class OrganizationList extends AppCompatActivity implements View.OnClickListener {

    ImageButton mgotoCreateOrg;
    ProgressBar mpbLoadingList;
    RecyclerView mListOfOrg;
    TextView mOrgText;
    ListofOrg adapter;
    int count = 0;

    private ArrayList<CreateOrgMod> data = new ArrayList<>();

    APIService mApiService;
    SharedPreferences clerckpref;
    String Token;
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clerck_list_name);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        clerckpref = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        Token = clerckpref.getString("Token", null);

        initListOrg();
        makeListOrgreq();
    }

    //references from xml to java
    private void initListOrg() {
        mgotoCreateOrg = (ImageButton) findViewById(R.id.ib_add_new_clerck);
        mgotoCreateOrg.setOnClickListener(this);
        mpbLoadingList = (ProgressBar) findViewById(R.id.bp_clerck_show);
        mListOfOrg = (RecyclerView) findViewById(R.id.rv_clerck_list);
        mListOfOrg.setLayoutManager(new LinearLayoutManager(this));
        mListOfOrg.setItemAnimator(new DefaultItemAnimator());
        mOrgText = (TextView) findViewById(R.id.tv_org_text);
        mOrgText.setText("List of organization");
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    @Override
    public void onClick(View view) {
        int position = view.getId();
        switch (position) {
            case R.id.ib_add_new_clerck:
                Intent gotoNewOrg = new Intent(OrganizationList.this, CreateOrganiztion.class);
                startActivity(gotoNewOrg);
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }

    //name of all org and showing them rv
    public void makeListOrgreq() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mpbLoadingList.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        Call<CreateOrgMod[]> getOrgName = mApiService.getOrgName();
        getOrgName.enqueue(new Callback<CreateOrgMod[]>() {
            @Override
            public void onResponse(Call<CreateOrgMod[]> call, Response<CreateOrgMod[]> response) {
//                Log.e("orgName", "" + response.code());
                mpbLoadingList.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200) {
                    mpbLoadingList.setVisibility(View.GONE);
                    adapter = new ListofOrg(data, getApplicationContext());
                    data.addAll(Arrays.asList(response.body()));
                    mListOfOrg.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    if (data.size() == 0) {
                        Toasts.noRecords(OrganizationList.this);                    }
                } else {
                    switch (response.code()) {

                        case 404:
                            Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_LONG).show();

                        case 500:
                            Toast.makeText(getApplicationContext(), "Internal server error", Toast.LENGTH_LONG).show();
                            break;
                        case 401:
                            Toast.makeText(getApplicationContext(), "Unauthorized", Toast.LENGTH_LONG).show();
                            break;
                        default:
                            Toast.makeText(getApplicationContext(), "Unknown error", Toast.LENGTH_LONG).show();
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<CreateOrgMod[]> call, Throwable t) {
                mpbLoadingList.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toast.makeText(getApplicationContext(), "Check internet connection", Toast.LENGTH_SHORT).show();

            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            data.clear();
            makeListOrgreq();

        }
    }
}
