package com.causelist.pak.causelistapp.Adapter;

import com.causelist.pak.causelistapp.Modal.NotePicture;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by Mubashir a on 5/14/2018.
 */

public class CompleteDownload1 {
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
    @SerializedName("notePicture")
    @Expose
    private List<NotePicture> notePicture = null;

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

    public List<NotePicture> getNotePicture() {
        return notePicture;
    }

    public void setNotePicture(List<NotePicture> notePicture) {
        this.notePicture = notePicture;
    }

}
