
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CreateOrgMod {

    @SerializedName("organizationId")
    @Expose
    private Integer organizationId;

    public Integer getLawyerId() {
        return LawyerId;
    }

    public void setLawyerId(Integer lawyerId) {
        LawyerId = lawyerId;
    }

    @SerializedName("LawyerId")
    @Expose
    private Integer LawyerId;

    @SerializedName("organizationName")
    @Expose
    private String organizationName;
    @SerializedName("organizationSortId")
    @Expose
    private Integer organizationSortId;

    public Integer getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(Integer organizationId) {
        this.organizationId = organizationId;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public Integer getOrganizationSortId() {
        return organizationSortId;
    }

    public void setOrganizationSortId(Integer organizationSortId) {
        this.organizationSortId = organizationSortId;
    }

}
