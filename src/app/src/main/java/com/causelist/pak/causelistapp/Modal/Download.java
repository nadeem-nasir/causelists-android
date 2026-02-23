
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Download {

    @SerializedName("noteId")
    @Expose
    private Integer noteId;
    @SerializedName("caseId")
    @Expose
    private Integer caseId;
    @SerializedName("noteDescriptions")
    @Expose
    private String noteDescriptions;
    @SerializedName("noteCreationDate")
    @Expose
    private String noteCreationDate;
    @SerializedName("noteDeletedDate")
    @Expose
    private Object noteDeletedDate;

    public Integer getNoteId() {
        return noteId;
    }

    public void setNoteId(Integer noteId) {
        this.noteId = noteId;
    }

    public Integer getCaseId() {
        return caseId;
    }

    public void setCaseId(Integer caseId) {
        this.caseId = caseId;
    }

    public String getNoteDescriptions() {
        return noteDescriptions;
    }

    public void setNoteDescriptions(String noteDescriptions) {
        this.noteDescriptions = noteDescriptions;
    }

    public String getNoteCreationDate() {
        return noteCreationDate;
    }

    public void setNoteCreationDate(String noteCreationDate) {
        this.noteCreationDate = noteCreationDate;
    }

    public Object getNoteDeletedDate() {
        return noteDeletedDate;
    }

    public void setNoteDeletedDate(Object noteDeletedDate) {
        this.noteDeletedDate = noteDeletedDate;
    }

}
