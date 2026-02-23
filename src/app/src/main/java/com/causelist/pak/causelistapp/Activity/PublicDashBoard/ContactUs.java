package com.causelist.pak.causelistapp.Activity.PublicDashBoard;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

import com.causelist.pak.causelistapp.R;

/**
 * Created by Mubashir a on 6/6/2018.
 */

public class ContactUs extends AppCompatActivity implements View.OnClickListener {

    TextView mPhoneNumber, mPhone2, mEmail1, mEmail2;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);

        mPhoneNumber = (TextView) findViewById(R.id.et_phone_number);
        mPhoneNumber.setOnClickListener(this);
        mPhone2 = (TextView) findViewById(R.id.et_phone_number2);
        mPhone2.setOnClickListener(this);
        mEmail1 = (TextView) findViewById(R.id.et_phone_number3);
        mEmail1.setOnClickListener(this);
        mEmail2 = (TextView) findViewById(R.id.et_email2);
        mEmail2.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_phone_number:


                Intent intent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + "03125290834"));
                if (ContextCompat.checkSelfPermission(ContactUs.this,
                        Manifest.permission.CALL_PHONE)
                        != PackageManager.PERMISSION_GRANTED) {

                    ActivityCompat.requestPermissions(ContactUs.this,
                            new String[]{Manifest.permission.CALL_PHONE},
                            1);
                } else {
                    //You already have permission
                    try {
                        startActivity(intent);
                    } catch (SecurityException e) {
                        e.printStackTrace();
                    }

                }

                break;
            case R.id.et_phone_number2:


                Intent intent2 = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + "03406288903"));
                if (ContextCompat.checkSelfPermission(ContactUs.this,
                        Manifest.permission.CALL_PHONE)
                        != PackageManager.PERMISSION_GRANTED) {

                    ActivityCompat.requestPermissions(ContactUs.this,
                            new String[]{Manifest.permission.CALL_PHONE},
                            1);
                } else {
                    //You already have permission
                    try {
                        startActivity(intent2);
                    } catch (SecurityException e) {
                        e.printStackTrace();
                    }

                }

                break;
            case R.id.et_phone_number3:
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.fromParts(
                        "mailto", "support@causelist.info", null));
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Subject");
                emailIntent.putExtra(Intent.EXTRA_TEXT, "Body");
                startActivity(Intent.createChooser(emailIntent, "Send email..."));
                break;
            case R.id.et_email2:
                Intent emailIntent2 = new Intent(Intent.ACTION_SENDTO, Uri.fromParts(
                        "mailto", "farhan@causelist.info", null));
                emailIntent2.putExtra(Intent.EXTRA_SUBJECT, "Subject");
                emailIntent2.putExtra(Intent.EXTRA_TEXT, "Body");
                startActivity(Intent.createChooser(emailIntent2, "Send email..."));
                break;

        }


    }
}