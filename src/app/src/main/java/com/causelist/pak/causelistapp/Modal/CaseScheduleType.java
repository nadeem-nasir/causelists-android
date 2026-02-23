
package com.causelist.pak.causelistapp.Modal; ;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CaseScheduleType {

    @SerializedName("caseScheduleTypeId")
    @Expose
    private Integer caseScheduleTypeId;
    @SerializedName("caseScheduleTypeName")
    @Expose
    private String caseScheduleTypeName;
    @SerializedName("caseScheduleTypeValue")
    @Expose
    private Integer caseScheduleTypeValue;

    public Integer getCaseScheduleTypeId() {
        return caseScheduleTypeId;
    }

    public void setCaseScheduleTypeId(Integer caseScheduleTypeId) {
        this.caseScheduleTypeId = caseScheduleTypeId;
    }

    public String getCaseScheduleTypeName() {
        return caseScheduleTypeName;
    }

    public void setCaseScheduleTypeName(String caseScheduleTypeName) {
        this.caseScheduleTypeName = caseScheduleTypeName;
    }

    public Integer getCaseScheduleTypeValue() {
        return caseScheduleTypeValue;
    }

    public void setCaseScheduleTypeValue(Integer caseScheduleTypeValue) {
        this.caseScheduleTypeValue = caseScheduleTypeValue;
    }

}
