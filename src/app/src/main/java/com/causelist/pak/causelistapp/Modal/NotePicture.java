
package com.causelist.pak.causelistapp.Modal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class NotePicture {

    @SerializedName("noteId")
    @Expose
    private Integer noteId;
    @SerializedName("pictureMimeType")
    @Expose
    private String pictureMimeType;
    @SerializedName("pictureFilename")
    @Expose
    private String pictureFilename;
    @SerializedName("originalFilename")
    @Expose
    private String originalFilename;
    @SerializedName("fileExtension")
    @Expose
    private String fileExtension;
    @SerializedName("relativePictureUrl")
    @Expose
    private String relativePictureUrl;
    @SerializedName("absolutePictureUrl")
    @Expose
    private String absolutePictureUrl;

    public Integer getNoteId() {
        return noteId;
    }

    public void setNoteId(Integer noteId) {
        this.noteId = noteId;
    }

    public String getPictureMimeType() {
        return pictureMimeType;
    }

    public void setPictureMimeType(String pictureMimeType) {
        this.pictureMimeType = pictureMimeType;
    }

    public String getPictureFilename() {
        return pictureFilename;
    }

    public void setPictureFilename(String pictureFilename) {
        this.pictureFilename = pictureFilename;
    }

    public String getOriginalFilename() {
        return originalFilename;
    }

    public void setOriginalFilename(String originalFilename) {
        this.originalFilename = originalFilename;
    }

    public String getFileExtension() {
        return fileExtension;
    }

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }

    public String getRelativePictureUrl() {
        return relativePictureUrl;
    }

    public void setRelativePictureUrl(String relativePictureUrl) {
        this.relativePictureUrl = relativePictureUrl;
    }

    public String getAbsolutePictureUrl() {
        return absolutePictureUrl;
    }

    public void setAbsolutePictureUrl(String absolutePictureUrl) {
        this.absolutePictureUrl = absolutePictureUrl;
    }

}
