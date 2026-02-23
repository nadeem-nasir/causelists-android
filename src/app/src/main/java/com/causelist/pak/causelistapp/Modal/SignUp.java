package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by mubas on 12/23/2017.
 */

public class SignUp {


    @SerializedName("userTypes")
    @Expose
    public int userTypes;

    @SerializedName("Name")
    @Expose
    public String Name;

    @SerializedName("Email")
    @Expose
    public String Email;

    @SerializedName("Password")
    @Expose
    public String Password;

    @SerializedName("ConfirmPassword")
    @Expose
    public String ConfirmPassword;


    @SerializedName("MobilePhoneNumber")
    @Expose
    public String MobilePhoneNumber;

    @SerializedName("SecurityCode")
    @Expose
    public String SecurityCode;

    @SerializedName("exception")
    @Expose
    public String exception;

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @SerializedName("errorMessage")
    @Expose
    public String errorMessage;


    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getConfirmPassword() {
        return ConfirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        ConfirmPassword = confirmPassword;
    }

    public String getMobilePhoneNumber() {
        return MobilePhoneNumber;
    }

    public void setMobilePhoneNumber(String mobilePhoneNumber) {
        MobilePhoneNumber = mobilePhoneNumber;
    }

    public String getSecurityCode() {
        return SecurityCode;
    }

    public void setSecurityCode(String securityCode) {
        SecurityCode = securityCode;
    }

    public int getUserTypes() {
        return userTypes;
    }

    public void setUserTypes(int userTypes) {
        this.userTypes = userTypes;
    }
}
