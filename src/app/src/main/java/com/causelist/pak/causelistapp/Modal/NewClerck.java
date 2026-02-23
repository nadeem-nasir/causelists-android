
package com.causelist.pak.causelistapp.Modal; ;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class NewClerck {

    @SerializedName("clerckId")
    @Expose
    private Integer clerckId;
    @SerializedName("clerckName")
    @Expose
    private String clerckName;
    @SerializedName("clerckEmail")
    @Expose
    private ClerckEmail clerckEmail;
    @SerializedName("clerckPhone")
    @Expose
    private ClerckPhone clerckPhone;
    @SerializedName("password")
    @Expose
    private String password;
    @SerializedName("confirmPassword")
    @Expose
    private String confirmPassword;

    public int getUserChannel() {
        return userChannel;
    }

    public void setUserChannel(int userChannel) {
        this.userChannel = userChannel;
    }

    @SerializedName("userChannel")
    @Expose
    private int userChannel;

    public Integer getClerckId() {
        return clerckId;
    }

    public void setClerckId(Integer clerckId) {
        this.clerckId = clerckId;
    }

    public String getClerckName() {
        return clerckName;
    }

    public void setClerckName(String clerckName) {
        this.clerckName = clerckName;
    }

    public ClerckEmail getClerckEmail() {
        return clerckEmail;
    }

    public void setClerckEmail(ClerckEmail clerckEmail) {
        this.clerckEmail = clerckEmail;
    }

    public ClerckPhone getClerckPhone() {
        return clerckPhone;
    }

    public void setClerckPhone(ClerckPhone clerckPhone) {
        this.clerckPhone = clerckPhone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

}
