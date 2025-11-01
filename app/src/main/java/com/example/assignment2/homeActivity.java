package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class homeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        Button androidBtn= findViewById(R.id.android_btn);
        Button iosButton=findViewById(R.id.ios_btn);
        Button fullstackBtn=findViewById(R.id.fullStack_btn);
        androidBtn.setOnClickListener(v -> {
            Intent intent = new Intent(homeActivity.this, AndroidCourse.class);
            startActivity(intent);
        });
        iosButton.setOnClickListener(v -> {
            Intent intent = new Intent(homeActivity.this, IosCourse.class);
            startActivity(intent);
        });
        fullstackBtn.setOnClickListener(v -> {
            Intent intent = new Intent(homeActivity.this, FullstackCourse.class);
            startActivity(intent);
        });

    }
}
