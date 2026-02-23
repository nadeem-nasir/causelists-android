
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class DailyCaseListShow {

    @SerializedName("caseId")
    @Expose
    private Integer caseId;
    @SerializedName("courtCityName")
    @Expose
    private String courtCityName;
    @SerializedName("caseClientDepartmentId")
    @Expose
    private int caseClientDepartmentId;
    @SerializedName("caseName")
    @Expose
    private String caseName;
    @SerializedName("caseCourtName")
    @Expose
    private String caseCourtName;
    @SerializedName("caseCourtId")
    @Expose
    private Integer caseCourtId;
    @SerializedName("caseCourt")
    @Expose
    private Integer caseCourt;
    @SerializedName("caseClient")
    @Expose
    private String caseClient;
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
    @SerializedName("caseCloseDate")
    @Expose
    private String caseCloseDate;
    @SerializedName("caseDescriptions")
    @Expose
    private String caseDescriptions;
    @SerializedName("caseDeletedDate")
    @Expose
    private String caseDeletedDate;
    @SerializedName("caseSettledAmount")
    @Expose
    private Object caseSettledAmount;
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
    private Object caseStatusId;
    @SerializedName("caseRemainingAmount")
    @Expose
    private Integer caseRemainingAmount;
    @SerializedName("caseClientId")
    @Expose
    private Integer caseClientId;
    @SerializedName("caseHearingHistory")
    @Expose
    private List<Object> caseHearingHistory = null;
    @SerializedName("casePayment")
    @Expose
    private List<Object> casePayment = null;
    @SerializedName("lawyerCase")
    @Expose
    private List<Object> lawyerCase = null;
    @SerializedName("typeOfCase")
    @Expose
    private List<Object> typeOfCase = null;
    @SerializedName("caseStatus")
    @Expose
    private Object caseStatus;
    @SerializedName("caseClientDepartment")
    @Expose
    private Object caseClientDepartment;
    @SerializedName("lawyerId")
    @Expose
    private Integer lawyerId;
    @SerializedName("caseClerckId")
    @Expose
    private Object caseClerckId;
    @SerializedName("caseClerckName")
    @Expose
    private Object caseClerckName;
    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;

    public Integer getCaseId() {
        return caseId;
    }

    public void setCaseId(Integer caseId) {
        this.caseId = caseId;
    }

    public String getCourtCityName() {
        return courtCityName;
    }

    public void setCourtCityName(String courtCityName) {
        this.courtCityName = courtCityName;
    }

    public int getCaseClientDepartmentId() {
        return caseClientDepartmentId;
    }

    public void setCaseClientDepartmentId(int caseClientDepartmentId) {
        this.caseClientDepartmentId = caseClientDepartmentId;
    }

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

    public Integer getCaseCourtId() {
        return caseCourtId;
    }

    public void setCaseCourtId(Integer caseCourtId) {
        this.caseCourtId = caseCourtId;
    }

    public Integer getCaseCourt() {
        return caseCourt;
    }

    public void setCaseCourt(Integer caseCourt) {
        this.caseCourt = caseCourt;
    }

    public String getCaseClient() {
        return caseClient;
    }

    public void setCaseClient(String caseClient) {
        this.caseClient = caseClient;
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

    public String getCaseCloseDate() {
        return caseCloseDate;
    }

    public void setCaseCloseDate(String caseCloseDate) {
        this.caseCloseDate = caseCloseDate;
    }

    public String getCaseDescriptions() {
        return caseDescriptions;
    }

    public void setCaseDescriptions(String caseDescriptions) {
        this.caseDescriptions = caseDescriptions;
    }

    public String getCaseDeletedDate() {
        return caseDeletedDate;
    }

    public void setCaseDeletedDate(String caseDeletedDate) {
        this.caseDeletedDate = caseDeletedDate;
    }

    public Object getCaseSettledAmount() {
        return caseSettledAmount;
    }

    public void setCaseSettledAmount(Object caseSettledAmount) {
        this.caseSettledAmount = caseSettledAmount;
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

    public Object getCaseStatusId() {
        return caseStatusId;
    }

    public void setCaseStatusId(Object caseStatusId) {
        this.caseStatusId = caseStatusId;
    }

    public Integer getCaseRemainingAmount() {
        return caseRemainingAmount;
    }

    public void setCaseRemainingAmount(Integer caseRemainingAmount) {
        this.caseRemainingAmount = caseRemainingAmount;
    }

    public Integer getCaseClientId() {
        return caseClientId;
    }

    public void setCaseClientId(Integer caseClientId) {
        this.caseClientId = caseClientId;
    }

    public List<Object> getCaseHearingHistory() {
        return caseHearingHistory;
    }

    public void setCaseHearingHistory(List<Object> caseHearingHistory) {
        this.caseHearingHistory = caseHearingHistory;
    }

    public List<Object> getCasePayment() {
        return casePayment;
    }

    public void setCasePayment(List<Object> casePayment) {
        this.casePayment = casePayment;
    }

    public List<Object> getLawyerCase() {
        return lawyerCase;
    }

    public void setLawyerCase(List<Object> lawyerCase) {
        this.lawyerCase = lawyerCase;
    }

    public List<Object> getTypeOfCase() {
        return typeOfCase;
    }

    public void setTypeOfCase(List<Object> typeOfCase) {
        this.typeOfCase = typeOfCase;
    }

    public Object getCaseStatus() {
        return caseStatus;
    }

    public void setCaseStatus(Object caseStatus) {
        this.caseStatus = caseStatus;
    }

    public Object getCaseClientDepartment() {
        return caseClientDepartment;
    }

    public void setCaseClientDepartment(Object caseClientDepartment) {
        this.caseClientDepartment = caseClientDepartment;
    }

    public Integer getLawyerId() {
        return lawyerId;
    }

    public void setLawyerId(Integer lawyerId) {
        this.lawyerId = lawyerId;
    }

    public Object getCaseClerckId() {
        return caseClerckId;
    }

    public void setCaseClerckId(Object caseClerckId) {
        this.caseClerckId = caseClerckId;
    }

    public Object getCaseClerckName() {
        return caseClerckName;
    }

    public void setCaseClerckName(Object caseClerckName) {
        this.caseClerckName = caseClerckName;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }
}
