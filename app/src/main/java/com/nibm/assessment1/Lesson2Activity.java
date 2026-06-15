package com.nibm.assessment1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Lesson2Activity extends AppCompatActivity {

    EditText editName, editEmail, editMobile;
    Button btnSubmit, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson2);

        editName   = findViewById(R.id.editName);
        editEmail  = findViewById(R.id.editEmail);
        editMobile = findViewById(R.id.editMobile);
        btnSubmit  = findViewById(R.id.btnSubmit);
        btnClear   = findViewById(R.id.btnClear);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name   = editName.getText().toString().trim();
                String email  = editEmail.getText().toString().trim();
                String mobile = editMobile.getText().toString().trim();

                // Form Validation
                if (name.isEmpty()) {
                    editName.setError("Name is required");
                    return;
                }
                if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    editEmail.setError("Valid email is required");
                    return;
                }
                if (mobile.isEmpty() || mobile.length() < 10) {
                    editMobile.setError("Valid mobile number is required");
                    return;
                }

                // Pass data to Result Activity
                Intent intent = new Intent(Lesson2Activity.this, Lesson2ResultActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("email", email);
                intent.putExtra("mobile", mobile);
                startActivity(intent);
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editName.setText("");
                editEmail.setText("");
                editMobile.setText("");
                Toast.makeText(Lesson2Activity.this, "Form cleared!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}