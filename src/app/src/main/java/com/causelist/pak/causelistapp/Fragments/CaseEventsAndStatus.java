package com.causelist.pak.causelistapp.Fragments;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.R;


public class CaseEventsAndStatus extends Fragment implements View.OnClickListener {
    EditText mCaseNextDate, mCasePreviousDate, mCaseCreateDate, mCaseReminderDate, mCaseStatus;
    Spinner mDropdownStatus;
    RadioButton mSensitive, mNotSensitive;
    Button mCaseEvents;
    String nextDate, previousDate, creationDate, remainderDate, mStatus;
    //callback
    FragClerkAndClients mCaseEventsAndStatus;
    Boolean selectedCaseType;
    ViewPager viewPager;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_fragment_four, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
//reference from xml to java
        mCaseEvents = (Button) getView().findViewById(R.id.btn_case_events);
        mCaseEvents.setOnClickListener(this);
        mSensitive = (RadioButton) getView().findViewById(R.id.rb_sensitive_case);
        mNotSensitive = (RadioButton) getView().findViewById(R.id.rb_not_sensitive_case);
        mNotSensitive.setChecked(true);
        mCasePreviousDate = (EditText) getView().findViewById(R.id.et_previous_date);
        mCasePreviousDate.setOnClickListener(this);
        mCaseNextDate = (EditText) getView().findViewById(R.id.et_next_date);
        mCaseNextDate.setOnClickListener(this);
        mCaseCreateDate = (EditText) getView().findViewById(R.id.et_creation_date);
        mCaseCreateDate.setOnClickListener(this);
        mCaseReminderDate = (EditText) getView().findViewById(R.id.et_reminder_date);
        mCaseReminderDate.setOnClickListener(this);
        viewPager = (ViewPager) getActivity().findViewById(R.id.viewpager);
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_next_date:
//selecting dates
                final java.util.Calendar calendar = java.util.Calendar.getInstance();
                int yy = calendar.get(java.util.Calendar.YEAR);
                int mm = calendar.get(java.util.Calendar.MONTH);
                int dd = calendar.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mCaseNextDate.setText(date);
                        mCaseNextDate.setError(null);
                        mCaseNextDate.clearFocus();
                        // tfDate.setText(date);
                    }
                }, yy, mm, dd);
                datePicker.show();
                break;

            case R.id.et_previous_date:
                final java.util.Calendar calendar1 = java.util.Calendar.getInstance();
                int yy1 = calendar1.get(java.util.Calendar.YEAR);
                int mm1 = calendar1.get(java.util.Calendar.MONTH);
                int dd1 = calendar1.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker1 = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mCasePreviousDate.setText(date);
                        mCasePreviousDate.setError(null);
                        mCasePreviousDate.clearFocus();
                        // tfDate.setText(date);
                    }
                }, yy1, mm1, dd1);
                datePicker1.show();
                break;
            case R.id.et_creation_date:
                final java.util.Calendar calendar2 = java.util.Calendar.getInstance();
                int yy2 = calendar2.get(java.util.Calendar.YEAR);
                int mm2 = calendar2.get(java.util.Calendar.MONTH);
                int dd2 = calendar2.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker2 = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mCaseCreateDate.setText(date);
                        mCaseCreateDate.setError(null);
                        mCaseCreateDate.clearFocus();
                        // tfDate.setText(date);
                    }
                }, yy2, mm2, dd2);
                datePicker2.show();
                break;

            case R.id.et_reminder_date:
                final java.util.Calendar calendar3 = java.util.Calendar.getInstance();
                int yy3 = calendar3.get(java.util.Calendar.YEAR);
                int mm3 = calendar3.get(java.util.Calendar.MONTH);
                int dd3 = calendar3.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker3 = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mCaseReminderDate.setText(date);
                        mCaseReminderDate.setError(null);
                        mCaseReminderDate.clearFocus();
                        // tfDate.setText(date);
                    }
                }, yy3, mm3, dd3);
                datePicker3.show();
                break;
            case R.id.btn_case_events:
                validation();
                break;

        }
    }


    public void validation() {
        nextDate = mCaseNextDate.getText().toString().trim();
        previousDate = mCasePreviousDate.getText().toString().trim();
        creationDate = mCaseCreateDate.getText().toString().trim();
        remainderDate = mCaseReminderDate.getText().toString().trim();

        mCaseNextDate.setText("");
        mCasePreviousDate.setText("");
        mCaseCreateDate.setText("");
        mCaseReminderDate.setText("");
        viewPager.setCurrentItem(4);
        settingEventValue();
//sending values to opposite counsel
        mCaseEventsAndStatus.sendCaseEvents(nextDate, previousDate, creationDate, remainderDate, selectedCaseType);
        Toasts.toast(getContext(), GlobalVariable.save);
    }
//    }

    public void settingEventValue() {
        if (mNotSensitive.isChecked()) {
            selectedCaseType = false;
//            Log.e("notsensitive", "" + selectedCaseType);
        } else {
            selectedCaseType = true;
//            Log.e("sensitive", "" + selectedCaseType);
        }
    }

    //attatching callback on it
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            mCaseEventsAndStatus = (FragClerkAndClients) context;


        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement FragmentOneListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mCaseEventsAndStatus = null;
    }


}


