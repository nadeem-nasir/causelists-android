
package com.causelist.pak.causelistapp.Modal; ;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class FinalCreatedSchudle {

    @SerializedName("caseScheduleId")
    @Expose
    private Integer caseScheduleId;
    @SerializedName("caseScheduleTypeId")
    @Expose
    private Integer caseScheduleTypeId;
    @SerializedName("caseDepartmentId")
    @Expose
    private Integer caseDepartmentId;
    @SerializedName("caseScheduleClientId")
    @Expose
    private Integer caseScheduleClientId;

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

    public Integer getCaseScheduleClientId() {
        return caseScheduleClientId;
    }

    public void setCaseScheduleClientId(Integer caseScheduleClientId) {
        this.caseScheduleClientId = caseScheduleClientId;
    }

}
