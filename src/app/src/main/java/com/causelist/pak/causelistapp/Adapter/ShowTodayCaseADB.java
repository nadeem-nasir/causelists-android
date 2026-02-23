package com.causelist.pak.causelistapp.Adapter;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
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

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Activity.myCases.CaseHistory;
import com.causelist.pak.causelistapp.Activity.myCases.CaseNotes;
import com.causelist.pak.causelistapp.Activity.myCases.DownloadShowNotes;
import com.causelist.pak.causelistapp.Activity.myCases.UpdateTodayCase;
import com.causelist.pak.causelistapp.Activity.myCases.UpdatedTransforCourt;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;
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

public class ShowTodayCaseADB extends RecyclerView.Adapter<ShowTodayCaseADB.MyViewHolder> {

    APIService mApiService;
    SharedPreferences deletePrefsClerck;
    String Token;
    Context context;
    private ArrayList<TodayCase1> myTodayCase;
    int adbPosition;
    String completeSms;
    Intent smsIntent = null;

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
    private ClickListener mCallback;

    public ShowTodayCaseADB(ArrayList<TodayCase1> data, Context context, ClickListener mItem) {
        this.myTodayCase = data;
        this.context = context;
        this.mCallback = mItem;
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
        TextView textViewNextDate, textViewCaseName, textViewCourtName,
                textViewProceding, txtClientName;

        TextView textViewprevious = holder.txtPreviesDate;
        textViewNextDate = holder.txtNextDate;
        textViewCaseName = holder.txtCaseName;
        textViewCourtName = holder.txtCourtName;
        textViewProceding = holder.txtCaseProcding;
        txtClientName = holder.txtClientName;
        if (myTodayCase.get(listPosition).getCaseClient() != null) {
            if (myTodayCase.get(listPosition).getCaseClient().getClientName() != null) {
                txtClientName.setText("Client name : " + myTodayCase.get(listPosition).getCaseClient().getClientName());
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
        TextView txtPreviesDate, txtNextDate, txtCaseName, txtCourtName,
                txtCaseProcding, txtClientName;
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
            txtClientName = (TextView) itemView.findViewById(R.id.tv_client_name);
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
//                            this values is not in json for testing only .remove with actual
//            if (myTodayCase.get(adbPosition).getCasePayment() != null) {
//                paidAmount = myTodayCase.get(adbPosition).get;
//            }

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
                    mUpdate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent gotoUpdateTodayCase = new Intent(v.getContext(), UpdateTodayCase.class);

                            gotoUpdateTodayCase.putExtra("clerckId", clerckId);
                            gotoUpdateTodayCase.putExtra("clerckName", clerCkName);
                            gotoUpdateTodayCase.putExtra("clientName", clientName);
                            gotoUpdateTodayCase.putExtra("clientId", clientId);
                            gotoUpdateTodayCase.putExtra("clientType", clientTypeId);
                            gotoUpdateTodayCase.putExtra("DeptId", deptid);
                            gotoUpdateTodayCase.putExtra("DeptName", departname);
//
                            gotoUpdateTodayCase.putExtra("caseId", caseId);
                            gotoUpdateTodayCase.putExtra("courtId", courtId);
                            gotoUpdateTodayCase.putExtra("courtName", courtName);
                            gotoUpdateTodayCase.putExtra("caseName", caseName);
                            gotoUpdateTodayCase.putExtra("proceding", caseProceding);
                            gotoUpdateTodayCase.putExtra("description", caseDesp);
                            gotoUpdateTodayCase.putExtra("shelfNumber", caseShelfNumber);

                            gotoUpdateTodayCase.putExtra("previousDate", casePreviousDate);
                            gotoUpdateTodayCase.putExtra("nextDate", caseNextDate);
                            gotoUpdateTodayCase.putExtra("creationDate", caseCreationDate);
                            gotoUpdateTodayCase.putExtra("reminderDate", caseRemainderDate);
                            gotoUpdateTodayCase.putExtra("isSensitive", caseType);
//                            gotoUpdateTodayCase.putExtra("statusId", caseStatusId);
//
                            gotoUpdateTodayCase.putExtra("settleAmount", settleAmount);
                            gotoUpdateTodayCase.putExtra("paidAmount", paidAmount);
                            gotoUpdateTodayCase.putExtra("remainingAmount", remainingAmount);

                            gotoUpdateTodayCase.putExtra("oppositeCounselPhone", counselPhone);
                            gotoUpdateTodayCase.putExtra("oppositeCounselName", counselName);
                            v.getContext().startActivity(gotoUpdateTodayCase);
                            dialog.dismiss();
                        }
                    });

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

                            AlertDialog.Builder builder;
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                                builder = new AlertDialog.Builder(v.getContext(), R.style.AlertDialogCustom);
                            } else {
                                builder = new AlertDialog.Builder(v.getContext());
                            }
                            builder.setTitle("Delete case")
                                    .setMessage("Are you sure you want to delete this case?")
                                    .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int which) {
                                            dialog.dismiss();
                                            if (myTodayCase.get(adbPosition).getCaseId() != null) {
                                                caseId = myTodayCase.get(adbPosition).getCaseId();
                                                mCallback.ItemClick(adbPosition, caseId);
                                            }
                                        }
                                    })
                                    .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int which) {
                                            dialog.dismiss();
                                        }
                                    })
                                    .setIcon(android.R.drawable.ic_dialog_alert)
                                    .show();
//                            mApiService = RetrofitClient.getClient(context).create(APIService.class);
//                            Call<Void> deletingCase = mApiService.deleteTodayCase(caseId);
//                            mProgressBar.setVisibility(View.VISIBLE);
//                            deletingCase.enqueue(new Callback<Void>() {
//                                @Override
//                                public void onResponse(Call<Void> call, Response<Void> response) {
//                                    mProgressBar.setVisibility(View.GONE);
//                                    if (response.code() == 204 || response.code() == 404) {
//                                        myTodayCase.remove(adbPosition);
//                                        notifyItemRemoved(adbPosition);
//                                        notifyDataSetChanged();
//                                        Toast.makeText(v.getContext(), "Deleted successfully", Toast.LENGTH_SHORT).show();
////                                    Toast.makeText(v.getContext(),"this is deleted " + caseId,Toast.LENGTH_LONG).show();
////                                        Log.e("Deleted ", "Code and body is " + response.code() + response.body());
//
//                                    }
//                                }
//
//                                @Override
//                                public void onFailure(Call<Void> call, Throwable t) {
//                                    mProgressBar.setVisibility(View.GONE);
//                                    Toast.makeText(v.getContext(), "Check internet connection " + t.toString(), Toast.LENGTH_LONG).show();
//
//                                }
//                            });
//
////                            Toast.makeText(v.getContext(), "Clicked at Delete " + caseId, Toast.LENGTH_LONG).show();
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



