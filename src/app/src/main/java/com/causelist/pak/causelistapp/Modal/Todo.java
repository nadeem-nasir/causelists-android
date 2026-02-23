package com.causelist.pak.causelistapp.Modal;

/**
 * Created by mubas on 1/2/2018.
 */

public class Todo {
    String todoName;
    String todoDesp;
    String todoDate;

    public Todo(String todoName, String todoDesp, String todoDate) {
        this.todoName = todoName;
        this.todoDesp = todoDesp;
        this.todoDate = todoDate;
    }

    public String getTodoName() {
        return todoName;
    }

    public void setTodoName(String todoName) {
        this.todoName = todoName;
    }

    public String getTodoDesp() {
        return todoDesp;
    }

    public void setTodoDesp(String todoDesp) {
        this.todoDesp = todoDesp;
    }

    public String getTodoDate() {
        return todoDate;
    }

    public void setTodoDate(String todoDate) {
        this.todoDate = todoDate;
    }
}
