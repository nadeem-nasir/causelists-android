package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 7/22/2018.
 */

public class CreateContact {
    @SerializedName("corporateDepartmentId")
    @Expose
    int corporateDepartmentId;

    @SerializedName("corporateClientId")
    @Expose
    int corporateClientId;

    @SerializedName("corporateDepartmentEmail")
    @Expose
    String corporateDepartmentEmail;

    @SerializedName("corporateDepartmentPhone")
    @Expose
    String corporateDepartmentPhone;


    public int getCorporateDepartmentId() {
        return corporateDepartmentId;
    }

    public void setCorporateDepartmentId(int corporateDepartmentId) {
        this.corporateDepartmentId = corporateDepartmentId;
    }

    public int getCorporateClientId() {
        return corporateClientId;
    }

    public void setCorporateClientId(int corporateClientId) {
        this.corporateClientId = corporateClientId;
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
}
