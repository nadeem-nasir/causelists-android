package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

/**
 * Created by mubas on 12/4/2017.
 */

public class BeforeLoginAdapter extends BaseAdapter {

    int[] personImage;

    private Context context;

    public BeforeLoginAdapter(Context c, int[] personImages) {
        personImage = personImages;
        context = c;
    }

    //---returns the number of images---
    public int getCount() {
        return personImage.length;
    }

    //---returns the ID of an item---
    public Object getItem(int position) {
        return position;
    }

    public long getItemId(int position) {
        return position;
    }

    //---returns an ImageView view---
    public View getView(int position, View convertView, ViewGroup parent) {


//        View grid;
//        LayoutInflater inflater = (LayoutInflater) context
//                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//
//        if (convertView == null) {
//
//            grid = new View(context);
//            grid = inflater.inflate(R.layout.before_login_gridview, null);
////            TextView textView = (TextView) grid.findViewById(R.id.grid_text);
//            ImageView imageView = (ImageView) grid.findViewById(R.id.grid_image);
////            textView.setText(web[position]);
//            imageView.setImageResource(personImage[position]);
//        } else {
//            grid = (View) convertView;
//        }
//
//        return grid;
//    }


        ImageView imageView;
        if (convertView == null) {
            imageView = new ImageView(context);
            imageView.setLayoutParams(new GridView.LayoutParams(340, 340));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(5, 5, 5, 5);
        } else {
            imageView = (ImageView) convertView;
        }
        imageView.setImageResource(personImage[position]);
        return imageView;
    }

}
