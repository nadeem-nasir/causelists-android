package com.causelist.pak.causelistapp.Fragments;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.R;


public class CasePayments extends Fragment implements View.OnClickListener, TextWatcher {
    EditText mSettleAmount, mPaidAmount, mRemainingAmount;
    Integer mgetSettleAmount, mgetPaidAmount, mgetRemainingAMount;
    private View view;
    Button mCasePayment;
    //callback
    FragClerkAndClients mFragCasePayment;
    ViewPager viewPager;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_fragement_three, container, false);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
//reference from xml to java
        mCasePayment = (Button) getView().findViewById(R.id.btn_case_payment);
        mCasePayment.setOnClickListener(this);
        mSettleAmount = (EditText) getView().findViewById(R.id.et_settle_amount);
        mSettleAmount.setOnClickListener(this);
        mPaidAmount = (EditText) getView().findViewById(R.id.et_paod_amount);
        mPaidAmount.setOnClickListener(this);
        mRemainingAmount = (EditText) getView().findViewById(R.id.et_remaining_amount);
        mRemainingAmount.setOnClickListener(this);
        viewPager = (ViewPager) getActivity().findViewById(R.id.viewpager);
    }


    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_settle_amount:
                mSettleAmount.setFocusableInTouchMode(true);
                break;
            case R.id.et_paod_amount:
                mPaidAmount.setFocusableInTouchMode(true);
//                mgetPaidAmount= Integer.valueOf(mPaidAmount.getText().toString());
                break;
            case R.id.et_remaining_amount:
                mRemainingAmount.setFocusableInTouchMode(true);
                if (mSettleAmount.getText().toString().length() > 0) {
                    mgetSettleAmount = Integer.valueOf(mSettleAmount.getText().toString());
                }
                if (mPaidAmount.getText().toString().length() > 0) {
                    mgetPaidAmount = Integer.valueOf(mPaidAmount.getText().toString());
                }
                if (mSettleAmount.length() != 0 && mPaidAmount.length() != 0) {
                    mRemainingAmount.setError(null);
                    mRemainingAmount.clearFocus();
                    mgetRemainingAMount = mgetSettleAmount - mgetPaidAmount;
                    mRemainingAmount.setText(String.valueOf(mgetRemainingAMount));
                }
                break;
            case R.id.btn_case_payment:
                gettingText();
                break;
        }


    }

    //getting text from views
    public void gettingText() {
        if (mSettleAmount.length() != 0) {
            mgetSettleAmount = Integer.valueOf(mSettleAmount.getText().toString().trim());
        } else {
            mgetSettleAmount = 0;
        }
        if (mPaidAmount.length() != 0) {
            mgetPaidAmount = Integer.valueOf(mPaidAmount.getText().toString().trim());
        } else {
            mgetPaidAmount = 0;
        }
        if (mRemainingAmount.length() != 0) {
            mgetRemainingAMount = Integer.valueOf(mRemainingAmount.getText().toString().trim());
        } else {
            mgetRemainingAMount = 0;
        }
        Toasts.toast(getContext(), GlobalVariable.save);
        mSettleAmount.setText("");
        mPaidAmount.setText("");
        viewPager.setCurrentItem(3);
        mRemainingAmount.setText("");
//sending values to opposite counsel
        mFragCasePayment.sendCasePayment(mgetSettleAmount, mgetPaidAmount, mgetRemainingAMount);
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            mFragCasePayment = (FragClerkAndClients) context;


        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement FragmentOneListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mFragCasePayment = null;
    }


    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
    }

    @Override
    public void afterTextChanged(Editable editable) {
        switch (view.getId()) {
            case R.id.et_settle_amount:
                mSettleAmount.getText().toString();
                break;
        }


    }
}
