package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by mubas on 12/28/2017.

 refresh
 28e
 access
 k6w


 cPZyXRnQ

 U0IGQaj5bk


 */

public class data {

    @SerializedName("access_token")
    @Expose
    String access_token;

    @SerializedName("expires_in")
    @Expose
    String expires_in;
    @SerializedName("tokey_type")
    @Expose
    String tokey_type;

    @SerializedName("refresh_token")
    @Expose
    String refresh_token;

    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String access_token) {
        this.access_token = access_token;
    }

    public String getExpires_in() {
        return expires_in;
    }

    public void setExpires_in(String expires_in) {
        this.expires_in = expires_in;
    }

    public String getTokey_type() {
        return tokey_type;
    }

    public void setTokey_type(String tokey_type) {
        this.tokey_type = tokey_type;
    }

    public String getRefresh_token() {
        return refresh_token;
    }

    public void setRefresh_token(String refresh_token) {
        this.refresh_token = refresh_token;
    }
}
