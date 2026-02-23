package com.causelist.pak.causelistapp.Activity.decideCases;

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
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

//import com.example.mubas.lawyerapp.Modal.CaseClient;

/**
 * Created by mubas on 1/18/2018.
 */

public class DecidedCasesADB extends RecyclerView.Adapter<DecidedCasesADB.MyViewHolder> {

    APIService mApiService;
    SharedPreferences deletePrefsClerck;
    String Token;
    Intent smsIntent = null;
    Context context;
    int adbPosition;
    String completeSms;
    //client and clerck
    int clientTypeId, clerckId, clientId, deptid;
    String clientName, clerCkName;
    //case Details
    String courtName, caseName, caseDesp, caseProceding, caseShelfNumber, departname;
    int caseId, courtId;
    //    case payment
    int settleAmount, paidAmount, remainingAmount;
    String clientPhone;
    //    Case events and status
    String caseNextDate, casePreviousDate, caseCreationDate, caseRemainderDate, counselPhone, counselName;
    Boolean caseType;
    String courtCityName, courtAndCity;
    View one, two, three, four, five, six, seven, eight, nine, ten;
    private ArrayList<TodayCase1> myTodayCase;

    public DecidedCasesADB(ArrayList<TodayCase1> data, Context context) {
        this.myTodayCase = data;
        this.context = context;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_today_case_item, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView textViewNextDate, textViewCaseName, textViewCourtName, textViewProceding,
                textMyClientName;
        TextView textViewprevious = holder.txtPreviesDate;
        textViewNextDate = holder.txtNextDate;
        textViewCaseName = holder.txtCaseName;
        textViewCourtName = holder.txtCourtName;
        textViewProceding = holder.txtCaseProcding;
        textMyClientName=holder.txtClientName;
        if(myTodayCase.get(listPosition).getCaseClient()!=null){
            if(myTodayCase.get(listPosition).getCaseClient().getClientName()!=null){
                textMyClientName.setText("Client name:" +myTodayCase.get(listPosition).getCaseClient().getClientName());
            }
            else {
                textMyClientName.setText("client name");
            }
        }

        if (myTodayCase.get(listPosition).getCasePreviousDate() != null) {
            textViewprevious.setText(myTodayCase.get(listPosition).getCasePreviousDate().substring(0, 10));
        } else {
            textViewprevious.setText("previous date");
        }

        if (myTodayCase.get(listPosition).getCaseNextDate() != null) {

            textViewNextDate.setText(myTodayCase.get(listPosition).getCaseNextDate().substring(0, 10));
        } else {
            textViewNextDate.setText("next date");
        }

        if (myTodayCase.get(listPosition).getCaseName() != null) {
            textViewCaseName.setText(myTodayCase.get(listPosition).getCaseName());
        }

        if (myTodayCase.get(listPosition).getCaseCourtName() != null) {
            if (myTodayCase.get(listPosition).getCourtCityName() != null) {
                courtAndCity = myTodayCase.get(listPosition).getCaseCourtName() + " , " + myTodayCase.get(listPosition).getCourtCityName();
                textViewCourtName.setText(courtAndCity);
            } else {
                courtAndCity = myTodayCase.get(listPosition).getCaseCourtName() + " , " + "court city name";
                textViewCourtName.setText(courtAndCity);
            }
        } else {
            courtAndCity = myTodayCase.get(listPosition).getCaseCourtName() + " court name, city name";
            textViewCourtName.setText(courtAndCity);
        }

        if (myTodayCase.get(listPosition).getCaseProceeding() != null) {
            textViewProceding.setText(myTodayCase.get(listPosition).getCaseProceeding());
        } else {
            textViewProceding.setText("case proceeding");
        }
    }

    @Override
    public int getItemCount() {
        return myTodayCase.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtPreviesDate,txtClientName, txtNextDate, txtCaseName, txtCourtName, txtCaseProcding;
        CardView mCardAlert;
        CheckBox mCheckBox;
        ProgressBar mProgressBar;

        public MyViewHolder(View itemView) {
            super(itemView);


            txtPreviesDate = (TextView) itemView.findViewById(R.id.tv_case_previous_date);
            txtNextDate = (TextView) itemView.findViewById(R.id.tv_case_next_date);
            txtCaseName = (TextView) itemView.findViewById(R.id.tv_case_name);
            txtCourtName = (TextView) itemView.findViewById(R.id.tv_court_name);
            txtCaseProcding = (TextView) itemView.findViewById(R.id.tv_case_procedding);
            txtClientName=(TextView) itemView.findViewById(R.id.tv_client_name);

            mCheckBox = (CheckBox) itemView.findViewById(R.id.cb_test);
            mCheckBox.setVisibility(View.GONE);

            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_delete_todo);

            mCardAlert = (CardView) itemView.findViewById(R.id.card_view);
            mCardAlert.setOnClickListener(this);


        }

        @Override
        public void onClick(View v) {
            adbPosition = getAdapterPosition();
            final int position = v.getId();


            if (myTodayCase.get(adbPosition).getCaseClient() != null) {
                if (myTodayCase.get(adbPosition).getCaseClient().getClientPhoneNumber1() != null)
                    clientPhone = myTodayCase.get(adbPosition).getCaseClient().getClientPhoneNumber1();
            }


            if (myTodayCase.get(adbPosition).getCaseCourtName() != null) {
                courtName = myTodayCase.get(adbPosition).getCaseCourtName();
            }
            if (myTodayCase.get(adbPosition).getCaseName() != null) {
                caseName = myTodayCase.get(adbPosition).getCaseName();
                if (myTodayCase.get(adbPosition).getCaseId() != null) {

                    caseId = myTodayCase.get(adbPosition).getCaseId();
                }
            }
            if (myTodayCase.get(adbPosition).getCaseProceeding() != null) {
                caseProceding = myTodayCase.get(adbPosition).getCaseProceeding();
            }
            if (myTodayCase.get(adbPosition).getCaseDescriptions() != null) {
                caseDesp = myTodayCase.get(adbPosition).getCaseDescriptions();
            }
            if (myTodayCase.get(adbPosition).getCaseShelfNumber() != null) {
                caseShelfNumber = myTodayCase.get(adbPosition).getCaseShelfNumber();
            }
//            values for case events
            if (myTodayCase.get(adbPosition).getCasePreviousDate() != null) {
                casePreviousDate = myTodayCase.get(adbPosition).getCasePreviousDate().substring(0, 10);
            }
            if (myTodayCase.get(adbPosition).getCaseNextDate() != null) {
                caseNextDate = myTodayCase.get(adbPosition).getCaseNextDate().substring(0, 10);
            }
            if (myTodayCase.get(adbPosition).getCaseCreationDate() != null) {
                caseCreationDate = myTodayCase.get(adbPosition).getCaseCreationDate().substring(0, 10);
            }
            if (myTodayCase.get(adbPosition).getCaseReminderDateTime() != null) {
                caseRemainderDate = myTodayCase.get(adbPosition).getCaseReminderDateTime().substring(0, 10);
            }
            caseType = myTodayCase.get(adbPosition).getCaseIsSensitive();
            if (myTodayCase.get(adbPosition).getCaseSettledAmount() != -1) {

                settleAmount = myTodayCase.get(adbPosition).getCaseSettledAmount();
            }
            if (myTodayCase.get(adbPosition).getCaseRemainingAmount() != null) {
                remainingAmount = myTodayCase.get(adbPosition).getCaseRemainingAmount();
            }
            if (myTodayCase.get(adbPosition).getCasePaidAmount() != null) {
                paidAmount = myTodayCase.get(adbPosition).getCasePaidAmount();

            }
            if (myTodayCase.get(adbPosition).getCaseOppositCounselPhone() != null) {
                counselPhone = myTodayCase.get(adbPosition).getCaseOppositCounselPhone();
            }
            if (myTodayCase.get(adbPosition).getCaseOppositCounselName() != null) {
                counselName = myTodayCase.get(adbPosition).getCaseOppositCounselName();
            }

            if (myTodayCase.get(adbPosition).getCaseId() != null) {
                caseId = myTodayCase.get(adbPosition).getCaseId();
            }
            if (myTodayCase.get(adbPosition).getCaseCourtId() != null) {

                courtId = myTodayCase.get(adbPosition).getCaseCourtId();

            }


            //            clerck and client data
            if (myTodayCase.get(adbPosition).getCaseClerckId() != null) {
                clerckId = myTodayCase.get(adbPosition).getCaseClerckId();
            }
            if (myTodayCase.get(adbPosition).getCaseClerckName() != null) {
                clerCkName = myTodayCase.get(adbPosition).getCaseClerckName();
            }
//            String testForNull= (myTodayCase.get(adbPosition).getCaseClient().getClientName()!=null);

            if (myTodayCase.get(adbPosition).getCaseClient() != null) {
                if (myTodayCase.get(adbPosition).getCaseClient().getClientName() != null) {
                    clientName = myTodayCase.get(adbPosition).getCaseClient().getClientName();
                }
                if (myTodayCase.get(adbPosition).getCaseClient().getClientId() != null) {
                    clientId = myTodayCase.get(adbPosition).getCaseClient().getClientId();
                }
                if (myTodayCase.get(adbPosition).getCaseClient().getClientTypeId() != null) {
                    clientTypeId = myTodayCase.get(adbPosition).getCaseClient().getClientTypeId();
                }
            }
            if (myTodayCase.get(adbPosition).getCaseClientDepartmentt() != null) {
                if (myTodayCase.get(adbPosition).getCaseClientDepartmentt().getClientDepartmentId() != null) {
                    deptid = myTodayCase.get(adbPosition).getCaseClientDepartmentt().getClientDepartmentId();

                }
                if (myTodayCase.get(adbPosition).getCaseClientDepartmentt().getDepartmentName() != null) {
                    departname = myTodayCase.get(adbPosition).getCaseClientDepartmentt().getDepartmentName();
                }
                if (myTodayCase.get(adbPosition).getCourtCityName() != null) {
                    courtCityName = myTodayCase.get(adbPosition).getCourtCityName();
                }

            }
            switch (position) {
                case R.id.card_view:
                    final Dialog dialog = new Dialog(v.getContext());
                    dialog.setContentView(R.layout.popup_window);

                    three = (View) dialog.findViewById(R.id.v_three);
                    three.setVisibility(View.GONE);
                    five = (View) dialog.findViewById(R.id.v_five);
                    five.setVisibility(View.GONE);
                    six = (View) dialog.findViewById(R.id.v_six);
                    six.setVisibility(View.GONE);
                    seven = (View) dialog.findViewById(R.id.v_seven);
                    seven.setVisibility(View.GONE);
                    Button mUpdate = (Button) dialog.findViewById(R.id.alert_btn_update);
                    mUpdate.setVisibility(View.GONE);
                    Button mCaseNotes = (Button) dialog.findViewById(R.id.alert_btn_create_notes);
                    mCaseNotes.setVisibility(View.GONE);
                    Button sendCaseStatus = (Button) dialog.findViewById(R.id.alert_btn_case_email);
                    sendCaseStatus.setVisibility(View.GONE);


                    Button mCaseHistory = (Button) dialog.findViewById(R.id.alert_btn_case_history);
                    mCaseHistory.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent gotoHistory = new Intent(v.getContext(), DecidedCaseHistory.class);
                            gotoHistory.putExtra("caseId", caseId);
                            v.getContext().startActivity(gotoHistory);
                            dialog.dismiss();
                        }
                    });
                    Button mOpenCase = (Button) dialog.findViewById(R.id.alert_btn_open);
                    mOpenCase.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(final View v) {
                            dialog.dismiss();
                            mProgressBar.setVisibility(View.VISIBLE);
                            mApiService = RetrofitClient.getClient(v.getContext()).create(APIService.class);
                            Call<ResponseBody> openCases = mApiService.markAsOpen(caseId);
                            openCases.enqueue(new Callback<ResponseBody>() {
                                @Override
                                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                    mProgressBar.setVisibility(View.GONE);
                                    if (response.code() == 200) {
                                        Toasts.toast(v.getContext(), "Case marked as open");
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
                                }
                            });
                        }
                    });


                    Button mDecidedCases = (Button) dialog.findViewById(R.id.alert_btn_case_decided);
                    mDecidedCases.setVisibility(View.GONE);

                    Button mMessage = (Button) dialog.findViewById(R.id.alert_btn_message);
                    mMessage.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            completeSms = clientName + " , " + caseName + " , " + caseProceding + " , " + caseNextDate;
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
                                completeSms = "";
                                Log.i("Finished sending SMS...", "");
                            } catch (android.content.ActivityNotFoundException ex) {
                                Log.e("smsFailed1", ex.toString());
                                Toast.makeText(v.getContext(),
                                        "SMS failed, please try again later.", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                    Button mViewCaseNotes = (Button) dialog.findViewById(R.id.alert_btn_view_notes);
                    mViewCaseNotes.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                            Intent gotoViewCaseNotes = new Intent(view.getContext(), DecidedDownloadShowNotes.class);
                            gotoViewCaseNotes.putExtra("caseID", caseId);
                            view.getContext().startActivity(gotoViewCaseNotes);

                        }
                    });

                    Button mTransforCourt = (Button) dialog.findViewById(R.id.alert_btn_change_court);
                    mTransforCourt.setVisibility(View.GONE);
                    Button mDelete = (Button) dialog.findViewById(R.id.alert_btn_delete);
                    mDelete.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(final View v) {

                            dialog.dismiss();
                            deletePrefsClerck = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                            Token = deletePrefsClerck.getString("Token", null);
                            if (myTodayCase.get(adbPosition).getCaseId() != null) {
                                caseId = myTodayCase.get(adbPosition).getCaseId();
                            }
                            mApiService = RetrofitClient.getClient(context).create(APIService.class);
                            Call<Void> deletingCase = mApiService.deleteTodayCase(caseId);
                            mProgressBar.setVisibility(View.VISIBLE);
                            deletingCase.enqueue(new Callback<Void>() {
                                @Override
                                public void onResponse(Call<Void> call, Response<Void> response) {
                                    mProgressBar.setVisibility(View.GONE);
                                    if (response.code() == 204 || response.code() == 404) {
                                        myTodayCase.remove(adbPosition);
                                        notifyItemRemoved(adbPosition);
                                        notifyDataSetChanged();
                                        Toast.makeText(v.getContext(), "Deleted successfully", Toast.LENGTH_SHORT).show();
                                    }
                                }

                                @Override
                                public void onFailure(Call<Void> call, Throwable t) {
                                    mProgressBar.setVisibility(View.GONE);
                                    Toast.makeText(v.getContext(), "Check internet connection " + t.toString(), Toast.LENGTH_LONG).show();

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
            }
        }
    }
}



