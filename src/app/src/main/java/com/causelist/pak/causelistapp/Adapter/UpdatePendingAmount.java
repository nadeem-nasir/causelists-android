package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.City.AddNewCityActivity;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.PendingAmount;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.OnItemClick;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/2/2018.
 */

public class UpdatePendingAmount extends RecyclerView.Adapter<UpdatePendingAmount.MyViewHolder> {

    private ArrayList<PendingAmount> myPendingAmount;
    Context context;
    Boolean checkBoxValue;
    APIService mApiService;
    SharedPreferences deletePrefsClerck;
    String Token;


//    public static interface OnItemClick {
//        void onClick(int value);
//    }

    private OnItemClick mCallback;


    public UpdatePendingAmount(ArrayList<PendingAmount> availablecourtName1, Context applicationContext) {
        this.myPendingAmount = availablecourtName1;
        this.context = applicationContext;
//        this.mCallback=mCallback1;
    }


    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView mCasePreviousDate, mCaseNextDate, mClientName, mCaseName, mCaseProceding, mCaseRemainingAmount;
        EditText mNextAmonut;
        Button mUpdatePayment;
        ProgressBar mPbUpdatingAmount;


//        CheckBox mCheckBox;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.mPbUpdatingAmount = (ProgressBar) itemView.findViewById(R.id.bp_update_amount);
            this.mCasePreviousDate = (TextView) itemView.findViewById(R.id.tv_payment_previous_date);
            this.mCaseNextDate = (TextView) itemView.findViewById(R.id.tv_payment_next_date);
            this.mCaseName = (TextView) itemView.findViewById(R.id.tv_payment_client_name);
            this.mClientName = (TextView) itemView.findViewById(R.id.tv_payment_case_name);
            this.mCaseProceding = (TextView) itemView.findViewById(R.id.tv_payment_case_proceding);
            this.mCaseRemainingAmount = (TextView) itemView.findViewById(R.id.tv_payment_remaining_amount);
            this.mNextAmonut = (EditText) itemView.findViewById(R.id.et_payment_next_amount);

            this.mUpdatePayment = (Button) itemView.findViewById(R.id.btn_update_payment);
            mUpdatePayment.setOnClickListener(this);


            mNextAmonut.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//                        mUpdatePayment.setEnabled(false);
                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {


//                    mUpdatePayment.setEnabled(true);

                }

                @Override
                public void afterTextChanged(Editable editable) {


//                    mUpdatePayment.setEnabled(true);
                    getReadyText();
                }
            });
        }

        public void getReadyText() {


            if (mNextAmonut.getText().toString().length() == 0) {
                mUpdatePayment.setVisibility(View.VISIBLE);
                mUpdatePayment.setEnabled(false);

            } else {
                mUpdatePayment.setEnabled(true);
                mUpdatePayment.setVisibility(View.VISIBLE);

            }
        }


        @Override
        public void onClick(final View view) {
            int adbPosition = getAdapterPosition();
            int position = view.getId();

            PendingAmount pendingAmount = new PendingAmount();
            pendingAmount.setCaseId(myPendingAmount.get(adbPosition).getCaseId());
            pendingAmount.setCaseName(myPendingAmount.get(adbPosition).getCaseName());
            pendingAmount.setCaseNextDate(myPendingAmount.get(adbPosition).getCaseNextDate());
            pendingAmount.setCaseRemainingAmount(myPendingAmount.get(adbPosition).getCaseRemainingAmount());
            pendingAmount.setCaseProceeding(myPendingAmount.get(adbPosition).getCaseProceeding());
            pendingAmount.setCasePreviousDate(myPendingAmount.get(adbPosition).getCasePreviousDate());
            pendingAmount.setClientName(myPendingAmount.get(adbPosition).getClientName());
            pendingAmount.setClientId(myPendingAmount.get(adbPosition).getClientId());
            pendingAmount.setLawyerId(myPendingAmount.get(adbPosition).getLawyerId());
            if (mNextAmonut.getText().toString().length() != 0) {
                pendingAmount.setCaseNextAmount(Integer.parseInt(mNextAmonut.getText().toString().trim()));
            } else {
                Toast.makeText(view.getContext(), "Enter value in edit box", Toast.LENGTH_LONG).show();

            }
//           } pendingAmount.;
//            int myEditTest=mNextAmonut.getText();
//            pendingAmount.setCaseNextAmount(mNextAmonut.getText());


            switch (position) {

                case R.id.btn_update_payment:


                    deletePrefsClerck = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                    Token = deletePrefsClerck.getString("Token", null);
                    mPbUpdatingAmount.setVisibility(View.VISIBLE);
                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
                    retrofit2.Call<Void> myUpdateAmount = mApiService.UpdatePendingAmount(pendingAmount);
                    myUpdateAmount.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(retrofit2.Call<Void> call, Response<Void> response) {
                            mPbUpdatingAmount.setVisibility(View.GONE);
                            if (response.code() == 200) {
                                mNextAmonut.setText("");
                                Toasts.updateToast(view.getContext());
                                Log.e("ADB", "" + response.code());
                            }
                            else{
                                switch (response.code()){
                                    case 404:
                                        Toasts.notFound(view.getContext());
                                        break;
                                    case 500:
                                        Toasts.serverError(view.getContext());
                                        break;
                                    case 401:
                                        Toasts.unAuthorized(view.getContext());
                                        break;
                                    default:
                                        Toasts.defaultError(view.getContext());
                                        break;
                                }
                            }
                        }

                        @Override
                        public void onFailure(retrofit2.Call<Void> call, Throwable t) {
                           Toasts.updateToast(view.getContext());
//                            Log.e("error",t.toString());
                            mPbUpdatingAmount.setVisibility(View.GONE);
                        }
                    });
                    break;
//                case R.id.btn_update_message:

            }
        }

    }

    @Override
    public UpdatePendingAmount.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                               int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.actvity_pending_amount, parent, false);


        UpdatePendingAmount.MyViewHolder myViewHolder = new UpdatePendingAmount.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final UpdatePendingAmount.MyViewHolder holder, final int listPosition) {


        TextView textViewPreviousDate = holder.mCasePreviousDate;
        TextView textViewNextDate = holder.mCaseNextDate;
        TextView textViewCaseName = holder.mCaseName;
        TextView textViewClientName = holder.mClientName;
        TextView textViewCaseProceding = holder.mCaseProceding;
        TextView textViewCaseRemainingAmount = holder.mCaseRemainingAmount;

        if (myPendingAmount.get(listPosition).getCasePreviousDate() != null) {
            textViewPreviousDate.setText(myPendingAmount.get(listPosition).getCasePreviousDate().substring(0, 10));
        }
        if (myPendingAmount.get(listPosition).getCaseNextDate() != null) {
            textViewNextDate.setText(myPendingAmount.get(listPosition).getCaseNextDate().substring(0, 10));
        }
        if (myPendingAmount.get(listPosition).getCaseName() != null) {
            textViewCaseName.setText(myPendingAmount.get(listPosition).getCaseName());
        }
        if (myPendingAmount.get(listPosition).getClientName() != null) {
            textViewClientName.setText(myPendingAmount.get(listPosition).getClientName());
        }
        if (myPendingAmount.get(listPosition).getCaseProceeding() != null) {
            textViewCaseProceding.setText(myPendingAmount.get(listPosition).getCaseProceeding());
        }
        if (myPendingAmount.get(listPosition).getCaseRemainingAmount() != null) {
            textViewCaseRemainingAmount.setText(String.valueOf(myPendingAmount.get(listPosition).getCaseRemainingAmount()));
        }
    }

    @Override
    public int getItemCount() {
        return myPendingAmount.size();
    }

}


