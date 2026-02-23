package com.causelist.pak.causelistapp.Activity.myCases;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.R;

/**
 * Created by Mubashir a on 5/30/2018.
 */

public class Sms extends AppCompatActivity implements View.OnClickListener {
    TextView mClientName;
    EditText mSmsBody, mPhoneNumber;
    ImageButton mSendMessage;
    String CompleteSms, getClientName, ClientPhoneNumber, ClientCaseNextDate, ClientCaseName, ClientCaseProceding;
    private static final int MY_PERMISSIONS_REQUEST_SEND_SMS = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sms);
        //data from showtodayAdb and sms to client
        getClientName = getIntent().getExtras().getString("clientName");
        ClientPhoneNumber = getIntent().getExtras().getString("clientPhoneNumber");
        ClientCaseNextDate = getIntent().getExtras().getString("caseNextDate");
        ClientCaseName = getIntent().getExtras().getString("clientCaseName");
        ClientCaseProceding = getIntent().getExtras().getString("clientCaseProceding");

        initSms();
        settingText();
    }

    //setting text on views coming from showtodayadb class
    public void settingText() {
        if (getClientName != null) {
            mClientName.setText(getClientName);
//            mSmsBody.setText(getClientName + " , ");
        }
        if (ClientPhoneNumber != null) {
            mPhoneNumber.setText(ClientPhoneNumber);
        }
        if (ClientCaseName != null) {
//            mSmsBody.setText(ClientCaseName + " , ");
        }
        if (ClientCaseNextDate != null) {
//            mSmsBody.setText(ClientCaseNextDate + " , ");
        }
        if (ClientCaseProceding != null) {
//            mSmsBody.setText(ClientCaseProceding);
        }
//        CompleteSms=getClientName +" , "+ClientCaseName+" , "+ClientCaseNextDate+" , "+ClientCaseProceding;
        mSmsBody.setText(getClientName + " , " + ClientCaseName + " , " + ClientCaseNextDate + " , " + ClientCaseProceding);

    }

    //referecing from xml to java
    public void initSms() {
        mClientName = (TextView) findViewById(R.id.tv_sms_client_name);
        mSmsBody = (EditText) findViewById(R.id.et_message_body);
        mPhoneNumber = (EditText) findViewById(R.id.et_message_phone_number);
        mPhoneNumber.setOnClickListener(this);
        mSmsBody.setOnClickListener(this);
        mSendMessage = (ImageButton) findViewById(R.id.ib_send_message);
        mSendMessage.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int position = v.getId();
        switch (position) {
            case R.id.et_message_body:
                mSmsBody.setFocusableInTouchMode(true);
                break;
            case R.id.et_message_phone_number:
                mPhoneNumber.setFocusableInTouchMode(true);
                break;
            case R.id.ib_send_message:
                SendSmsMessage();
                Toast.makeText(getApplicationContext(), "Click", Toast.LENGTH_LONG).show();
                break;

        }
    }

    private void SendSmsMessage() {
        CompleteSms=mSmsBody.getText().toString();
        Log.i("Send SMS", "");
        Intent smsIntent = new Intent(Intent.ACTION_VIEW);

        smsIntent.setData(Uri.parse("smsto:"));
        smsIntent.setType("vnd.android-dir/mms-sms");
        smsIntent.putExtra("address"  , new String ("03341655076"));
        smsIntent.putExtra("sms_body"  ,  CompleteSms);

        try {
            startActivity(smsIntent);
            finish();
            Log.i("Finished sending SMS...", "");
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(Sms.this,
                    "SMS faild, please try again later.", Toast.LENGTH_SHORT).show();
        }
    }

    }

//    public void SendSmsMessage() {
//        CompleteSms = mSmsBody.getText().toString();
//        if (ContextCompat.checkSelfPermission(this,
//                Manifest.permission.SEND_SMS)
//                != PackageManager.PERMISSION_GRANTED) {
//            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
//                    Manifest.permission.SEND_SMS)) {
//            } else {
//                ActivityCompat.requestPermissions(this,
//                        new String[]{Manifest.permission.SEND_SMS},
//                        MY_PERMISSIONS_REQUEST_SEND_SMS);
//            }
//        }
//    }
//
//    @Override
//    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
//        switch (requestCode) {
//            case MY_PERMISSIONS_REQUEST_SEND_SMS: {
//                if (grantResults.length > 0
//                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    SmsManager smsManager = SmsManager.getDefault();
//                    smsManager.sendTextMessage("03341655076", null, CompleteSms, null, null);
//                    Toast.makeText(getApplicationContext(), "SMS sent.",
//                            Toast.LENGTH_LONG).show();
//                    mSmsBody.setText("");
//                } else {
//                    Toast.makeText(getApplicationContext(),
//                            "SMS faild, please try again.", Toast.LENGTH_LONG).show();
//                    return;
//                }
//            }
//
//
//        }
//    }
//}
