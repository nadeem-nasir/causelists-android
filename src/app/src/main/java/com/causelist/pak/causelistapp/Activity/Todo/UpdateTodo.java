package com.causelist.pak.causelistapp.Activity.Todo;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.TextInputLayout;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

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
 * Created by mubas on 1/20/2018.
 */

public class UpdateTodo extends AppCompatActivity implements View.OnClickListener {

    APIService mApiService;
    String UpdatetodoName, updatetodoDate;
    EditText mUpdateTodoName, mUpdateTodoDesp, mUpdateTodoDate;
    Button mBtnUpdateTodo;
    ProgressBar mUpdateTodo;
    TextView mUpdatedText;
    String incomingId, incomindName, incomingDesp, incomingDate, myfail, mycreate;
    Intent intent;
    ImageButton mHome, mBack;
    TextInputLayout mHideDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_todo);
        myfail = this.getResources().getString(R.string.failed_msg);
        mycreate = this.getResources().getString(R.string.create_msg);
        initUpdate();
        IncomingValues();
        settingValuesOnView();
    }

    //getting text from views and validating
    public void validation() {
        UpdatetodoName = mUpdateTodoName.getText().toString().trim();
        updatetodoDate = mUpdateTodoDate.getText().toString().trim();
        if (mUpdateTodoName.length() == 0) {
            mUpdateTodo.setVisibility(View.GONE);
            mUpdateTodoName.setError("Required");
            mUpdateTodoName.requestFocus();
        } else if (mUpdateTodoName.length() == 0) {
            mUpdateTodo.setVisibility(View.GONE);
            mUpdateTodoDate.setError("Required");
            mUpdateTodoDate.requestFocus();
        } else {
            makeUpdateTodo();
        }

    }


    public void reset() {
        mUpdateTodoName.setText("");
        mUpdateTodoDate.setText("");
    }


    //setting values on views coming from its adapter
    public void IncomingValues() {
        incomingId = getIntent().getStringExtra("TodoID");
        incomindName = getIntent().getStringExtra("TodoName");
        incomingDate = getIntent().getStringExtra("TodoDate");
        incomingDesp = getIntent().getStringExtra("TodoDesp");
    }

    public void settingValuesOnView() {
        if (incomindName != null) {
            mUpdateTodoName.setText(incomindName);
        }
        if (incomingDate != null) {
            mUpdateTodoDate.setText(incomingDate);
        }
    }

    //refernce from xml to java
    public void initUpdate() {
        mUpdateTodoName = (EditText) findViewById(R.id.et_todo_name);
        mUpdateTodoName.setOnClickListener(this);
        mUpdatedText = (TextView) findViewById(R.id.my_text);
        mUpdatedText.setText("Update Todo");
        mUpdateTodoDesp = (EditText) findViewById(R.id.et_todo_desp);
        mUpdateTodoDesp.setOnClickListener(this);
        mUpdateTodoDesp.setVisibility(View.GONE);
        mUpdateTodoDate = (EditText) findViewById(R.id.et_todo_date);
        mUpdateTodoDate.setOnClickListener(this);
        mBtnUpdateTodo = (Button) findViewById(R.id.btn_todo_save);
        mBtnUpdateTodo.setText("Update todo");
        mBtnUpdateTodo.setOnClickListener(this);
        mUpdateTodo = (ProgressBar) findViewById(R.id.bp_todo_show);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mHome.setOnClickListener(this);
        mBack = (ImageButton) findViewById(R.id.ib_go_back);
        mBack.setOnClickListener(this);
        mBack.setVisibility(View.VISIBLE);
        mHideDate = (TextInputLayout) findViewById(R.id.ti_todo_desp);
        mHideDate.setVisibility(View.GONE);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.et_todo_name:
                mUpdateTodoName.setFocusableInTouchMode(true);
                break;
            case R.id.et_todo_date:
                final java.util.Calendar calendar2 = java.util.Calendar.getInstance();
                int yy2 = calendar2.get(java.util.Calendar.YEAR);
                int mm2 = calendar2.get(java.util.Calendar.MONTH);
                int dd2 = calendar2.get(java.util.Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker2 = new DatePickerDialog(UpdateTodo.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = String.valueOf(year) + "-" + String.valueOf(monthOfYear + 1)
                                + "-" + String.valueOf(dayOfMonth);
                        mUpdateTodoDate.setText(date);
                        // tfDate.setText(date);
                    }
                }, yy2, mm2, dd2);
                datePicker2.show();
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

    //updating the existing todo
    public void makeUpdateTodo() {
        mApiService = RetrofitClient.getClient(this).create(APIService.class);
        NewTodo myNewUpdateTodo = new NewTodo();
        myNewUpdateTodo.setToDoListId(incomingId);
        myNewUpdateTodo.setToDoListName(UpdatetodoName);
        myNewUpdateTodo.setToDoListReminderDateTime(updatetodoDate);
        myNewUpdateTodo.setToDoListDescriptions(incomingDesp);
        mUpdateTodo.setVisibility(View.VISIBLE);
        Call<Void> myUpdatedTodo = mApiService.updateTodo(myNewUpdateTodo);
        myUpdatedTodo.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                mUpdateTodo.setVisibility(View.GONE);
                if (response.code() == 200) {
                    reset();
                    Toasts.successToast(UpdateTodo.this);
//                    Log.e("update todo", "update is" + response.body());

                } else {
                    switch (response.code()) {

                        case 404:
                            Toasts.notFound(UpdateTodo.this);
                            break;
                        case 500:
                            Toasts.serverError(UpdateTodo.this);
                            break;
                        case 401:
                            Toasts.unAuthorized(UpdateTodo.this);
                            break;
                        default:
                            Toasts.defaultError(UpdateTodo.this);
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                mUpdateTodo.setVisibility(View.GONE);
//                Log.e("update", "update is" + t.toString());
                Toasts.failureToast(UpdateTodo.this);

            }
        });

    }

}