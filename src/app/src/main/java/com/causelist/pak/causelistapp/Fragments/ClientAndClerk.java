package com.causelist.pak.causelistapp.Fragments;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.Spinner;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.ClientName;
import com.causelist.pak.causelistapp.Modal.DepartmentList;
import com.causelist.pak.causelistapp.Modal.NewClerck;
import com.causelist.pak.causelistapp.Modal.SpinnerPojo;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ClientAndClerk extends Fragment implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    EditText mClientType, mClerck, mDeptName;
    Spinner mSpClientType, mSpClerck, mSpDeptName;
    RadioButton mPrivateClient, mCooperateClient;
    LinearLayout llDeptContainer;
    ProgressBar mLoadingClients;
    int clerckNameId, clientNameID, DeptNameID;
    String clientName, clerckName, valdationClientName, validationClerckName, DeptartmentName;
    int clientType = 0;
    ArrayList<SpinnerPojo> clientTypeList = new ArrayList<SpinnerPojo>();
    ArrayList<SpinnerPojo> clientTypeList1 = new ArrayList<SpinnerPojo>();
    APIService mApiService;
    private ArrayList<NewClerck> clerckdata = new ArrayList<>();
    private ArrayList<ClientName> clientdata = new ArrayList<>();
    private ArrayList<DepartmentList> DeptName = new ArrayList<>();
    private FragClerkAndClients fragClerkAndClients;
    AutoCompleteTextView mClientName;
    ViewPager viewPager;
    TabLayout mTabs1;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_fragment_one, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        //reference from xml to java
        mLoadingClients = (ProgressBar) getView().findViewById(R.id.bp_laoding_clients_and_clerck);
        mClientType = (EditText) getView().findViewById(R.id.et_select_clerck_and_client);
        mClerck = (EditText) getView().findViewById(R.id.et_select_clerck_type);
        mDeptName = (EditText) getView().findViewById(R.id.et_select_despt_name);
        Button mybtn = (Button) getView().findViewById(R.id.btn_testing_client);
        mybtn.setOnClickListener(this);
        llDeptContainer = (LinearLayout) getView().findViewById(R.id.main_dept_name);
        llDeptContainer.setVisibility(View.GONE);
        mSpDeptName = (Spinner) getView().findViewById(R.id.sp_dropdown_dept_name);
        mSpDeptName.setOnItemSelectedListener(this);
        mSpClientType = (Spinner) getView().findViewById(R.id.sp_dropdown_clerck_and_clients);
        mSpClientType.setOnItemSelectedListener(this);
        mSpClerck = (Spinner) getView().findViewById(R.id.sp_dropdown_clerck);
        mSpClerck.setOnItemSelectedListener(this);
        mPrivateClient = (RadioButton) getView().findViewById(R.id.rb_client_private_client);
        mPrivateClient.setOnClickListener(this);
        mCooperateClient = (RadioButton) getView().findViewById(R.id.rb_client_cooperate_client);
        mCooperateClient.setOnClickListener(this);
        mClientName = (AutoCompleteTextView) view.findViewById(R.id.act_select_client);
        viewPager = (ViewPager) getActivity().findViewById(R.id.viewpager);
        makeClerckTypeRequest();
    }

    //values of radio button
    public void clientTypeValue() {

        if (mPrivateClient.isChecked()) {
            clientType = 2;//private client
            valdationClientName = mClientName.getText().toString().trim();
            validationClerckName = mClerck.getText().toString().trim();
            if (valdationClientName.length() == 0) {
                mClientName.setError("Required");
                mClientName.requestFocus();
            } else {
                viewPager.setCurrentItem(1);
                viewPager.setOnTouchListener(new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent event) {
                        return false;
                    }
                });
                mClientName.setText("");
                mClerck.setText("");
                fragClerkAndClients.privateClient(clientType, clientNameID, clerckNameId, valdationClientName, validationClerckName);
            }
        } else {
            clientType = 1; //corporate client
            valdationClientName = mClientName.getText().toString().trim();
            validationClerckName = mClerck.getText().toString().trim();
            DeptartmentName = mDeptName.getText().toString().trim();

            if (valdationClientName.length() == 0) {
                mClientName.setError("Required");
                mClientName.requestFocus();

            } else {
                viewPager.setCurrentItem(1);
                viewPager.setOnTouchListener(new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent event) {
                        return false;
                    }
                });
                mClientName.setText("");
                mClerck.setText("");
                mDeptName.setText("");
                fragClerkAndClients.sendDataBack(clientType, clientNameID, clerckNameId, DeptNameID, valdationClientName, validationClerckName, DeptartmentName);
            }
        }
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {

            case R.id.et_select_clerck_and_client:
                mClientType.setFocusableInTouchMode(true);
                break;
            case R.id.et_select_clerck_type:
                mClerck.setFocusableInTouchMode(true);
                break;
            case R.id.rb_client_cooperate_client:
                mClientName.setText("");
                mClerck.setText("");
                makeCorporateRequest();
                makeClerckTypeRequest();
                makeDeptRequest();
                llDeptContainer.setVisibility(View.VISIBLE);
                break;
            case R.id.rb_client_private_client:
                mClientName.setText("");
                makePrivateRequest();
                makeClerckTypeRequest();
                llDeptContainer.setVisibility(View.GONE);
                break;
            case R.id.btn_testing_client:
                clientTypeValue();
                break;
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Spinner mySipp1 = (Spinner) parent;
        Spinner mySipp2 = (Spinner) parent;
        Spinner mySipp3 = (Spinner) parent;


        mClientType.setError(null);
        mClientType.clearFocus();
        mClerck.setError(null);
        mClerck.clearFocus();
        mDeptName.clearFocus();
        mDeptName.setError(null);


        if (mySipp1.getId() == R.id.sp_dropdown_clerck) {
            SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
            clerckNameId = spinnerPojo.getCityID();
            clerckName = spinnerPojo.getCityName();
            mClerck.setText(clerckName);
        }
        if (mySipp2.getId() == R.id.sp_dropdown_clerck_and_clients) {
            SpinnerPojo spinnerPojo;
            spinnerPojo = (SpinnerPojo) clientTypeList.get(position);
            clientNameID = spinnerPojo.getCityID();
//                Log.e("DeptId", "" + clientNameID);
            clientName = spinnerPojo.getCityName();
            mClientType.setText(clientName);
            makeDeptRequest();

        }

        if (mySipp3.getId() == R.id.sp_dropdown_dept_name) {
            SpinnerPojo spinnerPojo;
            spinnerPojo = (SpinnerPojo) clientTypeList1.get(position);
            DeptNameID = spinnerPojo.getCityID();
            DeptartmentName = spinnerPojo.getCityName();
            mDeptName.setText(DeptartmentName);
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    //name of all clerck and showing them on views
    public void makeClerckTypeRequest() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<NewClerck[]> myClerkAndClient = mApiService.clerckList();
        mLoadingClients.setVisibility(View.VISIBLE);
        myClerkAndClient.enqueue(new Callback<NewClerck[]>() {
            @Override
            public void onResponse(Call<NewClerck[]> call, Response<NewClerck[]> response) {
                mLoadingClients.setVisibility(View.GONE);
                if (response.code() == 200) {
                    mClientType.setText("");
                    clerckdata.clear();
                    clerckdata.addAll(Arrays.asList(response.body()));
                    ArrayList<SpinnerPojo> clerckTypeList = new ArrayList<SpinnerPojo>();
                    for (int i = 0; i < response.body().length; i++) {
                        clerckTypeList.add(new SpinnerPojo(response.body()[i].getClerckId(),
                                response.body()[i].getClerckName()));
                    }
                    if (clerckTypeList != null) {
                        setAdapter(clerckTypeList);
                    }
                }
            }

            private void setAdapter(ArrayList<SpinnerPojo> clerckTypeList) {
                ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                        R.layout.spinner_item, clerckTypeList);
                mSpClerck.setAdapter(adp1);
            }

            @Override
            public void onFailure(Call<NewClerck[]> call, Throwable t) {
                mLoadingClients.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
            }
        });
    }

    //name of all corporate after clicking on radio button
    public void makeCorporateRequest() {
        mLoadingClients.setVisibility(View.VISIBLE);

        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<ClientName[]> allClients = mApiService.corporateClient(1);
        allClients.enqueue(new Callback<ClientName[]>() {
            @Override
            public void onResponse(Call<ClientName[]> call, Response<ClientName[]> response) {
                mLoadingClients.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    mClientType.setText("");
                    clientdata.clear();
                    clientdata.addAll(Arrays.asList(response.body()));
                    clientTypeList.clear();
                    for (int i = 0; i < response.body().length; i++) {

                        clientTypeList.add(new SpinnerPojo(response.body()[i].getClientId(),
                                response.body()[i].getClientName()));
                    }
                    setAdapter1(clientTypeList);
//                    Log.e("Client", "Client code and body is " + response.code() + response.body());
                }
            }


            @Override
            public void onFailure(Call<ClientName[]> call, Throwable t) {
                mLoadingClients.setVisibility(View.GONE);
//                Log.e("clientTypeFailure", t.toString());
                Toasts.failureToast(getContext());
            }
        });

    }

    //name of all private clients after clicking radio button
    public void makePrivateRequest() {
        mLoadingClients.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<ClientName[]> allClients = mApiService.privateClient(2);
        allClients.enqueue(new Callback<ClientName[]>() {
            @Override
            public void onResponse(Call<ClientName[]> call, Response<ClientName[]> response) {
                mLoadingClients.setVisibility(View.GONE);

                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    clientdata.clear();
                    clientdata.addAll(Arrays.asList(response.body()));
                    clientTypeList.clear();
                    for (int i = 0; i < response.body().length; i++) {

                        clientTypeList.add(new SpinnerPojo(response.body()[i].getClientId(),
                                response.body()[i].getClientName()));
                    }
                    setAdapter1(clientTypeList);
//                    Log.e("Client", "Client code and body is " + response.code() + response.body());
                }
            }


            @Override
            public void onFailure(Call<ClientName[]> call, Throwable t) {
                mLoadingClients.setVisibility(View.GONE);
//                Log.e("clientTypeFailure", t.toString());
                Toasts.failureToast(getContext());
            }
        });

    }


    private void setAdapter1(ArrayList<SpinnerPojo> clientTypeList) {
        ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                R.layout.spinner_item, clientTypeList);
        mClientName.setThreshold(1);
        mClientName.setAdapter(adp1);
        mClientName.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof SpinnerPojo) {
                    SpinnerPojo spinnerPojo = (SpinnerPojo) item;
                    clientNameID = spinnerPojo.getCityID();
                    makeDeptRequest();
                }
            }
        });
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

    //name of all department of corporate clients
    public void makeDeptRequest() {
//        mLoadingClients.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<DepartmentList[]> allClients = mApiService.DeptName(clientNameID);
        allClients.enqueue(new Callback<DepartmentList[]>() {
            @Override
            public void onResponse(Call<DepartmentList[]> call, Response<DepartmentList[]> response) {
//                mLoadingClients.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
//                    clientdata.clear();
//                    clientTypeList1.clear();
//                    clientTypeList.clear();
//                    DeptName.addAll(Arrays.asList(response.body()));
//                    Log.e("body", response.body().toString());
                    for (int i = 0; i < response.body().length; i++) {
                        clientTypeList1.add(new SpinnerPojo(response.body()[i].getClientDepartmentId(),
                                response.body()[i].getDepartmentName()));
                    }
                    setAdapter11(clientTypeList1);
//                    Log.e("Client", "Client code and body is " + response.code() + response.body());
                }
            }

            @Override
            public void onFailure(Call<DepartmentList[]> call, Throwable t) {
                mLoadingClients.setVisibility(View.GONE);
//                Log.e("clientTypeFailure", t.toString());
                Toasts.failureToast(getContext());
            }
        });
    }

    private void setAdapter11(ArrayList<SpinnerPojo> deptName) {
        ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                R.layout.spinner_item, deptName);
//        adp1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        mSpDeptName.setAdapter(adp1);
    }

}