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

import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class EditUserActivity extends AppCompatActivity {

    EditText etxtName, etxtEmail, etxtMobile, etxtCity;
    String name, email, mobile, city;
    String id;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_user);

        etxtName = findViewById(R.id.etxtName);
        etxtEmail = findViewById(R.id.etxtEmail);
        etxtMobile = findViewById(R.id.etxtMobile);
        etxtCity = findViewById(R.id.etxtCity);

        id = getIntent().getStringExtra("id");
        etxtName.setText(getIntent().getStringExtra("name"));
        etxtEmail.setText(getIntent().getStringExtra("email"));
        etxtMobile.setText(getIntent().getStringExtra("mobile"));
        etxtCity.setText(getIntent().getStringExtra("city"));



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

        HashMap<String,Object> map = new HashMap<>();

        map.put("name",name);
        map.put("email",email);
        map.put("mobile",mobile);
        map.put("city",city);

        FirebaseDatabase.getInstance().getReference("users")
                .child(id)
                .updateChildren(map)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "User Updated...!", Toast.LENGTH_SHORT).show();

                    finish();
                });







    }
}