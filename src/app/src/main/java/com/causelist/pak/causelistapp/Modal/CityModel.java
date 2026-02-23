package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

;

public class CityModel {
    @SerializedName("cityId")
    @Expose
    private Integer cityId;
    @SerializedName("cityName")
    @Expose
    private String cityName;
    @SerializedName("citySortId")
    @Expose
    private Integer citySortId;
    @SerializedName("court")
    @Expose
    private List<Object> court = null;
    @SerializedName("lawyerCity")
    @Expose
    private List<Object> lawyerCity = null;

//    public CityModel(int cityId, String cityName) {
//        this.cityId=cityId;
//        this.cityName=cityName;
//    }

    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public Integer getCitySortId() {
        return citySortId;
    }

    public void setCitySortId(Integer citySortId) {
        this.citySortId = citySortId;
    }

    public List<Object> getCourt() {
        return court;
    }

    public void setCourt(List<Object> court) {
        this.court = court;
    }

    public List<Object> getLawyerCity() {
        return lawyerCity;
    }

    public void setLawyerCity(List<Object> lawyerCity) {
        this.lawyerCity = lawyerCity;
    }

}
