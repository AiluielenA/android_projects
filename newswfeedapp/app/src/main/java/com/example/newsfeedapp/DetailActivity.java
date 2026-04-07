package com.example.newsfeedapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Objects;

public class DetailActivity extends AppCompatActivity {

    TextView detailTitle, detailDescription;
    ImageView detailImage;
    Button backButton;

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        detailTitle = findViewById(R.id.detailTitle);
        detailDescription = findViewById(R.id.detailDescription);
        detailImage = findViewById(R.id.detailImage);
        backButton = findViewById(R.id.backButton);

        String title = getIntent().getStringExtra("title");
        String detail = getIntent().getStringExtra("detail");
        int image = getIntent().getIntExtra("image", 0);

        detailTitle.setText(title);
        detailDescription.setText(detail);
        detailImage.setImageResource(image);
        backButton.setOnClickListener(v -> finish());
    }
}