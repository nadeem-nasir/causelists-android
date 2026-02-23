
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CreateHistory {

    @SerializedName("caseHearingId")
    @Expose
    private Integer caseHearingId;
    @SerializedName("caseId")
    @Expose
    private Integer caseId;
    @SerializedName("caseHearingDate")
    @Expose
    private String caseHearingDate;
    @SerializedName("caseCourtName")
    @Expose
    private String caseCourtName;
    @SerializedName("caseProceeding")
    @Expose
    private String caseProceeding;
    @SerializedName("caseHearingDateFormated")
    @Expose
    private String caseHearingDateFormated;

    public Integer getCaseHearingId() {
        return caseHearingId;
    }

    public void setCaseHearingId(Integer caseHearingId) {
        this.caseHearingId = caseHearingId;
    }

    public Integer getCaseId() {
        return caseId;
    }

    public void setCaseId(Integer caseId) {
        this.caseId = caseId;
    }

    public String getCaseHearingDate() {
        return caseHearingDate;
    }

    public void setCaseHearingDate(String caseHearingDate) {
        this.caseHearingDate = caseHearingDate;
    }

    public String getCaseCourtName() {
        return caseCourtName;
    }

    public void setCaseCourtName(String caseCourtName) {
        this.caseCourtName = caseCourtName;
    }

    public String getCaseProceeding() {
        return caseProceeding;
    }

    public void setCaseProceeding(String caseProceeding) {
        this.caseProceeding = caseProceeding;
    }

    public String getCaseHearingDateFormated() {
        return caseHearingDateFormated;
    }

    public void setCaseHearingDateFormated(String caseHearingDateFormated) {
        this.caseHearingDateFormated = caseHearingDateFormated;
    }

}
