package com.causelist.pak.causelistapp.Fragments;

/**
 * Created by Mubashir a on 4/3/2018.
 */

public interface FragClerkAndClients {
        void sendDataBack(int clientID,int clientNameId,int clerckNameId,int Deptid,String ClientTypeName,String ClerckName,String DeptName);
        void privateClient(int clientID,int clientNameId,int clerckNameId,String ClientTypeName,String ClerckName);
        void sendCaseDetails(int courtId,String courtName,String caseName,String caseDesp,String caseProceding,String caseShelfNumber);
        void sendUpdateCaseDetails(int caseId,int courtId,String courtName,String caseName,String caseDesp,String caseProceding,String caseShelfNumber);
        void sendCasePayment(int settleAmount, int paidAmount,int remainingAmount);
        void sendCaseEvents(String nextDate,String preDate,String creationDate,String caseReminder,boolean caseSensitive);
        void sendCounselData(String counselPhone,String counsenalName);

    }

