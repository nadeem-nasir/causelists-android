package com.causelist.pak.causelistapp.Activity.myCases;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Fragments.FragClerkAndClients;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.UpdateFragment.UpdateCaseDetails;
import com.causelist.pak.causelistapp.UpdateFragment.UpdateCaseEventsAndStatus;
import com.causelist.pak.causelistapp.UpdateFragment.UpdateCasePayments;
import com.causelist.pak.causelistapp.UpdateFragment.UpdateClientAndClerk;
import com.causelist.pak.causelistapp.UpdateFragment.UpdateOppositeCounsel;

import java.util.ArrayList;
import java.util.List;

//import android.app.Fragment;


public class UpdateTodayCase extends AppCompatActivity implements
        FragClerkAndClients, View.OnClickListener {

    private Toolbar toolbar;
    private TabLayout tabLayout;
    private ViewPager viewPager;
    Intent intent;
    ImageButton mHome, mBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_today_cases);
        viewPager = (ViewPager) findViewById(R.id.viewpager);
        setupViewPager(viewPager);
        viewPager.setOffscreenPageLimit(5);
        tabLayout = (TabLayout) findViewById(R.id.tabs);
        tabLayout.setVisibility(View.GONE);
        tabLayout.setupWithViewPager(viewPager);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        viewPager.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
        LinearLayout tabStrip = ((LinearLayout) tabLayout.getChildAt(0));
        for (int i = 0; i < tabStrip.getChildCount(); i++) {
            tabStrip.getChildAt(i).setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    return true;
                }
            });
        }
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


    private void setupViewPager(ViewPager viewPager) {
        ViewPagerAdapter1 adapter = new ViewPagerAdapter1(getSupportFragmentManager());
        adapter.addFragment(new UpdateClientAndClerk(), "Clients & Clerk");
        adapter.addFragment(new UpdateCaseDetails(), "Case Details");
        adapter.addFragment(new UpdateCasePayments(), "Case Payment");
        adapter.addFragment(new UpdateCaseEventsAndStatus(), "Case Event & Status");
        adapter.addFragment(new UpdateOppositeCounsel(), "Opposite Counsel");
        viewPager.setAdapter(adapter);
    }


    @Override
    public void sendDataBack(int clientID, int clientNameId, int clerckNameId, int DeptId, String ClientTypeName, String ClerckName, String DeptName) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        UpdateOppositeCounsel oppositeCounsel = (UpdateOppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responeSendDataBack(clientID, clientNameId, clerckNameId, DeptId, ClientTypeName, ClerckName, DeptName);

//        Log.e("ClienType", "" + clientID);
//        Log.e("clientNameId", "" + clientNameId);
//        Log.e("clerkNameId", "" + clerckNameId);
//        Log.e("clientName", ClientTypeName);
//        Log.e("clerkName", ClerckName);
//        Log.e("DeptId", "" + DeptId);
//        Log.e("DeptName", DeptName);
    }

    @Override
    public void privateClient(int clientID, int clientNameId, int clerckNameId, String ClientName, String ClerckName) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        UpdateOppositeCounsel oppositeCounsel = (UpdateOppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responsePrivate(clientID, clientNameId, clerckNameId, ClientName, ClerckName);
    }

    @Override
    public void sendCaseDetails(int courtId, String courtName, String caseName, String caseDesp, String caseProceding, String caseShelfNumber) {
//        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
//        UpdateOppositeCounsel oppositeCounsel = (UpdateOppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
//        oppositeCounsel.responseCaseDetails(courtId, courtName, caseName, caseDesp, caseProceding, caseShelfNumber);

//        Log.e("courtId", "" + courtId);
//        Log.e("caseName", "" + caseName);
//        Log.e("caseDesp", "" + caseDesp);
//        Log.e("caseProceding", "" + caseProceding);
//        Log.e("caseshelf", "" + caseShelfNumber);
    }

    @Override
    public void sendUpdateCaseDetails(int caseId, int courtId, String courtName, String caseName, String caseDesp, String caseProceding, String caseShelfNumber) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        UpdateOppositeCounsel oppositeCounsel = (UpdateOppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.sendUpdateCaseDetails(caseId, courtId, courtName, caseName, caseDesp, caseProceding, caseShelfNumber);
    }

    @Override
    public void sendCasePayment(int settleAmount, int paidAmount, int remainingAmount) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        UpdateOppositeCounsel oppositeCounsel = (UpdateOppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responseCasePayment(settleAmount, paidAmount, remainingAmount);
//
//        Log.e("settle", "" + settleAmount);
//        Log.e("paid", "" + paidAmount);
//        Log.e("remaing", "" + remainingAmount);
    }

    @Override
    public void sendCaseEvents(String nextDate, String preDate, String creationDate, String caseReminder, boolean caseSensitive) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        UpdateOppositeCounsel oppositeCounsel = (UpdateOppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responseCaseEvents(nextDate, preDate, creationDate, caseReminder, caseSensitive);

//        Log.e("next ", "" + nextDate);
//        Log.e("previou", "" + preDate);
//        Log.e("creatiom", "" + creationDate);
//        Log.e("reminder", "" + caseReminder);
//        Log.e("sensitive", "" + caseSensitive);
    }

    @Override
    public void sendCounselData(String counselPhone, String counsenalName) {
//        Log.e("coNumber", counselPhone);
//        Log.e("coName", counsenalName);
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.ib_go_home:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, ShowTodayCase.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;

        }
    }
}


class ViewPagerAdapter1 extends FragmentPagerAdapter {
    private final List<Fragment> mFragmentList = new ArrayList<>();
    private final List<String> mFragmentTitleList = new ArrayList<>();

    public ViewPagerAdapter1(FragmentManager manager) {
        super(manager);
    }

    @Override
    public Fragment getItem(int position) {
//        mFragmentList.
        return mFragmentList.get(position);
    }

    @Override
    public int getCount() {
        return mFragmentList.size();
    }

    public void addFragment(Fragment fragment, String title) {
        mFragmentList.add(fragment);
        mFragmentTitleList.add(title);
    }

    @Override
    public CharSequence getPageTitle(int position) {
        return mFragmentTitleList.get(position);
    }
}



