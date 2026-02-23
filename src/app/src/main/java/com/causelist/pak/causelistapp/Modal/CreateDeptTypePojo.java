package com.causelist.pak.causelistapp.Modal;

/**
 * Created by mubas on 1/30/2018.
 */

public class CreateDeptTypePojo {
    String DeptName;

    public CreateDeptTypePojo(String deptName) {
        DeptName = deptName;
    }

    public void setDeptName(String deptName) {
        DeptName = deptName;
    }

    public String getDeptName() {
        return DeptName;
    }
    @Override
    public boolean equals(Object obj) {
        if(obj instanceof CreateDeptTypePojo){
            CreateDeptTypePojo d = (CreateDeptTypePojo) obj;
            if(d.getDeptName().equals(DeptName)) return true;
        }

        return false;
    }
}
