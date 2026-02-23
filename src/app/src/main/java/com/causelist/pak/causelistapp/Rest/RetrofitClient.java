package com.causelist.pak.causelistapp.Rest;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.util.Log;

import com.causelist.pak.causelistapp.Modal.ResponseFromReques;
import com.google.gson.Gson;

import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by mubas on 12/24/2017.
 */

public class RetrofitClient {

              public static final String BASE_URL = "https://www.causelist.info/";
//            public static final String BASE_URL = " http://www.test.causelist.info/";
    public static Retrofit retrofit;
    static Context context;
    static String ResponseAccessToken, ResponseRefreshToken;
    public static final String MyPREFERENCES = "MyPrefs";
    public static SharedPreferences sharedPreferences = null;
    public static String myToken = null;
    public static String testToken;
    public static String sharefPreferences_refreshToken = "";


    public static Retrofit getClient(Context context) {
        sharedPreferences = context.getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
        myToken = sharedPreferences.getString("AccessToken", "null");
        sharefPreferences_refreshToken = sharedPreferences.getString("RefreshToken", "null");
        Log.e("MyAccessToken", myToken);
        Log.e("refresh", "" + sharefPreferences_refreshToken);

        //logging response
//        OkHttpClient okHttpClient=null;

//
        final OkHttpClient.Builder httpClient = new OkHttpClient.Builder();


        httpClient.connectTimeout(120, TimeUnit.SECONDS)
                .writeTimeout(120, TimeUnit.SECONDS)
                .readTimeout(120, TimeUnit.SECONDS);

        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);
        httpClient.addInterceptor(logging).build();


        httpClient.addInterceptor(new Interceptor() {
            @RequiresApi(api = Build.VERSION_CODES.KITKAT)
            @Override
            public Response intercept(Chain chain) throws IOException {

                Request intialRequest = chain.request();
                intialRequest = chain.request().newBuilder().addHeader("Authorization", myToken).build();
                Response response = chain.proceed(intialRequest);

                if (response.code() == 401) {
                    synchronized (httpClient) { //perform all 401 in sync blocks, to avoid multiply token updates
//                        response.close();

                        try {
//                            run(chain);

                            refreshToken();
//                            myToken = sharedPreferences.getString("AccessToken", "null");
//                            intialRequest = chain.request().newBuilder().addHeader("Authorization", "Bearer " + myToken).build();
//                            myToken = sharedPreferences.getString("AccessToken", "null");
//                            request = chain.request().newBuilder().addHeader("Authorization", myToken).build();
////                    Response response1 = chain.proceed(request);
//                            Log.e("afterTokenValues", myToken);
//                            Log.e("afterTokenValues", sharefPreferences_refreshToken);


                        } catch (Exception e) {
                            e.printStackTrace();
                        }
//                        Request intialRequest1 = chain.request();
//                        myToken = sharedPreferences.getString("AccessToken", "null");
//                        Request.Builder finalRequest1 = intialRequest.newBuilder().addHeader("Authorization", "Bearer " + myToken)
//                                .method(intialRequest.method(), intialRequest.body());

                        intialRequest = chain.request().newBuilder().addHeader("Authorization", "Bearer " + myToken).build();
                        Response response1 = chain.proceed(intialRequest);
                        return response1;
////                         refreshToken();  //refresh token
////                            if (code != 2) { //if refresh token failed for some reason
////                                if (code == 4) //only if response is 400, 500 might mean that token was not updated
////                                    logout(); //go to login screen
//
//
////                                return response; //if token refresh failed - show error to user
                    }
//
//
////                        Request request1 = chain.request().newBuilder().addHeader("Authorization", myToken).build();
//
//                            Request originalRequest=chain.request();
//                            request=originalRequest.newBuilder().
//                                    header("Authorization", myToken)
//                                    .method(originalRequest.method(),originalRequest.body()).build();

//                            chain.proceed(chain.request().newBuilder().addHeader("Authorization", myToken).build()); //repeat request with new token
//                    }
//
//
                }

//                Log.e("ResponseCode", "" + response);
//                Log.e("TokenValues", myToken);
//                Log.e("TokenValues", sharefPreferences_refreshToken);
//
//
//                return response;
                return response;
            }


        });


        if (retrofit == null) {
            retrofit = new Retrofit.Builder().
                    addConverterFactory(GsonConverterFactory.create()).baseUrl(BASE_URL).client(httpClient.build()).build();
        }
        return retrofit;
    }

    private static void logout() {

    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private static int refreshToken() {
        try {
            run();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    static OkHttpClient client = new OkHttpClient();


    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private static void run() throws Exception {
//        call after unauthorized
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");

        JSONObject jsonExample = new JSONObject();
        jsonExample.put("grantType", "refresh_token");
        jsonExample.put("refreshToken", sharefPreferences_refreshToken);

        RequestBody body = RequestBody.create(JSON, jsonExample.toString());

        Request request = new Request.Builder()
                .url(BASE_URL + "Account/Token")
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);


            String values = response.body().string();
            Gson gson = new Gson();
            ResponseFromReques responseFromReques = gson.fromJson(values, ResponseFromReques.class);
            ResponseRefreshToken = responseFromReques.getData().getRefresh_token();
            ResponseAccessToken = responseFromReques.getData().getAccess_token();
            Log.e("newToken", ResponseRefreshToken);
            Log.e("newToken", ResponseAccessToken);
            SharedPreferences.Editor stroingToken = sharedPreferences.edit();
            stroingToken.putString("AccessToken", ResponseAccessToken);
            stroingToken.putString("RefreshToken", ResponseRefreshToken);
            stroingToken.apply();


            myToken = sharedPreferences.getString("AccessToken", "");
            sharefPreferences_refreshToken = sharedPreferences.getString("RefreshToken", "");

            Log.e("updateMyToken", myToken);
            Log.e("updateMyToken", sharefPreferences_refreshToken);


            Log.e("UnauthorizedValues", ResponseAccessToken + " other Value " + ResponseRefreshToken);

            Log.e("ResponseCode", "000000000---=== " + response);
//                System.out.println(response.body().string());

        }
    }
}
