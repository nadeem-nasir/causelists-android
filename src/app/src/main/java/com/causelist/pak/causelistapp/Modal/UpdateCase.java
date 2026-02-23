
package com.causelist.pak.causelistapp.Modal;

;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class UpdateCase {

    @SerializedName("caseClerckId")
    @Expose
    private Integer caseClerckId;
    @SerializedName("caseClientDepartmentId")
    @Expose
    private Integer caseClientDepartmentId;
    @SerializedName("caseClientId")
    @Expose
    private Integer caseClientId;
    @SerializedName("caseCourtId")
    @Expose
    private List<Integer> caseCourtId;
    @SerializedName("caseCourtName")
    @Expose
    private String caseCourtName;
    @SerializedName("caseCreationDate")
    @Expose
    private String caseCreationDate;
    @SerializedName("caseDescriptions")
    @Expose
    private String caseDescriptions;
    @SerializedName("caseId")
    @Expose
    private List<Integer> caseId;
    @SerializedName("caseIsSensitive")
    @Expose
    private Boolean caseIsSensitive;
    @SerializedName("caseName")
    @Expose
    private String caseName;
    @SerializedName("caseNextDate")
    @Expose
    private String caseNextDate;
    @SerializedName("caseOppositCounselName")
    @Expose
    private String caseOppositCounselName;
    @SerializedName("caseOppositCounselPhone")
    @Expose
    private String caseOppositCounselPhone;
    @SerializedName("casePaidAmount")
    @Expose
    private Integer casePaidAmount;
    @SerializedName("casePreviousDate")
    @Expose
    private String casePreviousDate;
    @SerializedName("caseProceeding")
    @Expose
    private String caseProceeding;
    @SerializedName("caseRemainingAmount")
    @Expose
    private Integer caseRemainingAmount;
    @SerializedName("caseReminderDateTime")
    @Expose
    private String caseReminderDateTime;
    @SerializedName("caseSettledAmount")
    @Expose
    private Integer caseSettledAmount;
    @SerializedName("caseShelfNumber")
    @Expose
    private String caseShelfNumber;
    @SerializedName("caseStatusId")
    @Expose
    private Integer caseStatusId;
    @SerializedName("clientTypeId")
    @Expose
    private Integer clientTypeId;

    public Integer getCaseClerckId() {
        return caseClerckId;
    }

    public void setCaseClerckId(Integer caseClerckId) {
        this.caseClerckId = caseClerckId;
    }

    public Integer getCaseClientDepartmentId() {
        return caseClientDepartmentId;
    }

    public void setCaseClientDepartmentId(Integer caseClientDepartmentId) {
        this.caseClientDepartmentId = caseClientDepartmentId;
    }

    public Integer getCaseClientId() {
        return caseClientId;
    }

    public void setCaseClientId(Integer caseClientId) {
        this.caseClientId = caseClientId;
    }

    public List<Integer> getCaseCourtId() {
        return caseCourtId;
    }

    public void setCaseCourtId(List<Integer> caseCourtId) {
        this.caseCourtId = caseCourtId;
    }

    public String getCaseCourtName() {
        return caseCourtName;
    }

    public void setCaseCourtName(String caseCourtName) {
        this.caseCourtName = caseCourtName;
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

    public List<Integer> getCaseId() {
        return caseId;
    }

    public void setCaseId(List<Integer> caseId) {
        this.caseId = caseId;
    }

    public Boolean getCaseIsSensitive() {
        return caseIsSensitive;
    }

    public void setCaseIsSensitive(Boolean caseIsSensitive) {
        this.caseIsSensitive = caseIsSensitive;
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

    public String getCaseOppositCounselName() {
        return caseOppositCounselName;
    }

    public void setCaseOppositCounselName(String caseOppositCounselName) {
        this.caseOppositCounselName = caseOppositCounselName;
    }

    public String getCaseOppositCounselPhone() {
        return caseOppositCounselPhone;
    }

    public void setCaseOppositCounselPhone(String caseOppositCounselPhone) {
        this.caseOppositCounselPhone = caseOppositCounselPhone;
    }

    public Integer getCasePaidAmount() {
        return casePaidAmount;
    }

    public void setCasePaidAmount(Integer casePaidAmount) {
        this.casePaidAmount = casePaidAmount;
    }

    public String getCasePreviousDate() {
        return casePreviousDate;
    }

    public void setCasePreviousDate(String casePreviousDate) {
        this.casePreviousDate = casePreviousDate;
    }

    public String getCaseProceeding() {
        return caseProceeding;
    }

    public void setCaseProceeding(String caseProceeding) {
        this.caseProceeding = caseProceeding;
    }

    public Integer getCaseRemainingAmount() {
        return caseRemainingAmount;
    }

    public void setCaseRemainingAmount(Integer caseRemainingAmount) {
        this.caseRemainingAmount = caseRemainingAmount;
    }

    public String getCaseReminderDateTime() {
        return caseReminderDateTime;
    }

    public void setCaseReminderDateTime(String caseReminderDateTime) {
        this.caseReminderDateTime = caseReminderDateTime;
    }

    public Integer getCaseSettledAmount() {
        return caseSettledAmount;
    }

    public void setCaseSettledAmount(Integer caseSettledAmount) {
        this.caseSettledAmount = caseSettledAmount;
    }

    public String getCaseShelfNumber() {
        return caseShelfNumber;
    }

    public void setCaseShelfNumber(String caseShelfNumber) {
        this.caseShelfNumber = caseShelfNumber;
    }

    public Integer getCaseStatusId() {
        return caseStatusId;
    }

    public void setCaseStatusId(Integer caseStatusId) {
        this.caseStatusId = caseStatusId;
    }

    public Integer getClientTypeId() {
        return clientTypeId;
    }

    public void setClientTypeId(Integer clientTypeId) {
        this.clientTypeId = clientTypeId;
    }

}
