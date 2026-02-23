
package com.causelist.pak.causelistapp.Modal;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CorporateDepartmentList {

    @SerializedName("corporateDepartmentId")
    @Expose
    private Integer corporateDepartmentId;
    @SerializedName("corporateClientId")
    @Expose
    private Integer corporateClientId;
    @SerializedName("corporateDepartmentName")
    @Expose
    private String corporateDepartmentName;
    @SerializedName("corporateDepartmentDescription")
    @Expose
    private String corporateDepartmentDescription;

    @SerializedName("corporateDepartmentContactPerson")
    @Expose
    private String corporateDepartmentContactPerson;
//    @SerializedName("corporateDepartmentContact")
//    @Expose
//    corporateDepartmentContact corporateDepartmentContact;
    @SerializedName("corporateClient")
    @Expose
    corporateClient corporateClient;






    public com.causelist.pak.causelistapp.Modal.corporateClient getCorporateClient() {
        return corporateClient;
    }

    public void setCorporateClient(com.causelist.pak.causelistapp.Modal.corporateClient corporateClient) {
        this.corporateClient = corporateClient;
    }





//    public com.causelist.pak.causelistapp.Modal.corporateDepartmentContact getCorporateDepartmentContact() {
//        return corporateDepartmentContact;
//    }
//
//    public void setCorporateDepartmentContact(com.causelist.pak.causelistapp.Modal.corporateDepartmentContact corporateDepartmentContact) {
//        this.corporateDepartmentContact = corporateDepartmentContact;
//    }












    public Integer getCorporateDepartmentId() {
        return corporateDepartmentId;
    }

    public void setCorporateDepartmentId(Integer corporateDepartmentId) {
        this.corporateDepartmentId = corporateDepartmentId;
    }

    public Integer getCorporateClientId() {
        return corporateClientId;
    }

    public void setCorporateClientId(Integer corporateClientId) {
        this.corporateClientId = corporateClientId;
    }

    public String getCorporateDepartmentName() {
        return corporateDepartmentName;
    }

    public void setCorporateDepartmentName(String corporateDepartmentName) {
        this.corporateDepartmentName = corporateDepartmentName;
    }

    public String getCorporateDepartmentDescription() {
        return corporateDepartmentDescription;
    }

    public void setCorporateDepartmentDescription(String corporateDepartmentDescription) {
        this.corporateDepartmentDescription = corporateDepartmentDescription;
    }

    public String getCorporateDepartmentContactPerson() {
        return corporateDepartmentContactPerson;
    }

    public void setCorporateDepartmentContactPerson(String corporateDepartmentContactPerson) {
        this.corporateDepartmentContactPerson = corporateDepartmentContactPerson;
    }

}
