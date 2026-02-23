
package com.causelist.pak.causelistapp.Modal; ;

import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CreateCourtName {

    @SerializedName("courtId")
    @Expose
    private Integer courtId;
    @SerializedName("courtName")
    @Expose
    private String courtName;

    public String courtCityName() {
        return courtCityName;
    }

    public void courtCityName(String cityCourtName) {
        this.courtCityName = cityCourtName;
    }

    @SerializedName("courtCityName")
    @Expose
    private String courtCityName;

    @SerializedName("courtCityId")
    @Expose
    private int courtCityId;
    @SerializedName("lawyerId")
    @Expose
    private Integer lawyerId;
    @SerializedName("lawyerCourt")
    @Expose
    private List<Object> lawyerCourt = null;
    @SerializedName("courtCity")
    @Expose
    private Object courtCity;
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

    public List<Object> getLawyerCourt() {
        return lawyerCourt;
    }

    public void setLawyerCourt(List<Object> lawyerCourt) {
        this.lawyerCourt = lawyerCourt;
    }

    public Object getCourtCity() {
        return courtCity;
    }

    public void setCourtCity(Object courtCity) {
        this.courtCity = courtCity;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

}
