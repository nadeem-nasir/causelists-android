package com.causelist.pak.causelistapp.Activity.LoginStuff;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 10/13/2018.
 */

public class AdminModel {

    @SerializedName("numberOfMonth")
    @Expose
    int NumberOfMonth ;
    @SerializedName("emailOrPhone")
    @Expose
    String EmailOrPhone;

    public int getNumberOfMonth() {
        return NumberOfMonth;
    }

    public void setNumberOfMonth(int numberOfMonth) {
        NumberOfMonth = numberOfMonth;
    }

    public String getEmailOrPhone() {
        return EmailOrPhone;
    }

    public void setEmailOrPhone(String emailOrPhone) {
        EmailOrPhone = emailOrPhone;
    }


}
