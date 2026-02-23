package com.causelist.pak.causelistapp.UpdateFragment;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.CaseClient;
import com.causelist.pak.causelistapp.Modal.CaseCourt;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.Modal.caseClientDepartment;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class UpdateOppositeCounsel extends Fragment implements View.OnClickListener {

    EditText mCounselName, mCounselNumber;
    String counselName, counselNumber, Token, incomingCounselName, incomingCounselPhone;
    Button mSaveCaseDetail;
    ProgressBar mLoadingCase;
    APIService mApiService;
    int responseClientTypeId, responseCaseId, responseClientNameId, responseClerckNameId, responseCourtId, responseSettleAmount,
            responsePaidAmount, responseRemainingAmoubt, DepartmentId;
    String reponseClientName, responseClerckName, responseCourtName, responseCaseName, responseDepartName,
            responseCaseDesp, responseCaseProceding, responseCaseShelfNumber, responseNextDate, responsePreviousDate,
            responseCreationDate, responseReminder;
    boolean responseSensitive;

    public UpdateOppositeCounsel() {
    }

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
//values from adapter and setting on views
        incomingCounselName = getActivity().getIntent().getExtras().getString("oppositeCounselName");
        mCounselName = (EditText) getView().findViewById(R.id.et_counsel_name);
        mCounselName.setOnClickListener(this);
        if (incomingCounselName != null) {
            mCounselName.setText(incomingCounselName);
        }
        mLoadingCase = (ProgressBar) getView().findViewById(R.id.bp_counsel_show);
        incomingCounselPhone = getActivity().getIntent().getExtras().getString("oppositeCounselPhone");
        mCounselNumber = (EditText) getView().findViewById(R.id.et_counsel_phone);
        mCounselNumber.setOnClickListener(this);
        if (incomingCounselPhone != null) {
            mCounselNumber.setText(incomingCounselPhone);
        }
        mSaveCaseDetail = (Button) getView().findViewById(R.id.btn_save_case_detail);
        mSaveCaseDetail.setOnClickListener(this);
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
        }
    }

    public void resetText() {
        mCounselName.setText("");
        mCounselNumber.setText("");
    }

    //getting text from views and validating
    public void gettingText() {
        counselName = mCounselName.getText().toString().trim();
        counselNumber = mCounselNumber.getText().toString().trim();
//values of all fragments
        responeSendDataBack(responseClientTypeId, responseClientNameId, responseClerckNameId, DepartmentId, reponseClientName, responseClerckName, responseDepartName);
        sendUpdateCaseDetails(responseCourtId, responseCaseId, responseCourtName, responseCaseName, responseCaseDesp, responseCaseProceding, responseCaseShelfNumber);
        responseCasePayment(responseSettleAmount, responsePaidAmount, responseRemainingAmoubt);
        responseCaseEvents(responseNextDate, responsePreviousDate, responseCreationDate, responseReminder, responseSensitive);
        responsePrivate(responseClientTypeId, responseClientNameId, responseClerckNameId, reponseClientName, responseClerckName);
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

    private boolean isValidMobile(String email) {
        String PHONE_PATTERN = "^0[0-9]{10}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    private void makePrivateClientRequest() {

        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        TodayCase1 myUpdate = new TodayCase1();
        myUpdate.setCaseClientDepartmentId(0);
//clients and clercks data
        CaseClient myClient = new CaseClient();
        myClient.setClientId(responseClientNameId);
        myClient.setClientName(reponseClientName);
        myUpdate.setCaseClerckId(responseClerckNameId);
        myUpdate.setCaseClerckName(responseClerckName);
        myUpdate.setCaseClientId(responseClientNameId);
        //        court data
        myUpdate.setCaseId(responseCourtId);

//        myUpdate.setCaseCourtId(responseCourtId);
        myUpdate.setCaseCourtName(responseCourtName);
        myUpdate.setCaseCourtId(responseCaseId);
        CaseCourt courts = new CaseCourt();
        courts.setCourtId(responseCaseId);
        courts.setCourtName(responseCourtName);
        myUpdate.setCaseCourt(courts);

//        myUpdate.setCaseCourt(responseCourtName);
        myUpdate.setCaseName(responseCaseName);
        myUpdate.setCaseProceeding(responseCaseProceding);
        myUpdate.setCaseDescriptions(responseCaseDesp);
        myUpdate.setCaseShelfNumber(responseCaseShelfNumber);

        //case events and status

        myUpdate.setCasePreviousDate(responsePreviousDate);
        myUpdate.setCaseNextDate(responseNextDate);
        myUpdate.setCaseCreationDate(responseCreationDate);
        myUpdate.setCaseIsSensitive(responseSensitive);
        myUpdate.setCaseReminderDateTime(responseReminder);
        //case amount data
        myUpdate.setCaseSettledAmount(responseSettleAmount);
        myUpdate.setCasePaidAmount(responsePaidAmount);
        myUpdate.setCaseRemainingAmount(responseRemainingAmoubt);

        //counsel data
        myUpdate.setCaseOppositCounselPhone(counselNumber);
        myUpdate.setCaseOppositCounselName(counselName);


        myUpdate.setCaseStatusId(0);

        myUpdate.setCaseClient(myClient);
//        myUpdate.setCaseCourt(myCourt);
        mLoadingCase.setVisibility(View.VISIBLE);
        Call<ResponseBody> myCaseDetails = mApiService.updateTodayCase(myUpdate);
        myCaseDetails.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mLoadingCase.setVisibility(View.GONE);

//                Log.e("updateResponseIs", "myCode " + response.code() + response.body());

                if (response.code() == 200) {
                    Toasts.updateToast(getContext());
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
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mLoadingCase.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });
    }

    //values from client and clerck
    public void responeSendDataBack(int clientID, int clientNameId, int clerckNameId, int DeptId, String ClientTypeName, String ClerckName, String DeptName) {

        responseClientTypeId = clientID;
        responseClientNameId = clientNameId;
        responseClerckNameId = clerckNameId;
        responseClerckName = ClerckName;
        reponseClientName = ClientTypeName;
        DepartmentId = DeptId;
        responseDepartName = DeptName;

//        Log.e("ClienType", "" + responseClientTypeId);
//        Log.e("clientNameId", "" + responseClerckNameId);
//        Log.e("clerkNameId", "" + responseClientNameId);
//        Log.e("clientName", responseClerckName);
//        Log.e("clerkName", reponseClientName);
    }

    public void responsePrivate(int clientID, int clientNameId, int clerckNameId, String ClientName, String ClerckName) {
        responseClientTypeId = clientID;
        responseClerckNameId = clerckNameId;
        responseClientNameId = clientNameId;
        responseClerckName = ClerckName;
        reponseClientName = ClientName;
    }
//    public void responseCaseDetails(int courtId, String courtName, String caseName, String caseDesp, String caseProceding, String caseShelfNumber) {
//        responseCourtId = courtId;
//        responseCourtName = courtName;
//        responseCaseName = caseName;
//        responseCaseDesp = caseDesp;
//        responseCaseProceding = caseProceding;
//        responseCaseShelfNumber = caseShelfNumber;
//
//    }

    //values from caseDetails fragment
    public void sendUpdateCaseDetails(int courtId, int caseId, String courtName, String caseName, String caseDesp, String caseProceding, String caseShelfNumber) {
        responseCaseId = caseId;
        responseCourtId = courtId;
        responseCourtName = courtName;
        responseCaseName = caseName;
        responseCaseDesp = caseDesp;
        responseCaseProceding = caseProceding;
        responseCaseShelfNumber = caseShelfNumber;


//        Log.e("courtId", "" + responseCourtId);
//        Log.e("courtname", "" + responseCourtName);
//        Log.e("caseName", "" + responseCaseName);
//        Log.e("caseDesp", "" + responseCaseDesp);
//        Log.e("caseProceding", "" + responseCaseProceding);
//        Log.e("caseshelf", "" + responseCaseShelfNumber);
    }

    //values from casepayment
    public void responseCasePayment(int settleAmount, int paidAmount, int remainingAmount) {
        responseSettleAmount = settleAmount;
        responsePaidAmount = paidAmount;
        responseRemainingAmoubt = remainingAmount;

    }

    //values from case events
    public void responseCaseEvents(String nextDate, String preDate, String creationDate, String caseReminder, boolean caseSensitive) {
        responseNextDate = nextDate;
        responsePreviousDate = preDate;
        responseCreationDate = creationDate;
        responseReminder = caseReminder;
        responseSensitive = caseSensitive;
    }


    //update the corporate clients case
    public void makeCorporateClientRequest() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        TodayCase1 myUpdate = new TodayCase1();
        caseClientDepartment caseClientDepartment = new caseClientDepartment();

//        dept data
        caseClientDepartment.setClientDepartmentId(DepartmentId);
        caseClientDepartment.setDepartmentName(responseDepartName);
        myUpdate.setCaseClientDepartmentId(DepartmentId);
        myUpdate.setCaseClientDepartmentt(caseClientDepartment);
//clients and clercks data
        CaseClient myClient = new CaseClient();
        myClient.setClientId(responseClientNameId);
        myClient.setClientName(reponseClientName);
        myUpdate.setCaseClerckId(responseClerckNameId);
        myUpdate.setCaseClerckName(responseClerckName);
        myUpdate.setCaseClientId(responseClientNameId);
        //        court data
        myUpdate.setCaseId(responseCourtId);

//        myUpdate.setCaseCourtId(responseCourtId);
        myUpdate.setCaseCourtName(responseCourtName);
        myUpdate.setCaseCourtId(responseCaseId);
        CaseCourt courts = new CaseCourt();
        courts.setCourtId(responseCaseId);
        courts.setCourtName(responseCourtName);
        myUpdate.setCaseCourt(courts);

//        myUpdate.setCaseCourt(responseCourtName);
        myUpdate.setCaseName(responseCaseName);
        myUpdate.setCaseProceeding(responseCaseProceding);
        myUpdate.setCaseDescriptions(responseCaseDesp);
        myUpdate.setCaseShelfNumber(responseCaseShelfNumber);

        //case events and status

        myUpdate.setCasePreviousDate(responsePreviousDate);
        myUpdate.setCaseNextDate(responseNextDate);
        myUpdate.setCaseCreationDate(responseCreationDate);
        myUpdate.setCaseIsSensitive(responseSensitive);
        myUpdate.setCaseReminderDateTime(responseReminder);
        //case amount data
        myUpdate.setCaseSettledAmount(responseSettleAmount);
        myUpdate.setCasePaidAmount(responsePaidAmount);
        myUpdate.setCaseRemainingAmount(responseRemainingAmoubt);

        //counsel data
        myUpdate.setCaseOppositCounselPhone(counselNumber);
        myUpdate.setCaseOppositCounselName(counselName);


        myUpdate.setCaseStatusId(0);

        myUpdate.setCaseClient(myClient);
        mLoadingCase.setVisibility(View.VISIBLE);
        Call<ResponseBody> myCaseDetails = mApiService.updateTodayCase(myUpdate);
        myCaseDetails.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mLoadingCase.setVisibility(View.GONE);
                if (response.code() == 200) {
                    Toasts.updateToast(getContext());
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
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mLoadingCase.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });


    }

}
