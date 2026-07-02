package com.project.firebasecrud;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.project.firebasecrud.adapter.User;

public class AddUserActivity extends AppCompatActivity {

    EditText etxtName, etxtEmail, etxtMobile, etxtCity;
    String name, email, mobile, city;

    DatabaseReference dbRef;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_user);

        etxtName = findViewById(R.id.etxtName);
        etxtEmail = findViewById(R.id.etxtEmail);
        etxtMobile = findViewById(R.id.etxtMobile);
        etxtCity = findViewById(R.id.etxtCity);

        dbRef = FirebaseDatabase.getInstance().getReference("users");

    }

    public void btnSubmitClick(View view) {

        name = etxtName.getText().toString().trim();
        email = etxtEmail.getText().toString().trim();
        mobile = etxtMobile.getText().toString().trim();
        city = etxtCity.getText().toString().trim();

        if(name.isEmpty())
        {
            etxtName.setError("Please Enter Name");
            etxtName.requestFocus();
            return;
        }
        if(email.isEmpty())
        {
            etxtEmail.setError("Please Enter Email");
            etxtEmail.requestFocus();
            return;
        }
        if(mobile.isEmpty())
        {
            etxtMobile.setError("Please Enter 10 digit Mobile No.");
            etxtMobile.requestFocus();
            return;
        }if(city.isEmpty())
        {
            etxtCity.setError("Please Enter City");
            etxtCity.requestFocus();
            return;
        }

        String id = dbRef.push().getKey();

        User user = new User(id,name,email,mobile,city);

        dbRef.child(id)
                .setValue(user)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "User Added..", Toast.LENGTH_SHORT).show();

                    finish();
                });



    }
}