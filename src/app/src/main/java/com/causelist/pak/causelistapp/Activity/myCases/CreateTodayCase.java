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
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Fragments.CaseDetails;
import com.causelist.pak.causelistapp.Fragments.CaseEventsAndStatus;
import com.causelist.pak.causelistapp.Fragments.CasePayments;
import com.causelist.pak.causelistapp.Fragments.ClientAndClerk;
import com.causelist.pak.causelistapp.Fragments.FragClerkAndClients;
import com.causelist.pak.causelistapp.Fragments.OppositeCounsel;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;
import java.util.List;

//import android.app.Fragment;


public class CreateTodayCase extends AppCompatActivity implements FragClerkAndClients, View.OnClickListener {

    private Toolbar toolbar;
    private TabLayout tabLayout;
    private ViewPager viewPager;
    Intent intent;
    ImageButton mHome, mBack;
    LinearLayout tabStrip;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//       getSupportActionBar().hide();
        setContentView(R.layout.activity_my_today_cases);
        viewPager = (ViewPager) findViewById(R.id.viewpager);
        setupViewPager(viewPager);
        viewPager.setOffscreenPageLimit(5);
        tabLayout = (TabLayout) findViewById(R.id.tabs);
        tabLayout.setVisibility(View.GONE);
        tabLayout.setupWithViewPager(viewPager);
//disabling viewpage and tabs click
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
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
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

    private void setupViewPager(ViewPager viewPager) {
        ViewPagerAdapter adapter = new ViewPagerAdapter(getSupportFragmentManager());
        adapter.addFragment(new ClientAndClerk(), "Clients & Clerk", false);
        adapter.addFragment(new CaseDetails(), "Case Details", false);
        adapter.addFragment(new CasePayments(), "Case Payment", false);
        adapter.addFragment(new CaseEventsAndStatus(), "Case Event & Status", false);
        adapter.addFragment(new OppositeCounsel(), "Opposite Counsel", false);

        viewPager.setAdapter(adapter);
    }

    @Override
    public void sendDataBack(int clientID, int clientNameId, int clerckNameId, int DeptId, String ClientTypeName, String ClerckName, String DeptName) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        OppositeCounsel oppositeCounsel = (OppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responeSendDataBack(clientID, clientNameId, clerckNameId, DeptId, ClientTypeName, ClerckName, DeptName);


        Log.e("ClienType", "cl" + clientID);
        Log.e("clientNameId", "k" + clientNameId);
        Log.e("clerkNameId", "k" + clerckNameId);
        Log.e("clientName", "kk" + ClientTypeName);
        Log.e("clerkName", "Lk" + ClerckName);
        Log.e("Dept", "id" + DeptId);
        Log.e("Dept", "name" + DeptName);
    }

    @Override
    public void privateClient(int clientID, int clientNameId, int clerckNameId, String ClientName, String ClerckName) {

        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        OppositeCounsel oppositeCounsel = (OppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responsePrivate(clientID, clientNameId, clerckNameId, ClientName, ClerckName);
        Log.e("ClienType", "q" + clientID);
        Log.e("clientNameId", "q" + clientNameId);
        Log.e("clerkNameId", "q" + clerckNameId);
        Log.e("clientName", "q" + ClientName);
        Log.e("clerkName", "q" + ClerckName);
    }

    @Override
    public void sendCaseDetails(int courtId, String courtName, String caseName, String caseDesp, String caseProceding, String caseShelfNumber) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        OppositeCounsel oppositeCounsel = (OppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responseCaseDetails(courtId, courtName, caseName, caseDesp, caseProceding, caseShelfNumber);

        Log.e("courtId", "q" + courtId);
        Log.e("courtname", "q" + courtName);
        Log.e("caseName", "q" + caseName);
        Log.e("caseDesp", "q" + caseDesp);
        Log.e("caseProceding", "q" + caseProceding);
        Log.e("caseshelf", "q" + caseShelfNumber);

    }

    @Override
    public void sendUpdateCaseDetails(int caseId, int courtId, String courtName, String caseName, String caseDesp, String caseProceding, String caseShelfNumber) {
    }

    @Override
    public void sendCasePayment(int settleAmount, int paidAmount, int remainingAmount) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        OppositeCounsel oppositeCounsel = (OppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responseCasePayment(settleAmount, paidAmount, remainingAmount);
        Log.e("settle", "q" + settleAmount);
        Log.e("paid", "q" + paidAmount);
        Log.e("remaing", "q" + remainingAmount);
    }

    @Override
    public void sendCaseEvents(String nextDate, String preDate, String creationDate, String caseReminder, boolean caseSensitive) {
        String tag = "android:switcher:" + R.id.viewpager + ":" + 4;
        OppositeCounsel oppositeCounsel = (OppositeCounsel) getSupportFragmentManager().findFragmentByTag(tag);
        oppositeCounsel.responseCaseEvents(nextDate, preDate, creationDate, caseReminder, caseSensitive);

        Log.e("next ", "q" + nextDate);
        Log.e("previou", "q" + preDate);
        Log.e("creatiom", "q" + creationDate);
        Log.e("reminder", "q" + caseReminder);
        Log.e("sensitive", "q" + caseSensitive);
    }

    @Override
    public void sendCounselData(String counselPhone, String counsenalName) {
        Log.e("coNumber", "q" + counselPhone);
        Log.e("coName", "q" + counsenalName);
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.ib_add_new_court:
                Intent gotoAddCase = new Intent(getApplicationContext(), ShowTodayCase.class);
                startActivity(gotoAddCase);
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, ShowTodayCase.class);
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


class ViewPagerAdapter extends FragmentPagerAdapter {
    private final List<Fragment> mFragmentList = new ArrayList<>();
    private final List<String> mFragmentTitleList = new ArrayList<>();
    private final List<Boolean> mDisable = new ArrayList<>();

    public ViewPagerAdapter(FragmentManager manager) {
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

    public void addFragment(Fragment fragment, String title, boolean disable) {
        mFragmentList.add(fragment);
        mFragmentTitleList.add(title);
        mDisable.add(disable);

    }

    @Override
    public CharSequence getPageTitle(int position) {
        return mFragmentTitleList.get(position);
    }
}



