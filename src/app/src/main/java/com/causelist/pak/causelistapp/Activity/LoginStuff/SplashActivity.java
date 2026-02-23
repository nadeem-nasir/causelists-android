package com.causelist.pak.causelistapp.Activity.LoginStuff;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;

import com.causelist.pak.causelistapp.Activity.Corporate_Client.ClientDashboard;
import com.causelist.pak.causelistapp.Activity.PublicDashBoard.PublicDashboardIcon;
import com.causelist.pak.causelistapp.R;

public class SplashActivity extends AppCompatActivity {

    private static int SPLASH_TIME_OUT = 3000;
    public static final String MyPREFERENCES = "MyPrefs";
    public SharedPreferences sharedPreferences;
    boolean CheckCredentials, IsLawyer, IsCorporate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        sharedPreferences = getSharedPreferences(MyPREFERENCES, MODE_PRIVATE);
        CheckCredentials = sharedPreferences.getBoolean("hasLogin", false);
        IsLawyer = sharedPreferences.getBoolean("isLawyer", false);
        IsCorporate = sharedPreferences.getBoolean("isCorporateClient", false);
        setContentView(R.layout.activity_splash);
        //holding screen for 3 seconds
        new Handler().postDelayed(new Runnable() {

            @Override
            public void run() {
                if (CheckCredentials && IsLawyer) {
                    Intent skipLoginActivity = new Intent(SplashActivity.this, MainDashboardIcon.class);
                    startActivity(skipLoginActivity);
                    finish();
                    Log.e("lawyer", "" + CheckCredentials + IsLawyer);
//checking for user is login or not
                } else if (CheckCredentials && IsCorporate) {
                    Intent gotoPublic = new Intent(SplashActivity.this, ClientDashboard.class);
                    startActivity(gotoPublic);
                    finish();
                    Log.e("corporate", "" + CheckCredentials + IsCorporate);
                } else {
                    Intent gotoPublic = new Intent(SplashActivity.this, PublicDashboardIcon.class);
                    startActivity(gotoPublic);
                    finish();
                    Log.e("login", "" + "Login");
                }
// else if (!CheckCredentials && IsLawyer) {
//
//                    Intent LoginActivity = new Intent(SplashActivity.this, LoginActivity.class);
//                    startActivity(LoginActivity);
//                    finish();
//                }
            }
        }, SPLASH_TIME_OUT);
    }
}
