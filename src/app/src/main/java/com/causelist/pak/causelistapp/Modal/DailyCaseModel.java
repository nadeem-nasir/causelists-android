package com.causelist.pak.causelistapp.Modal;

/**
 * Created by mubas on 1/4/2018.
 */

public class DailyCaseModel {



    String casePreviousDate,caseName,caseCourtName,caseProcedding,caseNextDate;

    public DailyCaseModel(String casePreviousDate, String caseName, String caseCourtName, String caseProcedding, String caseNextDate) {
        this.casePreviousDate = casePreviousDate;
        this.caseName = caseName;
        this.caseCourtName = caseCourtName;
        this.caseProcedding = caseProcedding;
        this.caseNextDate = caseNextDate;
    }

    public String getCasePreviousDate() {
        return casePreviousDate;
    }

    public void setCasePreviousDate(String casePreviousDate) {
        this.casePreviousDate = casePreviousDate;
    }

    public String getCaseName() {
        return caseName;
    }

    public void setCaseName(String caseName) {
        this.caseName = caseName;
    }

    public String getCaseCourtName() {
        return caseCourtName;
    }

    public void setCaseCourtName(String caseCourtName) {
        this.caseCourtName = caseCourtName;
    }

    public String getCaseProcedding() {
        return caseProcedding;
    }

    public void setCaseProcedding(String caseProcedding) {
        this.caseProcedding = caseProcedding;
    }

    public String getCaseNextDate() {
        return caseNextDate;
    }

    public void setCaseNextDate(String caseNextDate) {
        this.caseNextDate = caseNextDate;
    }
}



