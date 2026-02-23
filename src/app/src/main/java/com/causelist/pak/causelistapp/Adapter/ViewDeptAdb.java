package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.DepartmentType;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;

import java.util.ArrayList;

/**
 * Created by mubas on 1/5/2018.
 */

public class ViewDeptAdb extends RecyclerView.Adapter<ViewDeptAdb.MyViewHolder> {
    private ArrayList<DepartmentType> cityName;
    APIService mApiService;
    SharedPreferences deletePrefs;
    String Token;
    int deptId;
    Context context;
    String myName;
    int mySortId;
    int cityId;
    private ClickListener mCallback;

    public ViewDeptAdb(ArrayList<DepartmentType> data, Context context, ClickListener mCallback) {
        this.context = context;
        this.cityName = data;
        this.mCallback = mCallback;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent,
                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.city_list_card_view, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int listPosition) {
        TextView textViewID = holder.textViewCityId;
        TextView textViewName = holder.textViewCityName;
        TextView textViewSortID = holder.textViewCitySortId;

        if (cityName.get(listPosition).getDepartmentName() != null) {
            textViewName.setText(cityName.get(listPosition).getDepartmentName());
        }
//        if (cityName.get(listPosition).getClientDepartmentId() != null) {
//            deptId = cityName.get(listPosition).getClientDepartmentId();
//        }

    }

    @Override
    public int getItemCount() {
        return cityName.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView textViewCityId, textViewCityName, textViewCitySortId;
        ImageButton mBtnDelete;
        CardView mCityCardView;
        ProgressBar mProgressBar;
        Button mNotification;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.textViewCityId = (TextView) itemView.findViewById(R.id.tv_city_id);
            this.textViewCityName = (TextView) itemView.findViewById(R.id.tv_card_city_name);
            this.textViewCitySortId = (TextView) itemView.findViewById(R.id.tv_sortid);
            this.mBtnDelete = (ImageButton) itemView.findViewById(R.id.ib_city_delete);
            mBtnDelete.setVisibility(View.GONE);
            this.mBtnDelete.setOnClickListener(this);
            mNotification = (Button) itemView.findViewById(R.id.btn_send_notification);
            mNotification.setVisibility(View.VISIBLE);
            mNotification.setOnClickListener(this);
            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_delete_city);
            mCityCardView = (CardView) itemView.findViewById(R.id.city_card_view);
            this.mCityCardView.setOnClickListener(this); //testing purpose
        }

        @Override
        public void onClick(final View v) {
            final int position = getAdapterPosition();
            if (cityName.get(position).getClientDepartmentId() != null) {
                deptId = cityName.get(position).getClientDepartmentId();
            }

            switch (v.getId()) {
                case R.id.btn_send_notification:
                    mCallback.ItemClick(position, deptId);

//                    Toast.makeText(v.getContext(), "clicked" + deptId, Toast.LENGTH_LONG).show();
                    break;
            }

        }
    }
}



