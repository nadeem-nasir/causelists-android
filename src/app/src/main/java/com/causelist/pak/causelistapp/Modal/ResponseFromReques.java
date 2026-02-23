
package com.causelist.pak.causelistapp.Modal;

;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ResponseFromReques {

    @SerializedName("code")
    @Expose
    private String code;
    @SerializedName("message")
    @Expose
    private String message;


    @SerializedName("data")
    @Expose
    private data Data;

    public data getData() {
        return Data;
    }

    public void setData(data data) {
        Data = data;
    }




    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


}
