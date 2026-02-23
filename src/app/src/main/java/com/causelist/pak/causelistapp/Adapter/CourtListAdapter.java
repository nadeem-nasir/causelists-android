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

import com.causelist.pak.causelistapp.Activity.Court.UpdateCourt;
import com.causelist.pak.causelistapp.Modal.CreateCourtName;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.ClickListener;

import java.util.ArrayList;

/**
 * Created by mubas on 1/5/2018.
 */

public class CourtListAdapter extends RecyclerView.Adapter<CourtListAdapter.MyViewHolder> {

    APIService mApiService;
    String Token;
    Context context;
    String sendCityName, sendCourtName;
    int cityId,courtId;
    private ArrayList<CreateCourtName> courtData;
    private ClickListener mCallback;

    public CourtListAdapter(ArrayList<CreateCourtName> data, Context context, ClickListener mItem) {
        this.courtData = data;
        this.context = context;
        this.mCallback = mItem;
    }

    @Override
    public CourtListAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                            int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.court_list_card_view, parent, false);
        CourtListAdapter.MyViewHolder myViewHolder = new CourtListAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final CourtListAdapter.MyViewHolder holder, final int listPosition) {


        TextView textViewName = holder.textViewCityName;
        TextView courtCityName = holder.mCityCOurtName;
        TextView textViewId = holder.mCourtId;
        if (courtData.get(listPosition).getCourtName() != null) {
            textViewName.setText(courtData.get(listPosition).getCourtName());
        } else {
            textViewName.setText("court name");
        }
        if (courtData.get(listPosition).courtCityName() != null) {
            courtCityName.setText(courtData.get(listPosition).courtCityName());
        } else {
            courtCityName.setText("city name");
        }
    }

    @Override
    public int getItemCount() {
        return courtData.size();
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
            mUpdateCourt = (CardView) itemView.findViewById(R.id.cv_update_court);
            mUpdateCourt.setOnClickListener(this);
            mHideCourt = (LinearLayout) itemView.findViewById(R.id.ll_for_client);
            mHideCourt.setVisibility(View.GONE);

        }

        @Override
        public void onClick(final View v) {
            int position1 = v.getId();
            final int position = getAdapterPosition();
            switch (position1) {
                case R.id.cv_update_court:
                    if (courtData.get(position).getCourtName() != null) {
                        sendCourtName = courtData.get(position).getCourtName();
                    }
                    if (courtData.get(position).getCourtCityId() != 0) {
                        cityId = courtData.get(position).getCourtCityId();
                    }
                    if (courtData.get(position).getCourtId() != null) {
                        courtId = courtData.get(position).getCourtId();
                    }
                    if (courtData.get(position).getCourtCity() != null) {
                        sendCityName = courtData.get(position).courtCityName();
                    }
                    Intent gotoUpdateCourt = new Intent(v.getContext(), UpdateCourt.class);
                    gotoUpdateCourt.putExtra("courtName", sendCourtName);
                    gotoUpdateCourt.putExtra("courtCityName", sendCityName);
                    gotoUpdateCourt.putExtra("courtId", courtId);
                    gotoUpdateCourt.putExtra("cityId", cityId);
                    v.getContext().startActivity(gotoUpdateCourt);
                    break;
                case R.id.ib_court_delete:
                    if (courtData.get(position).getCourtId() != null) {
                        courtId = courtData.get(position).getCourtId();
                    }
                    mCallback.ItemClick(position, courtId);
                    break;
            }
        }
    }
}

