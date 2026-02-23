package com.causelist.pak.causelistapp.Activity.Dashboard;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.ImageButton;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardModel;
import com.causelist.pak.causelistapp.Adapter.AfterLoginAdapter;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by Mubashir a on 3/19/2018.
 */

public class DashboardIcon extends AppCompatActivity implements
        AfterLoginAdapter.ItemClickListener, View.OnClickListener {

    Intent intent;
    ImageButton mHome, mBack;

    int[] personImages =
            {R.mipmap.cases_day_by_day,
                    R.mipmap.latest_cases,
                    R.mipmap.sensitive_cases,
                    R.mipmap.corporate_clients,
                    R.mipmap.private_clients,
                    R.mipmap.update_payment
            };
    ArrayList<MainDashboardModel> internalDashboard = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
//        getSupportActionBar().hide();
        setContentView(R.layout.dashboard_icon);
        RecyclerView loginIcon = (RecyclerView) findViewById(R.id.rv_dashboard);
        //rv fill data
        internalDashboard.add(new MainDashboardModel(R.mipmap.cases_day_by_day));
        internalDashboard.add(new MainDashboardModel(R.mipmap.latest_cases));
        internalDashboard.add(new MainDashboardModel(R.mipmap.sensitive_cases));
        internalDashboard.add(new MainDashboardModel(R.mipmap.corporate_clients));
        internalDashboard.add(new MainDashboardModel(R.mipmap.private_clients));
        internalDashboard.add(new MainDashboardModel(R.mipmap.update_payment));

//        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rvNumbers);
        int numberOfColumns = 3;
        loginIcon.setLayoutManager(new GridLayoutManager(this, numberOfColumns));
        AfterLoginAdapter adapter = new AfterLoginAdapter(this, internalDashboard);
        adapter.setClickListener(this);
        loginIcon.setAdapter(adapter);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);

        Toolbar mToolBar = (Toolbar) findViewById(R.id.home_toolbar);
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

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override
    public void onItemClick(View view, int position) {
        switch (position + 1) {

            case 1:
                Intent gotomyCases = new Intent(getApplicationContext(), MyCases.class);
                startActivity(gotomyCases);
                break;
            case 2:
                Intent gotoLatestCases = new Intent(getApplicationContext(), LatestCases.class);
                startActivity(gotoLatestCases);
                break;
            case 3:
                Intent gotoSensitiveCases = new Intent(getApplicationContext(), SensitiveCases.class);
                startActivity(gotoSensitiveCases);
                break;
            case 4:
                Intent gotoCorporateClients = new Intent(getApplicationContext(), CorporateClient.class);
                startActivity(gotoCorporateClients);
                break;
            case 5:
                Intent gotoPrivateClients = new Intent(getApplicationContext(), PrivateClient.class);
                startActivity(gotoPrivateClients);
                break;
            case 6:
                Intent gotoClientPendingAmount = new Intent(getApplicationContext(), ClientWithPendingAmount.class);
                startActivity(gotoClientPendingAmount);
                break;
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
        }
    }
}