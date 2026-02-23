
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class PendingAmount {
    @SerializedName("clientPhone")
    @Expose
    private ClientPhone clientPhone;
    @SerializedName("caseId")
    @Expose
    private Integer caseId;
    @SerializedName("caseName")
    @Expose
    private String caseName;
    @SerializedName("caseNextDate")
    @Expose
    private String caseNextDate;
    @SerializedName("caseRemainingAmount")
    @Expose
    private Integer caseRemainingAmount;
    @SerializedName("caseProceeding")
    @Expose
    private String caseProceeding;
    @SerializedName("casePreviousDate")
    @Expose
    private String casePreviousDate;
    @SerializedName("clientName")
    @Expose
    private String clientName;
    @SerializedName("clientId")
    @Expose
    private Integer clientId;
    @SerializedName("lawyerId")
    @Expose
    private Integer lawyerId;
    @SerializedName("caseNextAmount")
    @Expose
    private Integer caseNextAmount;

    public Integer getCaseId() {
        return caseId;
    }

    public void setCaseId(Integer caseId) {
        this.caseId = caseId;
    }

    public String getCaseName() {
        return caseName;
    }

    public void setCaseName(String caseName) {
        this.caseName = caseName;
    }

    public String getCaseNextDate() {
        return caseNextDate;
    }

    public void setCaseNextDate(String caseNextDate) {
        this.caseNextDate = caseNextDate;
    }

    public Integer getCaseRemainingAmount() {
        return caseRemainingAmount;
    }

    public void setCaseRemainingAmount(Integer caseRemainingAmount) {
        this.caseRemainingAmount = caseRemainingAmount;
    }

    public String getCaseProceeding() {
        return caseProceeding;
    }

    public void setCaseProceeding(String caseProceeding) {
        this.caseProceeding = caseProceeding;
    }

    public String getCasePreviousDate() {
        return casePreviousDate;
    }

    public void setCasePreviousDate(String casePreviousDate) {
        this.casePreviousDate = casePreviousDate;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public Integer getLawyerId() {
        return lawyerId;
    }

    public void setLawyerId(Integer lawyerId) {
        this.lawyerId = lawyerId;
    }

    public Integer getCaseNextAmount() {
        return caseNextAmount;
    }

    public void setCaseNextAmount(int caseNextAmount) {
        this.caseNextAmount = caseNextAmount;
    }

    public ClientPhone getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(ClientPhone clientPhone) {
        this.clientPhone = clientPhone;
    }

    public void setCaseNextAmount(Integer caseNextAmount) {
        this.caseNextAmount = caseNextAmount;
    }
}
