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
import com.causelist.pak.causelistapp.Adapter.ContactListAdapter;
import com.causelist.pak.causelistapp.Modal.ContactListMod;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Mubashir a on 7/23/2018.
 */

public class ViewContacts extends AppCompatActivity implements View.OnClickListener {
    APIService mApiService;
    ImageButton mAddNewCity;
    TextView mTextView;
    ProgressBar mPbCity;
    int deptId;
    ContactListAdapter contactListAdapter;
    ArrayList<ContactListMod> data = new ArrayList<>();
    ImageButton mGoBack, mHome;
    private RecyclerView recyclerView;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        initialize();
        deptId = getIntent().getIntExtra("deptID", 0);
        makeDepartmentListRequest();
    }


    public void initialize() {

        mTextView = (TextView) findViewById(R.id.test_purpose);
        mTextView.setText("Contact List");
        recyclerView = (RecyclerView) findViewById(R.id.rv_city_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        mPbCity = (ProgressBar) findViewById(R.id.bp_city_show);
        mAddNewCity = (ImageButton) findViewById(R.id.ib_add_new_city);
        mAddNewCity.setVisibility(View.GONE);
        mGoBack = (ImageButton) findViewById(R.id.ib_go_back);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mGoBack.setOnClickListener(this);
        mHome.setOnClickListener(this);

    }

    private void makeDepartmentListRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mPbCity.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

        final retrofit2.Call<ContactListMod[]> contactList = mApiService.contactList(deptId);

        contactList.enqueue(new Callback<ContactListMod[]>() {
            @Override
            public void onResponse(retrofit2.Call<ContactListMod[]> call, Response<ContactListMod[]> response) {
                mPbCity.setVisibility(View.GONE);
                Log.e("success", "respone" + response.code());
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    data.addAll(Arrays.asList(response.body()));
                    contactListAdapter = new ContactListAdapter(data, getApplicationContext());
                    recyclerView.setAdapter(contactListAdapter);
                    contactListAdapter.notifyDataSetChanged();
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    if (data.size() == 0) {
                        Toasts.noRecords(ViewContacts.this);
                    }
                } else {
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(ViewContacts.this);
                            break;
                        case 500:
                            Toasts.serverError(ViewContacts.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ViewContacts.this);
                            break;
                        default:
                            Toasts.defaultError(ViewContacts.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(retrofit2.Call<ContactListMod[]> call, Throwable t) {
                mPbCity.setVisibility(View.GONE);
                Log.e("failure", "respone" + t.toString());
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ViewContacts.this);

            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (contactListAdapter != null) {
            data.clear();
            makeDepartmentListRequest();
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_go_back:
                intent = new Intent(this, DeptNames.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_home:
                intent = new Intent(this, ClientDashboard.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }
}
