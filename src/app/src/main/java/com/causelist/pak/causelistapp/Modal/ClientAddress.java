package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by mubas on 1/19/2018.
 */

public class ClientAddress {

    @Expose
    @SerializedName("addressId")
    int addressId;

    @Expose
    @SerializedName("addressCompleteDetail")
    String addressCompleteDetail;

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public String getAddressCompleteDetail() {
        return addressCompleteDetail;
    }

    public void setAddressCompleteDetail(String addressCompleteDetail) {
        this.addressCompleteDetail = addressCompleteDetail;
    }
}
