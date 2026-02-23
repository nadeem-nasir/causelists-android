package com.causelist.pak.causelistapp.UpdateFragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.util.Log;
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
import com.causelist.pak.causelistapp.Fragments.FragClerkAndClients;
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


public class UpdateCaseDetails extends Fragment implements View.OnClickListener, AdapterView.OnItemSelectedListener {

    EditText mUdateCaseCourtName, mUdateCaseName, mUdateCaseDesciption, mUdateCaseProceding, mUdateCaseShelfNumber;
    String courtName, caseName, caseDescription, caseProceding, caseShelfNumber, Token;
    Button mCaseDetails;
    private ArrayList<CreateCourtName> availablecourtName = new ArrayList<>();
    ArrayList<SpinnerPojo> courtNameSpinner = new ArrayList<SpinnerPojo>();
    Spinner mCourtName;
    ProgressBar mLoadingCourts;
    int courtId, incomingCaseId;
    String incomingCourtName, incomingCaseName, incomingCaseDesp, incomingCaseProceding, incomingShelfnumber;
    APIService mAPiService;
    AutoCompleteTextView mUpdateCourtName;
    //callback
    private FragClerkAndClients fragClerkAndClients;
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

    //null text on views
    public void resetText() {
        mUpdateCourtName.setText("");
        mUdateCaseName.setText("");
        mUdateCaseDesciption.setText("");
        mUdateCaseProceding.setText("");
        mUdateCaseShelfNumber.setText("");

    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
//reference from xml to java
        incomingCourtName = getActivity().getIntent().getExtras().getString("courtName");
        courtId = getActivity().getIntent().getExtras().getInt("courtId");

        mLoadingCourts = (ProgressBar) getView().findViewById(R.id.bp_case_court_show);
        mUdateCaseCourtName = (EditText) getView().findViewById(R.id.et_case_court_name);
        mUdateCaseCourtName.setOnClickListener(this);
        mCourtName = (Spinner) getView().findViewById(R.id.sp_court_name);
        mCourtName.setOnItemSelectedListener(this);
        mUdateCaseName = (EditText) getView().findViewById(R.id.et_case_name);
        mUdateCaseName.setOnClickListener(this);
        mUdateCaseProceding = (EditText) getView().findViewById(R.id.et_case_proceding);
        mUdateCaseProceding.setOnClickListener(this);
        mUdateCaseDesciption = (EditText) getView().findViewById(R.id.et_case_desp);
        mUdateCaseDesciption.setOnClickListener(this);
        mUdateCaseShelfNumber = (EditText) getView().findViewById(R.id.et_case_shelf_number);
        mUdateCaseShelfNumber.setOnClickListener(this);
        mCaseDetails = (Button) getView().findViewById(R.id.btn_case_details);
        mCaseDetails.setOnClickListener(this);
        mUpdateCourtName = (AutoCompleteTextView) getView().findViewById(R.id.act_case_court_name);
        incomingCaseId = getActivity().getIntent().getExtras().getInt("caseId");
        viewPager = (ViewPager) getActivity().findViewById(R.id.viewpager);
        //getting values from adapter and showing them on views
        if (incomingCourtName != null) {
            mUpdateCourtName.setText(incomingCourtName);

        }
        incomingCaseName = getActivity().getIntent().getExtras().getString("caseName");
        if (incomingCaseName != null) {
            mUdateCaseName.setText(incomingCaseName);
        }
        incomingCaseProceding = getActivity().getIntent().getExtras().getString("proceding");
        if (incomingCaseProceding != null) {
            mUdateCaseProceding.setText(incomingCaseProceding);
        }
        incomingCaseDesp = getActivity().getIntent().getExtras().getString("description");
        if (incomingCaseDesp != null) {
            mUdateCaseDesciption.setText(incomingCaseDesp);
        }
        incomingShelfnumber = getActivity().getIntent().getExtras().getString("shelfNumber");
        if (incomingShelfnumber != null) {
            mUdateCaseShelfNumber.setText(incomingShelfnumber);
        }
        mCaseDetails = (Button) getView().findViewById(R.id.btn_case_details);
        mCaseDetails.setOnClickListener(this);
        makeCourtRequest();
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_case_court_name:
                mUdateCaseCourtName.setFocusableInTouchMode(true);
                break;
            case R.id.et_case_name:
                mUdateCaseName.setFocusableInTouchMode(true);
                break;
            case R.id.et_case_desp:
                mUdateCaseDesciption.setFocusableInTouchMode(true);
                break;
            case R.id.et_case_proceding:
                mUdateCaseProceding.setFocusableInTouchMode(true);
                break;
            case R.id.et_case_shelf_number:
                mUdateCaseShelfNumber.setFocusableInTouchMode(true);
                break;
            case R.id.btn_case_details:
                initCasseDetail();
                break;
        }
    }

    //reference from xml to java
    public void initCasseDetail() {
        courtName = mUdateCaseCourtName.getText().toString().trim();
        caseName = mUdateCaseName.getText().toString().trim();
        caseDescription = mUdateCaseDesciption.getText().toString().trim();
        caseProceding = mUdateCaseProceding.getText().toString().trim();
        caseShelfNumber = mUdateCaseShelfNumber.getText().toString().trim();
        if (caseName.length() == 0) {
            mUdateCaseName.setError("Required ");
            mUdateCaseName.requestFocus();

        } else {
//getting values from views and putting into callback
            resetText();
            viewPager.setCurrentItem(2);
            fragClerkAndClients.sendUpdateCaseDetails(incomingCaseId, courtId, courtName, caseName, caseDescription, caseProceding, caseShelfNumber);
            Toasts.toast(getContext(), GlobalVariable.save);
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        mUdateCaseCourtName.clearFocus();
        mUdateCaseCourtName.setError(null);
        SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
        courtId = spinnerPojo.getCityID();
        courtName = spinnerPojo.getCityName();
        mUdateCaseCourtName.setText(courtName);

    }


    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    //name of all courts and showing them on spinner
    public void makeCourtRequest() {

        mAPiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        mLoadingCourts.setVisibility(View.VISIBLE);
        Call<CreateCourtName[]> myClerkAndClient = mAPiService.getCourt(1, 1000);
        myClerkAndClient.enqueue(new Callback<CreateCourtName[]>() {
            @Override
            public void onResponse(Call<CreateCourtName[]> call, Response<CreateCourtName[]> response) {
                Log.e("courts", "" + response.body());
                mLoadingCourts.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    availablecourtName.addAll(Arrays.asList(response.body()));
                    if (availablecourtName.size() != 0) {
                        for (int i = 0; i < response.body().length; i++) {
                                courtNameSpinner.add(new SpinnerPojo(((CreateCourtName) (response.body()[i])).getCourtId(),
                                        ((CreateCourtName) (response.body()[i])).getCourtName()));
                            }
                        if (courtNameSpinner.size() != 0) {
                            setAdapter1(courtNameSpinner);
                        }
                    }
                }
            }

            @Override
            public void onFailure(Call<CreateCourtName[]> call, Throwable t) {
                mLoadingCourts.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });
    }

    //values of spinner
    private void setAdapter1(ArrayList<SpinnerPojo> courtNameSpinner) {
        if (courtNameSpinner.size() != 0 && getContext()!=null) {
            ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                    R.layout.spinner_item, courtNameSpinner);
            mUpdateCourtName.setThreshold(1);
            mUpdateCourtName.setAdapter(adp1);
            mUpdateCourtName.setOnItemClickListener(new AdapterView.OnItemClickListener() {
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
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            fragClerkAndClients = (FragClerkAndClients) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement FragmentOneListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        fragClerkAndClients = null;
    }

}