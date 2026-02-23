package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardModel;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 12/4/2017.
 */


public class AfterLoginAdapter extends RecyclerView.Adapter<AfterLoginAdapter.ViewHolder> {

    private int[] mData = new int[0];

    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;
    int image;
    ArrayList<MainDashboardModel> dashboardItems = new ArrayList<>();

    // data is passed into the constructor
    public AfterLoginAdapter(Context context, ArrayList<MainDashboardModel> model) {
        this.mInflater = LayoutInflater.from(context);
        this.dashboardItems = model;
    }

    public void updateAdmin(ArrayList<MainDashboardModel> models) {
        this.dashboardItems = models;
        notifyDataSetChanged();
    }


    // inflates the cell layout from xml when needed
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.recyclerview_item, parent, false);
        return new ViewHolder(view);
    }

    // binds the data to the textview in each cell
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
//        int animal = mData[position];
        ImageView mImage = holder.myTextView;
        image = dashboardItems.get(position).getImage();
        mImage.setImageResource(image);
    }

    // total number of cells
    @Override
    public int getItemCount() {
        return dashboardItems.size();
    }


    // stores and recycles views as they are scrolled off screen
    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView myTextView;

        ViewHolder(View itemView) {
            super(itemView);
            myTextView = (ImageView) itemView.findViewById(R.id.info_text);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null) mClickListener.onItemClick(view, getAdapterPosition());
        }
    }

    // convenience method for getting data at click position


    // allows clicks events to be caught
    public void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }

    // parent activity will implement this method to respond to click events
    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }
}


//public class AfterLoginAdapter RecyclerView.Adapter<AfterLoginAdapter.ViewHolder>{
//
//        int[]personImage;
//
//private Context context;
//
//public AfterLoginAdapter(Context c,int[]personImages)
//        {
//        personImage=personImages;
//        context=c;
//        }
//        }
//}
//
//}
//---returns the number of images---
//    public int getCount() {
//        return personImage.length;
//    }

//---returns the ID of an item---
//    public Object getItem(int position) {
//        return position;
//    }

//    public long getItemId(int position) {
//        return position;
//    }

//---returns an ImageView view---
//    public View getView(int position, View convertView, ViewGroup parent)
//    {
//        ImageView imageView;
//        if (convertView == null) {
//            imageView = new ImageView(context);
//            imageView.setLayoutParams(new GridView.LayoutParams(200, 200));
//            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
//            imageView.setPadding(5, 5, 5, 5);
//        } else {
//            imageView = (ImageView) convertView;
//        }
//        imageView.setImageResource(personImage[position]);
//        return imageView;
//    }

//}
