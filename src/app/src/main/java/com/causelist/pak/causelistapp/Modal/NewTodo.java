
package com.causelist.pak.causelistapp.Modal; ;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class NewTodo {

    @SerializedName("toDoListId")
    @Expose
    private String toDoListId;
    @SerializedName("toDoListName")
    @Expose
    private String toDoListName;
    @SerializedName("toDoListDescriptions")
    @Expose
    private String toDoListDescriptions;
    @SerializedName("toDoListReminderDateTime")
    @Expose
    private String toDoListReminderDateTime;

    public String getToDoListId() {
        return toDoListId;
    }

    public void setToDoListId(String toDoListId) {
        this.toDoListId = toDoListId;
    }

    public String getToDoListName() {
        return toDoListName;
    }

    public void setToDoListName(String toDoListName) {
        this.toDoListName = toDoListName;
    }

    public String getToDoListDescriptions() {
        return toDoListDescriptions;
    }

    public void setToDoListDescriptions(String toDoListDescriptions) {
        this.toDoListDescriptions = toDoListDescriptions;
    }

    public String getToDoListReminderDateTime() {
        return toDoListReminderDateTime;
    }

    public void setToDoListReminderDateTime(String toDoListReminderDateTime) {
        this.toDoListReminderDateTime = toDoListReminderDateTime;
    }

}
