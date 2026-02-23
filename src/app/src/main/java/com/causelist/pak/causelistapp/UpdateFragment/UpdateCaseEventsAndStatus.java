package com.causelist.pak.causelistapp.UpdateFragment;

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
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Fragments.FragClerkAndClients;
import com.causelist.pak.causelistapp.R;


public class UpdateCaseEventsAndStatus extends Fragment implements View.OnClickListener {
    EditText mCaseNextDate, mCasePreviousDate, mCaseCreateDate, mCaseReminderDate, mCaseStatus;

    RadioButton mSensitive, mNotSensitive;
    Button mCaseEvents;
    String nextDate, previousDate, creationDate, remainderDate, mStatus;
    String incomingNextDate, incomingPrevioyusDate, incomingCreationDate, incomingReminderDate;
    Boolean incomingSensitiveType;
    //callback
    FragClerkAndClients mFragUpdateCaseEvents;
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

    public void resetText() {
        mCaseNextDate.setText("");
        mCasePreviousDate.setText("");
        mCaseCreateDate.setText("");
        mCaseReminderDate.setText("");

    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
//reference from xml to java
        mCaseEvents = (Button) getView().findViewById(R.id.btn_case_events);
        mCaseEvents.setOnClickListener(this);
        incomingSensitiveType = getActivity().getIntent().getExtras().getBoolean("isSensitive");
        mSensitive = (RadioButton) getView().findViewById(R.id.rb_sensitive_case);
        mNotSensitive = (RadioButton) getView().findViewById(R.id.rb_not_sensitive_case);
        //values of radio button
        if (incomingSensitiveType == true) {
            mSensitive.setChecked(true);
            mNotSensitive.setChecked(false);
        } else {
            mSensitive.setChecked(false);
            mNotSensitive.setChecked(true);
        }

//values coming from adapter and showing them on views
        incomingPrevioyusDate = getActivity().getIntent().getExtras().getString("previousDate");
        mCasePreviousDate = (EditText) getView().findViewById(R.id.et_previous_date);
        viewPager = (ViewPager) getActivity().findViewById(R.id.viewpager);
        mCasePreviousDate.setOnClickListener(this);
        if (incomingPrevioyusDate != null) {
            mCasePreviousDate.setText(incomingPrevioyusDate);
        }
        incomingNextDate = getActivity().getIntent().getExtras().getString("nextDate");
        mCaseNextDate = (EditText) getView().findViewById(R.id.et_next_date);
        mCaseNextDate.setOnClickListener(this);
        if (incomingNextDate != null) {
            mCaseNextDate.setText(incomingNextDate);
        }
        incomingCreationDate = getActivity().getIntent().getExtras().getString("creationDate");
        mCaseCreateDate = (EditText) getView().findViewById(R.id.et_creation_date);
        mCaseCreateDate.setOnClickListener(this);
        if (incomingCreationDate != null) {
            mCaseCreateDate.setText(incomingCreationDate);
        }
        incomingReminderDate = getActivity().getIntent().getExtras().getString("reminderDate");
        mCaseReminderDate = (EditText) getView().findViewById(R.id.et_reminder_date);
        mCaseReminderDate.setOnClickListener(this);
        if (incomingReminderDate != null) {
            mCaseReminderDate.setText(incomingReminderDate);
        }

    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {

            case R.id.et_previous_date:
//date
                final java.util.Calendar calendar = java.util.Calendar.getInstance();
                int yy = calendar.get(java.util.Calendar.YEAR);
                int mm = calendar.get(java.util.Calendar.MONTH);
                int dd = calendar.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mCasePreviousDate.setText(date);
                        mCasePreviousDate.setError(null);
                        mCasePreviousDate.clearFocus();
                        // tfDate.setText(date);
                    }
                }, yy, mm, dd);
                datePicker.show();
                break;

            case R.id.et_next_date:
                final java.util.Calendar calendar1 = java.util.Calendar.getInstance();
                int yy1 = calendar1.get(java.util.Calendar.YEAR);
                int mm1 = calendar1.get(java.util.Calendar.MONTH);
                int dd1 = calendar1.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker1 = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mCaseNextDate.setText(date);
                        mCaseNextDate.setError(null);
                        mCaseNextDate.clearFocus();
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
                        mCaseCreateDate.clearFocus();
                        mCaseCreateDate.setError(null);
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
                viewPager.setCurrentItem(4);
                Toast.makeText(getContext(), "Saved ", Toast.LENGTH_LONG).show();
                savingCaseEvents();
                break;

        }
    }

    public void settingEventValue() {

        if (mNotSensitive.isChecked()) {
            incomingSensitiveType = false;
        } else {
            incomingSensitiveType = true;
        }
    }

    //getting values from views and validating them
    public void savingCaseEvents() {
        nextDate = mCaseNextDate.getText().toString().trim();
        previousDate = mCasePreviousDate.getText().toString().trim();
        creationDate = mCaseCreateDate.getText().toString().trim();
        remainderDate = mCaseReminderDate.getText().toString().trim();
        settingEventValue();
        resetText();
        //getting values from views and putting into callback
        mFragUpdateCaseEvents.sendCaseEvents(nextDate, previousDate, creationDate, remainderDate, incomingSensitiveType);
        Toasts.toast(getContext(), GlobalVariable.save);
    }
//    }


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            mFragUpdateCaseEvents = (FragClerkAndClients) context;


        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement FragmentOneListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mFragUpdateCaseEvents = null;
    }


}


