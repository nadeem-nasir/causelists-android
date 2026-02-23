package com.causelist.pak.causelistapp.Activity.Todo;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.City.AddNewCityActivity;
import com.causelist.pak.causelistapp.Activity.LoginStuff.MainDashboardIcon;
import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.NewTodo;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/19/2018.
 */

public class CreateTodo extends AppCompatActivity implements View.OnClickListener {

    APIService mApiService;
    SharedPreferences createTodopref;
    String Token, myfail, mycreate;
    String todoName, todoDesp, todoDate;

    EditText mTodoName, mTodoDesp, mTodoDate;
    Button mBtnSaveTodo;
    ProgressBar mLoadingTodo;

    Intent intent;
    ImageButton mHome, mBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_todo);
        createTodopref = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        Token = createTodopref.getString("Token", null);
        myfail = this.getResources().getString(R.string.failed_msg);
        mycreate = this.getResources().getString(R.string.create_msg);
        initlizeTodo();

    }

    //reference from xml to java
    public void initlizeTodo() {
        mTodoName = (EditText) findViewById(R.id.et_todo_name);
        mTodoName.setOnClickListener(this);
        mTodoDesp = (EditText) findViewById(R.id.et_todo_desp);
        mTodoDesp.setOnClickListener(this);
        mTodoDate = (EditText) findViewById(R.id.et_todo_date);
        mTodoDate.setOnClickListener(this);
        mBtnSaveTodo = (Button) findViewById(R.id.btn_todo_save);
        mBtnSaveTodo.setOnClickListener(this);
        mLoadingTodo = (ProgressBar) findViewById(R.id.bp_todo_show);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
    }

    //null values on views
    public void reset() {
        mTodoDate.setText("");
        mTodoName.setText("");
        mTodoDesp.setText("");
    }

    //getting text from views and validate them
    public void validation() {
        todoName = mTodoName.getText().toString().trim();
        todoDesp = mTodoDesp.getText().toString().trim();
        todoDate = mTodoDate.getText().toString().trim();
        if (mTodoName.length() == 0) {
            mLoadingTodo.setVisibility(View.GONE);
            mTodoName.setError("Required");
            mTodoName.requestFocus();

        }
//        else if (mTodoDesp.length() == 0) {
//            mLoadingTodo.setVisibility(View.GONE);
//            mTodoDesp.setError("Required");
//            mTodoDesp.requestFocus();
//
//        } else if (mTodoDate.length() == 0) {
//            mLoadingTodo.setVisibility(View.GONE);
//            mTodoDate.setError("Required");
//            mTodoDate.requestFocus();
//
//        }
        else {
            makeTodoRequest();
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.et_todo_name:
                mTodoName.setFocusableInTouchMode(true);
                break;
            case R.id.et_todo_desp:
                mTodoDesp.setFocusableInTouchMode(true);
                break;
            case R.id.et_todo_date:
                //date
                final java.util.Calendar calendar1 = java.util.Calendar.getInstance();
                int yy1 = calendar1.get(java.util.Calendar.YEAR);
                int mm1 = calendar1.get(java.util.Calendar.MONTH);
                int dd1 = calendar1.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker1 = new DatePickerDialog(CreateTodo.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mTodoDate.setText(date);
                        // tfDate.setText(date);
                    }
                }, yy1, mm1, dd1);
                datePicker1.show();
                mTodoDate.setFocusableInTouchMode(false);
                break;
            case R.id.btn_todo_save:
                validation();
                break;

            case R.id.ib_go_back:
                intent = new Intent(this, ShowTodoList.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;
            case R.id.ib_go_home:
                intent = new Intent(this, MainDashboardIcon.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                break;


        }
    }

    //creating new todo
    public void makeTodoRequest() {
        NewTodo myTodo = new NewTodo();
        myTodo.setToDoListId("0");
        myTodo.setToDoListName(todoName);
        myTodo.setToDoListReminderDateTime(todoDate);
        myTodo.setToDoListDescriptions(todoDesp);
        mLoadingTodo.setVisibility(View.VISIBLE);
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        Call<NewTodo> myCreateTodo = mApiService.createTodo(myTodo);
        myCreateTodo.enqueue(new Callback<NewTodo>() {
            @Override
            public void onResponse(Call<NewTodo> call, Response<NewTodo> response) {
                mLoadingTodo.setVisibility(View.GONE);
                if (response.code() == 201 && response.body() != null && response.isSuccessful()) {
                    reset();
                    Toasts.successToast(CreateTodo.this);
                }
                else{
                    switch (response.code()){

                        case 404:
                            Toasts.notFound(CreateTodo.this);
                            break;
                        case 500:
                            Toasts.serverError(CreateTodo.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(CreateTodo.this);
                            break;
                        default:
                            Toasts.defaultError(CreateTodo.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<NewTodo> call, Throwable t) {
                mLoadingTodo.setVisibility(View.GONE);
               Toasts.failureToast(CreateTodo.this);
            }
        });


    }
}
