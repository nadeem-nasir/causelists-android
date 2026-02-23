package com.causelist.pak.causelistapp.Activity.ExtraStuff;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;

import com.causelist.pak.causelistapp.Adapter.TodoAdapter;
import com.causelist.pak.causelistapp.Modal.Todo;
import com.causelist.pak.causelistapp.TempDatForModel.TodoData;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 1/2/2018.
 */

public class TodoActivity extends AppCompatActivity {
    private static RecyclerView.Adapter adapter;
    private RecyclerView.LayoutManager layoutManager;
    private static RecyclerView recyclerView;
    private static ArrayList<Todo> data;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_todo_list);


        recyclerView = (RecyclerView) findViewById(R.id.todo_recycler_view);
        recyclerView.setHasFixedSize(true);

        layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setItemAnimator(new DefaultItemAnimator());

        data = new ArrayList<Todo>();
        for (int i = 0; i < TodoData.todoName.length; i++) {
            data.add(new Todo(
                    TodoData.todoName[i],
                    TodoData.todoDesp[i],
                    TodoData.todoDate[i]

            ));
        }

        adapter = new TodoAdapter(data);
        recyclerView.setAdapter(adapter);




    }
}