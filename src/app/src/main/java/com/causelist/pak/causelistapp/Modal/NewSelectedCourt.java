package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 3/16/2018.
 */

public class NewSelectedCourt {

    public CourtName getCaseCourt() {
        return caseCourt;
    }

    public void setCaseCourt(CourtName caseCourt) {
        this.caseCourt = caseCourt;
    }

    @SerializedName("courtId")
    @Expose
    private CourtName caseCourt;




}
