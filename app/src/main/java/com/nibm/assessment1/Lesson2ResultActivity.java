package com.nibm.assessment1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Lesson2ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson2_result);

        String name   = getIntent().getStringExtra("name");
        String email  = getIntent().getStringExtra("email");
        String mobile = getIntent().getStringExtra("mobile");

        TextView tvName   = findViewById(R.id.tvName);
        TextView tvEmail  = findViewById(R.id.tvEmail);
        TextView tvMobile = findViewById(R.id.tvMobile);

        tvName.setText("Name: " + name);
        tvEmail.setText("Email: " + email);
        tvMobile.setText("Mobile: " + mobile);
    }
}