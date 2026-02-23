package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by mubas on 12/29/2017.
 */

public class Cities {

    @SerializedName("cityId")
    @Expose
    int cityId;

    @SerializedName("cityName")
    @Expose
    String cityName;

    @SerializedName("citySortId")
    @Expose
    int citySortId;

    @SerializedName("court")
    @Expose
    String court;


    public void setCourt(String court) {
        this.court = court;
    }

    public String getLgawyerCity() {
        return lgawyerCity;
    }

    public void setLgawyerCity(String lgawyerCity) {
        this.lgawyerCity = lgawyerCity;
    }

    @SerializedName("lawyerCity")
    @Expose
    String lgawyerCity;

    public int getCityId() {
        return cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public int getCitySortId() {
        return citySortId;
    }

    public void setCitySortId(int citySortId) {
        this.citySortId = citySortId;
    }

}