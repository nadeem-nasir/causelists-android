
package com.causelist.pak.causelistapp.Modal; ;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class MyScheduleList {

    @SerializedName("caseScheduleId")
    @Expose
    public Integer caseScheduleId;
    @SerializedName("caseScheduleTypeId")
    @Expose
    private Integer caseScheduleTypeId;
    @SerializedName("caseDepartmentId")
    @Expose
    private Integer caseDepartmentId;
    @SerializedName("caseNextScheduleDateTime")
    @Expose
    private String caseNextScheduleDateTime;
    @SerializedName("clientDepartment")
    @Expose
    private ClientDepartment clientDepartment;
    @SerializedName("caseScheduleType")
    @Expose
    private CaseScheduleType caseScheduleType;

    public Integer getCaseScheduleId() {
        return caseScheduleId;
    }

    public void setCaseScheduleId(Integer caseScheduleId) {
        this.caseScheduleId = caseScheduleId;
    }

    public Integer getCaseScheduleTypeId() {
        return caseScheduleTypeId;
    }

    public void setCaseScheduleTypeId(Integer caseScheduleTypeId) {
        this.caseScheduleTypeId = caseScheduleTypeId;
    }

    public Integer getCaseDepartmentId() {
        return caseDepartmentId;
    }

    public void setCaseDepartmentId(Integer caseDepartmentId) {
        this.caseDepartmentId = caseDepartmentId;
    }

    public String getCaseNextScheduleDateTime() {
        return caseNextScheduleDateTime;
    }

    public void setCaseNextScheduleDateTime(String caseNextScheduleDateTime) {
        this.caseNextScheduleDateTime = caseNextScheduleDateTime;
    }

    public ClientDepartment getClientDepartment() {
        return clientDepartment;
    }

    public void setClientDepartment(ClientDepartment clientDepartment) {
        this.clientDepartment = clientDepartment;
    }

    public CaseScheduleType getCaseScheduleType() {
        return caseScheduleType;
    }

    public void setCaseScheduleType(CaseScheduleType caseScheduleType) {
        this.caseScheduleType = caseScheduleType;
    }

}
