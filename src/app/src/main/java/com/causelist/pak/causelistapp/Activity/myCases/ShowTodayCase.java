package com.causelist.pak.causelistapp.Activity.myCases;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ShowTodayCaseADB;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ShowTodayCase extends AppCompatActivity implements View.OnClickListener, ClickListener {
    APIService mApiService;
    ImageButton mAddCassse;
    private RecyclerView.Adapter myadapter;
    private RecyclerView mlistofTodayCasses;
    private ArrayList<TodayCase1> TodayCaseData = new ArrayList<>();
    ProgressBar mLoadingTodayCase, mSecond;
    TextView mNameofTodayCases;
    LinearLayoutManager mLayoutManager = new LinearLayoutManager(this);
    //scrolling
    private boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems, totalPages, currentPage = 10, pageNumber = 1;
    Intent intent;
    ImageButton mHome, mBack;
    EditText mSearch;
    Button mBtnSearch, mCancelSearch;
    String userSearch = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_today_cases);
        //disabling the background activity
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initTodayCase();

    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    //reference from xml to java
    public void initTodayCase() {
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
        mCancelSearch = (Button) findViewById(R.id.btn_cancel_search);
        mCancelSearch.setOnClickListener(this);
        mCancelSearch.setVisibility(View.GONE);
        mBtnSearch = (Button) findViewById(R.id.btn_search_case);
        mBtnSearch.setOnClickListener(this);
        mSearch = (EditText) findViewById(R.id.et_search_case);
        mSearch.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mNameofTodayCases = (TextView) findViewById(R.id.tv_court_name);
        mNameofTodayCases.setText("All Cases");
        mLoadingTodayCase = (ProgressBar) findViewById(R.id.bp_court_show);
        mSecond = (ProgressBar) findViewById(R.id.bp_city_show_second);
        mlistofTodayCasses = (RecyclerView) findViewById(R.id.rv_court_list);
        mlistofTodayCasses.setLayoutManager(mLayoutManager);
        mlistofTodayCasses.setItemAnimator(new DefaultItemAnimator());
        mAddCassse = (ImageButton) findViewById(R.id.ib_add_new_court);
        mAddCassse.setOnClickListener(this);
        makeTodayCaseRequest(mLoadingTodayCase, userSearch);
        //creating a pagination
        mlistofTodayCasses.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
                    isScrolling = true;
                }
            }

            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                currentItems = mLayoutManager.getChildCount();
                totalItems = mLayoutManager.getItemCount();
                scrolledOutItems = mLayoutManager.findFirstVisibleItemPosition();

                if (totalPages == totalItems) {
                    isScrolling = false;
                } else {
                    if (isScrolling && (currentItems + scrolledOutItems == totalItems)) {
                        isScrolling = false;
                        mSecond.setVisibility(View.GONE);
                        makeTodayCaseRequest(mSecond, userSearch);
                    }
                }
            }
        });
        mSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (mSearch.length() != 0) {
                    mCancelSearch.setVisibility(View.VISIBLE);
                } else {
                    mCancelSearch.setVisibility(View.GONE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        mSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    userSearch = mSearch.getText().toString().trim();
                    if (userSearch.length() > 0) {
                        pageNumber = 1;
                        totalPages = 0;
                        TodayCaseData.clear();
                        makeTodayCaseRequest(mLoadingTodayCase, userSearch);
                    } else {
                        pageNumber = 1;
                        totalPages = 0;
                        TodayCaseData.clear();
                        makeTodayCaseRequest(mLoadingTodayCase, userSearch);
                    }
                    return true;
                }
                return false;
            }
        });


    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.ib_add_new_court:
                Intent gotoAddCase = new Intent(getApplicationContext(), CreateTodayCase.class);
                startActivity(gotoAddCase);
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.et_search_case:
                mSearch.setFocusableInTouchMode(true);
                break;
            case R.id.btn_search_case:
                userSearch = mSearch.getText().toString().trim();
                if (userSearch.length() > 0) {
                    pageNumber = 1;
                    TodayCaseData.clear();
                    makeTodayCaseRequest(mLoadingTodayCase, userSearch);
                } else {
                    pageNumber = 1;
                    TodayCaseData.clear();
                    makeTodayCaseRequest(mLoadingTodayCase, userSearch);
                }
                break;
            case R.id.btn_cancel_search:
                mSearch.setText("");
                break;

        }
    }

    //name of all cases and showing them on rv
    public void makeTodayCaseRequest(final View view, String search) {
        view.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<TodayCase1[]> allTodayCases = mApiService.todayCasesList(pageNumber, currentPage, search);
        allTodayCases.enqueue(new Callback<TodayCase1[]>() {
            @Override
            public void onResponse(Call<TodayCase1[]> call, Response<TodayCase1[]> response) {
                view.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null) {
                    mSearch.setText("");
                    myadapter = new ShowTodayCaseADB(TodayCaseData, getApplicationContext(), ShowTodayCase.this);
                    TodayCaseData.addAll(Arrays.asList(response.body()));
                    mlistofTodayCasses.setAdapter(myadapter);
                    myadapter.notifyDataSetChanged();
                    for (int i = 0; i < TodayCaseData.size(); i++) {
                        totalPages = TodayCaseData.get(i).getTotalCount();
                    }
                    pageNumber++;
                    if (TodayCaseData.size() == 0) {
                        Toasts.noRecords(ShowTodayCase.this);
                    }
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(ShowTodayCase.this);
                            break;
                        case 500:
                            Toasts.serverError(ShowTodayCase.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowTodayCase.this);
                            break;
                        default:
                            Toasts.defaultError(ShowTodayCase.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<TodayCase1[]> call, Throwable t) {
                Log.e("this is filed", t.toString());
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                view.setVisibility(View.GONE);
                Toast.makeText(getApplicationContext(), "Check internet connection", Toast.LENGTH_LONG).show();
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (myadapter != null) {
            pageNumber = 1;
            TodayCaseData.clear();
            makeTodayCaseRequest(mLoadingTodayCase, userSearch);
        }
    }

    @Override
    public void ItemClick(final int position, int id) {

        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<Void> deletingCase = mApiService.deleteTodayCase(id);
        mLoadingTodayCase.setVisibility(View.VISIBLE);
        deletingCase.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mLoadingTodayCase.setVisibility(View.GONE);
                if (response.code() == 204 || response.code() == 404) {
                    TodayCaseData.remove(position);
                    myadapter.notifyItemRemoved(position);
                    myadapter.notifyDataSetChanged();
                    totalPages--;
                    Toast.makeText(ShowTodayCase.this, "Deleted successfully", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ShowTodayCase.this, "Something went wrong", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mLoadingTodayCase.setVisibility(View.GONE);
                Toast.makeText(ShowTodayCase.this, "Check internet connection " + t.toString(), Toast.LENGTH_LONG).show();

            }
        });
    }
}