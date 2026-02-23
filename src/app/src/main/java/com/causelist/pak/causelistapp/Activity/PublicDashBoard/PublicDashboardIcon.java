package com.causelist.pak.causelistapp.Activity.PublicDashBoard;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;

import com.causelist.pak.causelistapp.Activity.LoginStuff.LoginActivity;
import com.causelist.pak.causelistapp.Activity.LoginStuff.SignupActivity;
import com.causelist.pak.causelistapp.Adapter.PublicDashboardAdb;
import com.causelist.pak.causelistapp.R;

/**
 * Created by Mubashir a on 3/19/2018.
 */

public class PublicDashboardIcon extends AppCompatActivity implements PublicDashboardAdb.ItemClickListener {

    int[] personImages =
            {
                    R.mipmap.login,
                    R.mipmap.signup,
                    R.mipmap.search_cases,
//                    R.drawable.question_icon,
//                    R.drawable.information_icon,
                    R.mipmap.contact_us
//                    R.drawable.public_dashboard,
//                    R.drawable.public_dashboard,
//                    R.drawable.public_dashboard


            };
    String[] Text = {
            "Seach Case",
            "LoginRetrofit", "Register", "FAQ", "Contact us", "Feedback", "Refer to friend", "About us ", "Purchase"


    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
//        getSupportActionBar().hide();
        setContentView(R.layout.activity_public_dashbord);


        RecyclerView loginIcon = (RecyclerView) findViewById(R.id.rv_after_login);

//        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rvNumbers);
        int numberOfColumns = 2;
        loginIcon.setLayoutManager(new GridLayoutManager(this, numberOfColumns));
        PublicDashboardAdb adapter = new PublicDashboardAdb(this, personImages);
        adapter.setClickListener(this);
        loginIcon.setAdapter(adapter);
    }


    @Override
    public void onItemClick(View view, int position) {
        switch (position + 1) {


            case 1:
                Intent gotoLogin = new Intent(PublicDashboardIcon.this, LoginActivity.class);
                startActivity(gotoLogin);
                finish();
                break;
            case 2:
                Intent gotoSignUp = new Intent(PublicDashboardIcon.this, SignupActivity.class);
                startActivity(gotoSignUp);
                finish();
                break;
            case 3:
                Intent gotomyCases = new Intent(getApplicationContext(), PublicSearch.class);
                startActivity(gotomyCases);
                break;

//            case 4:
//                Intent gotoCorporateClients = new Intent(getApplicationContext(), AddDepartment.class);
//                startActivity(gotoCorporateClients);
//                break;
//            case 5:
//                Intent gotoPrivateClients = new Intent(getApplicationContext(), PrivateClient.class);
//                startActivity(gotoPrivateClients);
//                break;
            case 4:
                Intent gotoContacus = new Intent(getApplicationContext(), ContactUs.class);
                startActivity(gotoContacus);
                break;
        }
    }
}