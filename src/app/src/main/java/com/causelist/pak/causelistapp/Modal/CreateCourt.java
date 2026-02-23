
package com.causelist.pak.causelistapp.Modal; ;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CreateCourt {

    @SerializedName("courtId")
    @Expose
    private Integer courtId;
    @SerializedName("courtName")
    @Expose
    private String courtName;
    @SerializedName("courtCityId")
    @Expose
    private int courtCityId;
    @SerializedName("lawyerId")
    @Expose
    private Integer lawyerId;

    public Integer getCourtId() {
        return courtId;
    }

    public void setCourtId(Integer courtId) {
        this.courtId = courtId;
    }

    public String getCourtName() {
        return courtName;
    }

    public void setCourtName(String courtName) {
        this.courtName = courtName;
    }

    public int getCourtCityId() {
        return courtCityId;
    }

    public void setCourtCityId(int courtCityId) {
        this.courtCityId = courtCityId;
    }

    public Integer getLawyerId() {
        return lawyerId;
    }

    public void setLawyerId(Integer lawyerId) {
        this.lawyerId = lawyerId;
    }

}
