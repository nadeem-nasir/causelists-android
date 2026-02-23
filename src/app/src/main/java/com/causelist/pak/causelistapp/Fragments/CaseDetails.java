package com.causelist.pak.causelistapp.Fragments;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.CreateCourtName;
import com.causelist.pak.causelistapp.Modal.SpinnerPojo;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class CaseDetails extends Fragment implements View.OnClickListener, AdapterView.OnItemSelectedListener {

    EditText mCaseCourtName, mCaseName, mCaseDesciption, mCaseProceding, mCaseShelfNumber;
    AutoCompleteTextView mActClientName;
    String courtName, caseName, caseDescription, caseProceding, caseShelfNumber, Token;
    Button mCaseDetails;
    private boolean onClickEnable;
    APIService mApiService;
    Spinner mCourtName;
    private ArrayList<CreateCourtName> availablecourtName = new ArrayList<>();
    ArrayList<SpinnerPojo> courtNameSpinner = new ArrayList<SpinnerPojo>();
    int courtId;
    ProgressBar mloadingCourts;
    //callback function
    FragClerkAndClients mFragCaseDetails;
    ViewPager viewPager;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_fragement_two, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        initCaseDetails();
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_case_court_name:
                mCaseCourtName.setFocusableInTouchMode(false);
                break;
            case R.id.et_case_name:
                mCaseName.setFocusableInTouchMode(true);
                break;
            case R.id.et_case_desp:
                mCaseDesciption.setFocusableInTouchMode(true);
                break;
            case R.id.et_case_proceding:
                mCaseProceding.setFocusableInTouchMode(true);
                break;
            case R.id.et_case_shelf_number:
                mCaseShelfNumber.setFocusableInTouchMode(true);
                break;
            case R.id.btn_case_details:
                initCasseDetail();
                break;
        }
    }

    //refernce from xml to java
    public void initCasseDetail() {
        courtName = mActClientName.getText().toString().trim();
        caseName = mCaseName.getText().toString().trim();
        caseDescription = mCaseDesciption.getText().toString().trim();
        caseProceding = mCaseProceding.getText().toString().trim();
        caseShelfNumber = mCaseShelfNumber.getText().toString().trim();
        if (caseName.length() == 0) {
            mCaseName.setError("Required");
            mCaseName.requestFocus();
        } else {
            viewPager.setCurrentItem(2);
            mActClientName.setText("");
            mCaseName.setText("");
            mCaseDesciption.setText("");
            mCaseProceding.setText("");
            mCaseShelfNumber.setText("");
            mFragCaseDetails.sendCaseDetails(courtId, courtName, caseName, caseDescription, caseProceding, caseShelfNumber);
            Toasts.toast(getContext(), GlobalVariable.save);
        }
    }

    public void initCaseDetails() {
        mCaseCourtName = (EditText) getView().findViewById(R.id.et_case_court_name);
        mCaseCourtName.setOnClickListener(this);
        mCaseName = (EditText) getView().findViewById(R.id.et_case_name);
        mCaseName.setOnClickListener(this);
        viewPager = (ViewPager) getActivity().findViewById(R.id.viewpager);
        mCaseProceding = (EditText) getView().findViewById(R.id.et_case_proceding);
        mCaseProceding.setOnClickListener(this);

        mCourtName = (Spinner) getView().findViewById(R.id.sp_court_name);
        mCourtName.setOnItemSelectedListener(this);

        mCaseDesciption = (EditText) getView().findViewById(R.id.et_case_desp);
        mCaseDesciption.setOnClickListener(this);

        mCaseShelfNumber = (EditText) getView().findViewById(R.id.et_case_shelf_number);
        mCaseShelfNumber.setOnClickListener(this);
        mloadingCourts = (ProgressBar) getView().findViewById(R.id.bp_case_court_show);
        mCaseDetails = (Button) getView().findViewById(R.id.btn_case_details);
        mCaseDetails.setOnClickListener(this);
        mActClientName = (AutoCompleteTextView) getView().findViewById(R.id.act_case_court_name);
        makeCourtReq();
    }

    //name of all courts and showing them on spinner
    public void makeCourtReq() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        mloadingCourts.setVisibility(View.VISIBLE);
        courtNameSpinner.clear();
        Call<CreateCourtName[]> myClerkAndClient = mApiService.getCourt(1, 1000);
        myClerkAndClient.enqueue(new Callback<CreateCourtName[]>() {
            @Override
            public void onResponse(Call<CreateCourtName[]> call, Response<CreateCourtName[]> response) {
                mloadingCourts.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    availablecourtName.addAll(Arrays.asList(response.body()));
                    for (int i = 0; i < response.body().length; i++) {
                        courtNameSpinner.add(new SpinnerPojo(((CreateCourtName) (response.body()[i])).getCourtId(),
                                ((CreateCourtName) (response.body()[i])).getCourtName()));
                    }
                    setAdapter1(courtNameSpinner);
                }
            }

            @Override
            public void onFailure(Call<CreateCourtName[]> call, Throwable t) {
                mloadingCourts.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        mCaseCourtName.clearFocus();
        mCaseCourtName.setError(null);
        SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
        courtId = spinnerPojo.getCityID();
        courtName = spinnerPojo.getCityName();
        mCaseCourtName.setText(courtName);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    //values of adapter
    private void setAdapter1(ArrayList<SpinnerPojo> courtNameSpinner) {
        ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                R.layout.spinner_item, courtNameSpinner);
        mActClientName.setThreshold(1);
        mActClientName.setAdapter(adp1);
        mActClientName.setThreshold(1);
        mActClientName.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof SpinnerPojo) {
                    SpinnerPojo spinnerPojo = (SpinnerPojo) item;
                    courtId = spinnerPojo.getCityID();
                }
            }
        });

    }

    //attaching callback interface
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            mFragCaseDetails = (FragClerkAndClients) context;

        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement FragmentOneListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mFragCaseDetails = null;
    }


}



