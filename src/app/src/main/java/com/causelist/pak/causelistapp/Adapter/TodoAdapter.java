package com.causelist.pak.causelistapp.Adapter;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Modal.Todo;
import com.causelist.pak.causelistapp.R;

import java.util.ArrayList;

/**
 * Created by mubas on 1/2/2018.
 */

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.MyViewHolder> {

    private ArrayList<Todo> todo;



    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView textViewtodoName;
        TextView textViewtodoDesp;
        TextView textViewtodoDate;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.textViewtodoName = (TextView) itemView.findViewById(R.id.tv_todo_status);
            this.textViewtodoDesp = (TextView) itemView.findViewById(R.id.tv_todo_desp);
            this.textViewtodoDate = (TextView) itemView.findViewById(R.id.tv_todo_date);
        }
    }

    public TodoAdapter(ArrayList<Todo> data) {
        this.todo = data;
    }

    @Override
    public TodoAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                       int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_todo_card_view, parent, false);


        TodoAdapter.MyViewHolder myViewHolder = new TodoAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final TodoAdapter.MyViewHolder holder, final int listPosition) {


        TextView textViewName = holder.textViewtodoName;
        TextView textViewCity = holder.textViewtodoDesp;
        TextView textViewDate = holder.textViewtodoDate;

        textViewName.setText(todo.get(listPosition).getTodoName());
        textViewCity.setText(todo.get(listPosition).getTodoDesp());
        textViewDate.setText(todo.get(listPosition).getTodoDate());

    }

    @Override
    public int getItemCount() {
        return todo.size();
    }
}


