package com.nibm.assessment1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Lesson1Activity extends AppCompatActivity {

    // ✅ XML eke thiyena ids walaata match karanna
    EditText editTextInput;
    Button btnShowToast;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson1);

        // ✅ XML ids ekka match wenawa
        editTextInput = findViewById(R.id.editTextInput);
        btnShowToast  = findViewById(R.id.btnShowToast);
        imageView     = findViewById(R.id.imageView);

        btnShowToast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = editTextInput.getText().toString().trim();

                if (name.isEmpty()) {
                    Toast.makeText(
                            Lesson1Activity.this,
                            "Please enter your name!",
                            Toast.LENGTH_SHORT
                    ).show();
                } else {
                    Toast.makeText(
                            Lesson1Activity.this,
                            "Hello, " + name + "! Welcome!",
                            Toast.LENGTH_LONG
                    ).show();
                }
            }
        });
    }
}