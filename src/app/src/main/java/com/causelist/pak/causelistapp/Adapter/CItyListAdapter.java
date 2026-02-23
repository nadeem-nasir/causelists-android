package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.City.UpdateCityNameActivity;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.CityModel;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/5/2018.
 */

public class CItyListAdapter extends RecyclerView.Adapter<CItyListAdapter.MyViewHolder> {
    private ArrayList<CityModel> cityName;
    APIService mApiService;
    SharedPreferences deletePrefs;
    String Token;
    Context context;
    String myName;
    int mySortId;
    int cityId;

    public CItyListAdapter(ArrayList<CityModel> data, Context context) {
        this.context = context;
        this.cityName = data;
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
        if (cityName.get(listPosition).getCityId() != null) {
            textViewID.setText(String.valueOf(cityName.get(listPosition).getCityId()));
        }
        if (cityName.get(listPosition).getCityName() != null) {
            textViewName.setText(cityName.get(listPosition).getCityName());
        }

        if (cityName.get(listPosition).getCitySortId() != null) {
            textViewSortID.setText(String.valueOf(cityName.get(listPosition).getCitySortId()));
        }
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

        public MyViewHolder(View itemView) {
            super(itemView);
            this.textViewCityId = (TextView) itemView.findViewById(R.id.tv_city_id);
            this.textViewCityName = (TextView) itemView.findViewById(R.id.tv_card_city_name);
            this.textViewCitySortId = (TextView) itemView.findViewById(R.id.tv_sortid);
            this.mBtnDelete = (ImageButton) itemView.findViewById(R.id.ib_city_delete);
            this.mBtnDelete.setOnClickListener(this);
            mBtnDelete.setVisibility(View.GONE);
            mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_delete_city);
            mCityCardView = (CardView) itemView.findViewById(R.id.city_card_view);
//            this.mCityCardView.setOnClickListener(this); //testing purpose
        }

        @Override
        public void onClick(final View v) {
            final int position = getAdapterPosition();
            int position1 = v.getId();
            if (cityName.get(position).getCityName() != null) {
                myName = cityName.get(position).getCityName();
            }
            if (cityName.get(position).getCitySortId() != null) {
                mySortId = cityName.get(position).getCitySortId();
            }
            if (cityName.get(position).getCityId() != null) {
                cityId = cityName.get(position).getCityId();
            }
            switch (position1) {
                case R.id.city_card_view:
                    Intent gotoUpdate = new Intent(v.getContext(), UpdateCityNameActivity.class);
                    gotoUpdate.putExtra("Name", myName);
                    gotoUpdate.putExtra("SortId", mySortId);
                    gotoUpdate.putExtra("CityID", cityId);
                    v.getContext().startActivity(gotoUpdate);
                    break;
                case R.id.ib_city_delete:
                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
                    deletePrefs = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                    Token = deletePrefs.getString("Token", null);
                    mProgressBar.setVisibility(View.VISIBLE);
                    Call<Void> deleteCity = mApiService.deleteCity(cityId);
                    deleteCity.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            if (response.isSuccessful() && response.code() == 204 || response.code() == 404) {
                                mProgressBar.setVisibility(View.GONE);
                                Toasts.deleteToast(v.getContext());
                                cityName.remove(position);
                                notifyItemRemoved(position);
                                notifyDataSetChanged();

                            } else {
                                switch (response.code()) {
                                    case 500:
                                        Toasts.serverError(v.getContext());
                                        break;
                                    case 401:
                                        Toasts.unAuthorized(v.getContext());
                                        break;
                                    default:
                                        Toasts.defaultError(v.getContext());
                                        break;
                                }

                            }
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            mProgressBar.setVisibility(View.GONE);
                            Toasts.failureToast(v.getContext());
                        }
                    });

                    break;
            }
        }
    }
}



