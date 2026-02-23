package com.causelist.pak.causelistapp.Adapter;

import android.content.Context;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.causelist.pak.causelistapp.Activity.general.Toasts;
import com.causelist.pak.causelistapp.Modal.CompleteDownload;
import com.causelist.pak.causelistapp.R;
import com.causelist.pak.causelistapp.Rest.APIService;
import com.causelist.pak.causelistapp.Rest.RetrofitClient;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by mubas on 1/2/2018.
 */

public class DownloadNotes extends RecyclerView.Adapter<DownloadNotes.MyViewHolder> {

    private ArrayList<CompleteDownload> myCourtChanges = new ArrayList<>();
    //    public ArrayList<CompleteDownload> myCourtChanges1 = new ArrayList<>();
    Context context;
    InnerAdpter innerAdpter;
    int caseId;
    APIService mApiService;

//    public static interface OnItemClick {
//        void onClick(int value);
//    }

    public DownloadNotes(ArrayList<CompleteDownload> availablecourtName1,
                         Context applicationContext) {

        this.myCourtChanges = availablecourtName1;
        this.context = applicationContext;
//        this.myCourtChanges1 = picture;

    }


    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView mNotesDesp, mNotesDate;
        Button mDeleteButton, mDownloadButton;
        RecyclerView mImageView;
        ProgressBar mProgressbar;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.mNotesDesp = (TextView) itemView.findViewById(R.id.tv_notes_description);
            this.mNotesDate = (TextView) itemView.findViewById(R.id.tv_notes_date);
            this.mProgressbar = (ProgressBar) itemView.findViewById(R.id.bp_city_show);

            this.mDeleteButton = (Button) itemView.findViewById(R.id.btn_delete_image);
            mDeleteButton.setOnClickListener(this);
//            this.mDownloadButton = (Button) itemView.findViewById(R.id.btn_download_image);
//            mDownloadButton.setOnClickListener(this);

//            mRecylerViewDownload = (RecyclerView) findViewById(R.id.rv_city_list);
//            mRecylerViewDownload.setLayoutManager(new LinearLayoutManager(this));
//            mRecylerViewDownload.setItemAnimator(new DefaultItemAnimator());

            mImageView = (RecyclerView) itemView.findViewById(R.id.download_image);
            mImageView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), LinearLayoutManager.HORIZONTAL, true));
            mImageView.setItemAnimator(new DefaultItemAnimator());

//            innerAdpter=new InnerAdpter(myCourtChanges1,itemView.getContext());
//            mImageView.setAdapter(innerAdpter);

        }


        @Override
        public void onClick(final View view) {
            final int adbPosition = getAdapterPosition();
            final int position = view.getId();

            switch (position) {
                case R.id.btn_delete_image:

                    mApiService = RetrofitClient.getClient(view.getContext()).create(APIService.class);
                    final Call<Void> myDeleteNotes = mApiService.deleteNotes(myCourtChanges.get(adbPosition).getNoteId());
                    mProgressbar.setVisibility(View.VISIBLE);
                    myDeleteNotes.enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(Call<Void> call, Response<Void> response) {
                            if (response.code() == 204 || response.code() == 404) {
                                mProgressbar.setVisibility(View.GONE);
                                Toasts.deleteToast(view.getContext());
                                myCourtChanges.remove(adbPosition);
                                notifyItemRemoved(adbPosition);
                                notifyDataSetChanged();
                            }
                            else{
                                switch (response.code()) {
                                    case 500:
                                        Toasts.serverError(view.getContext());
                                        break;
                                    case 401:
                                        Toasts.unAuthorized(view.getContext());
                                        break;
                                    default:
                                        Toasts.defaultError(view.getContext());
                                        break;
                                }
                            }
                        }

                        @Override
                        public void onFailure(Call<Void> call, Throwable t) {
                            mProgressbar.setVisibility(View.GONE);
                            Toasts.failureToast(view.getContext());

                        }
                    });

                    break;
//                case R.id.btn_download_image:
//                    Toast.makeText(view.getContext(), "download", Toast.LENGTH_SHORT).show();
//                    break;

            }

        }
    }

    @Override
    public DownloadNotes.MyViewHolder onCreateViewHolder(ViewGroup parent,
                                                         int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adb_notes_download, parent, false);


        DownloadNotes.MyViewHolder myViewHolder = new DownloadNotes.MyViewHolder(view);
        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(final DownloadNotes.MyViewHolder holder, final int listPosition) {


        TextView textViewName = holder.mNotesDesp;
        TextView txtDate = holder.mNotesDate;
        RecyclerView textViewCourt = holder.mImageView;


        if (myCourtChanges.get(listPosition).getNoteCreationDate() != null) {
            txtDate.setText(myCourtChanges.get(listPosition).getNoteCreationDate().substring(0, 10));
        }
        if (myCourtChanges.get(listPosition).getNoteDescriptions() != null) ;
        {
            textViewName.setText(myCourtChanges.get(listPosition).getNoteDescriptions());
        }

        InnerAdpter picture = new InnerAdpter(myCourtChanges.get(listPosition), context);
        textViewCourt.setAdapter(picture);

    }

    public static int getResourceId(Context context, String pVariableName, String pResourcename, String pPackageName) throws RuntimeException {
        try {
            return context.getResources().getIdentifier(pVariableName, pResourcename, pPackageName);
        } catch (Exception e) {
            throw new RuntimeException("Error getting Resource ID.", e);
        }
    }


//    }

    @Override
    public int getItemCount() {
//        Log.e("outerSize", "" + myCourtChanges.get());
//        Log.e("outerInnerSize", "" + myCourtChanges1.size());
        return myCourtChanges.size();
    }
}


