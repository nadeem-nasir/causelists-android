package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 7/2/2018.
 */

public class UpdateTransforCOurtModel {

    @SerializedName("CourtId")
    @Expose
    private Integer CourtId;

    public Integer getCourtId() {
        return CourtId;
    }

    public void setCourtId(Integer courtId) {
        CourtId = courtId;
    }

    public String getNewCourtName() {
        return NewCourtName;
    }

    public void setNewCourtName(String newCourtName) {
        NewCourtName = newCourtName;
    }

    @SerializedName("NewCourtName")
    @Expose
    private String NewCourtName;

}
