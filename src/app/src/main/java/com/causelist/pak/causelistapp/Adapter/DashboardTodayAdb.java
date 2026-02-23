package com.causelist.pak.causelistapp.Adapter;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.DashboardToday;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 12/6/2017.
 */

public class DashboardTodayAdb extends RecyclerView.Adapter<DashboardTodayAdb.MyViewHolder> implements View.OnClickListener {

    private ArrayList<TodayCase1> DailyCaseDataa;

    public DashboardTodayAdb(ArrayList<TodayCase1> myData) {
        this.DailyCaseDataa = myData;
    }

    @Override
    public void onClick(View v) {
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView mPreviousDate;
        TextView mNextDate;
        TextView mCaseName;
        TextView mCourtName;
        TextView mCaseProcedding;

        public MyViewHolder(View itemView) {
            super(itemView);
            mPreviousDate = (TextView) itemView.findViewById(R.id.tv_case_previous_date);
            mNextDate = (TextView) itemView.findViewById(R.id.tv_case_next_date);
            mCaseName = (TextView) itemView.findViewById(R.id.tv_case_name);
            mCourtName = (TextView) itemView.findViewById(R.id.tv_court_name);
            mCaseProcedding = (TextView) itemView.findViewById(R.id.tv_case_procedding);
        }
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View dailyView = LayoutInflater.from(parent.getContext()).inflate(R.layout.adb_today_cases, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(dailyView);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int position) {
        TextView mpreviousDate = holder.mPreviousDate;
        TextView mnextDate = holder.mNextDate;
        TextView mcaseName = holder.mCaseName;
        TextView mcourtName = holder.mCourtName;
        TextView mcaseProcedding = holder.mCaseProcedding;
        if (DailyCaseDataa.get(position).getCasePreviousDate() != null) {
            mpreviousDate.setText(DailyCaseDataa.get(position).getCasePreviousDate().substring(0, 10));
        }
        if (DailyCaseDataa.get(position).getCaseNextDate() != null) {
            mnextDate.setText(DailyCaseDataa.get(position).getCaseNextDate().substring(0, 10));
        }
        if (DailyCaseDataa.get(position).getCaseName() != null) {
            mcaseName.setText(DailyCaseDataa.get(position).getCaseName());
        }
        if (DailyCaseDataa.get(position).getCaseCourtName() != null && DailyCaseDataa.get(position).getCourtCityName() != null) {
            String courtAndCity = DailyCaseDataa.get(position).getCaseCourtName() + " , " + DailyCaseDataa.get(position).getCourtCityName();
            mcourtName.setText(courtAndCity);
        }
        if (DailyCaseDataa.get(position).getCourtCityName() != null)
            if (DailyCaseDataa.get(position).getCaseProceeding() != null) {
                mcaseProcedding.setText(DailyCaseDataa.get(position).getCaseProceeding().toString());
            }
    }

    @Override
    public int getItemCount() {
        return DailyCaseDataa.size();
    }

}
