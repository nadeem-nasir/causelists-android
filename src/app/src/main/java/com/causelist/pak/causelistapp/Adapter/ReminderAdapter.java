package com.causelist.pak.causelistapp.Adapter;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.DailyCauseModel;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 12/6/2017.
 */

public class ReminderAdapter extends RecyclerView.Adapter<ReminderAdapter.MyViewHolder> {

private ArrayList<DailyCauseModel> DailyData;

    public ReminderAdapter(ArrayList<DailyCauseModel> myData){
        this.DailyData=myData;
    }



    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView mHeading;
        TextView mSubHeading;
        TextView mDescription;
        ImageButton mMoreDetail;

        public MyViewHolder(View itemView) {
            super(itemView);

            mHeading = (TextView) itemView.findViewById(R.id.tv_name);
            mSubHeading = (TextView) itemView.findViewById(R.id.tv_sub_heading);
            mDescription = (TextView) itemView.findViewById(R.id.tv_despcription);
//            mMoreDetail = (ImageButton) itemView.findViewById(R.id.more_delete);
        }
    }



    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View dailyView= LayoutInflater.from(parent.getContext()).inflate(R.layout.reminder_cards_items,parent,false);
        MyViewHolder myViewHolder=new MyViewHolder(dailyView);

        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int position) {
        TextView mName = holder.mHeading;
        TextView mSubHeading = holder.mSubHeading;
        TextView mDescription = holder.mDescription;
        ImageView mMoreDetail=holder.mMoreDetail;

        mName.setText(DailyData.get(position).getCauseName());
        mSubHeading.setText(DailyData.get(position).getSubHeading());
        mDescription.setText(DailyData.get(position).getCauseDescription());
//        mMoreDetail.setImageResource(DailyData.get(position).getMoreDetail());

    }


    @Override
    public int getItemCount() {
        return DailyData.size();
    }


}
