package com.causelist.pak.causelistapp.UpdateFragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.util.Log;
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

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Fragments.FragClerkAndClients;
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


public class UpdateClientAndClerk extends Fragment implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    RadioButton mPrivateClient, mCooperateClient;
    LinearLayout mlinearLayout;
    EditText mClientName, mClerckName, mUpdateDeptName;
    Spinner mSpClientType, mSpClerck, mSpDeptType;
    ProgressBar mLoadingClients;
    //text from views'
    String getCleckName, getClientName;
    private ArrayList<NewClerck> clerckdata = new ArrayList<>();
    private ArrayList<ClientName> clientdata = new ArrayList<>();
    private ArrayList<DepartmentList> updateDdeptName = new ArrayList<>();
    ArrayList<SpinnerPojo> clientTypeList1 = new ArrayList<SpinnerPojo>();
    ArrayList<SpinnerPojo> clientTypeList = new ArrayList<SpinnerPojo>();
    APIService mApiService;
    private FragClerkAndClients fragClerkAndClients;
    String responseClerckName, responseClientName, DeptartmentName;
    int responseClientType, responseClerckNameId, responseClientNameId, clientType = -1;
    int DeptNameID;
    AutoCompleteTextView mUpdateClient;
    ViewPager viewPager;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_fragment_one, container, false);
    }

    public void resetText() {
        mUpdateClient.setText("");
        mClerckName.setText("");
        mUpdateDeptName.setText("");
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
//values from adapter
        responseClientName = getActivity().getIntent().getExtras().getString("clientName", null);
        responseClerckName = getActivity().getIntent().getExtras().getString("clerckName", null);
        responseClientNameId = getActivity().getIntent().getExtras().getInt("clientId", 0);
        responseClerckNameId = getActivity().getIntent().getExtras().getInt("clerckId", 0);
        responseClientType = getActivity().getIntent().getExtras().getInt("clientType", 0);
        DeptNameID = getActivity().getIntent().getExtras().getInt("DeptId", 0);
        DeptartmentName = getActivity().getIntent().getExtras().getString("DeptName", null);
        //reference from xml to java
        mLoadingClients = (ProgressBar) getView().findViewById(R.id.bp_laoding_clients_and_clerck);
        mClientName = (EditText) getView().findViewById(R.id.et_select_clerck_and_client);
        mClerckName = (EditText) getView().findViewById(R.id.et_select_clerck_type);
        mUpdateDeptName = (EditText) getView().findViewById(R.id.et_select_despt_name);
        mlinearLayout = (LinearLayout) getView().findViewById(R.id.main_dept_name);
        mlinearLayout.setVisibility(View.GONE);
        mSpDeptType = (Spinner) getView().findViewById(R.id.sp_dropdown_dept_name);
        mSpDeptType.setOnItemSelectedListener(this);
        mSpClientType = (Spinner) getView().findViewById(R.id.sp_dropdown_clerck_and_clients);
        mSpClientType.setOnItemSelectedListener(this);
        mSpClerck = (Spinner) getView().findViewById(R.id.sp_dropdown_clerck);
        mSpClerck.setOnItemSelectedListener(this);
        mPrivateClient = (RadioButton) getView().findViewById(R.id.rb_client_private_client);
        mPrivateClient.setOnClickListener(this);
        mCooperateClient = (RadioButton) getView().findViewById(R.id.rb_client_cooperate_client);
        mCooperateClient.setOnClickListener(this);
        mUpdateClient = (AutoCompleteTextView) getView().findViewById(R.id.act_select_client);
        Button mybtn = (Button) getView().findViewById(R.id.btn_testing_client);
        mybtn.setOnClickListener(this);
        viewPager = (ViewPager) getActivity().findViewById(R.id.viewpager);
        settingText();
        makeClerckTypeRequest();
    }

    public void settingText() {
        if (responseClientName != null) {
            mUpdateClient.setText(responseClientName);
        }
        if (responseClerckName != null) {
//            mClerckName.setText(responseClerckName);
        }
        if (DeptartmentName != null) {
//            mUpdateDeptName.setText(DeptartmentName);
        }

        if (responseClientType == 2) {
            mCooperateClient.setChecked(false);
            makePrivateClient();
            mlinearLayout.setVisibility(View.GONE);
            mPrivateClient.setChecked(true);
        } else {
            mCooperateClient.setChecked(true);
            makeCorporateReq();
            mlinearLayout.setVisibility(View.VISIBLE);
            mPrivateClient.setChecked(false);
        }

    }

    //validating views and getting text
    public void validation() {
        getClientName = mUpdateClient.getText().toString().trim();
        getCleckName = mClerckName.getText().toString().trim();
        if (getClientName.length() == 0) {
            mUpdateClient.setError("Required");
            mUpdateClient.requestFocus();
        } else {
            settingSpinnerValue();
            resetText();
            //putting values in callback
            fragClerkAndClients.sendDataBack(responseClientType, responseClerckNameId, responseClientNameId, DeptNameID, responseClientName, responseClerckName, DeptartmentName);

        }

    }


    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {

            case R.id.et_select_clerck_and_client:
                mClientName.setFocusableInTouchMode(true);
                break;
            case R.id.et_select_clerck_type:
                mClerckName.setFocusableInTouchMode(true);
                break;
            case R.id.rb_client_cooperate_client:
                mUpdateClient.setText("");
                mClerckName.setText("");
                makeCorporateReq();
                makeDeptRequest();
                makeClerckTypeRequest();
                mlinearLayout.setVisibility(View.VISIBLE);
                break;
            case R.id.rb_client_private_client:
                mUpdateClient.setText("");
                makeClerckTypeRequest();
                makePrivateClient();
                mlinearLayout.setVisibility(View.GONE);
                break;
            case R.id.btn_testing_client:
                settingSpinnerValue();
                break;


        }


    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Spinner mySipp1 = (Spinner) parent;
        Spinner mySipp2 = (Spinner) parent;
        Spinner mySipp3 = (Spinner) parent;
        mClientName.clearFocus();
        mClientName.setError(null);
        mClerckName.clearFocus();
        mClerckName.setError(null);
        mUpdateDeptName.clearFocus();
        mUpdateDeptName.setError(null);


        if (mySipp1.getId() == R.id.sp_dropdown_clerck) {
//            clientdata[0]="";
            SpinnerPojo spinnerPojo = (SpinnerPojo) parent.getSelectedItem();
            responseClerckNameId = spinnerPojo.getCityID();
//                Log.e("clerk ", "type id is " + responseClerckNameId);
            responseClerckName = spinnerPojo.getCityName();
//                Log.e("clerk", "clerk name us " + responseClerckName);
            mClerckName.setText(responseClerckName);
        }
        if (mySipp2.getId() == R.id.sp_dropdown_clerck_and_clients) {
            SpinnerPojo spinnerPojo;
            spinnerPojo = (SpinnerPojo) clientTypeList.get(position);
            responseClientNameId = spinnerPojo.getCityID();
//                Log.e("client", "type id is " + responseClientNameId);

            responseClientName = spinnerPojo.getCityName();
//                Log.e("client", "client name is " + responseClientName);
            mClientName.setText(responseClientName);
            makeDeptRequest();
            mUpdateDeptName.setText("");
        }

        if (mySipp3.getId() == R.id.sp_dropdown_dept_name) {
            SpinnerPojo spinnerPojo;
            spinnerPojo = (SpinnerPojo) clientTypeList1.get(position);
            DeptNameID = spinnerPojo.getCityID();
            Log.e("deptID", "deptID " + DeptNameID);

            DeptartmentName = spinnerPojo.getCityName();
            Log.e("dept", "dept" + DeptartmentName);
            mUpdateDeptName.setText(DeptartmentName);
//                makeDeptRequest();
        }


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    //name of all clerck and showing them on rv
    public void makeClerckTypeRequest() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<NewClerck[]> myClerkAndClient = mApiService.clerckList();
        mLoadingClients.setVisibility(View.VISIBLE);
        myClerkAndClient.enqueue(new Callback<NewClerck[]>() {
            @Override
            public void onResponse(Call<NewClerck[]> call, Response<NewClerck[]> response) {
                mLoadingClients.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null) {
                    clerckdata.addAll(Arrays.asList(response.body()));
                    if (clerckdata.size() != 0) {
                        ArrayList<SpinnerPojo> clerckTypeList = new ArrayList<SpinnerPojo>();
                        for (int i = 0; i < response.body().length; i++) {
                            if (clerckTypeList != null) {
                                clerckTypeList.add(new SpinnerPojo(((NewClerck) (response.body()[i])).getClerckId(),
                                        ((NewClerck) (response.body()[i])).getClerckName()));
                                setAdapter(clerckTypeList);
                            }
                        }
                    }
                }
            }

            private void setAdapter(ArrayList<SpinnerPojo> clerckTypeList) {
                if (clerckTypeList != null) {
                    ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                            android.R.layout.simple_list_item_1, clerckTypeList);
                    adp1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    mSpClerck.setAdapter(adp1);
                    for (int i = 0; i < clerckTypeList.size(); i++) {
                        if (clerckTypeList.get(i).getCityID() == responseClerckNameId) {
                            mSpClerck.setSelection(i, true);
                        }
                    }
                }
            }

            @Override
            public void onFailure(Call<NewClerck[]> call, Throwable t) {
                mLoadingClients.setVisibility(View.GONE);
                Toasts.failureToast(getContext());
//
            }
        });

    }

    //name of all corporate client
    public void makeCorporateReq() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        mLoadingClients.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<ClientName[]> allClients = mApiService.corporateClient(1);
        allClients.enqueue(new Callback<ClientName[]>() {
            @Override
            public void onResponse(Call<ClientName[]> call, Response<ClientName[]> response) {
                mLoadingClients.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    clientdata.clear();
                    clientTypeList.clear();
                    clientdata.addAll(Arrays.asList(response.body()));
                    if (clientdata.size() != 0) {
                        for (int i = 0; i < response.body().length; i++) {
                            clientTypeList.add(new SpinnerPojo(((ClientName) (response.body()[i])).getClientId(),
                                    ((ClientName) (response.body()[i])).getClientName()));
                        }
                        if (clientTypeList != null) {
                            setAdapter1(clientTypeList);
                        }
                    }
                }
            }

            private void setAdapter1(ArrayList<SpinnerPojo> clientTypeList) {
                if (clientTypeList != null && getContext()!=null) {
                    ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                            R.layout.spinner_item, clientTypeList);
                    mUpdateClient.setThreshold(1);
                    mUpdateClient.setAdapter(adp1);
                    mUpdateClient.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            Object item = parent.getItemAtPosition(position);
                            if (item instanceof SpinnerPojo) {
                                SpinnerPojo spinnerPojo = (SpinnerPojo) item;
                                responseClientNameId = spinnerPojo.getCityID();
                            }
                        }
                    });
                }
            }

            @Override
            public void onFailure(Call<ClientName[]> call, Throwable t) {
                mLoadingClients.setVisibility(View.GONE);
                Toasts.failureToast(getContext());

            }
        });

    }

    //name of all private clients and showing them on rv
    public void makePrivateClient() {
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        mLoadingClients.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<ClientName[]> allClients = mApiService.privateClient(2);
        allClients.enqueue(new Callback<ClientName[]>() {
            @Override
            public void onResponse(Call<ClientName[]> call, Response<ClientName[]> response) {
                mLoadingClients.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    clientdata.clear();
                    clientTypeList.clear();
                    clientdata.addAll(Arrays.asList(response.body()));
                    if (clerckdata.size() != 0) {
                        for (int i = 0; i < response.body().length; i++) {

                            clientTypeList.add(new SpinnerPojo(((ClientName) (response.body()[i])).getClientId(),
                                    ((ClientName) (response.body()[i])).getClientName()));
                        }
                        if (clientTypeList != null) {
                            setAdapter1(clientTypeList);
                        }
                    }
                }
            }

            private void setAdapter1(ArrayList<SpinnerPojo> clientTypeList) {
                if (clientTypeList != null && getContext()!=null) {
                    ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                            R.layout.spinner_item, clientTypeList);
                    mUpdateClient.setThreshold(1);
                    mUpdateClient.setAdapter(adp1);
                    mUpdateClient.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                            Object item = parent.getItemAtPosition(position);
                            if (item instanceof SpinnerPojo) {
                                SpinnerPojo spinnerPojo = (SpinnerPojo) item;
                                responseClientNameId = spinnerPojo.getCityID();
                            }
                        }
                    });

                }
            }

            @Override
            public void onFailure(Call<ClientName[]> call, Throwable t) {
                mLoadingClients.setVisibility(View.GONE);
                Toasts.failureToast(getContext());

            }
        });

    }

    //setting values on radio button
    public void settingSpinnerValue() {

        if (mPrivateClient.isChecked()) {
            clientType = 2;//private client
            getClientName = mUpdateClient.getText().toString().trim();
            getCleckName = mClerckName.getText().toString().trim();
            if (getClientName.length() == 0) {
                mUpdateClient.setError("Required");
                mUpdateClient.requestFocus();
            } else {
                viewPager.setCurrentItem(1);
                viewPager.setOnTouchListener(new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent event) {
                        return false;
                    }
                });
                mUpdateClient.setText("");
                mClerckName.setText("");
                Toasts.toast(getContext(), GlobalVariable.save);
                fragClerkAndClients.privateClient(clientType, responseClientNameId, responseClerckNameId, getClientName, getCleckName);
                Log.e("clientName", "null " + responseClientNameId);

            }
        } else {
            clientType = 1;//coporate clients
            getClientName = mUpdateClient.getText().toString().trim();
            getCleckName = mClerckName.getText().toString().trim();
            DeptartmentName = mUpdateDeptName.getText().toString().trim();

            if (getClientName.length() == 0) {
                mUpdateClient.setError("Required");
                mUpdateClient.requestFocus();
            } else {
                viewPager.setCurrentItem(1);
                viewPager.setOnTouchListener(new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent event) {
                        return false;
                    }
                });
                mUpdateClient.setText("");
                mClerckName.setText("");
                mUpdateDeptName.setText("");
                Toasts.toast(getContext(), GlobalVariable.save);
                fragClerkAndClients.sendDataBack(clientType, responseClientNameId, responseClerckNameId, DeptNameID, getClientName, getCleckName, DeptartmentName);

            }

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

    //name of all department of corporate client
    public void makeDeptRequest() {
//        mLoadingClients.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(getContext()).create(APIService.class);
        Call<DepartmentList[]> allClients = mApiService.DeptName(responseClientNameId);
        allClients.enqueue(new Callback<DepartmentList[]>() {
            @Override
            public void onResponse(Call<DepartmentList[]> call, Response<DepartmentList[]> response) {
//                mLoadingClients.setVisibility(View.GONE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    clientdata.clear();
                    updateDdeptName.addAll(Arrays.asList(response.body()));
                    clientTypeList1.clear();
                    if (updateDdeptName.size() != 0) {
                        for (int i = 0; i < response.body().length; i++) {
                            clientTypeList1.add(new SpinnerPojo(response.body()[i].getClientDepartmentId(), response.body()[i].getDepartmentName()
                            ));
                        }
                        if (clientTypeList1 != null) {
                            setAdapter11(clientTypeList1);
                        }
                    }
                }
            }

            @Override
            public void onFailure(Call<DepartmentList[]> call, Throwable t) {
                Toasts.failureToast(getContext());
            }
        });
    }

    private void setAdapter11(ArrayList<SpinnerPojo> deptName) {
        if (deptName != null && getContext()!=null) {
            ArrayAdapter<SpinnerPojo> adp1 = new ArrayAdapter<SpinnerPojo>(getContext(),
                    R.layout.spinner_item, deptName);
            mSpDeptType.setAdapter(adp1);
            for (int i = 0; i < deptName.size(); i++) {
                if (deptName.get(i).getCityID() == DeptNameID) {
                    mSpDeptType.setSelection(i, true);
                }
            }
        }
    }
}









