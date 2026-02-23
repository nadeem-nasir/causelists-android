package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 3/16/2018.
 */

public class CurrentSelectedCourt {


    public CourtName getCourtName() {
        return courtName;
    }

    public void setCourtName(CourtName courtName) {
        this.courtName = courtName;
    }

    @SerializedName("courtId")
    @Expose
    private CourtName courtName;





}
