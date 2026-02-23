
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class DeviceId {


    @SerializedName("userDeviceRegistrationId")
    @Expose
    private String userDeviceRegistrationId;


    public String getUserDeviceRegistrationId() {
        return userDeviceRegistrationId;
    }

    public void setUserDeviceRegistrationId(String userDeviceRegistrationId) {
        this.userDeviceRegistrationId = userDeviceRegistrationId;
    }

}
