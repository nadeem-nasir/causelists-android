package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by Mubashir a on 3/16/2018.
 */

public class SelectedCaseList {


    public UpdateCase getCaseCourt() {
        return caseCourt;
    }

    public void setCaseCourt(UpdateCase caseCourt) {
        this.caseCourt = caseCourt;
    }

    @SerializedName("caseId")
    @Expose
    private UpdateCase caseCourt;


}
