package com.example.newsfeedapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView newsListView;

    String[] newsTitles = {
            "Tech: New AI tools launched",
            "Sports: Local team wins final",
            "Gaming: New update released",
            "Science: Mars mission progresses",
            "Health: Tips for better sleep"
    };

    String[] newsDetails = {
            "Several new AI tools were launched this week, helping students and professionals work faster.",
            "The local team won the final match after a strong performance in the second half.",
            "A major game update was released today, adding new maps and character improvements.",
            "Scientists reported new progress in planning future missions to Mars.",
            "Experts recommend regular sleep schedules, less screen time, and better evening habits."
    };

    int[] newsImages = {
            R.drawable.he1,
            R.drawable.he2,
            R.drawable.he3,
            R.drawable.he4,
            R.drawable.he4
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        newsListView = findViewById(R.id.newsListView);

        NewsAdapter adapter = new NewsAdapter(this, newsTitles, newsImages);
        newsListView.setAdapter(adapter);

        newsListView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("title", newsTitles[position]);
            intent.putExtra("detail", newsDetails[position]);
            intent.putExtra("image", newsImages[position]);
            startActivity(intent);
        });
    }
}