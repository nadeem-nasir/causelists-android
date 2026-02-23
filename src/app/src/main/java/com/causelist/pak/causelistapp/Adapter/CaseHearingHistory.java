package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.NewClerck;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;

import java.util.ArrayList;

/**
 * Created by mubas on 1/18/2018.
 */

public class CaseHearingHistory extends RecyclerView.Adapter<CaseHearingHistory.MyViewHolder> {

    APIService mApiService;
    SharedPreferences deletePrefsClerck;
    String Token;
    Context context;
int hearingId,hearingCaseId;
    String caseHearingDate,caseCourtName,caseProceding,caseName;

    private ArrayList<NewClerck> caseHistory;

    public CaseHearingHistory(ArrayList<NewClerck> data, Context context) {
        this.caseHistory = data;
        this.context = context;
    }

    @Override
    public CaseHearingHistory.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                              int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.content_case_hearing_history, parent, false);


        CaseHearingHistory.MyViewHolder myViewHolder = new CaseHearingHistory.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final CaseHearingHistory.MyViewHolder holder, final int listPosition) {


        TextView textViewName = holder.txtClerckName;
        textViewName.setText(caseHistory.get(listPosition).getClerckName());

    }

    @Override
    public int getItemCount() {
        return caseHistory.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtClerckName;
        ImageButton mDeleteClerck;
        LinearLayout mHideButton;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.txtClerckName = (TextView) itemView.findViewById(R.id.tv_court_name);
            txtClerckName.setOnClickListener(this);

            this.mDeleteClerck = (ImageButton) itemView.findViewById(R.id.ib_court_delete);
            mDeleteClerck.setOnClickListener(this);

            mHideButton=(LinearLayout) itemView.findViewById(R.id.ll_for_client);
            mHideButton.setVisibility(View.GONE);


        }

        @Override
        public void onClick(final View v) {
            final int adbPosition = getAdapterPosition();
            int position = v.getId();


            switch (position) {

                case R.id.tv_court_name:

//                    sendName = caseHistory.get(adbPosition).getClerckName();
//                    sendClerckId=caseHistory.get(adbPosition).getClerckId();
//                    sendEmail = caseHistory.get(adbPosition).getClerckEmail().getEmailValue());
//                    sendPhone = (caseHistory.get(adbPosition).getClerckPhone().getPhoneNumber());
//                    sendPwd = caseHistory.get(adbPosition).getPassword();
//                    sendCfmPwd = caseHistory.get(adbPosition).getConfirmPassword();


//                    Intent gotoUpdateClerck = new Intent(v.getContext(), UpdateClerck.class);
//                    gotoUpdateClerck.putExtra("ClerkName", sendName);
//                    gotoUpdateClerck.putExtra("ClerkId", sendClerckId);
//                    gotoUpdateClerck.putExtra("ClerkEmail", sendEmail);
//                    gotoUpdateClerck.putExtra("ClerkPhone", sendPhone);
//                    gotoUpdateClerck.putExtra("ClerkPassword", sendPwd);
//                    gotoUpdateClerck.putExtra("ClerkConfirmPassword", sendCfmPwd);

//                    v.getContext().startActivity(gotoUpdateClerck);


//                    Toast.makeText(v.getContext(),"click ",Toast.LENGTH_LONG).show();
                    break;


                case R.id.ib_court_delete:
//                    int myid = myclerckName.get(adbPosition).getClerckId();
//                    mApiService = RetrofitClient.getClient().create(APIService.class);
//                    deletePrefsClerck = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
//                    Token = deletePrefsClerck.getString("Token", null);

//                    Call<Void> deleteMyClerck = mApiService.deleteClerck(Token, myid);
//                    deleteMyClerck.enqueue(new Callback<Void>() {
//                        @Override
//                        public void onResponse(Call<Void> call, Response<Void> response) {
//                            if (response.code() == 404) {
//
//                                myclerckName.remove(adbPosition);
//                                notifyItemRemoved(adbPosition);
//                                notifyDataSetChanged();
//                                Toast.makeText(v.getContext(), "Deleted Successfully", Toast.LENGTH_LONG).show();
//                            } else {
//
//                                Toast.makeText(v.getContext(), "Something went Wrong", Toast.LENGTH_LONG).show();
//                            }
//                        }
//
//
//                        @Override
//                        public void onFailure(Call<Void> call, Throwable t) {
//                            Toast.makeText(v.getContext(), "Failed", Toast.LENGTH_LONG).show();
//                        }
//                    });


//                    Toast.makeText(v.getContext(), "clicked at " + adbPosition, Toast.LENGTH_LONG).show();
//                    break;
            }

        }
    }
}