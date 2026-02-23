
package com.causelist.pak.causelistapp.Adapter;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UmarMod {

    public UmarMod(int caseId) {
        this.caseId = caseId;
    }

    public int getCaseId() {
        return caseId;
    }

    public void setCaseId(int caseId) {
        this.caseId = caseId;
    }

    @SerializedName("caseId")
    @Expose
    private int caseId;



}
