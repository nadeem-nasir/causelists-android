package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 7/21/2018.
 */

public class AddCorporateClient {


    @SerializedName("corporateDepartmentId")
    @Expose
    int corporateDepartmentId;

    @SerializedName("corporateClientId")
    @Expose
    int corporateClientId;

    @SerializedName("corporateDepartmentName")
    @Expose
    String corporateDepartmentName;

    @SerializedName("corporateDepartmentDescription")
    @Expose
    String corporateDepartmentDescription;

    @SerializedName("corporateDepartmentContactPerson")
    @Expose
    String corporateDepartmentContactPerson;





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

    public String getCorporateDepartmentName() {
        return corporateDepartmentName;
    }

    public void setCorporateDepartmentName(String corporateDepartmentName) {
        this.corporateDepartmentName = corporateDepartmentName;
    }

    public String getCorporateDepartmentDescription() {
        return corporateDepartmentDescription;
    }

    public void setCorporateDepartmentDescription(String corporateDepartmentDescription) {
        this.corporateDepartmentDescription = corporateDepartmentDescription;
    }

    public String getCorporateDepartmentContactPerson() {
        return corporateDepartmentContactPerson;
    }

    public void setCorporateDepartmentContactPerson(String corporateDepartmentContactPerson) {
        this.corporateDepartmentContactPerson = corporateDepartmentContactPerson;
    }





}


