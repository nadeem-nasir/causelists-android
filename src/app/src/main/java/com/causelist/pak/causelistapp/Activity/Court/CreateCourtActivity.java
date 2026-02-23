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
import android.widget.Spinner;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.CityModel;
import com.causelist.pak.causelistapp.Modal.CreateCourt;
import com.causelist.pak.causelistapp.Modal.SpinnerPojo;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/13/2018.
 */

public class CreateCourtActivity extends AppCompatActivity implements View.OnClickListener {
    EditText mCourtName;
    ProgressBar mBPCreatingCourt;
    Button mBtnSaveCourt;
    APIService mApiService;
    String enteredCityName, selectedCityName;
    String myfail, mycreate;
    int myCityId;
    Intent intent;
    ImageButton mHome, mBack;
    AutoCompleteTextView mActCityCourtName;
    ArrayList<SpinnerPojo> countryList = new ArrayList<SpinnerPojo>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_court);
        myfail = this.getResources().getString(R.string.failed_msg);
        mycreate = this.getResources().getString(R.string.create_msg);
        initlizeData();
        makeCityRequest();
    }

    //reference from xml to java
    public void initlizeData() {
        mCourtName = (EditText) findViewById(R.id.et_court_name);
        mCourtName.setOnClickListener(this);
        mBPCreatingCourt = (ProgressBar) findViewById(R.id.bp_court_show);
        mBtnSaveCourt = (Button) findViewById(R.id.btn_save_court);
        mBtnSaveCourt.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mActCityCourtName = (AutoCompleteTextView) findViewById(R.id.act_court_city_name);
    }

    //getting text from views and validation
    public void gettingTextFromViews() {
        enteredCityName = mCourtName.getText().toString().trim();
        selectedCityName = mActCityCourtName.getText().toString().trim();
        if (mCourtName.length() == 0) {
            mCourtName.setError("Required");
        } else if (mActCityCourtName.length() == 0) {
            mActCityCourtName.setError("Required");
        } else {

            makeCourtRequest();
        }
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_court_name:
                mCourtName.setFocusableInTouchMode(true);
                break;
            case R.id.btn_save_court:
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


    //values of spinners
    public void setAdapter(ArrayList<SpinnerPojo> countryList) {
        ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(this,
                R.layout.spinner_item, countryList);
        mActCityCourtName.setThreshold(1);
        mActCityCourtName.setAdapter(adp1);
        mActCityCourtName.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof SpinnerPojo) {
                    SpinnerPojo spinnerPojo = (SpinnerPojo) item;
                    myCityId = spinnerPojo.getCityID();
                }
            }
        });


//        adp1.setDropDownViewResource(android.R.layout.simple_list_item_1);
//        mDropDownCity.setAdapter(adp1);
//        mDropDownCity.setSelected(false);
//        mDropDownCity.setSelection(0, true);
    }

    //adding new court
    public void makeCourtRequest() {
        CreateCourt myCourt = new CreateCourt();
        myCourt.setCourtId(0);
        myCourt.setCourtName(enteredCityName);
        myCourt.setCourtCityId(myCityId);
        myCourt.setLawyerId(0);
        mBPCreatingCourt.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<ResponseBody> creatingCourt = mApiService.addCourt(myCourt);
        creatingCourt.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mBPCreatingCourt.setVisibility(View.GONE);
                if (response.isSuccessful() && response.code() == 201) {
                    settingText();
                    Toasts.successToast(CreateCourtActivity.this);
                } else {
                    switch (response.code()) {
                        case 404:
                            Toasts.notFound(CreateCourtActivity.this);
                            break;
                        case 500:
                            Toasts.serverError(CreateCourtActivity.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(CreateCourtActivity.this);
                            break;
                        default:
                            Toasts.defaultError(CreateCourtActivity.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mBPCreatingCourt.setVisibility(View.GONE);
                Toasts.failureToast(CreateCourtActivity.this);
            }
        });
    }

    //name of all cities in which courts are
    public void makeCityRequest() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        mBPCreatingCourt.setVisibility(View.VISIBLE);
        Call<CityModel[]> getCity = mApiService.getCities();
        getCity.enqueue(new Callback<CityModel[]>() {
            @Override
            public void onResponse(Call<CityModel[]> call, Response<CityModel[]> response) {
                mBPCreatingCourt.setVisibility(View.GONE);
                if (response.body() != null && response.code() == 200 && response.isSuccessful()) {
                    mBPCreatingCourt.setVisibility(View.GONE);
                    for (int i = 0; i < response.body().length; i++) {
                        countryList.add(new SpinnerPojo(((CityModel) (response.body()[i])).getCityId(),
                                ((CityModel) (response.body()[i])).getCityName()));
                    }
                    setAdapter(countryList);
                }
            }

            @Override
            public void onFailure(Call<CityModel[]> call, Throwable t) {
                mBPCreatingCourt.setVisibility(View.GONE);
//                Log.e("Error", t.toString());
                Toasts.failureToast(CreateCourtActivity.this);
            }
        });
    }

    //null values on views
    public void settingText() {
        mCourtName.setText("");
        mActCityCourtName.setText("");
    }


}
