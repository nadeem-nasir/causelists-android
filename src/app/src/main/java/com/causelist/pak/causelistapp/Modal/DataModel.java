package com.causelist.pak.causelistapp.Modal;

/**
 * Created by mubas on 12/5/2017.
 */

public class DataModel {
     String date;
    String description;

    public DataModel(String date, String description) {
        this.date = date;
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
