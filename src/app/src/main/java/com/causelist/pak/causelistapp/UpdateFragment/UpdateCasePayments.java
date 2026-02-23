package com.causelist.pak.causelistapp.UpdateFragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import com.causelist.pak.causelistapp.Activity.general.GlobalVariable;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Fragments.FragClerkAndClients;
import com.causelist.pak.causelistapp.R;


public class UpdateCasePayments extends Fragment implements View.OnClickListener {


    EditText mSettleAmount, mPaidAmount, mRemainingAmount;
    int settleAmount, paidAmount, remainingAmount, mSettle, mPaid;
    Button mCasePayment;
    int incomingSettleAmount, incomingPaidAmount, incomingRemainingAmount;
    //callback
    FragClerkAndClients mFragUpdatePayment;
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

    public void resetText() {
        mSettleAmount.setText("");
        mPaidAmount.setText("");
        mRemainingAmount.setText("");
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        viewPager = (ViewPager) getActivity().findViewById(R.id.viewpager);
        mCasePayment = (Button) getView().findViewById(R.id.btn_case_payment);
        mCasePayment.setOnClickListener(this);
        incomingSettleAmount = getActivity().getIntent().getExtras().getInt("settleAmount", 0);
        mSettleAmount = (EditText) getView().findViewById(R.id.et_settle_amount);
        mSettleAmount.setOnClickListener(this);
        if (incomingSettleAmount >= 0) {
            mSettleAmount.setText(String.valueOf(incomingSettleAmount));
        }
//        getting values from adapter and showing them on views
        incomingPaidAmount = getActivity().getIntent().getExtras().getInt("paidAmount", 0);
        mPaidAmount = (EditText) getView().findViewById(R.id.et_paod_amount);
        mPaidAmount.setOnClickListener(this);
        if (incomingPaidAmount >= 0) {
            mPaidAmount.setText(String.valueOf(incomingRemainingAmount));
        }
        incomingRemainingAmount = getActivity().getIntent().getExtras().getInt("remainingAmount", 0);
        mRemainingAmount = (EditText) getView().findViewById(R.id.et_remaining_amount);
        mRemainingAmount.setOnClickListener(this);
        if (incomingRemainingAmount >= 0) {
            mRemainingAmount.setText(String.valueOf(incomingRemainingAmount));
        }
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
                break;
            case R.id.et_remaining_amount:
                mRemainingAmount.setFocusableInTouchMode(true);
                if (mSettleAmount.getText().toString().length() > 0) {
                    settleAmount = Integer.valueOf(mSettleAmount.getText().toString());

                }
                if (mPaidAmount.getText().toString().length() > 0) {
                    paidAmount = Integer.valueOf(mPaidAmount.getText().toString());
                }

                if (mSettleAmount.length() != 0 && mPaidAmount.length() != 0) {
                    mRemainingAmount.setError(null);
                    mRemainingAmount.clearFocus();
                    remainingAmount = settleAmount - paidAmount;
                    mRemainingAmount.setText(String.valueOf(remainingAmount));
                }
                break;
            case R.id.btn_case_payment:
                viewPager.setCurrentItem(3);
                gettingText();
                break;
        }
    }

    //getting vlaues from views and validating
    public void gettingText() {


        if (mSettleAmount.length() != 0) {
            settleAmount = Integer.valueOf(mSettleAmount.getText().toString().trim());
        } else {
            settleAmount = 0;
        }
        if (mPaidAmount.length() != 0) {
            paidAmount = Integer.valueOf(mPaidAmount.getText().toString().trim());
        } else {
            paidAmount = 0;
        }
        if (mRemainingAmount.length() != 0) {
            remainingAmount = Integer.valueOf(mRemainingAmount.getText().toString().trim());
        } else {
            remainingAmount = 0;
        }

        resetText();
//getting values from views and putting into callback
        mFragUpdatePayment.sendCasePayment(settleAmount, paidAmount, remainingAmount);
        Toasts.toast(getContext(), GlobalVariable.save);

    }


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            mFragUpdatePayment = (FragClerkAndClients) context;


        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement FragmentOneListener");
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mFragUpdatePayment = null;
    }

}
