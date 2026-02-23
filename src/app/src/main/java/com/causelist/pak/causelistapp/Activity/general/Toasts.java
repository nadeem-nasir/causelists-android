package com.causelist.pak.causelistapp.Activity.general;

import android.content.Context;


/**
 * Created by Mubashir a on 7/29/2018.
 */

public class Toasts {

    int code;

    public static void toast(Context context, String message) {
        if (context != null && message != null) {
            android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show();
        }
    }

    public static void successToast(Context context) {
        if (context != null) {
            android.widget.Toast.makeText(context, "Created", android.widget.Toast.LENGTH_LONG).show();
        }
    }

    public static void notCreated(Context context) {
        if (context!=null) {
            android.widget.Toast.makeText(context, "Not created", android.widget.Toast.LENGTH_LONG).show();
        }
    }

    public static void updateToast(Context context) {
        if (context != null) {
            android.widget.Toast.makeText(context, "Updated", android.widget.Toast.LENGTH_LONG).show();
        }
    }

    public static void notFound(Context context) {
        if (context!=null) {
        android.widget.Toast.makeText(context, "No record found", android.widget.Toast.LENGTH_LONG).show();

    }}

    public static void deleteToast(Context context) {
        if (context != null) {
            android.widget.Toast.makeText(context, "Deleted", android.widget.Toast.LENGTH_LONG).show();
        }
    }
    public static void failureToast(Context context) {
        if (context != null) {
            android.widget.Toast.makeText(context, "Check internet connection", android.widget.Toast.LENGTH_LONG).show();

        }
    }

    public static void noRecords(Context context) {
        if (context!=null) {
        android.widget.Toast.makeText(context, "No more record found", android.widget.Toast.LENGTH_LONG).show();

    }}


    public static void unAuthorized(Context context) {
        if (context!=null) {
        android.widget.Toast.makeText(context, "Please login again", android.widget.Toast.LENGTH_LONG).show();

    }}

    public static void serverError(Context context) {
        if (context != null) {
            android.widget.Toast.makeText(context, "Internal server error ", android.widget.Toast.LENGTH_LONG).show();

        }
    }
    public static void defaultError(Context context) {
        android.widget.Toast.makeText(context, "Unknown error", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void uniqueEmail(Context context) {
        android.widget.Toast.makeText(context, "Use unique email or phone number", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void caseStatus(Context context) {
        android.widget.Toast.makeText(context, "Case status has been sent", android.widget.Toast.LENGTH_LONG).show();

    }

    public static void statusFailure(Context context) {
        android.widget.Toast.makeText(context, "Case status has not sent", android.widget.Toast.LENGTH_LONG).show();

    }


}
