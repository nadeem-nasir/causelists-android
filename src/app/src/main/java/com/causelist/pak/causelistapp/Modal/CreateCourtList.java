
package com.causelist.pak.causelistapp.Modal; ;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CreateCourtList {

    @SerializedName("courtId")
    @Expose
    private Integer courtId;
    @SerializedName("courtName")
    @Expose
    private String courtName;
    @SerializedName("courtCityId")
    @Expose
    private Integer courtCityId;
    @SerializedName("lawyerId")
    @Expose
    private Integer lawyerId;
    @SerializedName("lawyerCourt")
    @Expose
    private List<Object> lawyerCourt = null;
//    @SerializedName("courtCity")
//    @Expose
//    private CourtCity courtCity;
    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;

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

    public Integer getCourtCityId() {
        return courtCityId;
    }

    public void setCourtCityId(Integer courtCityId) {
        this.courtCityId = courtCityId;
    }

    public Integer getLawyerId() {
        return lawyerId;
    }

    public void setLawyerId(Integer lawyerId) {
        this.lawyerId = lawyerId;
    }

    public List<Object> getLawyerCourt() {
        return lawyerCourt;
    }

    public void setLawyerCourt(List<Object> lawyerCourt) {
        this.lawyerCourt = lawyerCourt;
    }

//    public CourtCity getCourtCity() {
//        return courtCity;
//    }
//
//    public void setCourtCity(CourtCity courtCity) {
//        this.courtCity = courtCity;
//    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

}
