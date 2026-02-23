package com.causelist.pak.causelistapp.Rest;

import com.causelist.pak.causelistapp.Activity.LoginStuff.AdminModel;
import com.causelist.pak.causelistapp.Activity.LoginStuff.LawyerAccounts;
import com.causelist.pak.causelistapp.Modal.AddCity;
import com.causelist.pak.causelistapp.Modal.AddCorporateClient;
import com.causelist.pak.causelistapp.Modal.ChangeCourtMod;
import com.causelist.pak.causelistapp.Modal.CityModel;
import com.causelist.pak.causelistapp.Modal.ClientName;
import com.causelist.pak.causelistapp.Modal.CompleteDownload;
import com.causelist.pak.causelistapp.Modal.ContactListMod;
import com.causelist.pak.causelistapp.Modal.CorporateClientMod;
import com.causelist.pak.causelistapp.Modal.CorporateDepartmentList;
import com.causelist.pak.causelistapp.Modal.CreateContact;
import com.causelist.pak.causelistapp.Modal.CreateCourt;
import com.causelist.pak.causelistapp.Modal.CreateCourtList;
import com.causelist.pak.causelistapp.Modal.CreateCourtName;
import com.causelist.pak.causelistapp.Modal.CreateOrgMod;
import com.causelist.pak.causelistapp.Modal.DepartmentList;
import com.causelist.pak.causelistapp.Modal.DepartmentType;
import com.causelist.pak.causelistapp.Modal.DeviceId;
import com.causelist.pak.causelistapp.Modal.FinalCreatedSchudle;
import com.causelist.pak.causelistapp.Modal.ForgetPassword;
import com.causelist.pak.causelistapp.Modal.HearingHistory;
import com.causelist.pak.causelistapp.Modal.LawyerProfile11;
import com.causelist.pak.causelistapp.Modal.Login;
import com.causelist.pak.causelistapp.Modal.LoginMod;
import com.causelist.pak.causelistapp.Modal.MyNewClient;
import com.causelist.pak.causelistapp.Modal.MyScheduleList;
import com.causelist.pak.causelistapp.Modal.NewClerck;
import com.causelist.pak.causelistapp.Modal.NewDept;
import com.causelist.pak.causelistapp.Modal.NewTodo;
import com.causelist.pak.causelistapp.Modal.PendingAmount;
import com.causelist.pak.causelistapp.Modal.PendingAmountClient;
import com.causelist.pak.causelistapp.Modal.RefreshToken;
import com.causelist.pak.causelistapp.Modal.ScheduleType;
import com.causelist.pak.causelistapp.Modal.SignUp;
import com.causelist.pak.causelistapp.Modal.TodayCase1;
import com.causelist.pak.causelistapp.Modal.UpdateChangeCourt;
import com.causelist.pak.causelistapp.Modal.UpdateDailyCaseList;
import com.causelist.pak.causelistapp.Modal.UpdateHistory;
import com.causelist.pak.causelistapp.Modal.UpdateTransforCOurtModel;

import java.util.ArrayList;
import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;

/**
 * Created by mubas on 12/24/2017.
 */

public interface APIService {

    @GET("api/CaseNote/Case/{caseId}")
    Call<CompleteDownload[]> dwomloadImages(@Path("caseId") int caseId);

    @POST("Account/Token")
    Call<LoginMod> refreshToken(@Body RefreshToken refreshToken);

    @POST("Account/Registration")
    Call<ResponseBody> saveSignUp(@Body SignUp signUp);

    @POST("Account/Token")
    Call<LoginMod> Login(@Body Login loginMod);

    @GET("api/City")
    Call<CityModel[]> getCities();


    @POST("api/City")
    Call<ResponseBody> addNewCity(@Body AddCity addCity);

    @PUT("api/City")
    Call<ResponseBody> updateCity(@Body AddCity addCity);

    @DELETE("api/City/{id}")
    Call<Void> deleteCity(@Path("id") int id);

    @POST("api/Courts")
    Call<ResponseBody> addCourt(@Body CreateCourt createCourt);

    @GET("api/Courts/{id}")
    Call<CreateCourtList[]> getCourts(String OAuth, @Path("id") int id);

    @PUT("api/Courts")
    Call<Void> updateCourts(@Body CreateCourtList createCourtList);

    @GET("api/Courts/{pageNumber}/{pageSize}")
    Call<CreateCourtName[]> getCourt(@Path("pageNumber") int pageNumber, @Path("pageSize") int pageSize);

    @DELETE("api/Courts/{id}")
    Call<Void> deleteCourt(@Path("id") int id);


    @POST("api/Clerck")
    Call<NewClerck> newClerk(@Body NewClerck clerck);

    @GET("api/Clerck")
    Call<NewClerck[]> clerckList();

    @DELETE("api/Clerck/{id}")
    Call<Void> deleteClerck(@Path("id") int id);

    @DELETE("api/Clerck/{id}")
    Call<Void> deleteShchudle(@Path("id") int id);

    //
    @PUT("api/Clerck")
    Call<Void> updateClerck(@Body NewClerck updateClerck);

    @POST("api/Client")
    Call<MyNewClient> createClient(@Body MyNewClient myClient);


    @GET("api/Client/{pageNumber}/{pageSize}")
    Call<ClientName[]> clientList(@Path("pageNumber") int pageNumber, @Path("pageSize") int pageSize);

    @DELETE("api/Client/{id}")
    Call<Void> newdeleteClient(@Path("id") int id);

    @PUT("api/Client")
    Call<Void> updateClient(@Body MyNewClient myUpdateClient);

    @GET("api/Client/ClientType/{clientTypeId}")
    Call<ClientName[]> privateClient(@Path("clientTypeId") int clientTypeId);

    @GET("api/Client/ClientType/{clientTypeId}")
    Call<ClientName[]> corporateClient(@Path("clientTypeId") int clientTypeId);

    @GET("api/Client/ClientDepartment/{clientId}")
    Call<DepartmentList[]> DeptName(@Path("clientId") int clientId);


    @POST("api/ToDoList")
    Call<NewTodo> createTodo(@Body NewTodo newTodo);

    @PUT("api/ToDoList")
    Call<Void> updateTodo(@Body NewTodo newTodo);

    @GET("api/ToDoList")
    Call<NewTodo[]> todoList();

    @DELETE("api/ToDoList/{id}")
    Call<Void> deleteTodo(@Path("id") String id);


    @POST("api/Client/ClientDepartment")
    Call<NewDept> createDept(@Body NewDept newDept);

    @GET("api/CaseSchedule/CaseScheduleType")
    Call<ScheduleType[]> createScheduleType();

    @GET("api/Case/NotificationByDepartment/{departmentId}")
    Call<ResponseBody> sendNotification(@Path("departmentId") int departmentId);


    @GET("api/Client/ClientDepartment/{clientId}")
    Call<DepartmentType[]> createDepartmentType(@Path("clientId") int clientId);

    @POST("api/CaseSchedule")
    Call<ResponseBody> clientSchudle(@Body ArrayList<FinalCreatedSchudle> newSch);

    @GET("api/CaseSchedule/ClientSchedule/{id}")
    Call<MyScheduleList[]> scheduleList(@Path("id") int schudleId);

    @DELETE("api/CaseSchedule/{id}")
    Call<Void> deleteSchedule(@Path("id") int id);

    @GET("api/lawyers")
    Call<LawyerProfile11> mylawyerProfile();

    @PUT("api/lawyers")
    Call<Void> updatelawyerProfile(@Body LawyerProfile11 updateProfile);

    @GET("api/Account")
    Call<LawyerAccounts> mylawyerAccount();

    @POST("api/Case")
    Call<TodayCase1> myTodayCase(@Body TodayCase1 todayCase);

    @GET("api/case/{pageNumber}/{pageSize}/{searchString}")
    Call<TodayCase1[]> todayCasesList(@Path("pageNumber") int pageNumber, @Path("pageSize") int pageSize, @Path("searchString") String searchString);

    @DELETE("api/Case/{id}")
    Call<Void> deleteTodayCase(@Path("id") int id);

    @PUT("api/Case")
    Call<ResponseBody> updateTodayCase(@Body TodayCase1 todayCase);

    @Multipart
    @POST("api/CaseNote")
    Call<ResponseBody> FileUploadService(
            @Part("noteDescriptions") RequestBody description,
            @Part("noteId") RequestBody noteId,
            @Part("caseId") RequestBody caseId,
            @Part List<MultipartBody.Part> noteFiles
//            @Part MultipartBody.Part noteFiles
//            @Part MultipartBody.Part noteFiles2
//            @PartMap Map<String,TypedFile> Files
//            @Body MultipartTypedOutput noteFiles
//            @Part MultipartBody.Part noteFiles2
//           @Part(MultipartBody.Part) RequestBody
//            @Part("noteFiles\"; filename=\"pp.png\" ")RequestBody noteFiles
//            @Part("noteFiles") RequestBody noteFiles
//            @Part MultipartBody.Part noteFiles

    );


    @Multipart
    @POST("api/lawyers/UploadProfilePictureAsync")
    Call<ResponseBody> profileImage(
            @Part MultipartBody.Part profilePictureFile
    );


    @Multipart
    @POST("api/CaseNote")
    Call<ResponseBody> FileSingleImage(
            @Part("noteDescriptions") RequestBody description,
            @Part("noteId") RequestBody noteId,
            @Part("caseId") RequestBody caseId,
            @Part MultipartBody.Part noteFiles
    );

    Call<ResponseBody> FileUploadServiceSingle(
            @Part("noteDescriptions") RequestBody description,
            @Part("noteId") RequestBody noteId,
            @Part("caseId") RequestBody caseId,
//
            @Part MultipartBody.Part noteFiles
    );

    @GET("api/CaseHearingHistory/{caseId}/{pageNumber}/{pageSize}")
    Call<HearingHistory[]> myHistory(@Path("caseId") int caseId, @Path("pageNumber") int pageNumber,
                                     @Path("pageSize") int pageSize);

    @DELETE("api/CaseHearingHistory/{id}")
    Call<Void> deleteHistory(@Path("id") int id);


    @GET("api/Case/Causelist/{CaseNextDate}")
    Call<TodayCase1[]> myTocauseList(@Path("CaseNextDate") String CaseNextDate);

    @GET("api/Case/CasePendingNextDate/{CaseNextDate}")
    Call<TodayCase1[]> pendingCaseNextDate(@Path("CaseNextDate") String CaseNextDate);

    @PATCH("api/Case/PatchCaseHearing/{caseId}")
    Call<UpdateDailyCaseList> updateDailyCases(@Path("caseId") int caseId, @Body ArrayList<UpdateDailyCaseList> updateDailyCaseList);

    @GET("api/Case/Court/{courtId}")
    Call<ChangeCourtMod[]> changeCourt(@Path("courtId") int courtId);

    @PUT("api/Case/Court")
    Call<Void> updateCourt(@Body UpdateChangeCourt updateChangeCourt);

    @GET("api/Case/Client")
    Call<PendingAmount[]> getPendingAmount();

    @PUT("api/Case/Client")
    Call<Void> UpdatePendingAmount(@Body PendingAmount pendingAmount);

    @POST("api/organizations")
    Call<CreateOrgMod> createOrganization(@Body CreateOrgMod createOrgMod);

    @GET("api/organizations")
    Call<CreateOrgMod[]> getOrgName();

    @DELETE("api/organizations/{id}")
    Call<Void> DeleteOrgName(@Path("id") int id);

    @PUT("api/organizations/JoinOrganization")
    Call<Void> UpdateOrg(@Body CreateOrgMod createOrgMod);


    @GET("api/Dashboard/{CaseNextDate}")
    Call<TodayCase1[]> myTodayCase(@Path("CaseNextDate") String CaseNextDate);

    //    @GET("api/dashboard/casefilter?")
//    Call<DashboardToday[]> searchToday(@Query("caseDateFirst") String value, @Query("page") int page,
//                                       @Query("size") int size);
    @GET("api/Dashboard/{CaseNextDate}")
    Call<TodayCase1[]> searchToday(@Path("CaseNextDate") String caseNextDate);


    @GET("api/Dashboard/Latest")
    Call<TodayCase1[]> myLatestCases();


    @GET("api/Dashboard/Sensitive")
    Call<TodayCase1[]> mySensitiveCases();


    @GET("api/Dashboard/{ClientTypeId}")
    Call<CorporateClientMod[]> myCorporateClient(@Path("ClientTypeId") int clientTypeId);

    @GET("api/Dashboard/ClientsWithPendingAmount")
    Call<PendingAmount[]> myclientWithPendingAmount();

    @PUT("api/CaseHearingHistory")
    Call<Void> updateHistory(@Body UpdateHistory updateHistory);

    @GET("api/Case/GetCaseByPhoneNumber/{phoneNumber}")
    Call<TodayCase1[]> publicDashboard(@Path("phoneNumber") String phoneNumber);


    @DELETE("/api/CaseNote/{id}")
    Call<Void> deleteNotes(@Path("id") int id);


    @POST("Account/ForgotPassword")
    Call<ResponseBody> forgotPassword(@Body ForgetPassword forgetPassword);

    @POST("api/User")
    Call<ResponseBody> AppId(@Body DeviceId deviceId);

    @GET("api/Case/NotificationByCase/{id}")
    Call<ResponseBody> caseEmail(@Path("id") int id);

    @GET("api/Case/NotificationByClient/{id}")
    Call<ResponseBody> clientEmail(@Path("id") int id);

    @PUT("api/Case/Court/{caseId}")
    Call<ResponseBody> updatedTransforCourt(@Body UpdateTransforCOurtModel updateTransforCOurtModel, @Path("caseId") int caseId);

    @POST("api/CorporateDepartments")
    Call<AddCorporateClient> createDepartment(@Body AddCorporateClient addCorporateClient);

    @PUT("api/CorporateDepartments")
    Call<ResponseBody> updateDepartment(@Body AddCorporateClient addCorporateClient);

    @GET("api/CorporateDepartments/department")
    Call<CorporateDepartmentList[]> listDepartment();

    @POST("api/corporatedepartmentcontact/")
    Call<CreateContact> adDContact(@Body CreateContact createContact);

    @PUT("/api/corporatedepartmentcontact")
    Call<ResponseBody> updateContact(@Body ContactListMod createContact);

    @GET("api/corporatedepartmentcontact/department/{id}")
    Call<ContactListMod[]> contactList(@Path("id") int id);

    @GET("api/CorporateDepartments/{pageNumber}/{pageSize}/{departmentId}")
    Call<TodayCase1[]> getContactCases(@Path("pageNumber") int pageNumber, @Path("pageSize") int pageSize, @Path("departmentId") int departmentId);

    //only for admin
    @PUT("api/SystemAdmin/userinfo")
    Call<ResponseBody> adminUse(@Body AdminModel adminModel);

    //reopen the case
    @PUT("api/Case/MarkCaseOpen/{caseId}")
    Call<ResponseBody> markAsOpen(@Path("caseId") int caseId);

    //mark as decided case
    @PUT("api/Case/MarkCaseClose/{caseId}")
    Call<ResponseBody> decidedCases(@Path("caseId") int caseId);

    //all decided cases list
    @GET("api/Case/CaseCloseList/{pageNumber}/{pageSize}")
    Call<TodayCase1[]> decidedCasesList(@Path("pageNumber") int pageNumber, @Path("pageSize") int pageSize);

}


