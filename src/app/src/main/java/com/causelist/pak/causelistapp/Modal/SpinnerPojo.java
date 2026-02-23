package com.causelist.pak.causelistapp.Modal;

/**
 * Created by mubas on 1/14/2018.
 */

public class SpinnerPojo {
    String cityName;
    String defaulttext;
    int cityID;

    public SpinnerPojo() {

    }

    public String getDefaulttext() {
        return defaulttext;
    }

    public void setDefaulttext(String defaulttext) {
        this.defaulttext = defaulttext;
    }


    public SpinnerPojo(int cityID, String cityName) {
        this.cityName = cityName;
        this.cityID = cityID;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public int getCityID() {
        return cityID;
    }

    public void setCityID(int cityID) {
        this.cityID = cityID;
    }

    @Override
    public String toString() {
        return cityName;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof SpinnerPojo) {
            SpinnerPojo c = (SpinnerPojo) obj;
            if (c.getCityName().equals(cityName) && c.getCityID() == cityID) return true;
        }

        return false;
    }


}
