package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.causelist.pak.causelistapp.R;

/**
 * Created by mubas on 12/4/2017.
 *
 */


public class PublicDashboardAdb extends RecyclerView.Adapter<PublicDashboardAdb.ViewHolder> {

    private int[] mData = new int[0];
    private String[] mtext=new String[0];
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;

    // data is passed into the constructor
    public PublicDashboardAdb(Context context, int[] data) {
        this.mInflater = LayoutInflater.from(context);
        this.mData = data;
//         this.mtext=text;
    }

    // inflates the cell layout from xml when needed
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.public_dashboard_adb, parent, false);
        return new ViewHolder(view);
    }

    // binds the data to the textview in each cell
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        int animal = mData[position];
//        String text=mtext[position];
        holder.myTextView.setImageResource(animal);
//        holder.myText.setText(text);
    }

    // total number of cells
    @Override
    public int getItemCount() {
        return mData.length;
    }


    // stores and recycles views as they are scrolled off screen
    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView myTextView;
        TextView myText;

        ViewHolder(View itemView) {
            super(itemView);
            myTextView = (ImageView) itemView.findViewById(R.id.info_text);
             myText=(TextView) itemView.findViewById(R.id.grid_text);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null) mClickListener.onItemClick(view, getAdapterPosition());
        }
    }

    // convenience method for getting data at click position
    int getItem(int id) {
        return mData[id];
    }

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
