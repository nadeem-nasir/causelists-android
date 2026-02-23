
package com.causelist.pak.causelistapp.Modal; ;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class NewClient {

    @SerializedName("clientId")
    @Expose
    private Integer clientId;
    @SerializedName("clientName")
    @Expose
    private String clientName;
    @SerializedName("clientDescriptions")
    @Expose
    private String clientDescriptions;

    public String getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(String totalCount) {
        this.totalCount = totalCount;
    }

    @SerializedName("clientAddress")


    @Expose
    private String totalCount;
    @SerializedName("totalCount")

    @Expose
    private ClientAddress clientAddress;
    @SerializedName("clientEmail")
    @Expose
    private ClerckEmail clientEmail;
    @SerializedName("clientPhone")
    @Expose
    private ClerckPhone clientPhone;
    @SerializedName("clientPhone2")
    @Expose
    private ClientPhone2 clientPhone2;
    @SerializedName("clientTypeId")
    @Expose
    private Integer clientTypeId;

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

    public ClerckPhone getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(ClerckPhone clientPhone) {
        this.clientPhone = clientPhone;
    }

    public ClientPhone2 getClientPhone2() {
        return clientPhone2;
    }

    public void setClientPhone2(ClientPhone2 clientPhone2) {
        this.clientPhone2 = clientPhone2;
    }

    public Integer getClientTypeId() {
        return clientTypeId;
    }

    public void setClientTypeId(Integer clientTypeId) {
        this.clientTypeId = clientTypeId;
    }

}
