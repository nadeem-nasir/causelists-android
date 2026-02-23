package com.causelist.pak.causelistapp.Modal;

/**
 * Created by mubas on 1/2/2018.
 */

public class City {
    public City(String cityName) {
        this.cityName = cityName;
    }

    String cityName;
    String cityCourt;

    public City(String cityName, String cityCourt) {
        this.cityName = cityName;
        this.cityCourt = cityCourt;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getCityCourt() {
        return cityCourt;
    }

    public void setCityCourt(String cityCourt) {
        this.cityCourt = cityCourt;
    }
}
