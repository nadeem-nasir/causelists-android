package com.causelist.pak.causelistapp.Adapter;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.CorporateClientMod;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 12/6/2017.
 */

public class CorporateClientAdb extends RecyclerView.Adapter<CorporateClientAdb.MyViewHolder> implements View.OnClickListener {

    private ArrayList<CorporateClientMod> CorporateClientData;

    public CorporateClientAdb(ArrayList<CorporateClientMod> myData) {
        this.CorporateClientData = myData;
    }

    @Override
    public void onClick(View v) {
    }


    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView mCorporateName;
        TextView mCorporateDesp;

        public MyViewHolder(View itemView) {
            super(itemView);
            mCorporateName = (TextView) itemView.findViewById(R.id.tv_client_name);
            mCorporateDesp = (TextView) itemView.findViewById(R.id.tv_client_desp);
        }
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View dailyView = LayoutInflater.from(parent.getContext()).inflate(R.layout.actvity_corporate_client, parent, false);
        MyViewHolder myViewHolder = new MyViewHolder(dailyView);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int position) {
        TextView mpreviousDate = holder.mCorporateName;
        TextView mnextDate = holder.mCorporateDesp;
        if (CorporateClientData.get(position).getClientName() != null) {
            mpreviousDate.setText(CorporateClientData.get(position).getClientName());
        }
        if (CorporateClientData.get(position).getClientDescriptions() != null) {
            mnextDate.setText(CorporateClientData.get(position).getClientDescriptions());
        }
    }

    @Override
    public int getItemCount() {
        return CorporateClientData.size();
    }
}
