
package com.causelist.pak.causelistapp.Modal;

;

import java.io.Serializable;
import java.util.List;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class TodayCase1 implements Serializable {

    @SerializedName("caseId")
    @Expose
    private Integer caseId;

    @SerializedName("caseClientDepartmentId")
    @Expose
    private int caseClientDepartmentId;
    @SerializedName("caseName")
    @Expose
    private String caseName;

    public String getCourtCityName() {
        return courtCityName;
    }

    public void setCourtCityName(String courtCityName) {
        this.courtCityName = courtCityName;
    }

    @SerializedName("courtCityName")
    @Expose
    private String courtCityName;

    @SerializedName("caseCourtName")
    @Expose
    private String caseCourtName;
    @SerializedName("caseCourtId")
    @Expose
    private Integer caseCourtId;
    @SerializedName("caseCourt")
    @Expose
    private CaseCourt caseCourt;
    @SerializedName("caseClient")
    @Expose
    private CaseClient caseClient;
    @SerializedName("caseClientDepartment")
    @Expose
    private caseClientDepartment caseClientDepartmentt;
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
    private Object caseCloseDate;
    @SerializedName("caseDescriptions")
    @Expose
    private String caseDescriptions;
    @SerializedName("caseDeletedDate")
    @Expose
    private Object caseDeletedDate;

    @SerializedName("casePaidAmount")
    @Expose
    private Integer casePaidAmount;


    @SerializedName("caseSettledAmount")
    @Expose
    private int caseSettledAmount;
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

    @SerializedName("lawyerId")
    @Expose
    private Integer lawyerId;
    @SerializedName("caseClerckId")
    @Expose
    private Integer caseClerckId;
    @SerializedName("caseClerckName")
    @Expose
    private String caseClerckName;
    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;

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

    public CaseCourt getCaseCourt() {
        return caseCourt;
    }

    public void setCaseCourt(CaseCourt caseCourt) {
        this.caseCourt = caseCourt;
    }

    public CaseClient getCaseClient() {
        return caseClient;
    }

    public void setCaseClient(CaseClient caseClient) {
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

    public Object getCaseCloseDate() {
        return caseCloseDate;
    }

    public void setCaseCloseDate(Object caseCloseDate) {
        this.caseCloseDate = caseCloseDate;
    }

    public String getCaseDescriptions() {
        return caseDescriptions;
    }

    public void setCaseDescriptions(String caseDescriptions) {
        this.caseDescriptions = caseDescriptions;
    }

    public Object getCaseDeletedDate() {
        return caseDeletedDate;
    }

    public void setCaseDeletedDate(Object caseDeletedDate) {
        this.caseDeletedDate = caseDeletedDate;
    }
    public Integer getCasePaidAmount() {
        return casePaidAmount;
    }

    public void setCasePaidAmount(Integer casePaidAmount) {
        this.casePaidAmount = casePaidAmount;
    }

    public int getCaseSettledAmount() {
        return caseSettledAmount;
    }

    public void setCaseSettledAmount(int caseSettledAmount) {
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


    public Integer getLawyerId() {
        return lawyerId;
    }

    public void setLawyerId(Integer lawyerId) {
        this.lawyerId = lawyerId;
    }

    public Integer getCaseClerckId() {
        return caseClerckId;
    }

    public void setCaseClerckId(Integer caseClerckId) {
        this.caseClerckId = caseClerckId;
    }

    public String getCaseClerckName() {
        return caseClerckName;
    }

    public void setCaseClerckName(String caseClerckName) {
        this.caseClerckName = caseClerckName;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public caseClientDepartment getCaseClientDepartmentt() {
        return caseClientDepartmentt;
    }

    public void setCaseClientDepartmentt(caseClientDepartment caseClientDepartmentt) {
        this.caseClientDepartmentt = caseClientDepartmentt;
    }
    public int getCaseClientDepartmentId() {
        return caseClientDepartmentId;
    }

    public void setCaseClientDepartmentId(int caseClientDepartmentId) {
        this.caseClientDepartmentId = caseClientDepartmentId;
    }



}
