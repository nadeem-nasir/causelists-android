
package com.causelist.pak.causelistapp.Activity.LoginStuff;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class LawyerAccounts {

    @SerializedName("currentUserFullName")
    @Expose
    private String currentUserFullName;
    @SerializedName("currentUserName")
    @Expose
    private String currentUserName;
    @SerializedName("currentUserEmail")
    @Expose
    private String currentUserEmail;
    @SerializedName("currentUserId")
    @Expose
    private Integer currentUserId;
    @SerializedName("currentUserExpiryDateTime")
    @Expose
    private String currentUserExpiryDateTime;
    @SerializedName("isCurrentUserExpiry")
    @Expose
    private Boolean isCurrentUserExpiry;
    @SerializedName("isCurrentUserCorporateClient")
    @Expose
    private Boolean isCurrentUserCorporateClient;
    @SerializedName("isCurrentUserLawyersOrClerk")
    @Expose
    private Boolean isCurrentUserLawyersOrClerk;
    @SerializedName("isDisplayPurchaseMessage")
    @Expose
    private Boolean isDisplayPurchaseMessage;
    @SerializedName("isCurrentUserAdmin")
    @Expose
    private Boolean isCurrentUserAdmin;

    public String getCurrentUserFullName() {
        return currentUserFullName;
    }

    public void setCurrentUserFullName(String currentUserFullName) {
        this.currentUserFullName = currentUserFullName;
    }

    public String getCurrentUserName() {
        return currentUserName;
    }

    public void setCurrentUserName(String currentUserName) {
        this.currentUserName = currentUserName;
    }

    public String getCurrentUserEmail() {
        return currentUserEmail;
    }

    public void setCurrentUserEmail(String currentUserEmail) {
        this.currentUserEmail = currentUserEmail;
    }

    public Integer getCurrentUserId() {
        return currentUserId;
    }

    public void setCurrentUserId(Integer currentUserId) {
        this.currentUserId = currentUserId;
    }

    public String getCurrentUserExpiryDateTime() {
        return currentUserExpiryDateTime;
    }

    public void setCurrentUserExpiryDateTime(String currentUserExpiryDateTime) {
        this.currentUserExpiryDateTime = currentUserExpiryDateTime;
    }

    public Boolean getIsCurrentUserExpiry() {
        return isCurrentUserExpiry;
    }

    public void setIsCurrentUserExpiry(Boolean isCurrentUserExpiry) {
        this.isCurrentUserExpiry = isCurrentUserExpiry;
    }

    public Boolean getIsCurrentUserCorporateClient() {
        return isCurrentUserCorporateClient;
    }

    public void setIsCurrentUserCorporateClient(Boolean isCurrentUserCorporateClient) {
        this.isCurrentUserCorporateClient = isCurrentUserCorporateClient;
    }

    public Boolean getIsCurrentUserLawyersOrClerk() {
        return isCurrentUserLawyersOrClerk;
    }

    public void setIsCurrentUserLawyersOrClerk(Boolean isCurrentUserLawyersOrClerk) {
        this.isCurrentUserLawyersOrClerk = isCurrentUserLawyersOrClerk;
    }

    public Boolean getIsDisplayPurchaseMessage() {
        return isDisplayPurchaseMessage;
    }

    public void setIsDisplayPurchaseMessage(Boolean isDisplayPurchaseMessage) {
        this.isDisplayPurchaseMessage = isDisplayPurchaseMessage;
    }

    public Boolean getIsCurrentUserAdmin() {
        return isCurrentUserAdmin;
    }

    public void setIsCurrentUserAdmin(Boolean isCurrentUserAdmin) {
        this.isCurrentUserAdmin = isCurrentUserAdmin;
    }

}
