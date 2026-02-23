package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by mubas on 1/19/2018.
 */

public class ClientPhone {
    @Expose
    @SerializedName("phoneId")
    int phoneId;
    @Expose
    @SerializedName("phoneNumber")
    String phoneNumber;
    @Expose
    @SerializedName("phoneTypeId")
    String phoneTypeId;

    public String getPhoneTypeId() {
        return phoneTypeId;
    }

    public void setPhoneTypeId(String phoneTypeId) {
        this.phoneTypeId = phoneTypeId;
    }

    public int getPhoneId() {
        return phoneId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }


    public void setPhoneId(int phoneId) {
        this.phoneId = phoneId;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
