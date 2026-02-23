package com.causelist.pak.causelistapp.Activity.ExtraStuff;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;

import com.causelist.pak.causelistapp.R;
import com.google.firebase.messaging.FirebaseMessaging;

/**
 * Created by mubas on 1/1/2018.
 */

public class Test extends AppCompatActivity{


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_add_court);
        FirebaseMessaging.getInstance().subscribeToTopic("ANDROID_NEWS");



    }
}
