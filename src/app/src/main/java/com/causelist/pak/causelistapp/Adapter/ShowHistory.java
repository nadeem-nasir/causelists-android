package com.causelist.pak.causelistapp.Adapter;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.HearingHistory;
import com.causelist.pak.causelistapp.Modal.UpdateHistory;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/18/2018.
 */

public class ShowHistory extends RecyclerView.Adapter<ShowHistory.MyViewHolder> {

    APIService mApiService;
    SharedPreferences deletePrefs;
    String Token;
    Context context;
    int historyId, caseId;

    String mHistoryDate, mCourtName, mCaseProdeding;


    //    OnItemClick mCallback;
    private ArrayList<HearingHistory> myhistory;
    int adbPosition;

    public ShowHistory(ArrayList<HearingHistory> data, Context context) {
        this.myhistory = data;
        this.context = context;
//        this.mCallback=mCallback;
    }

//    public ShowHistory(ArrayList<HearingHistory> historydata, Context applicationContext) {
//    }

    @Override
    public ShowHistory.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                       int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.update_history, parent, false);
        ShowHistory.MyViewHolder myViewHolder = new ShowHistory.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final ShowHistory.MyViewHolder holder, final int listPosition) {

        TextView txtHearingDate = holder.txtCaseHearingDate;
        if (myhistory.get(listPosition).getCaseHearingDate() != null) {
            txtHearingDate.setText(myhistory.get(listPosition).getCaseHearingDate().substring(0, 10));
        }
        TextView txthearingDate = holder.txtCaseCourtName;
        if (myhistory.get(listPosition).getCaseCourtName() != null) {
            txthearingDate.setText(myhistory.get(listPosition).getCaseCourtName());
        }
        EditText txtCasseProceding = holder.txtCaseProceding;
        if (myhistory.get(listPosition).getCaseProceeding() != null) {
            txtCasseProceding.setText(myhistory.get(listPosition).getCaseProceeding());
        }
    }

    @Override
    public int getItemCount() {
        return myhistory.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        EditText txtCaseHearingDate, txtCaseCourtName;
        EditText txtCaseProceding;
        ImageButton mDeleteHistory;
        public Button mUpdateHistory;
        ProgressBar mUpdatingHistory;


        public MyViewHolder(View itemView) {
            super(itemView);
            this.txtCaseHearingDate = (EditText) itemView.findViewById(R.id.et_history_hearing_date);
            txtCaseHearingDate.setOnClickListener(this);

            this.txtCaseCourtName = (EditText) itemView.findViewById(R.id.et_history_court_name);
//            txtCaseCourtName.addTextChangedListener(this);

            this.txtCaseProceding = (EditText) itemView.findViewById(R.id.et_history_hearing_procedings);
//            txtCaseHearingDate.addTextChangedListener(this);


            this.mUpdatingHistory = (ProgressBar) itemView.findViewById(R.id.bp_city_show);
            this.mDeleteHistory = (ImageButton) itemView.findViewById(R.id.ib_delete_history);
            this.mDeleteHistory.setOnClickListener(this);
            this.mUpdateHistory = (Button) itemView.findViewById(R.id.btn_update_history);
            this.mUpdateHistory.setOnClickListener(this);

        }

        @Override
        public void onClick(final View v) {


            adbPosition = getAdapterPosition();
            final int position = v.getId();

            if (myhistory.get(adbPosition).getCaseHearingId() != null) {
                historyId = myhistory.get(adbPosition).getCaseHearingId();
            }
            if (myhistory.get(adbPosition).getCaseId() != null) {

                caseId = myhistory.get(adbPosition).getCaseId();
            }

            mHistoryDate = txtCaseHearingDate.getText().toString();
            mCourtName = txtCaseCourtName.getText().toString();
            mCaseProdeding = txtCaseProceding.getText().toString();


            switch (position) {

                case R.id.et_history_hearing_date:

                    final java.util.Calendar calendar1 = java.util.Calendar.getInstance();
                    int yy1 = calendar1.get(java.util.Calendar.YEAR);
                    int mm1 = calendar1.get(java.util.Calendar.MONTH);
                    int dd1 = calendar1.get(java.util.Calendar.DAY_OF_MONTH);
                    DatePickerDialog datePicker1 = new DatePickerDialog(v.getContext(), new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                            String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                    + "-" + String.valueOf(dayOfMonth);
                            txtCaseHearingDate.setText(date);
                            // tfDate.setText(date);
                        }
                    }, yy1, mm1, dd1);
                    datePicker1.show();
                    break;


                case R.id.btn_update_history:
                    if (txtCaseCourtName.getText().toString().length() == 0) {
                        txtCaseCourtName.setError("Required");
                        txtCaseCourtName.requestFocus();
                    } else if (txtCaseProceding.getText().toString().length() == 0) {
                        txtCaseProceding.setError("Required");
                        txtCaseProceding.requestFocus();

                    } else {

                        UpdateHistory updateHistory = new UpdateHistory();
                        updateHistory.setCaseId(caseId);
                        updateHistory.setCaseHearingId(historyId);
                        updateHistory.setCaseHearingDate(mHistoryDate);
                        updateHistory.setCaseCourtName(mCourtName);
                        updateHistory.setCaseProceeding(mCaseProdeding);
                        updateHistory.setCase1("");

                        mUpdatingHistory.setVisibility(View.VISIBLE);
                        mApiService = RetrofitClient.getClient(context).create(APIService.class);
                        Call<Void> myUpdateHistory = mApiService.updateHistory(updateHistory);
                        myUpdateHistory.enqueue(new Callback<Void>() {
                            @Override
                            public void onResponse(Call<Void> call, Response<Void> response) {
                                mUpdatingHistory.setVisibility(View.GONE);
                                if (response.code() == 200) {
                                    Toasts.updateToast(v.getContext());
                                } else {
                                    switch (response.code()) {

                                        case 500:
                                            Toasts.serverError(v.getContext());
                                            break;
                                        case 401:
                                            Toasts.unAuthorized(v.getContext());
                                            break;
                                        default:
                                            Toasts.defaultError(v.getContext());
                                            break;

                                    }
                                }
                            }

                            @Override
                            public void onFailure(Call<Void> call, Throwable t) {
                                mUpdatingHistory.setVisibility(View.GONE);
                                Toasts.failureToast(v.getContext());
                            }
                        });

                    }
//                    Toast.makeText(v.getContext(), "click", Toast.LENGTH_LONG).show();
                    break;


                case R.id.ib_delete_history:

                    deletePrefs = v.getContext().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                    Token = deletePrefs.getString("Token", null);

                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
                    Call<Void> deletingHistory = mApiService.deleteHistory(historyId);
                    mUpdatingHistory.setVisibility(View.VISIBLE);
                    deletingHistory.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            mUpdatingHistory.setVisibility(View.GONE);
                            if (response.code() == 204 && response.isSuccessful()) {

                                myhistory.remove(adbPosition);
                                notifyItemRemoved(adbPosition);
                                notifyDataSetChanged();
                                Toasts.deleteToast(v.getContext());
                            } else {

                                switch (response.code()) {
                                    case 404:
                                        Toasts.notFound(v.getContext());
                                        break;
                                    case 500:
                                        Toasts.serverError(v.getContext());
                                        break;
                                    case 401:
                                        Toasts.unAuthorized(v.getContext());
                                        break;
                                    default:
                                        Toasts.defaultError(v.getContext());
                                        break;
                                }
                            }
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            mUpdatingHistory.setVisibility(View.GONE);
                            Toasts.failureToast(v.getContext());
                        }
                    });
                    break;
            }


        }


    }


}