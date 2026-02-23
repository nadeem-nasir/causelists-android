package com.causelist.pak.causelistapp.Rest;

/**
 * Created by Mubashir a on 7/20/2018.
 */

import android.content.Context;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class LoginRetrofit {

  public static final String BASE_URL = "https://www.causelist.info/";
//    public static final String BASE_URL = " http://www.test.causelist.info/";
    private static Retrofit retrofit = null;

    public static Retrofit getClient(Context context) {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
