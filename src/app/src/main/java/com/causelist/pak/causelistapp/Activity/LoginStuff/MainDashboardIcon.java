package com.causelist.pak.causelistapp.Activity.LoginStuff;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.Base64;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.City.CityListShowActivity;
import com.causelist.pak.causelistapp.Activity.Clerk.ShowClerckList;
import com.causelist.pak.causelistapp.Activity.Clients.ShowClientList;
import com.causelist.pak.causelistapp.Activity.Court.ShowCourtList;
import com.causelist.pak.causelistapp.Activity.Dashboard.DashboardIcon;
import com.causelist.pak.causelistapp.Activity.LawyersProfile.ShowProfile;
import com.causelist.pak.causelistapp.Activity.Organization.OrganizationList;
import com.causelist.pak.causelistapp.Activity.PublicDashBoard.LawyerSearch;
import com.causelist.pak.causelistapp.Activity.PublicDashBoard.PublicSearch;
import com.causelist.pak.causelistapp.Activity.Todo.ShowTodoList;
import com.causelist.pak.causelistapp.Activity.decideCases.DecidedCases;
import com.causelist.pak.causelistapp.Activity.myCases.ShowTodayCase;
import com.causelist.pak.causelistapp.Activity.myCases.TransforCourt;
import com.causelist.pak.causelistapp.Activity.myCases.UpdateClientPendingAmount;
import com.causelist.pak.causelistapp.Activity.pendingCases.PendingCases;
import com.causelist.pak.causelistapp.Activity.todayCase.TodayCases;
import com.causelist.pak.causelistapp.Adapter.AfterLoginAdapter;
import com.causelist.pak.causelistapp.Modal.DeviceId;
import com.causelist.pak.causelistapp.Modal.LawyerProfile11;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;
import com.google.firebase.analytics.FirebaseAnalytics;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 12/2/2017.
 */

public class MainDashboardIcon extends AppCompatActivity implements AfterLoginAdapter.ItemClickListener, NavigationView.OnNavigationItemSelectedListener {
    String currentFullUserName, currentUserName, currentUserEmail, currentUserExpiryDateTime;
    int currentUserId;
    Boolean isCurrentUserExpiry, isCurrentUserCorporateClient,
            isCurrentUserLawyersOrClerk, isDisplayPurchaseMessage, isAdmin;
    private String android_id;
    public static final String MyPREFERENCES = "MyPrefs";
    public static SharedPreferences sharedPreferences = null;
    private FirebaseAnalytics firebaseAnalytics;
    String AppId;
    private static final int PERMISSIONS_REQUEST_READ_PHONE_STATE = 999;
    TextView mLawyerName, mLawyerNumbe, mLawyerExpiryDate;
    ImageView profileImage;
    AfterLoginAdapter adapter;
    ArrayList<MainDashboardModel> dashboardImage = new ArrayList<>();
    String tmDevice = null, tmSerial = null, androidId = null;
    APIService mApiService;

    private boolean CheckCredentials;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        sharedPreferences = getSharedPreferences(MyPREFERENCES, MODE_PRIVATE);
        AppId = sharedPreferences.getString("AppId", null);
        Log.e("myAppid", "" + AppId);
        CheckCredentials = sharedPreferences.getBoolean("hasLogin", false);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_after_login);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        View headerView = navigationView.getHeaderView(0);
        mLawyerName = (TextView) headerView.findViewById(R.id.lawyer_name);
        mLawyerNumbe = (TextView) headerView.findViewById(R.id.lawyer_phone);
        mLawyerExpiryDate = (TextView) headerView.findViewById(R.id.lawyer_exp_date);
        profileImage = (ImageView) headerView.findViewById(R.id.profile_image);
        navigationView.setNavigationItemSelectedListener(this);
        makeDeviceId();
        firebaseAnalytics = FirebaseAnalytics.getInstance(this);

        //rv fill data
        dashboardImage.add(new MainDashboardModel(R.drawable.my_profile));
        dashboardImage.add(new MainDashboardModel(R.mipmap.my_cases));
        dashboardImage.add(new MainDashboardModel(R.drawable.today_cause));
        dashboardImage.add(new MainDashboardModel(R.drawable.pending_cases));
        dashboardImage.add(new MainDashboardModel(R.mipmap.search_cases));
        dashboardImage.add(new MainDashboardModel(R.mipmap.transfer_court));
        dashboardImage.add(new MainDashboardModel(R.mipmap.dashboard));
        dashboardImage.add(new MainDashboardModel(R.drawable.clients));
        dashboardImage.add(new MainDashboardModel(R.drawable.incharge));
        dashboardImage.add(new MainDashboardModel(R.mipmap.courts));
        dashboardImage.add(new MainDashboardModel(R.mipmap.cities));
        dashboardImage.add(new MainDashboardModel(R.mipmap.update_payment));
        dashboardImage.add(new MainDashboardModel(R.mipmap.organization));
        dashboardImage.add(new MainDashboardModel(R.drawable.todo_list));
        dashboardImage.add(new MainDashboardModel(R.drawable.logout));


        //intilizing views
        RecyclerView loginIcon = (RecyclerView) findViewById(R.id.rv_after_login);
        int numberOfColumns = 3;
        loginIcon.setLayoutManager(new GridLayoutManager(this, numberOfColumns));
        adapter = new AfterLoginAdapter(this, dashboardImage);
        adapter.setClickListener(this);
        loginIcon.setAdapter(adapter);
        makeAccountRequest();
        makeProfilePicRequest();

    }


    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.nav_cases) {
            Intent gotoMyCases = new Intent(getApplicationContext(), ShowTodayCase.class);
            startActivity(gotoMyCases);

            // Handle the camera action
        } else if (id == R.id.nav_today_cases) {
            Intent gotoTodayCase = new Intent(getApplicationContext(), TodayCases.class);
            startActivity(gotoTodayCase);
        } else if (id == R.id.nav_search_cases) {
            Intent gotoSearch = new Intent(getApplicationContext(), LawyerSearch.class);
            startActivity(gotoSearch);
        } else if (id == R.id.nav_clients) {
            Intent gotoClients = new Intent(getApplicationContext(), ShowClientList.class);
            startActivity(gotoClients);
        } else if (id == R.id.nav_courts) {
            Intent gotoCourts = new Intent(getApplicationContext(), ShowCourtList.class);
            startActivity(gotoCourts);
        } else if (id == R.id.nav_decided_cases) {
            Intent gotoDecidedCase = new Intent(getApplicationContext(), DecidedCases.class);
            startActivity(gotoDecidedCase);
        }


        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }


    //sending device id to server
    public void makeDeviceId() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);

        DeviceId myAppId = new DeviceId();
        myAppId.setUserDeviceRegistrationId(AppId);
        Call<ResponseBody> AppId = mApiService.AppId(myAppId);
        AppId.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.code() == 201) {

                    Log.e("appid ", "" + response.code() + response.body());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

            }
        });
    }


    //checking user is lawyer, clerk or corporate client
    public void makeAccountRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<LawyerAccounts> lawyerInformation = mApiService.mylawyerAccount();
        lawyerInformation.enqueue(new Callback<LawyerAccounts>() {
            @Override
            public void onResponse(Call<LawyerAccounts> call, Response<LawyerAccounts> response) {
                if (response.code() == 200 & response.isSuccessful() && response.body() != null) {
                    currentFullUserName = response.body().getCurrentUserFullName();
                    currentUserName = response.body().getCurrentUserName();
                    currentUserEmail = response.body().getCurrentUserEmail();
                    currentUserExpiryDateTime = response.body().getCurrentUserExpiryDateTime();
                    currentUserId = response.body().getCurrentUserId();
                    isCurrentUserExpiry = response.body().getIsCurrentUserExpiry();
                    isCurrentUserCorporateClient = response.body().getIsCurrentUserCorporateClient();
                    isCurrentUserLawyersOrClerk = response.body().getIsCurrentUserLawyersOrClerk();
                    isDisplayPurchaseMessage = response.body().getIsDisplayPurchaseMessage();
                    isAdmin = response.body().getIsCurrentUserAdmin();
                    Log.e("hello", "" + isAdmin);

                    //checking lawyers or corporate
                    SharedPreferences.Editor userDetails = sharedPreferences.edit();
                    userDetails.putBoolean("isLawyer", isCurrentUserLawyersOrClerk);
                    userDetails.putBoolean("IsCorporate", isCurrentUserCorporateClient);
                    userDetails.apply();

                    if (isAdmin) {
                        dashboardImage.add(new MainDashboardModel(R.drawable.news));
                        adapter.updateAdmin(dashboardImage);
                    }
                    if (response.body().getCurrentUserExpiryDateTime() != null) {
                        mLawyerExpiryDate.setText("Account expiry date :" + response.body().getCurrentUserExpiryDateTime().substring(0, 10));
                    }
                }
            }

            @Override
            public void onFailure(Call<LawyerAccounts> call, Throwable t) {
                Log.e("isLawye", "no" + t.toString());
            }
        });
    }

    @Override
    public void onItemClick(View view, int position) {
        switch (position + 1) {

            case 1:
                Intent gotoLawyerProfile = new Intent(getApplicationContext(), ShowProfile.class);
                startActivity(gotoLawyerProfile);
                break;
            case 2:
                Intent gotoCreateToday = new Intent(MainDashboardIcon.this, ShowTodayCase.class);
                startActivity(gotoCreateToday);
                break;
            case 3:
                Intent gotoDailyCase = new Intent(MainDashboardIcon.this, TodayCases.class);
                startActivity(gotoDailyCase);
                break;
            case 4:
                Intent gotoCreateClerck = new Intent(MainDashboardIcon.this, PendingCases.class);
                startActivity(gotoCreateClerck);
                break;
            case 5:
                Intent gotoCreateClient = new Intent(MainDashboardIcon.this, LawyerSearch.class);
                startActivity(gotoCreateClient);
                break;
            case 6:
                Intent gotoCreateCourt = new Intent(MainDashboardIcon.this, TransforCourt.class);
                startActivity(gotoCreateCourt);
                break;
            case 7:
                Intent gotoTransforCourt = new Intent(MainDashboardIcon.this, DashboardIcon.class);
                startActivity(gotoTransforCourt);
                break;
            case 8:
                Intent goToCity = new Intent(getApplicationContext(), ShowClientList.class);
                startActivity(goToCity);
                break;

            case 9:
                Intent gotoUpdatePayment = new Intent(MainDashboardIcon.this, ShowClerckList.class);
                startActivity(gotoUpdatePayment);
                break;
            case 10:
                Intent gotoSearch = new Intent(MainDashboardIcon.this, ShowCourtList.class);
                startActivity(gotoSearch);
                break;
            case 11:
                Intent gotoCreateOrg = new Intent(MainDashboardIcon.this, CityListShowActivity.class);
                startActivity(gotoCreateOrg);
                break;
            case 12:
                Intent goToTdo = new Intent(getApplicationContext(), UpdateClientPendingAmount.class);
                startActivity(goToTdo);
                break;
            case 13:
                Intent gotoDashBoard = new Intent(MainDashboardIcon.this, OrganizationList.class);
                startActivity(gotoDashBoard);
                break;
            case 14:
                Intent gotoTodo = new Intent(MainDashboardIcon.this, ShowTodoList.class);
                startActivity(gotoTodo);
                break;
            case 15:
                //logoout from the app and login screen appear

                Intent gotoLogout = new Intent(MainDashboardIcon.this, LoginActivity.class)
                        .setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                if (CheckCredentials) {
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("hasLogin", false);
                    editor.putBoolean("isLawyer", false);
                    editor.putBoolean("isCorporateClient", false);
                    editor.apply();
                }
                finish();
                gotoLogout.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                gotoLogout.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(gotoLogout);
                break;
            case 16:
                Intent gotoAdmin = new Intent(MainDashboardIcon.this, Admin.class);
                startActivity(gotoAdmin);
                break;
        }
    }

    public void makeProfilePicRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        final Call<LawyerProfile11> myProfile = mApiService.mylawyerProfile();
        myProfile.enqueue(new Callback<LawyerProfile11>() {
            @Override
            public void onResponse(Call<LawyerProfile11> call, Response<LawyerProfile11> response) {
                if (response.code() == 200 && response.body() != null) {
                    if (response.body().getLawyerName() != null) {
                        mLawyerName.setText(response.body().getLawyerName());
                    }
                    if (response.body().getLawyerEmail() != null) {
                        mLawyerNumbe.setText(String.valueOf(response.body().getLawyerEmail()));
                    }
                    if (response.body().getLawyerProfilePictureUrl() != null) {
                        String base64String = response.body().getLawyerProfilePictureUrl();
                        String base64Image = base64String.split(",")[1];
                        byte[] decodedString = Base64.decode(base64Image, Base64.DEFAULT);
                        Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
                        profileImage.setImageBitmap(decodedByte);
                    }


                }

                Log.e("profile", "this" + response.code());


            }

            @Override
            public void onFailure(Call<LawyerProfile11> call, Throwable t) {
                Log.e("profile", "this" + t.toString());
            }
        });


    }
}


