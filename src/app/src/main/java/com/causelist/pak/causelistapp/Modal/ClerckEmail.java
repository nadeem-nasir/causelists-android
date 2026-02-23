package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by mubas on 1/17/2018.
 */

public class ClerckEmail {
    @SerializedName("emailId")
    @Expose

    int emailId;

    @SerializedName("emailValue")
    @Expose

    String emailValue;

    public int getEmailId() {
        return emailId;
    }

    public void setEmailId(int emailId) {
        this.emailId = emailId;
    }

    public String getEmailValue() {
        return emailValue;
    }

    public void setEmailValue(String emailValue) {
        this.emailValue = emailValue;
    }
}
