package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Modal.CreateOrgMod;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.OnItemClick;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/2/2018.
 */

public class ListofOrg extends RecyclerView.Adapter<ListofOrg.MyViewHolder> {

    private ArrayList<CreateOrgMod> myPendingAmount;
    Context context;
    Boolean checkBoxValue;
    APIService mApiService;
    int count = 0;
    int orgId = 0;

    ;
    SharedPreferences deletePrefsClerck;/*=context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);;*/
    String Token;/*=deletePrefsClerck.getString("Token", null);*/


//    public static interface OnItemClick {
//        void onClick(int value);
//    }

    private OnItemClick mCallback;


    public ListofOrg(ArrayList<CreateOrgMod> availablecourtName1, Context applicationContext) {
        this.myPendingAmount = availablecourtName1;
        this.context = applicationContext;
//        this.mCallback=mCallback1;
    }


    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView mOrgName;
        Button mJoinOrg;
        ImageButton mDeleteButton;
        ProgressBar mProgressBar;

//        CheckBox mCheckBox;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.mOrgName = (TextView) itemView.findViewById(R.id.tv_org_name);
            this.mDeleteButton = (ImageButton) itemView.findViewById(R.id.ib_court_delete);
            mDeleteButton.setOnClickListener(this);
            mDeleteButton.setVisibility(View.GONE);
            this.mJoinOrg = (Button) itemView.findViewById(R.id.btn_join_org);
            mJoinOrg.setOnClickListener(this);
            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_profile_show);
//            mUpdatePayment.setVisibility(View.VISIBLE);


        }


        @Override
        public void onClick(final View view) {
            final int adbPosition = getAdapterPosition();
            final int position = view.getId();
            if (myPendingAmount.get(adbPosition).getOrganizationId() != null) {
                orgId = myPendingAmount.get(adbPosition).getOrganizationId();
            }


//           } pendingAmount.;
//            int myEditTest=mNextAmonut.getText();
//            pendingAmount.setCaseNextAmount(mNextAmonut.getText());


            switch (position) {

                case R.id.ib_court_delete:

//                    Toast.makeText(view.getContext(), "Clicked " + orgId, Toast.LENGTH_LONG).show();
                    deletePrefsClerck = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                    Token = deletePrefsClerck.getString("Token", null);

                    mProgressBar.setVisibility(View.GONE);
//                    Token =
                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
                    Call<Void> myDeleteOrg = mApiService.DeleteOrgName(orgId);
                    myDeleteOrg.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            mProgressBar.setVisibility(View.GONE);
                            if (response.code() == 204)
                                Toast.makeText(view.getContext(), "Deleted Successfully", Toast.LENGTH_LONG).show();
                            myPendingAmount.remove(adbPosition);
                            notifyItemRemoved(adbPosition);
                            notifyDataSetChanged();
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            mProgressBar.setVisibility(View.GONE);
                            Toast.makeText(view.getContext(), "Check internet connection", Toast.LENGTH_LONG).show();

                        }
                    });


                    break;
                case R.id.btn_join_org:
                    deletePrefsClerck = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);

                    Token = deletePrefsClerck.getString("Token", null);

                    CreateOrgMod createOrgMod = new CreateOrgMod();
                    createOrgMod.setOrganizationId(orgId);
                    createOrgMod.setLawyerId(0);
                    mProgressBar.setVisibility(View.VISIBLE);


//                    Toast.makeText(view.getContext(), "Join cliked" + orgId, Toast.LENGTH_LONG).show();
                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
                    Call<Void> myUpdate = mApiService.UpdateOrg(createOrgMod);
                    myUpdate.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
//                            UnicodeSetSpanner.TrimOption
                            mProgressBar.setVisibility(View.GONE);
                            if (response.code() == 200) {
                                Toast.makeText(view.getContext(), "Join successfully", Toast.LENGTH_LONG).show();

                                Log.e("orgUpdate", "" + response.code());
                            } else {
                                Toast.makeText(view.getContext(), "Already joined", Toast.LENGTH_LONG).show();
                            }
//
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            mProgressBar.setVisibility(View.GONE);
                            Toast.makeText(view.getContext(), "Check internet connection", Toast.LENGTH_LONG).show();
                        }
                    });
                    break;
            }


        }

    }

    @Override
    public ListofOrg.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                     int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_organization_list, parent, false);


        ListofOrg.MyViewHolder myViewHolder = new ListofOrg.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final ListofOrg.MyViewHolder holder, final int listPosition) {


        TextView setOrgName = holder.mOrgName;
        if (myPendingAmount.get(listPosition).getOrganizationName() != null) {
            setOrgName.setText(myPendingAmount.get(listPosition).getOrganizationName());
        }
    }

    @Override
    public int getItemCount() {
        return myPendingAmount.size();
    }

}


