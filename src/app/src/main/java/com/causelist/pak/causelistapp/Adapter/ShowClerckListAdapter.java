package com.causelist.pak.causelistapp.Adapter;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.Clerk.UpdateClerck;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.NewClerck;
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

public class ShowClerckListAdapter extends RecyclerView.Adapter<ShowClerckListAdapter.MyViewHolder> {

    APIService mApiService;
    SharedPreferences deletePrefsClerck;
    String Token;
    Context context;
    String sendName, sendEmail, sendPhone, sendPwd, sendCfmPwd;
    int sendClerckId;
    private ArrayList<NewClerck> myclerckName;

    public ShowClerckListAdapter(ArrayList<NewClerck> data, Context context) {
        this.myclerckName = data;
        this.context = context;
    }

    @Override
    public ShowClerckListAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                                 int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.court_list_card_view, parent, false);
        ShowClerckListAdapter.MyViewHolder myViewHolder = new ShowClerckListAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final ShowClerckListAdapter.MyViewHolder holder, final int listPosition) {
        TextView textViewName = holder.txtClerckName;
        if (myclerckName.get(listPosition).getClerckName() != null) {
            textViewName.setText(myclerckName.get(listPosition).getClerckName());
        }
    }

    @Override
    public int getItemCount() {
        return myclerckName.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtClerckName;
        Button txtChangePassword;
        ImageButton mDeleteClerck;
        LinearLayout mHideButton;
        CardView mUpdateClerck;
        ProgressBar mProgressBar;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.txtClerckName = (TextView) itemView.findViewById(R.id.tv_court_name);
            this.txtChangePassword = (Button) itemView.findViewById(R.id.tv_change_passord);
//            txtChangePassword.setVisibility(View.VISIBLE);
            this.txtChangePassword.setOnClickListener(this);
            mUpdateClerck = (CardView) itemView.findViewById(R.id.cv_update_court);
            mUpdateClerck.setOnClickListener(this);
            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_delete_todo);
            this.mDeleteClerck = (ImageButton) itemView.findViewById(R.id.ib_court_delete);
            mDeleteClerck.setOnClickListener(this);
            mHideButton = (LinearLayout) itemView.findViewById(R.id.ll_for_client);
            mHideButton.setVisibility(View.GONE);
        }

        @Override
        public void onClick(final View v) {
            final int adbPosition = getAdapterPosition();
            int position = v.getId();
            int myid = 0;
            if (myclerckName.get(adbPosition).getClerckId() != null) {
                myid = myclerckName.get(adbPosition).getClerckId();
            }

            switch (position) {
                case R.id.tv_change_passord:
                    final Dialog dialog = new Dialog(v.getContext());
                    dialog.setContentView(R.layout.change_clerck_password);
                    final EditText mClerckPassword = (EditText) dialog.findViewById(R.id.et_dialog_clerck_pwd);
                    final EditText mClerckConfirmPassword = (EditText) dialog.findViewById(R.id.et_dialog_clerck_cfm_pwd);
                    Button mCancel = (Button) dialog.findViewById(R.id.btn_clerck_cancel);
                    mCancel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });
                    Button mSendPassword = (Button) dialog.findViewById(R.id.btn_change_password);
                    mSendPassword.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            String previousPassword = mClerckPassword.getText().toString();
                            String newPassword = mClerckConfirmPassword.getText().toString();
                            if (previousPassword.length() == 0) {
                                mClerckPassword.requestFocus();
                                mClerckPassword.setError("Required");
                            } else if (newPassword.length() == 0) {
                                mClerckConfirmPassword.setError("Required");
                                mClerckConfirmPassword.requestFocus();
                            } else {
                                dialog.dismiss();
                                Toast.makeText(v.getContext(), previousPassword + newPassword, Toast.LENGTH_LONG).show();
                            }
                        }
                    });


                    dialog.show();
                    break;


                case R.id.cv_update_court:
                    if (myclerckName.get(adbPosition).getClerckName() != null) {
                        sendName = myclerckName.get(adbPosition).getClerckName();
                    }
                    if (myclerckName.get(adbPosition).getClerckId() != null) {
                        sendClerckId = myclerckName.get(adbPosition).getClerckId();
                    }
                    if (myclerckName.get(adbPosition).getClerckEmail() != null) {
                        if (myclerckName.get(adbPosition).getClerckEmail().getEmailValue() != null) {
                            sendEmail = (myclerckName.get(adbPosition).getClerckEmail().getEmailValue());
                        }
                    }
                    if (myclerckName.get(adbPosition).getClerckPhone() != null) {
                        if (myclerckName.get(adbPosition).getClerckPhone().getPhoneNumber() != null) {
                            sendPhone = (myclerckName.get(adbPosition).getClerckPhone().getPhoneNumber());
                        }
                    }
                    if (myclerckName.get(adbPosition).getPassword() != null) {
                        sendPwd = myclerckName.get(adbPosition).getPassword();
                    }
                    if (myclerckName.get(adbPosition).getConfirmPassword() != null) {
                        sendCfmPwd = myclerckName.get(adbPosition).getConfirmPassword();
                    }

//sending values to update clerck
                    Intent gotoUpdateClerck = new Intent(v.getContext(), UpdateClerck.class);
                    gotoUpdateClerck.putExtra("ClerkName", sendName);
                    gotoUpdateClerck.putExtra("ClerkId", sendClerckId);
                    gotoUpdateClerck.putExtra("ClerkEmail", sendEmail);
                    gotoUpdateClerck.putExtra("ClerkPhone", sendPhone);
                    gotoUpdateClerck.putExtra("ClerkPassword", sendPwd);
                    gotoUpdateClerck.putExtra("ClerkConfirmPassword", sendCfmPwd);
                    v.getContext().startActivity(gotoUpdateClerck);
                    break;
                case R.id.ib_court_delete:
                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
                    deletePrefsClerck = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                    Token = deletePrefsClerck.getString("Token", null);
                    mProgressBar.setVisibility(View.VISIBLE);
                    Call<Void> deleteMyClerck = mApiService.deleteClerck(myid);
                    deleteMyClerck.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            mProgressBar.setVisibility(View.GONE);
                            if (response.code() == 404 || response.code() == 204) {
                                myclerckName.remove(adbPosition);
                                notifyItemRemoved(adbPosition);
                                notifyDataSetChanged();
                                Toasts.deleteToast(v.getContext());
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
                            mProgressBar.setVisibility(View.GONE);
                            Toasts.failureToast(v.getContext());
                        }
                    });
            }

        }
    }
}