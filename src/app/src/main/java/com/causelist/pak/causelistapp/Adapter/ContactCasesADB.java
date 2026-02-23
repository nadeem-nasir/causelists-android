package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

//import com.example.mubas.lawyerapp.Modal.CaseClient;

/**
 * Created by mubas on 1/18/2018.
 */

public class ContactCasesADB extends RecyclerView.Adapter<ContactCasesADB.MyViewHolder> {


    Context context;
    private ArrayList<TodayCase1> myTodayCase;
    int adbPosition;
    String courtAndCity;

    public ContactCasesADB(ArrayList<TodayCase1> data, Context context) {
        this.myTodayCase = data;
        this.context = context;

    }


    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_today_case_item, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView textViewNextDate, textViewCaseName, textViewCourtName, textViewProceding;

        TextView textViewprevious = holder.txtPreviesDate;
        textViewNextDate = holder.txtNextDate;
        textViewCaseName = holder.txtCaseName;
        textViewCourtName = holder.txtCourtName;
        textViewProceding = holder.txtCaseProcding;

        if (myTodayCase.get(listPosition).getCasePreviousDate() != null) {
            textViewprevious.setText(myTodayCase.get(listPosition).getCasePreviousDate().substring(0, 10));
        } else {
            textViewprevious.setText("previous date");
        }

        if (myTodayCase.get(listPosition).getCaseNextDate() != null) {

            textViewNextDate.setText(myTodayCase.get(listPosition).getCaseNextDate().substring(0, 10));
        } else {
            textViewNextDate.setText("next date");
        }

        if (myTodayCase.get(listPosition).getCaseName() != null) {
            textViewCaseName.setText(myTodayCase.get(listPosition).getCaseName());
        }

        if (myTodayCase.get(listPosition).getCaseCourtName() != null && myTodayCase.get(listPosition).getCourtCityName() != null) {
//            textViewCourtName.setText(myTodayCase.get(listPosition).getCaseCourtName());
            courtAndCity = myTodayCase.get(listPosition).getCaseCourtName() + " , " + myTodayCase.get(listPosition).getCourtCityName();
            textViewCourtName.setText(courtAndCity);
        } else {
            courtAndCity = myTodayCase.get(listPosition).getCaseCourtName() + " , city name";
            textViewCourtName.setText(courtAndCity);
        }

        if (myTodayCase.get(listPosition).getCaseProceeding() != null) {
            textViewProceding.setText(myTodayCase.get(listPosition).getCaseProceeding());
        } else {
            textViewProceding.setText("case proceeding");
        }


    }

    @Override
    public int getItemCount() {
        return myTodayCase.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtPreviesDate, txtNextDate, txtCaseName, txtCourtName, txtCaseProcding;
        CardView mCardAlert;
        CheckBox mCheckBox;
        ProgressBar mProgressBar;

        public MyViewHolder(View itemView) {
            super(itemView);


            txtPreviesDate = (TextView) itemView.findViewById(R.id.tv_case_previous_date);
            txtNextDate = (TextView) itemView.findViewById(R.id.tv_case_next_date);
            txtCaseName = (TextView) itemView.findViewById(R.id.tv_case_name);
            txtCourtName = (TextView) itemView.findViewById(R.id.tv_court_name);
            txtCaseProcding = (TextView) itemView.findViewById(R.id.tv_case_procedding);

            mCheckBox = (CheckBox) itemView.findViewById(R.id.cb_test);
            mCheckBox.setVisibility(View.GONE);

            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_delete_todo);

            mCardAlert = (CardView) itemView.findViewById(R.id.card_view);
//            mCardAlert.setOnClickListener(this);


        }

        @Override
        public void onClick(View v) {
            adbPosition = getAdapterPosition();
            final int position = v.getId();

        }
    }
}



