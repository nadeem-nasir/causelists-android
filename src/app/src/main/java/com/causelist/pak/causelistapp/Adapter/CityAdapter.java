package com.causelist.pak.causelistapp.Adapter;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.City;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 1/2/2018.
 */

public class CityAdapter extends RecyclerView.Adapter<CityAdapter.MyViewHolder> {

private ArrayList<City> citySet;



public static class MyViewHolder extends RecyclerView.ViewHolder {

    TextView textViewCOurtName;
    TextView textViewCityList;

    public MyViewHolder(View itemView) {
        super(itemView);
//        this.textViewCOurtName = (TextView) itemView.findViewById(R.id.tv_city_court_name);
        this.textViewCityList = (TextView) itemView.findViewById(R.id.tv_city_name);
    }
}

    public CityAdapter(ArrayList<City> data) {
        this.citySet = data;
    }

    @Override
    public CityAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                          int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_city_card_view, parent, false);


        CityAdapter.MyViewHolder myViewHolder = new CityAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final CityAdapter.MyViewHolder holder, final int listPosition) {


        TextView textViewName = holder.textViewCityList;
        TextView textViewCity = holder.textViewCityList;

        textViewName.setText(citySet.get(listPosition).getCityCourt());
        textViewCity.setText(citySet.get(listPosition).getCityName());

    }

    @Override
    public int getItemCount() {
        return citySet.size();
    }
}

