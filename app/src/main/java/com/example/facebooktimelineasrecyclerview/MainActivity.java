package com.example.facebooktimelineasrecyclerview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView FaceBookTimeLinePostsRecyclerView;
    private PostsAdapter postsAdapter;
    ArrayList<DataForPosts> postsList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

  /*1*/ FaceBookTimeLinePostsRecyclerView=findViewById(R.id.Posts_RecyclerView);
        CreateDummyPostsData();
  /*3*/ postsAdapter=new PostsAdapter(postsList);
  /*2*/ FaceBookTimeLinePostsRecyclerView.setAdapter(postsAdapter);


    }

    private void CreateDummyPostsData() {
        postsList=new ArrayList<>();
        postsList.add(new DataForPosts("Ahmed"));
        postsList.add(new DataForPosts("Mohammed"));
        postsList.add(new DataForPosts("Ammar"));
        postsList.add(new DataForPosts("Ali"));
        postsList.add(new DataForPosts("Essam"));
        postsList.add(new DataForPosts("Khaled"));
        postsList.add(new DataForPosts("Sohib"));
        postsList.add(new DataForPosts("Ghader"));
        postsList.add(new DataForPosts("Hadeer"));
        postsList.add(new DataForPosts("Hadeel"));
        postsList.add(new DataForPosts("Mo'men"));
        postsList.add(new DataForPosts("Khairy"));
        postsList.add(new DataForPosts("Ramadan"));
        for(int i=0;i<=1000;i++){
            DataForPosts posts=new DataForPosts("User #"+i);
            postsList.add(posts);
        }



    }
}