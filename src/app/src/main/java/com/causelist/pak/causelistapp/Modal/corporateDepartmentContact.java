package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 7/21/2018.
 */

public class corporateDepartmentContact {
    public int getCorporateDepartmentContactId() {
        return corporateDepartmentContactId;
    }

    public void setCorporateDepartmentContactId(int corporateDepartmentContactId) {
        this.corporateDepartmentContactId = corporateDepartmentContactId;
    }

    public int getCorporateDepartmentId() {
        return corporateDepartmentId;
    }

    public void setCorporateDepartmentId(int corporateDepartmentId) {
        this.corporateDepartmentId = corporateDepartmentId;
    }

    public String getCorporateDepartmentEmail() {
        return corporateDepartmentEmail;
    }

    public void setCorporateDepartmentEmail(String corporateDepartmentEmail) {
        this.corporateDepartmentEmail = corporateDepartmentEmail;
    }

    public String getCorporateDepartmentPhone() {
        return corporateDepartmentPhone;
    }

    public void setCorporateDepartmentPhone(String corporateDepartmentPhone) {
        this.corporateDepartmentPhone = corporateDepartmentPhone;
    }

    @SerializedName("corporateDepartmentContactId")
    @Expose
    int corporateDepartmentContactId;

    @SerializedName("corporateDepartmentId")
    @Expose
    int corporateDepartmentId;

    @SerializedName("corporateDepartmentEmail")
    @Expose
    String corporateDepartmentEmail;
    @SerializedName("corporateDepartmentPhone")
    @Expose
    String corporateDepartmentPhone;


}
