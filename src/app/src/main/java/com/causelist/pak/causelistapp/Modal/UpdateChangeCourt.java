
package com.causelist.pak.causelistapp.Modal;

import java.util.List;

import com.causelist.pak.causelistapp.Adapter.UmarMod;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UpdateChangeCourt {

    @SerializedName("currentSelectedCourt")
    @Expose
    private CourtName currentSelectedCourt;

    @SerializedName("newSelectedCourt")
    @Expose
    private CourtName newSelectedCourt;

    @SerializedName("selectedCaseList")
    @Expose
    private List<UmarMod> selectedCaseList = null;

    public CourtName getCurrentSelectedCourt() {
        return currentSelectedCourt;
    }

    public void setCurrentSelectedCourt(CourtName currentSelectedCourt) {
        this.currentSelectedCourt = currentSelectedCourt;
    }

    public CourtName getNewSelectedCourt() {
        return newSelectedCourt;
    }

    public void setNewSelectedCourt(CourtName newSelectedCourt) {
        this.newSelectedCourt = newSelectedCourt;
    }

    public List<UmarMod> getSelectedCaseList() {
        return selectedCaseList;
    }

    public void setSelectedCaseList(List<UmarMod> selectedCaseList) {
        this.selectedCaseList = selectedCaseList;
    }

}
