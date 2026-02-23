package com.causelist.pak.causelistapp.Activity.City;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.AddCity;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by mubas on 1/5/2018.
 */

public class AddNewCityActivity extends AppCompatActivity implements View.OnClickListener {
    APIService mApiService;
    Button mSaveCity;
    EditText mCityName, mCitySortId;
    ProgressBar mAddingNewCity;
    String cityName, citySortId;
    ImageButton mBack, mHome;
    Intent intent;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_city);
        intializeData();


    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.btn_city_save:
                getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                gettingTextFromViews();
                break;
            case R.id.et_city_name:
                mCityName.setFocusableInTouchMode(true);
                break;
            case R.id.ib_go_back:
                intent = new Intent(AddNewCityActivity.this, CityListShowActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);

                break;
            case R.id.ib_go_home:
                intent = new Intent(AddNewCityActivity.this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }

    }

    //getting text from view and send in the request
    public void gettingTextFromViews() {
        cityName = mCityName.getText().toString().trim();
        if (cityName.length() == 0) {
            mAddingNewCity.setVisibility(View.GONE);
            mCityName.setError(" Required");
        } else {
            makeRequestNewCity();
        }
    }


    //getting reference in java from xml

    public void intializeData() {
        mCityName = (EditText) findViewById(R.id.et_city_name);
        mCityName.setOnClickListener(this);
        mAddingNewCity = (ProgressBar) findViewById(R.id.bp_adding_new_city);
        mSaveCity = (Button) findViewById(R.id.btn_city_save);
        mSaveCity.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
    }

    public void makeRequestNewCity() {

        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mAddingNewCity.setVisibility(View.VISIBLE);
        AddCity addCity = new AddCity();
        addCity.setCityName(cityName);
//        addCity.getCitySortId(Integer.parseInt(citySortId));


        Call<ResponseBody> newCity = mApiService.addNewCity(addCity);
        newCity.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mAddingNewCity.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.isSuccessful() && response.code() == 201) {
                    mAddingNewCity.setVisibility(View.GONE);
                    settingText();
                    Toasts.successToast(AddNewCityActivity.this);
                } else {
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(AddNewCityActivity.this);
                            break;
                        case 500:
                            Toasts.serverError(AddNewCityActivity.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(AddNewCityActivity.this);
                            break;
                        default:
                            Toasts.defaultError(AddNewCityActivity.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mAddingNewCity.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(AddNewCityActivity.this);
            }
        });
    }


    //setting null text after on view after successful request
    public void settingText() {
        mCityName.setText("");
    }
}
