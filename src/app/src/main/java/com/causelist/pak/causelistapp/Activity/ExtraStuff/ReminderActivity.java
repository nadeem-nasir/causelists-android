package com.causelist.pak.causelistapp.Activity.ExtraStuff;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;

import com.causelist.pak.causelistapp.Adapter.ReminderAdapter;
import com.causelist.pak.causelistapp.Modal.DailyCauseModel;
import com.causelist.pak.causelistapp.TempDatForModel.ReminderData;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 12/5/2017.
 */

public class ReminderActivity extends AppCompatActivity {
    private static RecyclerView.Adapter adapter;
    private RecyclerView.LayoutManager layoutManager;
    private static RecyclerView recyclerView;
    private static ArrayList<DailyCauseModel> data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_reminder);

        recyclerView=(RecyclerView) findViewById(R.id.rv_reminder);
        recyclerView.setHasFixedSize(true);

        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());

        data = new ArrayList<DailyCauseModel>();
        for (int i = 0; i < ReminderData.CauseName.length; i++) {
            data.add(new DailyCauseModel(
                    ReminderData.CauseName[i],
                    ReminderData.SubHeading[i],
                    ReminderData.CauseDescription[i]
//                   ReminderData.MoreDetail[i]


            ));
        }

        adapter = new ReminderAdapter(data);
        recyclerView.setAdapter(adapter);
}
}
