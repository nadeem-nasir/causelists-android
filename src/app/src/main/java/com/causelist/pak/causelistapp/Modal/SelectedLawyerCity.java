package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/**
 * Created by mubas on 2/1/2018.
 */

public class SelectedLawyerCity {


    @SerializedName("label")
    @Expose
    String label;

    @SerializedName("value")
    @Expose
    String value;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
