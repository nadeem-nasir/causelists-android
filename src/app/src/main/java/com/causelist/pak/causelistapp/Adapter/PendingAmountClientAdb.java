package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Modal.PendingAmount;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;


public class PendingAmountClientAdb extends RecyclerView.Adapter<PendingAmountClientAdb.MyViewHolder> {
    ArrayList<PendingAmount> PendingAmountClient;
    String sendPhoneNumber;
    Intent smsIntent = null;
    Context context;
    int adbPosition;


    public PendingAmountClientAdb(ArrayList<PendingAmount> myData, Context mContext) {
        this.PendingAmountClient = myData;
        this.context = mContext;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View dailyView = LayoutInflater.from(parent.getContext()).inflate(R.layout.actvity_corporate_client, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(dailyView);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(PendingAmountClientAdb.MyViewHolder holder, int position) {
        TextView mpreviousDate = holder.mPendigAmountClientName;
        TextView mnextDate = holder.mRemainingAmount;
        if (PendingAmountClient.get(position).getClientName() != null) {
            mpreviousDate.setText(PendingAmountClient.get(position).getClientName());
        }
        if (PendingAmountClient.get(position).getCaseRemainingAmount() != null) {
            mnextDate.setText(String.valueOf(PendingAmountClient.get(position).getCaseRemainingAmount()));
        }

    }


    @Override
    public int getItemCount() {
        return PendingAmountClient.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView mPendigAmountClientName;
        TextView mRemainingAmount;
        ImageButton mMessage;


        public MyViewHolder(View itemView) {
            super(itemView);
            mPendigAmountClientName = (TextView) itemView.findViewById(R.id.tv_client_name);
            mRemainingAmount = (TextView) itemView.findViewById(R.id.tv_client_desp);
            mMessage = (ImageButton) itemView.findViewById(R.id.btn_update_message);
            mMessage.setVisibility(View.VISIBLE);
            mMessage.setOnClickListener(this);
        }

        @Override
        public void onClick(final View v) {
            adbPosition = getAdapterPosition();
//            if(PendingAmountClient.get(adbPosition).getClientPhone()!=null){
//                if(PendingAmountClient.get(adbPosition).getClientPhone().getPhoneNumber()!=null){
//                    sendPhoneNumber=PendingAmountClient.get(adbPosition).getClientPhone().getPhoneNumber();
//                }
//            }


            switch (v.getId()) {
                case R.id.btn_update_message:
                    if (PendingAmountClient.get(adbPosition).getClientPhone() != null) {
                        if (PendingAmountClient.get(adbPosition).getClientPhone().getPhoneNumber() != null) {
                            sendPhoneNumber = PendingAmountClient.get(adbPosition).getClientPhone().getPhoneNumber();
                        }
                    }


                    if (sendPhoneNumber != null) {
                        smsIntent=null;
                        smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:" + sendPhoneNumber));
                        smsIntent.putExtra("sms_body","");
                        Log.e("prob", "" + smsIntent);
                    } else {
                        smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("smsto:"));
                        smsIntent.putExtra("sms_body", "");
                    }
                    try {
                        context.startActivity(smsIntent);
                        sendPhoneNumber = "";
                        Log.i("Finished sending SMS...", "");
                    } catch (android.content.ActivityNotFoundException ex) {
                        Log.e("smsFailed1", ex.toString());
                        Toast.makeText(v.getContext(),
                                "SMS failed, please try again later.", Toast.LENGTH_SHORT).show();
                    }
                    break;

            }
        }

    }
}


