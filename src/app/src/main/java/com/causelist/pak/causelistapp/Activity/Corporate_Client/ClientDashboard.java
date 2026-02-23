package com.causelist.pak.causelistapp.Activity.Corporate_Client;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.causelist.pak.causelistapp.Activity.LoginStuff.LoginActivity;
import com.causelist.pak.causelistapp.Adapter.CLientIconAdapter;
import com.causelist.pak.causelistapp.R;

/**
 * Created by Mubashir a on 7/20/2018.
 */

public class ClientDashboard extends AppCompatActivity implements CLientIconAdapter.ItemClickListener {

    String[] personImages = {"Add new department ", "List of department", "Logout"};
    ImageButton mGoBack, mHome;
    public static final String MyPREFERENCES = "MyPrefs";
    public static SharedPreferences sharedPreferences = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_icon);
        mGoBack = (ImageButton) findViewById(R.id.ib_go_back);
        mHome = (ImageButton) findViewById(R.id.ib_go_home);
        mGoBack.setVisibility(View.GONE);
        mHome.setVisibility(View.GONE);
        sharedPreferences = getSharedPreferences(MyPREFERENCES, MODE_PRIVATE);
        TextView headerText = (TextView) findViewById(R.id.update_text);
        headerText.setText("Corporate client");
        RecyclerView loginIcon = (RecyclerView) findViewById(R.id.rv_dashboard);
        int numberOfColumns = 2;
        loginIcon.setLayoutManager(new GridLayoutManager(this, numberOfColumns));
        CLientIconAdapter adapter = new CLientIconAdapter(this, personImages);
        adapter.setClickListener(this);
        loginIcon.setAdapter(adapter);
    }

    @Override
    public void onItemClick(View view, int position) {
        switch (position + 1) {
            case 1:
                Intent gotoAddDept = new Intent(ClientDashboard.this, AddDepartment.class);
                startActivity(gotoAddDept);
                break;
            case 2:

                Intent gotoListDept = new Intent(ClientDashboard.this, DeptNames.class);
                startActivity(gotoListDept);
                break;

            case 3:
                Intent gotoLogout = new Intent(ClientDashboard.this, LoginActivity.class)
                        .setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                SharedPreferences.Editor checkCorporate = sharedPreferences.edit();
                checkCorporate.putBoolean("hasLogin", false);
                checkCorporate.putBoolean("IsLawyer", false);
                checkCorporate.putBoolean("isCorporateClient", false);
                checkCorporate.apply();

                finish();
                gotoLogout.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                gotoLogout.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(gotoLogout);
                break;

        }


    }
}
