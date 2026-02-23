
package com.causelist.pak.causelistapp.Modal;

;

import java.util.List;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class LawyerAddress {

    @SerializedName("addressId")
    @Expose
    private Integer addressId;
    @SerializedName("addressCompleteDetail")
    @Expose
    private String addressCompleteDetail;
    @SerializedName("addressCityId")
    @Expose
    private Object addressCityId;
    @SerializedName("addressSpecialInfo")
    @Expose
    private String addressSpecialInfo;
    @SerializedName("client")
    @Expose
    private List<Object> client = null;
    @SerializedName("lawyer")
    @Expose
    private List<Object> lawyer = null;
    @SerializedName("organization")
    @Expose
    private List<Object> organization = null;

    public Integer getAddressId() {
        return addressId;
    }

    public void setAddressId(Integer addressId) {
        this.addressId = addressId;
    }

    public String getAddressCompleteDetail() {
        return addressCompleteDetail;
    }

    public void setAddressCompleteDetail(String addressCompleteDetail) {
        this.addressCompleteDetail = addressCompleteDetail;
    }

    public Object getAddressCityId() {
        return addressCityId;
    }

    public void setAddressCityId(Object addressCityId) {
        this.addressCityId = addressCityId;
    }

    public String getAddressSpecialInfo() {
        return addressSpecialInfo;
    }

    public void setAddressSpecialInfo(String addressSpecialInfo) {
        this.addressSpecialInfo = addressSpecialInfo;
    }

    public List<Object> getClient() {
        return client;
    }

    public void setClient(List<Object> client) {
        this.client = client;
    }

    public List<Object> getLawyer() {
        return lawyer;
    }

    public void setLawyer(List<Object> lawyer) {
        this.lawyer = lawyer;
    }

    public List<Object> getOrganization() {
        return organization;
    }

    public void setOrganization(List<Object> organization) {
        this.organization = organization;
    }

}
