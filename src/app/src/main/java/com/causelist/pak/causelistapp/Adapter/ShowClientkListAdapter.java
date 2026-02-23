package com.causelist.pak.causelistapp.Adapter;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.Clients.CreateDepartment;
import com.causelist.pak.causelistapp.Activity.Clients.CreateSechedule;
import com.causelist.pak.causelistapp.Activity.Clients.UpdateClient;
import com.causelist.pak.causelistapp.Activity.Clients.ViewDept;
import com.causelist.pak.causelistapp.Activity.Clients.ViewScheduleList;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.ClientName;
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

public class ShowClientkListAdapter extends RecyclerView.Adapter<ShowClientkListAdapter.MyViewHolder> {

    APIService mApiService;
    Intent smsIntent = null;
    String Token;
    Context context;
    String sendName, sendPhoneNumber, sendAddress, sendEmail, sendDesp, sendEmailId, sendPhoneId;
    String mysendNBR;
    int clientId, clientDeptId, myid = 0, totalCount;
    private ArrayList<ClientName> myclientName;
    int adbPosition, clientTypeId;
    private ClickListener mCallback;

    public ShowClientkListAdapter(ArrayList<ClientName> data, Context context, ClickListener mItem /*,TotalCount itemClick*/) {
        this.myclientName = data;
        this.context = context;
        this.mCallback = mItem;
//        this.mtotalCallBack=itemClick;
    }

    @Override
    public ShowClientkListAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                                  int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.court_list_card_view, parent, false);
        ShowClientkListAdapter.MyViewHolder myViewHolder = new ShowClientkListAdapter.MyViewHolder(view);
        return myViewHolder;
    }


    @Override
    public void onBindViewHolder(final ShowClientkListAdapter.MyViewHolder holder, final int listPosition) {
        clientId = myclientName.get(listPosition).getClientTypeId();
        //showing different layouts for private and coporate clients
        if (clientId == 1) {

            holder.mCorporateClient.setVisibility(View.VISIBLE);
        } else {
            holder.mCorporateClient.setVisibility(View.GONE);
        }
        TextView textViewName = holder.txtClientName;
        if (myclientName.get(listPosition).getClientName() != null) {
            textViewName.setText(myclientName.get(listPosition).getClientName());
        }
    }

    @Override
    public int getItemCount() {
        return myclientName.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtClientName;
        ImageButton mDeleteClient;
        Button mCreateDept, mViewDept, mCreateSchudle, mViewSchudle;
        LinearLayout mCorporateClient;
        CardView mUpdateCourt;
        ProgressBar mProgressBar;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.txtClientName = (TextView) itemView.findViewById(R.id.tv_court_name);
            this.mUpdateCourt = (CardView) itemView.findViewById(R.id.cv_update_court);
            mUpdateCourt.setOnClickListener(this);

            this.mDeleteClient = (ImageButton) itemView.findViewById(R.id.ib_court_delete);
            mDeleteClient.setOnClickListener(this);
            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_delete_todo);

            mCreateDept = (Button) itemView.findViewById(R.id.btn_create_dept);
            mCreateDept.setOnClickListener(this);

            mViewDept = (Button) itemView.findViewById(R.id.btn_view_dept);
            mViewDept.setOnClickListener(this);
//            mViewDept.setVisibility(View.GONE);

            mCreateSchudle = (Button) itemView.findViewById(R.id.btn_create_sechudle);
            mCreateSchudle.setOnClickListener(this);

            mCorporateClient = (LinearLayout) itemView.findViewById(R.id.ll_for_client);
            mViewSchudle = (Button) itemView.findViewById(R.id.btn_view_schudle);
            mViewSchudle.setOnClickListener(this);


        }

        @Override
        public void onClick(final View v) {
            adbPosition = getAdapterPosition();
            int position = v.getId();


            if (myclientName.get(adbPosition).getTotalCount() != null) {
                totalCount = myclientName.get(adbPosition).getTotalCount();
            }

            if (myclientName.get(adbPosition).getClientId() != null) {
                myid = myclientName.get(adbPosition).getClientId();
            }


            if (myclientName.get(adbPosition).getClientTypeId() != null) {
                clientTypeId = myclientName.get(adbPosition).getClientTypeId();

            }

            if (myclientName.get(adbPosition).getClientId() != null) {
                clientDeptId = myclientName.get(adbPosition).getClientId();
            }
            if (myclientName.get(adbPosition).getClientId() != null) {
                clientId = myclientName.get(adbPosition).getClientId();
            }
            if (myclientName.get(adbPosition).getClientName() != null) {
                sendName = myclientName.get(adbPosition).getClientName();
            }
            if (myclientName.get(adbPosition).getClientEmail() != null) {
                if (myclientName.get(adbPosition).getClientEmail().getEmailValue() != null) {
                    sendEmail = myclientName.get(adbPosition).getClientEmail().getEmailValue();
                }
            }
            if (myclientName.get(adbPosition).getClientPhone() != null) {
                if (myclientName.get(adbPosition).getClientPhone().getPhoneNumber() != null) {
                    sendPhoneNumber = myclientName.get(adbPosition).getClientPhone().getPhoneNumber();
                }
            }
            if (myclientName.get(adbPosition).getClientPhone2() != null) {
                if (myclientName.get(adbPosition).getClientPhone2().getPhoneNumber() != null) {
                    mysendNBR = myclientName.get(adbPosition).getClientPhone2().getPhoneNumber();
                }
            }
            if (myclientName.get(adbPosition).getClientDescriptions() != null) {
                sendDesp = myclientName.get(adbPosition).getClientDescriptions();
            }
            if (myclientName.get(adbPosition).getClientAddress() != null) {
                if (myclientName.get(adbPosition).getClientAddress().getAddressCompleteDetail() != null) {
                    sendAddress = myclientName.get(adbPosition).getClientAddress().getAddressCompleteDetail();
                }
            }

            switch (position) {
                case R.id.cv_update_court:

                    final Dialog dialog = new Dialog(v.getContext());
                    dialog.setContentView(R.layout.client_popup_window);
                    Button mMessage = (Button) dialog.findViewById(R.id.client_btn_case_message);
                    mMessage.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            if (sendPhoneNumber != null) {
                                smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:" + sendPhoneNumber));
                                smsIntent.putExtra("sms_body", "");
                            } else {
                                smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:"));
                                smsIntent.putExtra("sms_body", "");
                            }
                            try {
                                v.getContext().startActivity(smsIntent);
                                sendPhoneNumber = "";
                                Log.i("Finished sending SMS...", "");
                            } catch (android.content.ActivityNotFoundException ex) {
                                Log.e("smsFailed1", ex.toString());
                                Toast.makeText(v.getContext(),
                                        "SMS failed, please try again later.", Toast.LENGTH_SHORT).show();
                            }
//                            int currentapiVersion = android.os.Build.VERSION.SDK_INT;
//                            int myVersion = Build.VERSION_CODES.M;
//                            Log.e("Version", "current" + currentapiVersion + "my" + myVersion);
//                            if (currentapiVersion == Build.VERSION_CODES.M) {
//                                if (sendPhoneNumber != null) {
//                                    smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:" + sendPhoneNumber));
//                                    smsIntent.putExtra("sms_body", "");
//                                }
//                                else {
//                                    smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:"));
//                                    smsIntent.putExtra("sms_body", "");
//                                }
//                                try {
//                                    v.getContext().startActivity(smsIntent);
//                                    Log.i("Finished sending SMS...", "");
//                                } catch (android.content.ActivityNotFoundException ex) {
//                                    Log.e("smsFailed1", ex.toString());
//                                    Toast.makeText(v.getContext(),
//                                            "SMS failed, please try again later.", Toast.LENGTH_SHORT).show();
//                                }
//
//                            }else{
//                                if (sendPhoneNumber != null) {
//                                    smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:" + sendPhoneNumber));
//                                    smsIntent.putExtra("sms_body", "");
//                                    Log.e("myPhone", sendPhoneNumber);
//                                } else {
//                                    smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:"));
//                                    smsIntent.putExtra("sms_body", "");
//                                }
//                                try {
//                                    v.getContext().startActivity(smsIntent);
//                                    Log.i("Finished sending SMS...", "");
//                                } catch (android.content.ActivityNotFoundException ex) {
//                                    Log.e("smsFailed2", ex.toString());
//                                    Toast.makeText(v.getContext(),
//                                            "SMS failed, please try again later.", Toast.LENGTH_SHORT).show();
//                                }
//                            }
////                            Toast.makeText(v.getContext(), "clicked", Toast.LENGTH_LONG).show();
                        }

                    });


                    Button mUpdate = (Button) dialog.findViewById(R.id.client_btn_update);
                    mUpdate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            Intent gotoUpdateClient = new Intent(v.getContext(), UpdateClient.class);
                            gotoUpdateClient.putExtra("ClientName", sendName);
                            gotoUpdateClient.putExtra("ClientId", clientId);
                            gotoUpdateClient.putExtra("ClientTypeID", clientTypeId);
                            gotoUpdateClient.putExtra("ClientEmail", sendEmail);
                            gotoUpdateClient.putExtra("ClientPhone", sendPhoneNumber);
                            gotoUpdateClient.putExtra("ClientAddress", sendAddress);
                            v.getContext().startActivity(gotoUpdateClient);
                        }
                    });
                    Button mCaseStatus = (Button) dialog.findViewById(R.id.client_btn_case_status);
                    final int finalMyid = myid;
                    mCaseStatus.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(final View v) {
                            dialog.dismiss();
                            mProgressBar.setVisibility(View.VISIBLE);
                            mApiService = RetrofitClient.getClient(v.getContext()).create(APIService.class);
                            Call<ResponseBody> sendClientEmail = mApiService.clientEmail(myid);
                            sendClientEmail.enqueue(new Callback<ResponseBody>() {
                                @Override
                                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                    if (response.code() == 200) {
                                        mProgressBar.setVisibility(View.GONE);
                                        Toasts.caseStatus(v.getContext());

                                    } else

                                    {
                                        mProgressBar.setVisibility(View.GONE);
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
                                public void onFailure(Call<ResponseBody> call, Throwable t) {
                                    Toasts.failureToast(v.getContext());
                                    mProgressBar.setVisibility(View.GONE);

                                }
                            });


                        }
                    });
                    Button mCancel = (Button) dialog.findViewById(R.id.client_btn_cancel);
                    mCancel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });

                    dialog.show();


//                    sending values to update client

                    break;
                case R.id.btn_create_dept:
                    Intent createDept = new Intent(v.getContext(), CreateDepartment.class);
                    createDept.putExtra("ClientDeptId", clientDeptId);
                    v.getContext().startActivity(createDept);
//                    Toast.makeText(v.getContext(), "Clicked at Create Dept" + clientId, Toast.LENGTH_LONG).show();
                    break;

                case R.id.btn_view_dept:

                    Intent viewDept = new Intent(v.getContext(), ViewDept.class);
                    viewDept.putExtra("ClientDeptId", clientDeptId);
                    v.getContext().startActivity(viewDept);

//                    Toast.makeText(v.getContext(), "Clicked at View Dept", Toast.LENGTH_LONG).show();
                    break;

                case R.id.btn_create_sechudle:
                    Intent gotoScheldueType = new Intent(v.getContext(), CreateSechedule.class);
                    gotoScheldueType.putExtra("myClientId", clientId);
                    v.getContext().startActivity(gotoScheldueType);
//                    Toast.makeText(v.getContext(), "Clicked at Create Schedule " + clientId, Toast.LENGTH_LONG).show();
                    break;

                case R.id.btn_view_schudle:
                    Intent gotoViewSchedule = new Intent(v.getContext(), ViewScheduleList.class);
                    gotoViewSchedule.putExtra("myClientId", clientId);
                    v.getContext().startActivity(gotoViewSchedule);
//                    Toast.makeText(v.getContext(), "Clicked at View Schedule", Toast.LENGTH_LONG).show();
                    break;


                case R.id.ib_court_delete:
                    mCallback.ItemClick(adbPosition, myid);
//                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
//                    mProgressBar.setVisibility(View.VISIBLE);
//                    Call<Void> mydeleteClient = mApiService.newdeleteClient(myid);
//                    mydeleteClient.enqueue(new Callback<Void>() {
//                        @Override
//                        public void onResponse(Call<Void> call, Response<Void> response) {
//                            mProgressBar.setVisibility(View.GONE);
//                            if (response.code() == 404 || response.code() == 204) {
//
//                                myclientName.remove(adbPosition);
//                                notifyItemRemoved(adbPosition);
//                                notifyDataSetChanged();
//                                Toast.makeText(v.getContext(), "Deleted successfully", Toast.LENGTH_SHORT).show();
//                            } else {
//
//                                Toast.makeText(v.getContext(), "Something went wrong", Toast.LENGTH_LONG).show();
//                            }
//                        }
//
//
//                        @Override
//                        public void onFailure(Call<Void> call, Throwable t) {
//                            mProgressBar.setVisibility(View.GONE);
//                            Toast.makeText(v.getContext(), "Check internet connection", Toast.LENGTH_LONG).show();
//                        }
//                    });
                    break;
            }

        }
    }
}