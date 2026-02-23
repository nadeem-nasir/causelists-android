
package com.causelist.pak.causelistapp.Modal;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class corporateClient {

    @SerializedName("clientId")
    @Expose
    private Integer clientId;
    @SerializedName("clientName")
    @Expose
    private String clientName;
    @SerializedName("clientDescriptions")
    @Expose
    private Object clientDescriptions;
    @SerializedName("clientSortId")
    @Expose
    private Integer clientSortId;
    @SerializedName("clientAddressId")
    @Expose
    private Object clientAddressId;
    @SerializedName("clientTypeId")
    @Expose
    private Integer clientTypeId;
    @SerializedName("clientEmailId")
    @Expose
    private Integer clientEmailId;
    @SerializedName("clientPhoneId")
    @Expose
    private Integer clientPhoneId;
    @SerializedName("clientPhoneId2")
    @Expose
    private Object clientPhoneId2;
    @SerializedName("clientPhoneNumber1")
    @Expose
    private Object clientPhoneNumber1;
    @SerializedName("clientPhoneNumber2")
    @Expose
    private Object clientPhoneNumber2;
    @SerializedName("clientAddress")
    @Expose
    private Object clientAddress;
    @SerializedName("clientEmail")
    @Expose
    private Object clientEmail;
    @SerializedName("clientPhone")
    @Expose
    private Object clientPhone;
    @SerializedName("clientPhone2")
    @Expose
    private Object clientPhone2;
    @SerializedName("clientType")
    @Expose
    private Object clientType;
    @SerializedName("identityUserId")
    @Expose
    private Integer identityUserId;
    @SerializedName("clientDepartment")
    @Expose
    private List<Object> clientDepartment = null;
    @SerializedName("lawyerId")
    @Expose
    private Integer lawyerId;
    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;

    public Integer getClientId() {
        return clientId;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public Object getClientDescriptions() {
        return clientDescriptions;
    }

    public void setClientDescriptions(Object clientDescriptions) {
        this.clientDescriptions = clientDescriptions;
    }

    public Integer getClientSortId() {
        return clientSortId;
    }

    public void setClientSortId(Integer clientSortId) {
        this.clientSortId = clientSortId;
    }

    public Object getClientAddressId() {
        return clientAddressId;
    }

    public void setClientAddressId(Object clientAddressId) {
        this.clientAddressId = clientAddressId;
    }

    public Integer getClientTypeId() {
        return clientTypeId;
    }

    public void setClientTypeId(Integer clientTypeId) {
        this.clientTypeId = clientTypeId;
    }

    public Integer getClientEmailId() {
        return clientEmailId;
    }

    public void setClientEmailId(Integer clientEmailId) {
        this.clientEmailId = clientEmailId;
    }

    public Integer getClientPhoneId() {
        return clientPhoneId;
    }

    public void setClientPhoneId(Integer clientPhoneId) {
        this.clientPhoneId = clientPhoneId;
    }

    public Object getClientPhoneId2() {
        return clientPhoneId2;
    }

    public void setClientPhoneId2(Object clientPhoneId2) {
        this.clientPhoneId2 = clientPhoneId2;
    }

    public Object getClientPhoneNumber1() {
        return clientPhoneNumber1;
    }

    public void setClientPhoneNumber1(Object clientPhoneNumber1) {
        this.clientPhoneNumber1 = clientPhoneNumber1;
    }

    public Object getClientPhoneNumber2() {
        return clientPhoneNumber2;
    }

    public void setClientPhoneNumber2(Object clientPhoneNumber2) {
        this.clientPhoneNumber2 = clientPhoneNumber2;
    }

    public Object getClientAddress() {
        return clientAddress;
    }

    public void setClientAddress(Object clientAddress) {
        this.clientAddress = clientAddress;
    }

    public Object getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(Object clientEmail) {
        this.clientEmail = clientEmail;
    }

    public Object getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(Object clientPhone) {
        this.clientPhone = clientPhone;
    }

    public Object getClientPhone2() {
        return clientPhone2;
    }

    public void setClientPhone2(Object clientPhone2) {
        this.clientPhone2 = clientPhone2;
    }

    public Object getClientType() {
        return clientType;
    }

    public void setClientType(Object clientType) {
        this.clientType = clientType;
    }

    public Integer getIdentityUserId() {
        return identityUserId;
    }

    public void setIdentityUserId(Integer identityUserId) {
        this.identityUserId = identityUserId;
    }

    public List<Object> getClientDepartment() {
        return clientDepartment;
    }

    public void setClientDepartment(List<Object> clientDepartment) {
        this.clientDepartment = clientDepartment;
    }

    public Integer getLawyerId() {
        return lawyerId;
    }

    public void setLawyerId(Integer lawyerId) {
        this.lawyerId = lawyerId;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

}
