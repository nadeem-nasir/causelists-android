package com.causelist.pak.causelistapp.Activity.City;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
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
 * Created by mubas on 1/10/2018.
 */

public class UpdateCityNameActivity extends AppCompatActivity implements View.OnClickListener {

    EditText mUpdateCityName, mUpdateCitySortId;
    ProgressBar mUpdatingCity;
    Button mBtnUpdate;
    APIService mApiService;
    String UpdateCityName, UpdateCitySortid, Token, accessToken, name, convertedSortID;
    final String failedMsg = "Check internet connection";
    final String successMsg = "Updated successfully";
    int SortID, sortID, cityId;
    ImageButton mHome, mBack;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_city);
        accessToken = getIntent().getStringExtra("Token");
        name = getIntent().getStringExtra("Name");
        SortID = getIntent().getIntExtra("SortId", 0);
        convertedSortID = String.valueOf(SortID);
        cityId = getIntent().getIntExtra("CityID", 0);
        intilizeData();
        init();
    }


    //setting values from adapter to its viewa
    public void init() {
        if (name != null) {
            mUpdateCityName.setText(name);
        }
        if (convertedSortID.length() != 0) {
            mUpdateCitySortId.setText(convertedSortID);
        }
    }

    public void intilizeData() {
        mUpdateCityName = (EditText) findViewById(R.id.et_update_city);
        mUpdateCityName.setOnClickListener(this);
        mUpdatingCity = (ProgressBar) findViewById(R.id.bp_update_city);
        mBtnUpdate = (Button) findViewById(R.id.btn_update_city_save);
        mBtnUpdate.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int position = view.getId();
        switch (position) {
            case R.id.btn_update_city_save:
                viewGetText();
                break;
            case R.id.et_update_city:
                mUpdateCityName.setFocusableInTouchMode(true);
                break;
            case R.id.ib_go_back:
                intent = new Intent(UpdateCityNameActivity.this, CityListShowActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
//                finish();
                break;
            case R.id.ib_go_home:
                intent = new Intent(UpdateCityNameActivity.this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
//                finish();
                break;
        }
    }

    //getting text from view and implementing validation
    public void viewGetText() {
        UpdateCityName = mUpdateCityName.getText().toString().trim();
        if (UpdateCityName.length() == 0) {
            mUpdateCityName.setError("Required");
            mUpdateCityName.requestFocus();
        }  else {
            sortID = Integer.parseInt(UpdateCitySortid);
            makeUpdateCityRequest();
        }
    }

    //request for updating city
    public void makeUpdateCityRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        AddCity updateCityModel = new AddCity();
        updateCityModel.setCityName(UpdateCityName);
        updateCityModel.setCitySortId(sortID);
        updateCityModel.setCityId(cityId);
        mUpdatingCity.setVisibility(View.VISIBLE);
        Call<ResponseBody> updateCities = mApiService.updateCity(updateCityModel);
        updateCities.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mUpdatingCity.setVisibility(View.GONE);
                if (response.isSuccessful() && response.code() == 200) {
                    mUpdateCityName.setText("");
                    Toasts.updateToast(UpdateCityNameActivity.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(UpdateCityNameActivity.this);
                            break;
                        case 500:
                            Toasts.serverError(UpdateCityNameActivity.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UpdateCityNameActivity.this);
                            break;
                        default:
                            Toasts.defaultError(UpdateCityNameActivity.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mUpdatingCity.setVisibility(View.GONE);
                Toasts.failureToast(UpdateCityNameActivity.this);
            }
        });
    }
}
