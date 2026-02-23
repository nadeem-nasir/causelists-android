package com.causelist.pak.causelistapp.Modal;

/**
 * Created by mubas on 12/6/2017.
 */

public class DailyCauseModel {

    String CauseName;
    String SubHeading;
    String CauseDescription;
    int MoreDetail;

    public DailyCauseModel(String causeName, String subHeading, String causeDescription, int moreDetail) {
        CauseName = causeName;
        SubHeading = subHeading;
        CauseDescription = causeDescription;
        MoreDetail = moreDetail;
    }
    public DailyCauseModel(String causeName, String subHeading, String causeDescription){
        CauseName = causeName;
        SubHeading = subHeading;
        CauseDescription = causeDescription;
    }

    public String getCauseName() {
        return CauseName;
    }

    public void setCauseName(String causeName) {
        CauseName = causeName;
    }

    public String getSubHeading() {
        return SubHeading;
    }

    public void setSubHeading(String subHeading) {
        SubHeading = subHeading;
    }

    public String getCauseDescription() {
        return CauseDescription;
    }

    public void setCauseDescription(String causeDescription) {
        CauseDescription = causeDescription;
    }

    public int getMoreDetail() {
        return MoreDetail;
    }

    public void setMoreDetail(int moreDetail) {
        MoreDetail = moreDetail;
    }
}
