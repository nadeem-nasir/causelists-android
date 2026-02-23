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
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.Todo.UpdateTodo;
import com.causelist.pak.causelistapp.Modal.NewTodo;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/18/2018.
 */

public class ShowTodoListAdapter extends RecyclerView.Adapter<ShowTodoListAdapter.MyViewHolder> {

    APIService mApiService;
    SharedPreferences deletePrefsClerck;
    String Token;
    Context context;
    String sendTodoName, sendTodoDate, sendTodoID, sendTodoDesp;
    String mysendNBR;
    private ArrayList<NewTodo> myTodoName;

    public ShowTodoListAdapter(ArrayList<NewTodo> data, Context context) {
        this.myTodoName = data;
        this.context = context;
    }

    @Override
    public ShowTodoListAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                               int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.court_list_card_view, parent, false);


        ShowTodoListAdapter.MyViewHolder myViewHolder = new ShowTodoListAdapter.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final ShowTodoListAdapter.MyViewHolder holder, final int listPosition) {


        TextView textViewName = holder.txtTodoName;
        if (myTodoName.get(listPosition).getToDoListName() != null) {
            textViewName.setText(myTodoName.get(listPosition).getToDoListName());

        }
    }

    @Override
    public int getItemCount() {
        return myTodoName.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView txtTodoName;
        ImageButton mDeleteTodo;
        LinearLayout mHideTodo;
        ProgressBar mProgressBar;
        CardView mCardView;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.txtTodoName = (TextView) itemView.findViewById(R.id.tv_court_name);
            txtTodoName.setOnClickListener(this);
            this.mProgressBar = (ProgressBar) itemView.findViewById(R.id.bp_delete_todo);
            this.mDeleteTodo = (ImageButton) itemView.findViewById(R.id.ib_court_delete);
            mDeleteTodo.setOnClickListener(this);
            mCardView = (CardView) itemView.findViewById(R.id.cv_update_court);
            mCardView.setOnClickListener(this);


            mHideTodo = (LinearLayout) itemView.findViewById(R.id.ll_for_client);
            mHideTodo.setVisibility(View.GONE);


        }

        @Override
        public void onClick(final View v) {
            final int adbPosition = getAdapterPosition();
            int position = v.getId();


            switch (position) {

                case R.id.cv_update_court:

                    if (myTodoName.get(adbPosition).getToDoListName() != null) {
                        sendTodoName = myTodoName.get(adbPosition).getToDoListName();
                    }
                    if (myTodoName.get(adbPosition).getToDoListDescriptions() != null) {
                        sendTodoDesp = myTodoName.get(adbPosition).getToDoListDescriptions();
                    }
                    if (myTodoName.get(adbPosition).getToDoListId() != null) {
                        sendTodoID = myTodoName.get(adbPosition).getToDoListId();
                    }
                    if (myTodoName.get(adbPosition).getToDoListReminderDateTime() != null) {
                        sendTodoDate = myTodoName.get(adbPosition).getToDoListReminderDateTime().substring(0, 10);
                    }
//                    sendEmail = myclientName.get(adbPosition).getClientEmail().getEmailValue();
//                    sendPhoneNumber = myclientName.get(adbPosition).getClientPhone().getPhoneNumber();
//                    mysendNBR = myclientName.get(adbPosition).getClientPhone2().getPhoneNumber();
//                    sendDesp = myclientName.get(adbPosition).getClientDescriptions();
//                    sendAddress= myclientName.get(adbPosition).getClientAddress();

//
//
                    Intent gotoUpdateClient = new Intent(v.getContext(), UpdateTodo.class);
                    gotoUpdateClient.putExtra("TodoName", sendTodoName);
                    gotoUpdateClient.putExtra("TodoDesp", sendTodoDesp);
                    gotoUpdateClient.putExtra("TodoID", sendTodoID);
                    gotoUpdateClient.putExtra("TodoDate", sendTodoDate);
//                    gotoUpdateClient.putExtra("ClientASecondPhone", myclientName.get(adbPosition).getClientPhone2().getPhoneNumber());
//                    gotoUpdateClient.putExtra("ClientDesp", sendDesp);


                    v.getContext().startActivity(gotoUpdateClient);
//
//
////                    Toast.makeText(v.getContext(),"click ",Toast.LENGTH_LONG).show();
                    break;
//                    break;

                case R.id.ib_court_delete:
                    String myid = null;
                    if (myTodoName.get(adbPosition).getToDoListId() != null) {
                        myid = myTodoName.get(adbPosition).getToDoListId();
                    }
                    mApiService = RetrofitClient.getClient(context).create(APIService.class);
                    deletePrefsClerck = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
                    Token = deletePrefsClerck.getString("Token", null);
                    mProgressBar.setVisibility(View.VISIBLE);

                    Call<Void> mydeleteTodo = mApiService.deleteTodo(myid);
                    mydeleteTodo.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            mProgressBar.setVisibility(View.GONE);
                            if (response.code() == 404 || response.code() == 204) {

                                myTodoName.remove(adbPosition);
                                notifyItemRemoved(adbPosition);
                                notifyDataSetChanged();
                                Toast.makeText(v.getContext(), "Deleted successfully", Toast.LENGTH_SHORT).show();
                            } else {

                                Toast.makeText(v.getContext(), "Something went wrong", Toast.LENGTH_LONG).show();
                            }
                        }


                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            mProgressBar.setVisibility(View.GONE);
                            Toast.makeText(v.getContext(), "Check internert connection", Toast.LENGTH_LONG).show();
                        }
                    });


//                    Toast.makeText(v.getContext(), "clicked at " + adbPosition, Toast.LENGTH_LONG).show();
                    break;
            }

        }
    }
}