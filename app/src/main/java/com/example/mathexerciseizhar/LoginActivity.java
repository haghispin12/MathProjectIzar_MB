package com.example.mathexerciseizhar;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class LoginActivity extends AppCompatActivity {
   private EditText edname;
    private Button sabmit;

    public void init(){
        edname=findViewById(R.id.EdtName);
        sabmit=findViewById(R.id.ButSab);
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        init();
        // get the saving details
            SharedPreferences sp = getSharedPreferences("MySharedPref", MODE_PRIVATE);
            String username = sp.getString("username", "");
            edname.setText(username);

        sabmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //save ....
                String username = edname.getText().toString();
                SharedPreferences sp = getSharedPreferences("MySharedPref", MODE_PRIVATE);
                SharedPreferences.Editor editor = sp.edit();
                editor.putString("username", username);
                editor.apply();
                String name = edname.getText().toString();
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                intent.putExtra("userName", name);
                startActivity(intent);
            }
        });
    }
}