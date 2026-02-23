package com.causelist.pak.causelistapp.Adapter;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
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

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Activity.myCases.CaseHistory;
import com.causelist.pak.causelistapp.Activity.myCases.CaseNotes;
import com.causelist.pak.causelistapp.Activity.myCases.DownloadShowNotes;
import com.causelist.pak.causelistapp.Activity.myCases.UpdatedTransforCourt;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.Modal.UpdateDailyCaseList;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/18/2018.
 */

public class DailyCaseListAdp extends RecyclerView.Adapter<DailyCaseListAdp.MyViewHolder> {
    Intent smsIntent = null;
    APIService mApiService;
    SharedPreferences deletePrefs;
    String Token, mCaseStatus;
    Context context;
    private ArrayList<TodayCase1> myDailyCases;
    int adbPosition, caseId, courtId;
    String completeSms, courtname, clientName, caseName, caseProceding, clientPhone, mCaseNextDate, courtAndCity;
    private ClickListener mCallback;


    public DailyCaseListAdp(ArrayList<TodayCase1> data, Context context) {
        this.myDailyCases = data;
        this.context = context;
    }

    @Override
    public DailyCaseListAdp.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                            int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_show_hearing_history, parent, false);
        DailyCaseListAdp.MyViewHolder myViewHolder = new DailyCaseListAdp.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final DailyCaseListAdp.MyViewHolder holder, final int listPosition) {

        TextView txtPreviousDate = holder.txtPreviousDate;
        if (myDailyCases.get(listPosition).getCasePreviousDate() != null) {
            txtPreviousDate.setText(myDailyCases.get(listPosition).getCasePreviousDate().substring(0, 10));
        }

        TextView txtCaseName = holder.txtCaseName;
        if (myDailyCases.get(listPosition).getCaseName() != null) {
            txtCaseName.setText(myDailyCases.get(listPosition).getCaseName());
        }
        TextView txtCaseCourtName = holder.txtCaseCourtName;
        if (myDailyCases.get(listPosition).getCaseCourtName() != null) {
            if (myDailyCases.get(listPosition).getCourtCityName() != null) {
                courtAndCity = myDailyCases.get(listPosition).getCaseCourtName() + " "
                        + myDailyCases.get(listPosition).getCourtCityName();
                txtCaseCourtName.setText(courtAndCity);
            } else {
                courtAndCity = myDailyCases.get(adbPosition).getCaseCourtName() + " city court name";
                txtCaseCourtName.setText(courtAndCity);
            }
        } else {
            txtCaseCourtName.setText("case name, city name");
        }
        EditText txtCaseStatus = holder.txtCaseStatus;
        if (myDailyCases.get(listPosition).getCaseProceeding() != null) {

            txtCaseStatus.setText(myDailyCases.get(listPosition).getCaseProceeding().toString());
        }
        EditText caseNextDate = holder.etCaseNextDate;
        if (myDailyCases.get(listPosition).getCaseNextDate() != null) {
            caseNextDate.setText(myDailyCases.get(listPosition).getCaseNextDate().substring(0, 10));
        }
    }


    @Override
    public int getItemCount() {
        return myDailyCases.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtPreviousDate, txtCaseName, txtCaseCourtName;
        EditText txtCaseStatus, etCaseNextDate;
        ImageButton mDeleteHistory;
        Button updateTodayCase;
        ProgressBar mProgressBar;
        CardView mContainer;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.txtPreviousDate = (TextView) itemView.findViewById(R.id.tv_case_hearing_date);
            this.txtCaseName = (TextView) itemView.findViewById(R.id.tv_hearing_court_name);
            this.txtCaseCourtName = (TextView) itemView.findViewById(R.id.tv_hearing_procedings);
            this.txtCaseStatus = (EditText) itemView.findViewById(R.id.et_case_status);
            this.etCaseNextDate = (EditText) itemView.findViewById(R.id.et_next_date);
            this.etCaseNextDate.setOnClickListener(this);
            this.updateTodayCase = (Button) itemView.findViewById(R.id.btn_update_case);
            updateTodayCase.setOnClickListener(this);
            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_city_show);
            mDeleteHistory = (ImageButton) itemView.findViewById(R.id.ib_delete_history);
            mDeleteHistory.setVisibility(View.GONE);
            mContainer = (CardView) itemView.findViewById(R.id.cv_update_history);
            mContainer.setOnClickListener(this);
        }

        @Override
        public void onClick(final View v) {
            adbPosition = getAdapterPosition();
            final int position = v.getId();
            switch (position) {
                case R.id.et_next_date:
                    final java.util.Calendar calendar1 = java.util.Calendar.getInstance();
                    int yy1 = calendar1.get(java.util.Calendar.YEAR);
                    int mm1 = calendar1.get(java.util.Calendar.MONTH);
                    int dd1 = calendar1.get(java.util.Calendar.DAY_OF_MONTH);
                    DatePickerDialog datePicker1 = new DatePickerDialog(v.getContext(), new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                            String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                    + "-" + String.valueOf(dayOfMonth);
                            etCaseNextDate.setText(date);
                        }
                    }, yy1, mm1, dd1);
                    datePicker1.show();
                    break;


                case R.id.cv_update_history:
                    completeSms = clientName + " , " + caseName + " , " + caseProceding + " , " + mCaseNextDate;

                    caseId = myDailyCases.get(adbPosition).getCaseId();
                    if (myDailyCases.get(adbPosition).getCaseCourtName() != null) {
                        courtname = myDailyCases.get(adbPosition).getCaseCourtName();
                    }

                    if (myDailyCases.get(adbPosition).getCaseName() != null) {
                        caseName = myDailyCases.get(adbPosition).getCaseName();
                    }
                    if (myDailyCases.get(adbPosition).getCaseProceeding() != null) {
                        caseProceding = myDailyCases.get(adbPosition).getCaseProceeding();
                    }
                    if (myDailyCases.get(adbPosition).getCaseNextDate() != null) {
                        mCaseNextDate = myDailyCases.get(adbPosition).getCaseNextDate().substring(0, 10);
                    }
                    if (myDailyCases.get(adbPosition).getCaseClient() != null) {
                        if (myDailyCases.get(adbPosition).getCaseClient().getClientPhoneNumber1() != null) {
                            clientPhone = myDailyCases.get(adbPosition).getCaseClient().getClientPhoneNumber1();
                        }
                    }
                    if (myDailyCases.get(adbPosition).getCaseClient() != null) {
                        if (myDailyCases.get(adbPosition).getCaseClient().getClientName() != null) {
                            clientName = myDailyCases.get(adbPosition).getCaseClient().getClientName();
                        }
                    }

                    final Dialog dialog = new Dialog(v.getContext());
                    dialog.setContentView(R.layout.popup_window);
                    View myView = (View) dialog.findViewById(R.id.first);
                    myView.setVisibility(View.GONE);
                    Button mCaseHistory = (Button) dialog.findViewById(R.id.alert_btn_case_history);
                    mCaseHistory.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent gotoHistory = new Intent(v.getContext(), CaseHistory.class);
                            gotoHistory.putExtra("caseId", caseId);
                            v.getContext().startActivity(gotoHistory);
                            dialog.dismiss();
                        }
                    });
                    Button mOpenCase = (Button) dialog.findViewById(R.id.alert_btn_open);
                    mOpenCase.setVisibility(View.GONE);
                    View mView = (View) dialog.findViewById(R.id.v_two);
                    mView.setVisibility(View.GONE);

                    Button mDecidedCases = (Button) dialog.findViewById(R.id.alert_btn_case_decided);
                    mDecidedCases.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(final View v) {
                            dialog.dismiss();
                            mProgressBar.setVisibility(View.VISIBLE);
                            mApiService = RetrofitClient.getClient(v.getContext()).create(APIService.class);
                            Call<ResponseBody> decidedCases = mApiService.decidedCases(caseId);
                            decidedCases.enqueue(new Callback<ResponseBody>() {
                                @Override
                                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                    mProgressBar.setVisibility(View.GONE);
                                    if (response.code() == 200) {
                                        Toasts.toast(v.getContext(), "Case marked as decided");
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
                                public void onFailure(Call<ResponseBody> call, Throwable t) {
                                    mProgressBar.setVisibility(View.GONE);
                                    Toasts.failureToast(v.getContext());
                                    Log.e("fail", "hkk" + t.toString());
                                }
                            });
                        }
                    });


                    Button mEmail = (Button) dialog.findViewById(R.id.alert_btn_case_email);
                    mEmail.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(final View v) {
                            dialog.dismiss();
                            mProgressBar.setVisibility(View.VISIBLE);
                            mApiService = RetrofitClient.getClient(v.getContext()).create(APIService.class);
                            Call<ResponseBody> sendCaseEmail = mApiService.caseEmail(caseId);
                            sendCaseEmail.enqueue(new Callback<ResponseBody>() {
                                @Override
                                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                    mProgressBar.setVisibility(View.GONE);
                                    if (response.code() == 200) {

                                        Toasts.toast(v.getContext(), GlobalVariable.email);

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
                                public void onFailure(Call<ResponseBody> call, Throwable t) {
                                    Toasts.failureToast(v.getContext());
                                    mProgressBar.setVisibility(View.GONE);


                                }
                            });


                        }
                    });


                    Button mUpdate = (Button) dialog.findViewById(R.id.alert_btn_update);
                    mUpdate.setVisibility(View.GONE);

                    Button mCaseNotes = (Button) dialog.findViewById(R.id.alert_btn_create_notes);
                    mCaseNotes.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            Intent gotoNotes = new Intent(v.getContext(), CaseNotes.class);
//                            Toast.makeText(v.getContext(), "case id " + caseId, Toast.LENGTH_LONG).show();
                            gotoNotes.putExtra("caseId", caseId);
                            v.getContext().startActivity(gotoNotes);
//                            Toast.makeText(v.getContext(), "Clicked at Case Notes", Toast.LENGTH_LONG).show();
                        }
                    });
                    Button mViewCaseNotes = (Button) dialog.findViewById(R.id.alert_btn_view_notes);
                    mViewCaseNotes.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                            Intent gotoViewCaseNotes = new Intent(view.getContext(), DownloadShowNotes.class);
                            gotoViewCaseNotes.putExtra("caseID", caseId);
                            view.getContext().startActivity(gotoViewCaseNotes);

                        }
                    });

                    Button mMessage = (Button) dialog.findViewById(R.id.alert_btn_message);
                    mMessage.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            completeSms = clientName + "  , " + courtname + " , " + caseName + " , " + caseProceding + " , " + mCaseNextDate;
                            if (clientPhone != null && completeSms != null) {
                                smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:" + clientPhone));
                                smsIntent.putExtra("sms_body", completeSms);
                            } else {
                                if (completeSms != null) {
                                    smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:"));
                                    smsIntent.putExtra("sms_body", completeSms);
                                } else {
                                    smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:"));
                                    smsIntent.putExtra("sms_body", "");
                                }
                            }
                            try {
                                v.getContext().startActivity(smsIntent);
                                clientPhone = "";
                                completeSms="";
                                Log.i("Finished sending SMS...", "");
                            } catch (android.content.ActivityNotFoundException ex) {
                                Log.e("smsFailed1", ex.toString());
                                Toast.makeText(v.getContext(),
                                        "SMS failed, please try again later.", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });


                    Button mTransforCourt = (Button) dialog.findViewById(R.id.alert_btn_change_court);
                    mTransforCourt.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            Intent mgotoTransforCourt = new Intent(v.getContext(), UpdatedTransforCourt.class);
                            mgotoTransforCourt.putExtra("caseId", caseId);
                            mgotoTransforCourt.putExtra("courtId", courtId);

                            v.getContext().startActivity(mgotoTransforCourt);
//                            Toast.makeText(v.getContext(),"clicked",Toast.LENGTH_LONG).show();
                        }
                    });


                    Button mDelete = (Button) dialog.findViewById(R.id.alert_btn_delete);
                    mDelete.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(final View v) {

                            dialog.dismiss();
                            mApiService = RetrofitClient.getClient(context).create(APIService.class);
                            Call<Void> deletingCase = mApiService.deleteTodayCase(caseId);
                            mProgressBar.setVisibility(View.VISIBLE);
                            deletingCase.enqueue(new Callback<Void>() {
                                @Override
                                public void onResponse(Call<Void> call, Response<Void> response) {
                                    mProgressBar.setVisibility(View.GONE);
                                    if (response.code() == 204 || response.code() == 404) {
                                        myDailyCases.remove(adbPosition);
                                        notifyItemRemoved(adbPosition);
                                        notifyDataSetChanged();
                                        Toasts.deleteToast(v.getContext());
                                    } else {

                                        switch (response.code()) {

                                            case 400:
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
                                    mProgressBar.setVisibility(View.GONE);
                                    Toasts.failureToast(v.getContext());
                                }

                            });


                        }
                    });
                    Button mCancel = (Button) dialog.findViewById(R.id.alert_btn_cancel);
                    mCancel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });
                    dialog.show();
                    break;


                case R.id.btn_update_case:
                    mCaseStatus = txtCaseStatus.getText().

                            toString().

                            trim();

                    mCaseNextDate = etCaseNextDate.getText().

                            toString().

                            trim();
                    if (mCaseNextDate.length() == 0)

                    {
                        etCaseNextDate.setError("Required");
                        etCaseNextDate.requestFocus();
                    } else

                    {
                        UpdateDailyCaseList myUpdateTest = new UpdateDailyCaseList();
                        UpdateDailyCaseList myUpdateTest1 = new UpdateDailyCaseList();
                        int caseId = myDailyCases.get(adbPosition).getCaseId();
                        myUpdateTest.setOp("replace");
                        myUpdateTest.setPath("/caseNextDate");
                        myUpdateTest.setValue(mCaseNextDate);
                        myUpdateTest1.setOp("replace");
                        myUpdateTest1.setPath("/caseProceeding");
                        myUpdateTest1.setValue(mCaseStatus);
                        ArrayList<UpdateDailyCaseList> test = new ArrayList();
                        test.add(myUpdateTest);
                        test.add(myUpdateTest1);
                        mProgressBar.setVisibility(View.VISIBLE);

                        deletePrefs = v.getContext().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                        Token = deletePrefs.getString("Token", null);
                        mApiService = RetrofitClient.getClient(context).create(APIService.class);
                        retrofit2.Call<UpdateDailyCaseList> updatemyDailyCase = mApiService.updateDailyCases(caseId, test);
                        updatemyDailyCase.enqueue(new Callback<UpdateDailyCaseList>() {
                            @Override
                            public void onResponse(retrofit2.Call<UpdateDailyCaseList> call, Response<UpdateDailyCaseList> response) {
                                mProgressBar.setVisibility(View.GONE);
                                if (response.code() == 200) {
                                    Toasts.updateToast(v.getContext());
                                    Log.e("sex", "" + response.code());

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
                            public void onFailure(retrofit2.Call<UpdateDailyCaseList> call, Throwable t) {
                                mProgressBar.setVisibility(View.GONE);
                                Toasts.failureToast(v.getContext());
                            }
                        });
                        break;

                    }


            }
        }
    }
}