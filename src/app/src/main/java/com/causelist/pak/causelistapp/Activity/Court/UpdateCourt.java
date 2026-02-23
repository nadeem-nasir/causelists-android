package com.causelist.pak.causelistapp.Activity.Court;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.CityModel;
import com.causelist.pak.causelistapp.Modal.CreateCourtList;
import com.causelist.pak.causelistapp.Modal.SpinnerPojo;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/2/2018.
 */

public class UpdateCourt extends AppCompatActivity implements View.OnClickListener {
    TextView mUpdateText;
    EditText mCityName, mCourtName;

    Button mUpdateButton;
    String mCity, mCourt;
    ProgressBar mPb;
    int cityId, courtId;
    String getCityName, getCourtName;
    Intent intent;
    ImageButton mHome, mBack;
    APIService mApiService;
    AutoCompleteTextView mUpdateCityName;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_court);
        getCourtName = getIntent().getStringExtra("courtName");
        getCityName = getIntent().getStringExtra("courtCityName");
        courtId = getIntent().getIntExtra("courtId", 0);
        cityId = getIntent().getIntExtra("cityId", 0);
        initUpdateCourt();
    }

    //reference from xml to java
    public void initUpdateCourt() {
        mUpdateText = (TextView) findViewById(R.id.tv_update_court);
        mUpdateText.setText("Update Court");
        mCityName = (EditText) findViewById(R.id.et_select_court_city);
        mCityName.setOnClickListener(this);
        mCourtName = (EditText) findViewById(R.id.et_court_name);
        mCourtName.setText(getCourtName);
        mCourtName.setOnClickListener(this);
        mUpdateButton = (Button) findViewById(R.id.btn_save_court);
        mUpdateButton.setText("Update Court");
        mUpdateButton.setOnClickListener(this);
        mPb = (ProgressBar) findViewById(R.id.bp_court_show);
        makeCityRequest();
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mUpdateCityName = (AutoCompleteTextView) findViewById(R.id.act_court_city_name);
        if (getCityName != null) {
            mUpdateCityName.setText(getCityName);
        }
        if (getCourtName != null) {
            mCourtName.setText(getCourtName);
        }
    }

    public void reset() {
        mCourtName.setText("");
        mUpdateCityName.setText("");
    }

    //getting text from view and validation
    public void gettingTextFromViews() {
        mCourt = mCourtName.getText().toString().trim();
        mCity = mCityName.getText().toString().trim();
        if (mCourtName.length() == 0) {
            mCourtName.setError("Requries");
        } else if (mUpdateCityName.length() == 0) {
            mUpdateCityName.setError("Required");
        } else {
            makeUpdateReq();
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.et_select_court_city:
                mCityName.setFocusableInTouchMode(true);
                break;
            case R.id.et_court_name:
                mCourtName.setFocusableInTouchMode(true);
                break;
            case R.id.btn_save_court:
//                makeUpdateReq();
                gettingTextFromViews();
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, ShowCourtList.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_home:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }

    //updating court name
    public void makeUpdateReq() {
        CreateCourtList createCourt = new CreateCourtList();
        createCourt.setCourtName(mCourt);
        createCourt.setCourtId(courtId);
        createCourt.setCourtCityId(cityId);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<Void> updateCity = mApiService.updateCourts(createCourt);
        mPb.setVisibility(View.VISIBLE);
        updateCity.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mPb.setVisibility(View.GONE);
                if (response.code() == 200) {
                    reset();
                    Toasts.updateToast(UpdateCourt.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(UpdateCourt.this);
                            break;
                        case 500:
                            Toasts.serverError(UpdateCourt.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UpdateCourt.this);
                            break;
                        default:
                            Toasts.defaultError(UpdateCourt.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mPb.setVisibility(View.GONE);
                Toasts.failureToast(UpdateCourt.this);
            }
        });


    }

    //name of all cities and showing them spinner
    public void makeCityRequest() {

        mPb.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);

        Call<CityModel[]> getCity = mApiService.getCities();
        getCity.enqueue(new Callback<CityModel[]>() {
            @Override
            public void onResponse(Call<CityModel[]> call, Response<CityModel[]> response) {
                if (response != null && response.code() == 200 && response.isSuccessful()) {
                    mPb.setVisibility(View.GONE);
                    ArrayList<SpinnerPojo> countryList = new ArrayList<SpinnerPojo>();
                    for (int i = 0; i < response.body().length; i++) {
                        countryList.add(new SpinnerPojo(((CityModel) (response.body()[i])).getCityId(),
                                ((CityModel) (response.body()[i])).getCityName()));
                    }
                    setAdapter(countryList);
                }
            }

            @Override
            public void onFailure(Call<CityModel[]> call, Throwable t) {
                mPb.setVisibility(View.GONE);
//                Log.e("Error", t.toString());
                Toasts.failureToast(UpdateCourt.this);
            }
        });
    }

    //values of spinners
    public void setAdapter(ArrayList<SpinnerPojo> countryList) {
        ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(this,
                R.layout.spinner_item, countryList);
        mUpdateCityName.setThreshold(1);
        mUpdateCityName.setAdapter(adp1);
        mUpdateCityName.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof SpinnerPojo) {
                    SpinnerPojo spinnerPojo = (SpinnerPojo) item;
                    cityId = spinnerPojo.getCityID();
                }
            }
        });
    }
}
