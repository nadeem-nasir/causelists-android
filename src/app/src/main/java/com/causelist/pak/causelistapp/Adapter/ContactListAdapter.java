package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.content.Intent;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.Corporate_Client.CreateUpdateContact;
import com.causelist.pak.causelistapp.Modal.ContactListMod;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;

import java.util.ArrayList;

/**
 * Created by mubas on 1/5/2018.
 */

public class ContactListAdapter extends RecyclerView.Adapter<ContactListAdapter.MyViewHolder> {

    APIService mApiService;

    String Token;
    Context context;

    String phoneNumber, email, deptContactPerson;
    int deptId, contactId;
    private ArrayList<ContactListMod> contactList;


    private ClickListener mCallback;

    public ContactListAdapter(ArrayList<ContactListMod> data, Context context) {
        this.contactList = data;
        this.context = context;

    }

    @Override
    public ContactListAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                              int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.court_list_card_view, parent, false);


        ContactListAdapter.MyViewHolder myViewHolder = new ContactListAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final ContactListAdapter.MyViewHolder holder, final int listPosition) {


        TextView tvPhone = holder.textViewCityName;
        TextView tvEmail = holder.mCityCOurtName;
        TextView textViewId = holder.mCourtId;
        if (contactList.get(listPosition).getCorporateDepartmentPhone() != null) {
            tvPhone.setText(contactList.get(listPosition).getCorporateDepartmentPhone());
        } else {
            tvPhone.setText("contact number");
        }
        if (contactList.get(listPosition).getCorporateDepartmentEmail() != null) {
            tvEmail.setText(contactList.get(listPosition).getCorporateDepartmentEmail());
        } else {
            tvEmail.setText("email");
        }


    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView textViewCityName, mCourtId, mCityCOurtName;
        ImageButton mCourtDelete;
        CardView mUpdateCourt;
        LinearLayout mHideCourt;
        ProgressBar mProgressbar;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.textViewCityName = (TextView) itemView.findViewById(R.id.tv_court_name);
            mCourtId = (TextView) itemView.findViewById(R.id.tv_court_id);
            mCityCOurtName = (TextView) itemView.findViewById(R.id.tv_city_court_name);
            mCityCOurtName.setVisibility(View.VISIBLE);
            mProgressbar = (ProgressBar) itemView.findViewById(R.id.bp_delete_todo);

            this.mCourtDelete = (ImageButton) itemView.findViewById(R.id.ib_court_delete);
            mCourtDelete.setOnClickListener(this);
            mCourtDelete.setVisibility(View.GONE);
            mUpdateCourt = (CardView) itemView.findViewById(R.id.cv_update_court);
            mUpdateCourt.setOnClickListener(this);
            mHideCourt = (LinearLayout) itemView.findViewById(R.id.ll_for_client);
            mHideCourt.setVisibility(View.GONE);
        }

        @Override
        public void onClick(final View v) {
            int position1 = v.getId();
            final int position = getAdapterPosition();

            if(contactList.get(position).getCorporateDepartmentId()!=null){
                deptId=contactList.get(position).getCorporateDepartmentId();
            }
            if(contactList.get(position).getCorporateDepartmentContactId()!=null){
                contactId=contactList.get(position).getCorporateDepartmentContactId();
            }
            if(contactList.get(position).getCorporateDepartmentEmail()!=null){
                email=contactList.get(position).getCorporateDepartmentEmail();
            }
            if(contactList.get(position).getCorporateDepartmentPhone()!=null){
                phoneNumber=contactList.get(position).getCorporateDepartmentPhone();
            }



            switch (position1) {
                case R.id.cv_update_court:
                    Intent gotoUpdateContact = new Intent(v.getContext(), CreateUpdateContact.class);
                    gotoUpdateContact.putExtra("deptID",deptId);
                    gotoUpdateContact.putExtra("contactId",contactId);
                    gotoUpdateContact.putExtra("email",email);
                    gotoUpdateContact.putExtra("phoneNumber",phoneNumber);
                    v.getContext().startActivity(gotoUpdateContact);

                    break;
//
            }
        }
    }
}

