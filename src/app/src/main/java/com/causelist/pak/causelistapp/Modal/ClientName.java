
package com.causelist.pak.causelistapp.Modal;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ClientName {



//    @SerializedName("totalCount")
//    @Expose
//    private Integer totalCount;
//
    @SerializedName("clientId")
    @Expose
    private Integer clientId;
    @SerializedName("clientName")
    @Expose
    private String clientName;
    @SerializedName("clientDescriptions")
    @Expose
    private String clientDescriptions;
    @SerializedName("clientSortId")
    @Expose
    private Integer clientSortId;
    @SerializedName("clientAddressId")
    @Expose
    private Integer clientAddressId;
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
    private Integer clientPhoneId2;
    @SerializedName("clientAddress")
    @Expose
    private ClientAddress clientAddress;
    @SerializedName("clientEmail")
    @Expose
    private ClerckEmail clientEmail;
    @SerializedName("clientPhone")
    @Expose
    private ClientPhone clientPhone;
    @SerializedName("clientPhone2")
    @Expose
    private ClientPhone2 clientPhone2;
    @SerializedName("clientType")
    @Expose
    private Object clientType;
    @SerializedName("identityUserId")
    @Expose
    private Object identityUserId;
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

    public String getClientDescriptions() {
        return clientDescriptions;
    }

    public void setClientDescriptions(String clientDescriptions) {
        this.clientDescriptions = clientDescriptions;
    }

    public Integer getClientSortId() {
        return clientSortId;
    }

    public void setClientSortId(Integer clientSortId) {
        this.clientSortId = clientSortId;
    }

    public Integer getClientAddressId() {
        return clientAddressId;
    }

    public void setClientAddressId(Integer clientAddressId) {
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

    public Integer getClientPhoneId2() {
        return clientPhoneId2;
    }

    public void setClientPhoneId2(Integer clientPhoneId2) {
        this.clientPhoneId2 = clientPhoneId2;
    }

    public ClientAddress getClientAddress() {
        return clientAddress;
    }

    public void setClientAddress(ClientAddress clientAddress) {
        this.clientAddress = clientAddress;
    }

    public ClerckEmail getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(ClerckEmail clientEmail) {
        this.clientEmail = clientEmail;
    }

    public ClientPhone getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(ClientPhone clientPhone) {
        this.clientPhone = clientPhone;
    }

    public ClientPhone2 getClientPhone2() {
        return clientPhone2;
    }

    public void setClientPhone2(ClientPhone2 clientPhone2) {
        this.clientPhone2 = clientPhone2;
    }

    public Object getClientType() {
        return clientType;
    }

    public void setClientType(Object clientType) {
        this.clientType = clientType;
    }

    public Object getIdentityUserId() {
        return identityUserId;
    }

    public void setIdentityUserId(Object identityUserId) {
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
