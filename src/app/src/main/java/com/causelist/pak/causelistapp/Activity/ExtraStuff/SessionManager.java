package com.causelist.pak.causelistapp.Activity.ExtraStuff;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import com.causelist.pak.causelistapp.Activity.LoginStuff.LoginActivity;

import java.util.HashMap;

/**
 * Created by mubas on 12/29/2017.
 */

public class SessionManager {

    // Shared Preferences
    SharedPreferences pref;

    // Editor for Shared preferences
    SharedPreferences.Editor editor;

    // Context
    Context _context;

    // Shared pref mode
    int PRIVATE_MODE = 0;

    // Sharedpref file name
    private static final String PREF_NAME = "UserCredentials";

    // All Shared Preferences Keys
    private static final String IS_LOGIN = "IsLoggedIn";

    // User password (make variable public to access from outside)
    public static final String KEY_PASSWORD = "password";



    // Email address (make variable public to access from outside)
    public static final String KEY_EMAIL = "email";


    public static final String KEY_ACCESS_TOKEN = "access_token";

    // Constructor
    public SessionManager(Context context){
        this._context = context;
        pref = _context.getSharedPreferences(PREF_NAME, PRIVATE_MODE);
        editor = pref.edit();
    }

    /**
     * Create login session
     * */
    public void createLoginSession(String email, String password,String accessToken){
        // Storing login value as TRUE
        editor.putBoolean(IS_LOGIN, true);

        // Storing email in pref
        editor.putString(KEY_EMAIL, email);

        // Storing email in pref
        editor.putString(KEY_PASSWORD, password);
        //Storing token to pref
        editor.putString(KEY_ACCESS_TOKEN,accessToken);

        // commit changes
        editor.apply();
    }
    public String getSeesionValue( String KEY_ACCESS_TOKEN){
        SharedPreferences preferences= PreferenceManager.getDefaultSharedPreferences(_context);
       String token= preferences.getString(KEY_ACCESS_TOKEN,"");
        return token;
    }

    /**
     * Check login method wil check user login status
     * If false it will redirect user to login page
     * Else won't do anything
     * */
    public void checkLogin(){
        // Check login status
        if(!this.isLoggedIn()){
            // user is not logged in redirect him to LoginRetrofit Activity
            Intent i = new Intent(_context, LoginActivity.class);
            // Closing all the Activities
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            // Add new Flag to start new Activity
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            // Staring LoginRetrofit Activity
            _context.startActivity(i);
        }

    }



    /**
     * Get stored session data
     * */
    public HashMap<String, String> getUserDetails(){
        HashMap<String, String> user = new HashMap<String, String>();
        // user name
        user.put(KEY_PASSWORD, pref.getString(KEY_PASSWORD, null));

        // user email id
        user.put(KEY_EMAIL, pref.getString(KEY_EMAIL, null));

        // return user
        return user;
    }

    /**
     * Clear session details
     * */
    public void logoutUser(){
        // Clearing all data from Shared Preferences
        editor.clear();
        editor.commit();

        // After logout redirect user to Loing Activity
        Intent i = new Intent(_context, LoginActivity.class);
        // Closing all the Activities
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        // Add new Flag to start new Activity
        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        // Staring LoginRetrofit Activity
        _context.startActivity(i);
    }

    /**
     * Quick check for login
     * **/
    // Get LoginRetrofit State
    public boolean isLoggedIn(){
        return pref.getBoolean(IS_LOGIN, false);
    }
}


