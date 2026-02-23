
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class DepartmentList {
    public caseClientDepartment getCaseClientDepartmentt() {
        return caseClientDepartmentt;
    }

    public void setCaseClientDepartmentt(caseClientDepartment caseClientDepartmentt) {
        this.caseClientDepartmentt = caseClientDepartmentt;
    }

    @SerializedName("caseClientDepartment")
    @Expose
    private caseClientDepartment caseClientDepartmentt;

    @SerializedName("clientDepartmentId")
    @Expose
    private Integer clientDepartmentId;
    @SerializedName("clientId")
    @Expose
    private Integer clientId;
    @SerializedName("departmentContactPerson")
    @Expose
    private String departmentContactPerson;
    @SerializedName("departmentName")
    @Expose
    private String departmentName;
    @SerializedName("departmentEmail")
    @Expose
    private String departmentEmail;
    @SerializedName("departmentPhone")
    @Expose
    private String departmentPhone;
    @SerializedName("departmentPhone2")
    @Expose
    private Object departmentPhone2;
    @SerializedName("departmentDescription")
    @Expose
    private String departmentDescription;

    public Integer getClientDepartmentId() {
        return clientDepartmentId;
    }

    public void setClientDepartmentId(Integer clientDepartmentId) {
        this.clientDepartmentId = clientDepartmentId;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public String getDepartmentContactPerson() {
        return departmentContactPerson;
    }

    public void setDepartmentContactPerson(String departmentContactPerson) {
        this.departmentContactPerson = departmentContactPerson;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentEmail() {
        return departmentEmail;
    }

    public void setDepartmentEmail(String departmentEmail) {
        this.departmentEmail = departmentEmail;
    }

    public String getDepartmentPhone() {
        return departmentPhone;
    }

    public void setDepartmentPhone(String departmentPhone) {
        this.departmentPhone = departmentPhone;
    }

    public Object getDepartmentPhone2() {
        return departmentPhone2;
    }

    public void setDepartmentPhone2(Object departmentPhone2) {
        this.departmentPhone2 = departmentPhone2;
    }

    public String getDepartmentDescription() {
        return departmentDescription;
    }

    public void setDepartmentDescription(String departmentDescription) {
        this.departmentDescription = departmentDescription;
    }

}
