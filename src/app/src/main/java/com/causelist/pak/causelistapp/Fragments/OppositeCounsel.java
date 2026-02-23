package com.causelist.pak.causelistapp.Fragments;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.Modal.caseClientDepartment;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class OppositeCounsel extends Fragment implements View.OnClickListener {
    EditText mCounselName, mCounselNumber;
    String counselName, counselNumber, Token;
    Button mSaveCaseDetail;
    ProgressBar mLoadingCase;
    APIService mApiService;
    //callback
    FragClerkAndClients mCounsel;

    int responseClientTypeId, responseClientNameId, responseClerckNameId, responseCourtId, responseSettleAmount,
            responsePaidAmount, responseRemainingAmoubt, responseDeptId;
    String reponseClientName, responseClerckName, responseCourtName, responseDeptName, responseCaseName,
            responseCaseDesp, responseCaseProceding, responseCaseShelfNumber, responseNextDate, responsePreviousDate,
            responseCreationDate, responseReminder;
    boolean responseSensitive;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_fragment_five, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        //reference from xml to java
        mCounselName = (EditText) getView().findViewById(R.id.et_counsel_name);
        mCounselName.setOnClickListener(this);
        mLoadingCase = (ProgressBar) getView().findViewById(R.id.bp_counsel_show);
        mCounselNumber = (EditText) getView().findViewById(R.id.et_counsel_phone);
        mCounselNumber.setOnClickListener(this);
        mSaveCaseDetail = (Button) getView().findViewById(R.id.btn_save_case_detail);
        mSaveCaseDetail.setOnClickListener(this);
    }

    private boolean isValidMobile(String email) {
        String PHONE_PATTERN = "^0[0-9]{10}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_counsel_name:
                mCounselName.setFocusableInTouchMode(true);
                break;
            case R.id.et_counsel_phone:
                mCounselNumber.setFocusableInTouchMode(true);
                break;
            case R.id.btn_save_case_detail:
                gettingText();
                break;
        }
    }

    //text of views and validating them
    public void gettingText() {
        counselName = mCounselName.getText().toString().trim();
        counselNumber = mCounselNumber.getText().toString().trim();
        mCounselName.setText("");
        mCounselNumber.setText("");
//getting all values from callback interface
        responeSendDataBack(responseClientTypeId, responseClientNameId, responseClerckNameId, responseDeptId, responseClerckName, reponseClientName, responseDeptName);
        responseCaseDetails(responseCourtId, responseCourtName, responseCaseName, responseCaseDesp, responseCaseProceding, responseCaseShelfNumber);
        responseCasePayment(responseSettleAmount, responsePaidAmount, responseRemainingAmoubt);
        responseCaseEvents(responseNextDate, responsePreviousDate, responseCreationDate, responseReminder, responseSensitive);
        responsePrivate(responseClientTypeId, responseClientNameId, responseClerckNameId, responseClerckName, reponseClientName);
        if (responseClientTypeId == 2) {
            if (reponseClientName != null && responseCaseName != null) {
                makePrivateClientRequest();
            } else {
                Toasts.toast(getContext(), "Client name or case name empty");
            }
        } else {
            if (reponseClientName != null && responseCaseName != null) {
                makeCorporateClientRequest();
            } else {
                Toasts.toast(getContext(), "Client name or case name empty");
            }
        }
    }

    public void makePrivateClientRequest() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        final TodayCase1 myCases = new TodayCase1();
        caseClientDepartment caseClientDepartment = new caseClientDepartment();

        myCases.setCaseName(responseCaseName);
        myCases.setCaseCourtName(responseCourtName);
        myCases.setCaseProceeding(responseCaseProceding);

        myCases.setCasePreviousDate(responsePreviousDate);
        myCases.setCaseNextDate(responseNextDate);
        myCases.setCaseCreationDate(responseCreationDate);
        myCases.setCaseIsSensitive(responseSensitive);
        myCases.setCaseReminderDateTime(responseReminder);

        myCases.setCaseDescriptions(responseCaseDesp);
        myCases.setCaseSettledAmount(responseSettleAmount);
        myCases.setCasePaidAmount(responsePaidAmount);
        myCases.setCaseRemainingAmount(responseRemainingAmoubt);
        myCases.setCaseShelfNumber(responseCaseShelfNumber);
        myCases.setCaseOppositCounselName(counselName);
        myCases.setCaseOppositCounselPhone(counselNumber);


        myCases.setCaseClientDepartmentt(caseClientDepartment);
        myCases.setCaseStatusId(0);
        myCases.setCaseClientId(responseClientNameId);
        myCases.setCaseClerckId(responseClerckNameId);
        myCases.setCaseCourtId(responseCourtId);
        myCases.setCaseId(0);
        myCases.setCaseClientDepartmentId(0);
        mLoadingCase.setVisibility(View.VISIBLE);


        Call<TodayCase1> myCaseDetails = mApiService.myTodayCase(myCases);
        myCaseDetails.enqueue(new Callback<TodayCase1>() {
            @Override
            public void onResponse(Call<TodayCase1> call, Response<TodayCase1> response) {
                mLoadingCase.setVisibility(View.GONE);
                if (response.code() == 201) {
                    mCounselName.setText("");
                    mCounselNumber.setText("");
                    Toasts.toast(getContext(), GlobalVariable.case_created);
                } else {
                    switch (response.code()) {
                        case 400:
                            Toasts.toast(getContext(), GlobalVariable.empty_field);
                            break;
                        case 500:
                            Toasts.toast(getContext(), GlobalVariable.empty_field);
                            break;
                        case 401:
                            Toasts.unAuthorized(getContext());
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<TodayCase1> call, Throwable t) {
                mLoadingCase.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });


    }


    //adding new case
    public void makeCorporateClientRequest() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        final TodayCase1 myCases = new TodayCase1();

        caseClientDepartment caseClientDepartment = new caseClientDepartment();
        //dept data
        caseClientDepartment.setDepartmentName(responseDeptName);
        caseClientDepartment.setClientDepartmentId(responseDeptId);
        myCases.setCaseClientDepartmentId(responseDeptId);
//case details
        myCases.setCaseId(0);
        myCases.setCaseName(responseCaseName);
        myCases.setCaseCourtName(responseCourtName);
        myCases.setCaseProceeding(responseCaseProceding);
        myCases.setCaseDescriptions(responseCaseDesp);
        myCases.setCaseShelfNumber(responseCaseShelfNumber);
        myCases.setCaseCourtId(responseCourtId);

//        myCases.setCaseProceeding(responseCaseName);
        myCases.setCasePreviousDate(responsePreviousDate);
        myCases.setCaseNextDate(responseNextDate);
        myCases.setCaseCreationDate(responseCreationDate);
        myCases.setCaseIsSensitive(responseSensitive);
        myCases.setCaseReminderDateTime(responseReminder);

        //case payment data
        myCases.setCaseSettledAmount(responseSettleAmount);
        myCases.setCasePaidAmount(responsePaidAmount);
        myCases.setCaseRemainingAmount(responseRemainingAmoubt);
//        counsel data
        myCases.setCaseOppositCounselName(counselName);
        myCases.setCaseOppositCounselPhone(counselNumber);


        myCases.setCaseStatusId(0);
        myCases.setCaseClientId(responseClientNameId);
        myCases.setCaseClerckId(responseClerckNameId);
        mLoadingCase.setVisibility(View.VISIBLE);
        Call<TodayCase1> myCaseDetails = mApiService.myTodayCase(myCases);
        myCaseDetails.enqueue(new Callback<TodayCase1>() {
            @Override
            public void onResponse(Call<TodayCase1> call, Response<TodayCase1> response) {
                mLoadingCase.setVisibility(View.GONE);
                if (response.code() == 201) {
                    mCounselName.setText("");
                    mCounselNumber.setText("");
                    Toasts.toast(getContext(), GlobalVariable.case_created);
                } else {
                    switch (response.code()) {
                        case 400:
                            Toasts.toast(getContext(), GlobalVariable.empty_field);
                            break;
                        case 500:
                            Toasts.toast(getContext(), GlobalVariable.empty_field);
                            break;
                        case 401:
                            Toasts.unAuthorized(getContext());
                            break;
                        default:
                            Toasts.defaultError(getContext());
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<TodayCase1> call, Throwable t) {
                mLoadingCase.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            mCounsel = (FragClerkAndClients) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement FragmentOneListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mCounsel = null;
    }

    //getting private clients

    public void responsePrivate(int clientID, int clientNameId, int clerckNameId, String ClientTypeName, String ClerckName) {
        responseClientTypeId = clientID;
        responseClerckNameId = clerckNameId;
        responseClientNameId = clientNameId;
        responseClerckName = ClerckName;
        reponseClientName = ClientTypeName;
    }

    //getting values from client and clerck
    public void responeSendDataBack(int clientID, int clientNameId, int clerckNameId, int DeptId, String ClientTypeName, String ClerckName, String DeptName) {

        responseClientTypeId = clientID;
        responseClerckNameId = clerckNameId;
        responseClientNameId = clientNameId;
        responseClerckName = ClerckName;
        reponseClientName = ClientTypeName;
        responseDeptId = DeptId;
        responseDeptName = DeptName;
    }

    //getting values from casedetails
    public void responseCaseDetails(int courtId, String courtName, String caseName, String caseDesp, String caseProceding, String caseShelfNumber) {

        responseCourtId = courtId;
        responseCourtName = courtName;
        responseCaseName = caseName;
        responseCaseDesp = caseDesp;
        responseCaseProceding = caseProceding;
        responseCaseShelfNumber = caseShelfNumber;


    }

    //getting values from payment
    public void responseCasePayment(int settleAmount, int paidAmount, int remainingAmount) {

        responseSettleAmount = settleAmount;
        responsePaidAmount = paidAmount;
        responseRemainingAmoubt = remainingAmount;

    }

    //getting values from case events
    public void responseCaseEvents(String nextDate, String preDate, String creationDate, String caseReminder, boolean caseSensitive) {
        responseNextDate = nextDate;
        responsePreviousDate = preDate;
        responseCreationDate = creationDate;
        responseReminder = caseReminder;
        responseSensitive = caseSensitive;


    }

}
