package com.example.facebooktimelineasrecyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PostsAdapter extends RecyclerView.Adapter<PostsAdapter.PostsViewHolder> {
    ArrayList<DataForPosts> postsList;

    public PostsAdapter(ArrayList<DataForPosts> postsList) {
        this.postsList = postsList;
    }

    @NonNull
    @Override
    public PostsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context=parent.getContext();
        LayoutInflater inflater=LayoutInflater.from(context);
        View itemView= inflater.inflate(R.layout.activity_item_of_timeline,parent,false);
        return new PostsViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull PostsViewHolder holder, int position) {
        DataForPosts posts=postsList.get(position);
        holder.profileName.setText(posts.getProfileName());
    }

    @Override
    public int getItemCount() {
        if(postsList == null)  return 0;
        return postsList.size();
    }

    //==================================>>>>ViewHolder class<<<<<<==================================
    public class PostsViewHolder extends RecyclerView.ViewHolder {
        TextView profileName;
        public PostsViewHolder(View itemView) {
            super(itemView);
            profileName = itemView.findViewById(R.id.profile_name_text);
        }
    }

}
