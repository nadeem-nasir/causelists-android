package com.causelist.pak.causelistapp.Modal;

/**
 * Created by mubas on 1/9/2018.
 */

public class AddCity {
    String cityName;
    int citySortId;

    public int getCityId() {
        return cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    int cityId;

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public int getCitySortId(int sortId) {
        return citySortId;
    }

    public void setCitySortId(int citySortId) {
        this.citySortId = citySortId;
    }
}
