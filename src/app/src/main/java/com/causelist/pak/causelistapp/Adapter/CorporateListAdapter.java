package com.causelist.pak.causelistapp.Adapter;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.Corporate_Client.CreateUpdateContact;
import com.causelist.pak.causelistapp.Activity.Corporate_Client.AddDepartment;
import com.causelist.pak.causelistapp.Activity.Corporate_Client.ViewCases;
import com.causelist.pak.causelistapp.Activity.Corporate_Client.ViewContacts;
import com.causelist.pak.causelistapp.Modal.CorporateDepartmentList;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;

import java.util.ArrayList;

/**
 * Created by mubas on 1/5/2018.
 */

public class CorporateListAdapter extends RecyclerView.Adapter<CorporateListAdapter.MyViewHolder> {

    APIService mApiService;
    SharedPreferences deletePrefsCourt;
    String Token;
    Context context;
    String deptName, deptDesp, deptContactPerson;
    int deptId, clientId;
    private ArrayList<CorporateDepartmentList> departmentList;


    private ClickListener mCallback;

    public CorporateListAdapter(ArrayList<CorporateDepartmentList> data, Context context) {
        this.departmentList = data;
        this.context = context;

    }

    @Override
    public CorporateListAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                                int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.court_list_card_view, parent, false);


        CorporateListAdapter.MyViewHolder myViewHolder = new CorporateListAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final CorporateListAdapter.MyViewHolder holder, final int listPosition) {


        TextView deptName = holder.textViewCityName;
        TextView contactPersonName = holder.mCityCOurtName;
        TextView textViewId = holder.mCourtId;
        if (departmentList.get(listPosition).getCorporateDepartmentName() != null) {
            deptName.setText(departmentList.get(listPosition).getCorporateDepartmentName());
        } else {
            deptName.setText("Department name");
        }
        if (departmentList.get(listPosition).getCorporateDepartmentContactPerson() != null) {
            contactPersonName.setText(departmentList.get(listPosition).getCorporateDepartmentContactPerson());
        } else {
            contactPersonName.setText("Contact person name");
        }


    }

    @Override
    public int getItemCount() {
        return departmentList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView textViewCityName, mCourtId, mCityCOurtName;
        ImageButton mCourtDelete;
        CardView mUpdateCourt;
        LinearLayout mHideCourt;
        ProgressBar mProgressbar;

//        TextView textViewCityList;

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


//            this.textViewCityList = (TextView) itemView.findViewById(R.id.tv_city_name);
        }

        @Override
        public void onClick(final View v) {
            int position1 = v.getId();
            final int position = getAdapterPosition();
            int id = 0;
            if (departmentList.get(position).getCorporateDepartmentId() != null) {
                deptId = departmentList.get(position).getCorporateDepartmentId();
            }
            if (departmentList.get(position).getCorporateClientId() != null) {
                clientId = departmentList.get(position).getCorporateClientId();
            }
            if (departmentList.get(position).getCorporateDepartmentName() != null) {
                deptName = departmentList.get(position).getCorporateDepartmentName();
            }
            if (departmentList.get(position).getCorporateDepartmentDescription() != null) {
                deptDesp = departmentList.get(position).getCorporateDepartmentDescription();
            }
            if (departmentList.get(position).getCorporateDepartmentContactPerson() != null) {
                deptContactPerson = departmentList.get(position).getCorporateDepartmentContactPerson();
            }

            switch (position1) {
                case R.id.cv_update_court:
                    final Dialog dialog = new Dialog(v.getContext());
                    dialog.setContentView(R.layout.corporate_popup_window);
                    Button mUpdate = (Button) dialog.findViewById(R.id.corporate_btn_update);
                    mUpdate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            Intent gotoUpdate = new Intent(v.getContext(), AddDepartment.class);
                            gotoUpdate.putExtra("deptID", deptId);
                            gotoUpdate.putExtra("clientID", clientId);
                            gotoUpdate.putExtra("deptName", deptName);
                            gotoUpdate.putExtra("deptDesp", deptDesp);
                            gotoUpdate.putExtra("contactPerson", deptContactPerson);
                            v.getContext().startActivity(gotoUpdate);


                        }
                    });
                    Button mContacts = dialog.findViewById(R.id.corporate_btn_contact);
                    mContacts.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                            Intent gotoAddContact = new Intent(v.getContext(), CreateUpdateContact.class);
                            gotoAddContact.putExtra("deptID", deptId);
                            gotoAddContact.putExtra("clientID", clientId);
                            v.getContext().startActivity(gotoAddContact);
                        }
                    });

                    Button mViewContacts = dialog.findViewById(R.id.corporate_btn_view_contacts);
                    mViewContacts.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent gotoViewContact=new Intent(v.getContext(), ViewContacts.class);
                            gotoViewContact.putExtra("deptID", deptId);
                            v.getContext().startActivity(gotoViewContact);
                            dialog.dismiss();
                        }
                    });
                    Button mViewCases = dialog.findViewById(R.id.corporate_view_case);
                    mViewCases.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent gotoViewCases=new Intent(v.getContext(), ViewCases.class);
                            gotoViewCases.putExtra("deptID", deptId);
                            v.getContext().startActivity(gotoViewCases);

                            dialog.dismiss();
                        }
                    });

                    Button mCancel = dialog.findViewById(R.id.corporate_btn_cancel);
                    mCancel.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });


                    dialog.show();


//                    Toast.makeText(v.getContext(), "click", Toast.LENGTH_LONG).show();
//                    if (cityName1.get(position).getCourtName() != null) {
//                        sendCourtName = cityName1.get(position).getCourtName();
//                    }
//                    if (cityName1.get(position).getCourtCityId() != 0) {
//                        cityId = cityName1.get(position).getCourtCityId();
//                    }
//                    if (cityName1.get(position).getCourtId() != null) {
//                        id = cityName1.get(position).getCourtId();
//                    }
//                    Intent gotoUpdateCourt = new Intent(v.getContext(), UpdateCourt.class);
//                    gotoUpdateCourt.putExtra("courtName", sendCourtName);
//                    gotoUpdateCourt.putExtra("courtId", id);
//                    gotoUpdateCourt.putExtra("cityId", cityId);
//                    v.getContext().startActivity(gotoUpdateCourt);
                    break;
//                case R.id.ib_court_delete:
//
//
//                    if (cityName1.get(position).getCourtId() != null) {
//                        id = cityName1.get(position).getCourtId();
//                    }
//                    mCallback.ItemClick(position, id);


//                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
//                    deletePrefsCourt = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
//                    Token = deletePrefsCourt.getString("Token", null);
//                    mProgressbar.setVisibility(View.VISIBLE);
//
//                    Call<Void> deleteCourt = mApiService.deleteCourt(id);
//                    deleteCourt.enqueue(new Callback<Void>() {
//                        @Override
//                        public void onResponse(Call<Void> call, Response<Void> response) {
//                            mProgressbar.setVisibility(View.GONE);
//                            if (response.code() == 204 || response.code() == 404 ) {
//                                cityName1.remove(position);
//                                notifyItemRemoved(position);
//                                notifyDataSetChanged();
//                                Toast.makeText(v.getContext(), "Deleted successfully", Toast.LENGTH_SHORT).show();
//                            } else {
//
//                                Toast.makeText(v.getContext(), "Something went wrong", Toast.LENGTH_LONG).show();
//                            }
//                        }
//                        @Override
//                        public void onFailure(Call<Void> call, Throwable t) {
//                            mProgressbar.setVisibility(View.GONE);
//                            Toast.makeText(v.getContext(), "Check internet connection", Toast.LENGTH_LONG).show();
//
//                        }
//                    });
//                break;
            }
        }
    }
}

