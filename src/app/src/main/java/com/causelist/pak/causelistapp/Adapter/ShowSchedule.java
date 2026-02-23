package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.MyScheduleList;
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

public class ShowSchedule extends RecyclerView.Adapter<ShowSchedule.MyViewHolder> {
    APIService mApiService;
    Context context;
    String sendName, sendEmail, sendPhone, sendPwd, sendCfmPwd;
    int sendClerckId;
    private ArrayList<MyScheduleList> myScheduleName;

    public ShowSchedule(ArrayList<MyScheduleList> data, Context context) {
        this.myScheduleName = data;
        this.context = context;
    }

    @Override
    public ShowSchedule.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                        int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.court_list_card_view, parent, false);
        ShowSchedule.MyViewHolder myViewHolder = new ShowSchedule.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final ShowSchedule.MyViewHolder holder, final int listPosition) {
        TextView textViewName = holder.txtSchudleDeptName;
        if (myScheduleName.get(listPosition).getClientDepartment() != null) {
            if (myScheduleName.get(listPosition).getClientDepartment().getDepartmentName() != null) {
                textViewName.setText(myScheduleName.get(listPosition).getClientDepartment().getDepartmentName());
            }
        }
        TextView txtScheduleType = holder.txtSchudleType;
        if (myScheduleName.get(listPosition).getCaseScheduleType() != null) {
            if (myScheduleName.get(listPosition).getCaseScheduleType().getCaseScheduleTypeName() != null) {
                txtScheduleType.setText(myScheduleName.get(listPosition).getCaseScheduleType().getCaseScheduleTypeName());
            }
        }
    }

    @Override
    public int getItemCount() {
        return myScheduleName.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtSchudleDeptName;
        TextView txtSchudleType;
        ImageButton mDeleteSchedule;
        LinearLayout mHideButton;
        ProgressBar mProgressBar;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.txtSchudleDeptName = (TextView) itemView.findViewById(R.id.tv_court_name);
            this.txtSchudleType = (TextView) itemView.findViewById(R.id.tv_court_id);
            txtSchudleType.setVisibility(View.VISIBLE);
            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_delete_todo);
            this.mDeleteSchedule = (ImageButton) itemView.findViewById(R.id.ib_court_delete);
            mDeleteSchedule.setOnClickListener(this);
            mHideButton = (LinearLayout) itemView.findViewById(R.id.ll_for_client);
            mHideButton.setVisibility(View.GONE);
        }

        @Override
        public void onClick(final View v) {
            final int adbPosition = getAdapterPosition();
            int position = v.getId();
            switch (position) {
                case R.id.ib_court_delete:
                    int schudleId = 0;
                    if (myScheduleName.get(adbPosition).getCaseScheduleId() != null) {
                        schudleId = myScheduleName.get(adbPosition).getCaseScheduleId();
//                        Toast.makeText(v.getContext(), "id is" + myScheduleName.get(adbPosition).getCaseScheduleId(), Toast.LENGTH_LONG).show();
                    }
                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
                    mProgressBar.setVisibility(View.VISIBLE);
                    Call<Void> deleteSchedule = mApiService.deleteSchedule(schudleId);
                    deleteSchedule.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            mProgressBar.setVisibility(View.GONE);
                            if (response.code() == 404 || response.code() == 204) {
                                myScheduleName.remove(adbPosition);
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

                    break;
            }
        }
    }
}