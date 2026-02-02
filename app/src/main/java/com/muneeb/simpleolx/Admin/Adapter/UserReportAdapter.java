package com.muneeb.simpleolx.Admin.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.muneeb.simpleolx.FeedBack;
import com.muneeb.simpleolx.R;

import java.util.ArrayList;
import java.util.List;

public class UserReportAdapter extends RecyclerView.Adapter<UserReportAdapter.GalleryPhotosViewHolder> {

    Context ctx;
    List<FeedBack> categoryModelList;

    public UserReportAdapter(Context ctx, List<FeedBack> categoryModelList) {
        this.ctx = ctx;
        this.categoryModelList = categoryModelList;
    }

    @NonNull
    @Override
    public GalleryPhotosViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.all_user, parent, false);
        return new GalleryPhotosViewHolder(view);
    }

    public void filterList(ArrayList<FeedBack> filterlist) {

        categoryModelList = filterlist;
        notifyDataSetChanged();
    }

    @Override
    public void onBindViewHolder(@NonNull GalleryPhotosViewHolder holder, final int position) {
        FeedBack FeedBackModel = categoryModelList.get(position);
        holder.email.setText(FeedBackModel.getEmail());
        holder.issue.setText(FeedBackModel.getMessage());
    }

    @Override
    public int getItemCount() {
        return categoryModelList.size();
    }

    public class GalleryPhotosViewHolder extends RecyclerView.ViewHolder {

        TextView issue, email;

        public GalleryPhotosViewHolder(@NonNull View itemView) {
            super(itemView);
            email = itemView.findViewById(R.id.email);
            issue = itemView.findViewById(R.id.issue);

        }
    }
}
