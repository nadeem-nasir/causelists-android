
package com.causelist.pak.causelistapp.Modal; ;

import java.io.Serializable;
import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class LawyerProfile11 implements Serializable {

    public boolean isClerck() {
        return isClerck;
    }

    public void setClerck(boolean clerck) {
        isClerck = clerck;
    }

    @SerializedName("isClerck")
    @Expose
    boolean isClerck;


    public String getLawyerProfilePictureUrl() {
        return lawyerProfilePictureUrl;
    }

    public void setLawyerProfilePictureUrl(String lawyerProfilePictureUrl) {
        this.lawyerProfilePictureUrl = lawyerProfilePictureUrl;
    }

    @SerializedName("lawyerProfilePictureUrl")
    @Expose
    String lawyerProfilePictureUrl;


    @SerializedName("lawyerId")
    @Expose
    private Integer lawyerId;
    @SerializedName("identityUserId")
    @Expose
    private Integer identityUserId;
    @SerializedName("lawyerName")
    @Expose
    private String lawyerName;
    @SerializedName("lawyerQualifications")
    @Expose
    private String lawyerQualifications;
    @SerializedName("lawyerServices")
    @Expose
    private String lawyerServices;
    @SerializedName("lawyerExperience")
    @Expose
    private String lawyerExperience;
    @SerializedName("lawyerFBUrl")
    @Expose
    private String lawyerFBUrl;
    @SerializedName("lawyerTwitter")
    @Expose
    private String lawyerTwitter;
    @SerializedName("lawyerProfilePictureId")
    @Expose
    private Integer lawyerProfilePictureId;
    @SerializedName("lawyerAddressId")
    @Expose
    private Integer lawyerAddressId;
    @SerializedName("lawyerEmailId")
    @Expose
    private Integer lawyerEmailId;
    @SerializedName("lawyerPhoneId")
    @Expose
    private Integer lawyerPhoneId;
    @SerializedName("lawyerEmail")
    @Expose
    private String lawyerEmail;
    @SerializedName("lawyerPhone")
    @Expose
    private Object lawyerPhone;
    @SerializedName("lawyerAddress")
    @Expose
    private LawyerAddress lawyerAddress;
    @SerializedName("selectedLawyerCity")
    @Expose
    private List<Object> selectedLawyerCity = null;
    @SerializedName("availableCity")
    @Expose
    private List<AvailableCity> availableCity = null;

    public Integer getLawyerId() {
        return lawyerId;
    }

    public void setLawyerId(Integer lawyerId) {
        this.lawyerId = lawyerId;
    }

    public Integer getIdentityUserId() {
        return identityUserId;
    }

    public void setIdentityUserId(Integer identityUserId) {
        this.identityUserId = identityUserId;
    }

    public String getLawyerName() {
        return lawyerName;
    }

    public void setLawyerName(String lawyerName) {
        this.lawyerName = lawyerName;
    }

    public Object getLawyerQualifications() {
        return lawyerQualifications;
    }

    public void setLawyerQualifications(String lawyerQualifications) {
        this.lawyerQualifications = lawyerQualifications;
    }

    public Object getLawyerServices() {
        return lawyerServices;
    }

    public void setLawyerServices(String lawyerServices) {
        this.lawyerServices = lawyerServices;
    }

    public Object getLawyerExperience() {
        return lawyerExperience;
    }

    public void setLawyerExperience(String lawyerExperience) {
        this.lawyerExperience = lawyerExperience;
    }

    public Object getLawyerFBUrl() {
        return lawyerFBUrl;
    }

    public void setLawyerFBUrl(String lawyerFBUrl) {
        this.lawyerFBUrl = lawyerFBUrl;
    }

    public Object getLawyerTwitter() {
        return lawyerTwitter;
    }

    public void setLawyerTwitter(String lawyerTwitter) {
        this.lawyerTwitter = lawyerTwitter;
    }

    public Integer getLawyerProfilePictureId() {
        return lawyerProfilePictureId;
    }

    public void setLawyerProfilePictureId(Integer lawyerProfilePictureId) {
        this.lawyerProfilePictureId = lawyerProfilePictureId;
    }

    public Integer getLawyerAddressId() {
        return lawyerAddressId;
    }

    public void setLawyerAddressId(Integer lawyerAddressId) {
        this.lawyerAddressId = lawyerAddressId;
    }

    public Integer getLawyerEmailId() {
        return lawyerEmailId;
    }

    public void setLawyerEmailId(Integer lawyerEmailId) {
        this.lawyerEmailId = lawyerEmailId;
    }

    public Integer getLawyerPhoneId() {
        return lawyerPhoneId;
    }

    public void setLawyerPhoneId(Integer lawyerPhoneId) {
        this.lawyerPhoneId = lawyerPhoneId;
    }

    public Object getLawyerEmail() {
        return lawyerEmail;
    }

    public void setLawyerEmail(String lawyerEmail) {
        this.lawyerEmail = lawyerEmail;
    }

    public Object getLawyerPhone() {
        return lawyerPhone;
    }

    public void setLawyerPhone(Object lawyerPhone) {
        this.lawyerPhone = lawyerPhone;
    }

    public LawyerAddress getLawyerAddress() {
        return lawyerAddress;
    }

    public void setLawyerAddress(LawyerAddress lawyerAddress) {
        this.lawyerAddress = lawyerAddress;
    }

    public List<Object> getSelectedLawyerCity() {
        return selectedLawyerCity;
    }

    public void setSelectedLawyerCity(List<Object> selectedLawyerCity) {
        this.selectedLawyerCity = selectedLawyerCity;
    }

    public List<AvailableCity> getAvailableCity() {
        return availableCity;
    }

    public void setAvailableCity(List<AvailableCity> availableCity) {
        this.availableCity = availableCity;
    }

}
