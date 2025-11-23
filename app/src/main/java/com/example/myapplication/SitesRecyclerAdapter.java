package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SitesRecyclerAdapter extends RecyclerView.Adapter<SitesRecyclerAdapter.SitesViewHolder> {
    LayoutInflater inflater;
    private List<User> siteList;
    OnFragmentSendDataListener onFragmentSendDataListener;

    public SitesRecyclerAdapter(Context context, List<User> siteList, OnFragmentSendDataListener onFragmentSendDataListener) {
        this.inflater = LayoutInflater.from(context);
        this.siteList = siteList;
        this.onFragmentSendDataListener = onFragmentSendDataListener;
    }

    @NonNull
    @Override
    public SitesRecyclerAdapter.SitesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view;
        view = inflater.inflate(R.layout.recyclerview_item,parent,false);
        return new SitesRecyclerAdapter.SitesViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull SitesRecyclerAdapter.SitesViewHolder holder, int position) {
        SitesRecyclerAdapter.SitesViewHolder sitesViewHolder = (SitesRecyclerAdapter.SitesViewHolder) holder;
        sitesViewHolder.userTextView.setText(siteList.get(position).getFullInfo());
        sitesViewHolder.itemView.setOnClickListener(v -> {
            onFragmentSendDataListener.onSendData(siteList.get(position));
        });
    }
    @Override
    public int getItemCount() {
        return siteList.size();
    }
    public static class SitesViewHolder extends RecyclerView.ViewHolder {
        public TextView userTextView;
        SitesViewHolder(View view) {
            super(view);
            userTextView = view.findViewById(R.id.userTextView);
        }
    }

    interface OnFragmentSendDataListener {
        void onSendData(User user);
    }
    public void updateUsers(List<User> users) {
        this.siteList = users;
        notifyDataSetChanged();
    }
}
