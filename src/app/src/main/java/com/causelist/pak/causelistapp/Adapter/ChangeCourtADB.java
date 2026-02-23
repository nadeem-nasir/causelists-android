package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.ChangeCourtMod;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.OnItemClick;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by mubas on 1/2/2018.
 */

public class ChangeCourtADB extends RecyclerView.Adapter<ChangeCourtADB.MyViewHolder> {

    private ArrayList<ChangeCourtMod> myCourtChanges;
    Context context;

    int caseId;

    List<Integer> CaseIDList = new ArrayList<>();

//    public static interface OnItemClick {
//        void onClick(int value);
//    }

    private OnItemClick mCallback;


    public ChangeCourtADB(ArrayList<ChangeCourtMod> availablecourtName1, Context applicationContext, OnItemClick mCallback1) {
        this.myCourtChanges = availablecourtName1;
        this.context = applicationContext;
        this.mCallback = mCallback1;
    }


    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView mCaseName, mCourtName, mCaseProceding, mCaseNextDate, mCasePreviousDate;
        CheckBox mCheckBox;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.mCasePreviousDate = (TextView) itemView.findViewById(R.id.tv_case_next_date);
            this.mCaseNextDate = (TextView) itemView.findViewById(R.id.tv_case_previous_date);
            this.mCaseName = (TextView) itemView.findViewById(R.id.tv_case_name);
            this.mCourtName = (TextView) itemView.findViewById(R.id.tv_court_name);
            this.mCaseProceding = (TextView) itemView.findViewById(R.id.tv_case_procedding);
            this.mCheckBox = (CheckBox) itemView.findViewById(R.id.cb_test);
            mCheckBox.setOnClickListener(this);
//            this.setIsRecyclable(false);

        }


        @Override
        public void onClick(View view) {
            int adbPosition = getAdapterPosition();
            int position = view.getId();

            switch (position) {
                case R.id.cb_test:
                    caseId = myCourtChanges.get(adbPosition).getCaseId();
//                    CaseIDList.add(caseId);
                    break;

//            if (mCheckBox.isChecked()) {
//                checkBoxValue = true;
//
//            } else {
//                checkBoxValue = false;
//            }

//
            }
            mCallback.onClick(new UmarMod(caseId));
        }
    }

    @Override
    public ChangeCourtADB.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                          int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_today_case_item, parent, false);


        ChangeCourtADB.MyViewHolder myViewHolder = new ChangeCourtADB.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final ChangeCourtADB.MyViewHolder holder, final int listPosition) {

        boolean checkBoxValue = false;
        final ChangeCourtMod myPosition = myCourtChanges.get(listPosition);


        TextView textViewName = holder.mCaseName;
        TextView textViewCourt = holder.mCourtName;
        TextView textViewProceding = holder.mCaseProceding;
        TextView textViewNextDate = holder.mCaseNextDate;
        TextView textViewPrevious = holder.mCasePreviousDate;
//savig checkbox state
        holder.mCheckBox.setOnCheckedChangeListener(null);
        holder.mCheckBox.setChecked(myPosition.isSelected());
        holder.mCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                myPosition.setSelected(isChecked);
            }
        });
//        CaseIds.setOnCheckedChangeListener(null);
//        CaseIds.setChecked(myPosition.isSelected());
//        CaseIds.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//                //set your object's last status
//                myPosition.setSelected(isChecked);
//            }
//        });


//        CheckBox cbCaseId=holder.mCheckBox;
//        holder.mCheckBox.setOnCheckedChangeListener(null);
//        CheckBox checkBox=holder.mCheckBox;


        if (myCourtChanges.get(listPosition).getCaseId() != null) {
            caseId = myCourtChanges.get(listPosition).getCaseId();
        }
        if (myCourtChanges.get(listPosition).getCaseName() != null) {
            textViewName.setText(myCourtChanges.get(listPosition).getCaseName());
        }
        if (myCourtChanges.get(listPosition).getCaseCourtName() != null) {
            textViewCourt.setText(myCourtChanges.get(listPosition).getCaseCourtName());
        }
        if (myCourtChanges.get(listPosition).getCaseProceeding() != null) {
            textViewProceding.setText(myCourtChanges.get(listPosition).getCaseProceeding());
        }

        if (myCourtChanges.get(listPosition).getCaseNextDate() != null) {
            textViewNextDate.setText(myCourtChanges.get(listPosition).getCaseNextDate().substring(0, 10));
        }
        if (myCourtChanges.get(listPosition).getCasePreviousDate() != null) {
            textViewPrevious.setText(myCourtChanges.get(listPosition).getCasePreviousDate().substring(0, 10));
        }
        int myid = myCourtChanges.get(listPosition).getCaseCourtId();
        Log.e("caseCourtId", "" + myid);
    }

    @Override
    public int getItemCount() {
        return myCourtChanges.size();
    }
}


