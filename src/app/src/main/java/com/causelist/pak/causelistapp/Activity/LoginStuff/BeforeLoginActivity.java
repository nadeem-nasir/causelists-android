package com.causelist.pak.causelistapp.Activity.LoginStuff;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Adapter.BeforeLoginAdapter;
import com.causelist.pak.causelistapp.R;

/**
 * Created by mubas on 12/2/2017.
 */

public class BeforeLoginActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    int[]personImages =
            {R.drawable.search_icon_medium,
            R.drawable.logout,
            R.drawable.faq_medium,
            R.drawable.my_profile_medium,

//            R.drawable.add_hearing,
//            R.drawable.clients,
//            R.drawable.news,
//            R.drawable.update_cause,
//            R.drawable.dalete_cause,
//            R.drawable.remainder,
//            R.drawable.cause_history,
//            R.drawable.lawyers_setting,
//            R.drawable.message_to_client,
//            R.drawable.todo_list,
//            R.drawable.logout
};



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_before_login);
        GridView gridView = (GridView) findViewById(R.id.gv_before_login);
        BeforeLoginAdapter beforeLoginAdapter =new BeforeLoginAdapter(BeforeLoginActivity.this,personImages);
        gridView.setAdapter(beforeLoginAdapter);
//        gridView.setOnItemSelectedListener(this);
//        gridView.setAdapter(new ImageAdapter(this));

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            public void onItemClick(AdapterView<?> parent,
                                    View v, int position, long id)
            {
                switch (position+1){
                    case 1:
                        Toast.makeText(getApplicationContext(),"Search Layout display there",Toast.LENGTH_LONG).show();
                        break;
                    case 2:
                        Intent goToLoginIntent=new Intent(getApplicationContext(),LoginActivity.class);
                        startActivity(goToLoginIntent);
                        break;
                        case 3:
                            Toast.makeText(getApplicationContext(),"FAQ Layout display there",Toast.LENGTH_LONG).show();
                            break;
                    case 4:
                        Toast.makeText(getApplicationContext(),"My Profile Layout display there",Toast.LENGTH_LONG).show();
                        break;
                }

            }
        });

    }
}
