
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class MyNewClient {

    @SerializedName("clientId")
    @Expose
    private Integer clientId;
    @SerializedName("clientName")
    @Expose
    private String clientName;
    @SerializedName("clientDescriptions")
    @Expose
    private String clientDescriptions;
    @SerializedName("clientTypeId")
    @Expose
    private Integer clientTypeId;
    @SerializedName("clientEmail")
    @Expose
    private ClerckEmail clientEmail;
    @SerializedName("clientPhone")
    @Expose
    private ClientPhone clientPhone;



    @SerializedName("clientPhone2")
    @Expose
    private ClientPhone2 clientPhone2;



    @SerializedName("clientAddress")
    @Expose
    private ClientAddress clientAddress;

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

    public ClientAddress getClientAddress() {
        return clientAddress;
    }

    public void setClientAddress(ClientAddress clientAddress) {
        this.clientAddress = clientAddress;
    }

}
