package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.causelist.pak.causelistapp.R;

/**
 * Created by mubas on 12/5/2017.
 */

public class DailyCauseAdapter extends BaseAdapter {



    private Context context;
    private final String[] headingDailyCause;

    public DailyCauseAdapter(Context context, String[] headingDailyCause) {
        this.context = context;
        this.headingDailyCause = headingDailyCause;
    }

    @Override
    public int getCount() {

        return headingDailyCause.length;
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        View gridView;

        if (convertView == null) {

            gridView = new View(context);

            // get layout from mobile.xml
            gridView = inflater.inflate(R.layout.daily_cause_items, null);

            // set value into textview
            TextView textView = (TextView) gridView
                    .findViewById(R.id.grid_item_label);
            textView.setText(headingDailyCause[position]);
        } else {
            gridView = (View) convertView;
        }

        return gridView;
    }
}
