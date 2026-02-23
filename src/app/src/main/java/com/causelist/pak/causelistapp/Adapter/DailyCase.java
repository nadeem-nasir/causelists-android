package com.causelist.pak.causelistapp.Adapter;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Modal.DailyCaseModel;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 12/6/2017.
 */

public class DailyCase extends RecyclerView.Adapter<DailyCase.MyViewHolder> implements View.OnClickListener {

    private ArrayList<DailyCaseModel> DailyCaseDataa;

    public DailyCase(ArrayList<DailyCaseModel> myData) {
        this.DailyCaseDataa = myData;
    }

    @Override
    public void onClick(View v) {


    }


    public static class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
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
            mCourtName.setOnClickListener(this);
            mCaseProcedding = (TextView) itemView.findViewById(R.id.tv_case_procedding);
            mCaseProcedding.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            int position=v.getId();
            switch (position) {
                case R.id.tv_case_procedding:

                Toast.makeText(v.getContext(), "Clicked at case procedding", Toast.LENGTH_LONG).show();
                    break;
                case R.id.tv_court_name:

                    Toast.makeText(v.getContext(), "Clicked at case  court", Toast.LENGTH_LONG).show();
                    break;
            }
        }
    }


    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View dailyView = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_today_case_item, parent, false);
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
//        ImageView mMoreDetail=holder.mMoreDetail;;
        mpreviousDate.setText(DailyCaseDataa.get(position).getCasePreviousDate());
        mnextDate.setText(DailyCaseDataa.get(position).getCaseNextDate());
        mcaseName.setText(DailyCaseDataa.get(position).getCaseName());
        mcourtName.setText(DailyCaseDataa.get(position).getCaseCourtName());
        mcaseProcedding.setText(DailyCaseDataa.get(position).getCaseProcedding());

//        holder.mCaseProcedding.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Toast.makeText(v.getContext(),"clicked at " +position,Toast.LENGTH_LONG ).show();
//            }
//        });



//        mpreviousDate.setText(DailyCase.get(position).get);
//        mnextDate.setText(DailyCaseData.get(position).getNextDate());
//        mDescription.setText(DailyCaseData.get(position).getCauseDescription());
//        mMoreDetail.setImageResource(DailyData.get(position).getMoreDetail());

    }


    @Override
    public int getItemCount() {
        return DailyCaseDataa.size();
    }


}
