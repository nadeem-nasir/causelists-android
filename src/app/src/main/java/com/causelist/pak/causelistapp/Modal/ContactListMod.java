
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ContactListMod {

    @SerializedName("corporateDepartmentContactId")
    @Expose
    private Integer corporateDepartmentContactId;
    @SerializedName("corporateDepartmentId")
    @Expose
    private Integer corporateDepartmentId;
    @SerializedName("corporateDepartmentEmail")
    @Expose
    private String corporateDepartmentEmail;
    @SerializedName("corporateDepartmentPhone")
    @Expose
    private String corporateDepartmentPhone;

    public Integer getCorporateDepartmentContactId() {
        return corporateDepartmentContactId;
    }

    public void setCorporateDepartmentContactId(Integer corporateDepartmentContactId) {
        this.corporateDepartmentContactId = corporateDepartmentContactId;
    }

    public Integer getCorporateDepartmentId() {
        return corporateDepartmentId;
    }

    public void setCorporateDepartmentId(Integer corporateDepartmentId) {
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

}
