package com.causelist.pak.causelistapp.Activity;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdService;

/**
 * Created by Mubashir a on 5/29/2018.
 */

public class FirebaseAppId extends FirebaseInstanceIdService {
    String token;
    public static final String MyPREFERENCES = "MyPrefs";
    SharedPreferences sharedPreferences;

    @Override
    public void onTokenRefresh() {
        super.onTokenRefresh();
        token = FirebaseInstanceId.getInstance().getToken();
        sharedPreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor AppTOken = sharedPreferences.edit();
        AppTOken.putString("AppId", token);
        AppTOken.apply();
        Log.e("MyRefreshedToken", token);
    }


}
