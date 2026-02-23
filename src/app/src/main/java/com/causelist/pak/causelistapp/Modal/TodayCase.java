
package com.causelist.pak.causelistapp.Modal;

;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class TodayCase {
    public caseClientDepartment getCaseClientDepartmentt() {
        return caseClientDepartmentt;
    }

    public void setCaseClientDepartmentt(caseClientDepartment caseClientDepartmentt) {
        this.caseClientDepartmentt = caseClientDepartmentt;
    }

    @SerializedName("caseClientDepartment")
    @Expose
    private caseClientDepartment caseClientDepartmentt;


    @SerializedName("caseName")
    @Expose
    private String caseName;
    @SerializedName("caseCourtName")
    @Expose
    private String caseCourtName;
    @SerializedName("caseProceeding")
    @Expose
    private String caseProceeding;
    @SerializedName("casePreviousDate")
    @Expose
    private String casePreviousDate;
    @SerializedName("caseNextDate")
    @Expose
    private String caseNextDate;
    @SerializedName("caseCreationDate")
    @Expose
    private String caseCreationDate;
    @SerializedName("caseDescriptions")
    @Expose
    private String caseDescriptions;
    @SerializedName("caseSettledAmount")
    @Expose
    private Integer caseSettledAmount;
    @SerializedName("caseRemainingAmount")
    @Expose
    private Integer casePaidAmount;

    public Integer getCasePaidAmount() {
        return casePaidAmount;
    }

    public void setCasePaidAmount(Integer casePaidAmount) {
        this.casePaidAmount = casePaidAmount;
    }

    @SerializedName("casePaidAmount")
    @Expose
    private Integer caseRemainingAmount;
    @SerializedName("caseShelfNumber")
    @Expose
    private String caseShelfNumber;
    @SerializedName("caseOppositCounselPhone")
    @Expose
    private String caseOppositCounselPhone;
    @SerializedName("caseOppositCounselName")
    @Expose
    private String caseOppositCounselName;
    @SerializedName("caseIsSensitive")
    @Expose
    private Boolean caseIsSensitive;
    @SerializedName("caseReminderDateTime")
    @Expose
    private String caseReminderDateTime;
    @SerializedName("caseStatusId")
    @Expose
    private Integer caseStatusId;
    @SerializedName("caseCourtId")
    @Expose
    private Integer caseCourtId;
    @SerializedName("caseClientId")
    @Expose
    private Integer caseClientId;
    @SerializedName("caseClerckId")
    @Expose
    private Integer caseClerckId;
    @SerializedName("caseId")
    @Expose
    private Integer caseId;
    @SerializedName("caseClientDepartmentId")
    @Expose
    private Integer caseClientDepartmentId;

    public String getCaseName() {
        return caseName;
    }

    public void setCaseName(String caseName) {
        this.caseName = caseName;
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

    public String getCasePreviousDate() {
        return casePreviousDate;
    }

    public void setCasePreviousDate(String casePreviousDate) {
        this.casePreviousDate = casePreviousDate;
    }

    public String getCaseNextDate() {
        return caseNextDate;
    }

    public void setCaseNextDate(String caseNextDate) {
        this.caseNextDate = caseNextDate;
    }

    public String getCaseCreationDate() {
        return caseCreationDate;
    }

    public void setCaseCreationDate(String caseCreationDate) {
        this.caseCreationDate = caseCreationDate;
    }

    public String getCaseDescriptions() {
        return caseDescriptions;
    }

    public void setCaseDescriptions(String caseDescriptions) {
        this.caseDescriptions = caseDescriptions;
    }

    public Integer getCaseSettledAmount(Integer incomingSettleAmoubt) {
        return caseSettledAmount;
    }

    public void setCaseSettledAmount(Integer caseSettledAmount) {
        this.caseSettledAmount = caseSettledAmount;
    }

    public Integer getCaseRemainingAmount() {
        return caseRemainingAmount;
    }

    public void setCaseRemainingAmount(Integer caseRemainingAmount) {
        this.caseRemainingAmount = caseRemainingAmount;
    }

    public String getCaseShelfNumber() {
        return caseShelfNumber;
    }

    public void setCaseShelfNumber(String caseShelfNumber) {
        this.caseShelfNumber = caseShelfNumber;
    }

    public String getCaseOppositCounselPhone() {
        return caseOppositCounselPhone;
    }

    public void setCaseOppositCounselPhone(String caseOppositCounselPhone) {
        this.caseOppositCounselPhone = caseOppositCounselPhone;
    }

    public String getCaseOppositCounselName() {
        return caseOppositCounselName;
    }

    public void setCaseOppositCounselName(String caseOppositCounselName) {
        this.caseOppositCounselName = caseOppositCounselName;
    }

    public Boolean getCaseIsSensitive() {
        return caseIsSensitive;
    }

    public void setCaseIsSensitive(Boolean caseIsSensitive) {
        this.caseIsSensitive = caseIsSensitive;
    }

    public String getCaseReminderDateTime() {
        return caseReminderDateTime;
    }

    public void setCaseReminderDateTime(String caseReminderDateTime) {
        this.caseReminderDateTime = caseReminderDateTime;
    }

    public Integer getCaseStatusId() {
        return caseStatusId;
    }

    public void setCaseStatusId(Integer caseStatusId) {
        this.caseStatusId = caseStatusId;
    }

    public Integer getCaseCourtId() {
        return caseCourtId;
    }

    public void setCaseCourtId(Integer caseCourtId) {
        this.caseCourtId = caseCourtId;
    }

    public Integer getCaseClientId() {
        return caseClientId;
    }

    public void setCaseClientId(Integer caseClientId) {
        this.caseClientId = caseClientId;
    }

    public Integer getCaseClerckId() {
        return caseClerckId;
    }

    public void setCaseClerckId(Integer caseClerckId) {
        this.caseClerckId = caseClerckId;
    }

    public Integer getCaseId() {
        return caseId;
    }

    public void setCaseId(Integer caseId) {
        this.caseId = caseId;
    }

    public Integer getCaseClientDepartmentId() {
        return caseClientDepartmentId;
    }

    public void setCaseClientDepartmentId(Integer caseClientDepartmentId) {
        this.caseClientDepartmentId = caseClientDepartmentId;
    }

}
