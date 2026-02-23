package com.causelist.pak.causelistapp.Activity.Todo;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.City.AddNewCityActivity;
import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Adapter.ShowTodoListAdapter;
import com.causelist.pak.causelistapp.Modal.NewTodo;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;
import java.util.Arrays;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/19/2018.
 */

public class ShowTodoList extends AppCompatActivity implements TextView.OnClickListener {
    APIService mApiService;
    ImageButton mGotoAddTodo;
    ProgressBar mPbTodo;
    LinearLayoutManager manager = new LinearLayoutManager(this);
    private RecyclerView.Adapter adapter;
    private RecyclerView mTodoList;
    private ArrayList<NewTodo> data = new ArrayList<>();
    TextView mMyTodoText;
    Intent intent;
    ImageButton mHome, mBack;

    //    scrolling
    private boolean isScrolling = false;
    int currentItems, totalItems, scrolledOutItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.city_list_name);
        initializeTodo();
        makeTodoRequest();

    }

    //refernce from xml to java
    public void initializeTodo() {
        mTodoList = (RecyclerView) findViewById(R.id.rv_city_list);
        mTodoList.setLayoutManager(manager);
        mTodoList.setItemAnimator(new DefaultItemAnimator());


        mMyTodoText = (TextView) findViewById(R.id.test_purpose);
        mMyTodoText.setText("My Todo");
        mPbTodo = (ProgressBar) findViewById(R.id.bp_city_show);
        mGotoAddTodo = (ImageButton) findViewById(R.id.ib_add_new_city);
        mGotoAddTodo.setOnClickListener(this);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setVisibility(View.GONE);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ib_add_new_city:
                Intent gotoCreateTodo = new Intent(ShowTodoList.this, CreateTodo.class);
                startActivity(gotoCreateTodo);
                break;
            case R.id.ib_go_back:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
        }
    }

    //name of all todo and showing them on rv
    public void makeTodoRequest() {
        mPbTodo.setVisibility(View.VISIBLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<NewTodo[]> listOfClients = mApiService.todoList();
        listOfClients.enqueue(new Callback<NewTodo[]>() {
            @Override
            public void onResponse(Call<NewTodo[]> call, Response<NewTodo[]> response) {
                mPbTodo.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if (response.code() == 200 && response.body() != null && response.isSuccessful()) {
                    data.addAll(Arrays.asList(response.body()));
                    adapter = new ShowTodoListAdapter(data, getApplicationContext());
                    mTodoList.setAdapter(adapter);
                    adapter.notifyDataSetChanged();
                    if (data.size() == 0) {
                        Toasts.noRecords(ShowTodoList.this);
                    }
                } else {
                    switch (response.code()){

                        case 404:
                            Toasts.notFound(ShowTodoList.this);
                            break;
                        case 500:
                            Toasts.serverError(ShowTodoList.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(ShowTodoList.this);
                            break;
                        default:
                            Toasts.defaultError(ShowTodoList.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<NewTodo[]> call, Throwable t) {
                mPbTodo.setVisibility(View.GONE);
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                Toasts.failureToast(ShowTodoList.this);

            }
        });


    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            data.clear();
            makeTodoRequest();

        }

    }


}