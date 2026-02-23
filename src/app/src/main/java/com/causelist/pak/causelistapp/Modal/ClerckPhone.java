package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by mubas on 1/17/2018.
 */

public class ClerckPhone {



    @Expose
    @SerializedName("phoneId")
    int phoneId;

    @Expose
    @SerializedName("phoneNumber")
    String phoneNumber;

    public int getPhoneId() {
        return phoneId;
    }

    public void setPhoneId(int phoneId) {
        this.phoneId = phoneId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}



