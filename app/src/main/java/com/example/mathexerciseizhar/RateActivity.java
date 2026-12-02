package com.example.mathexerciseizhar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RateActivity extends AppCompatActivity {
private SeekBar Sbrate;
private Button Btrate;
//פעולה שקוראת לכפתורים שבXML
public void init(){
    Sbrate=findViewById(R.id.SBrate);
    Btrate=findViewById(R.id.BtsaveRate);
Btrate.setOnClickListener(new View.OnClickListener() {
    @Override
            //מעבירה את התוצאה שהמשתמש שם בדירוג
    public void onClick(View v) {
        int rate=Sbrate.getProgress();
       Intent intent= new Intent();
        intent.putExtra("rate",rate);
        setResult(RESULT_OK, intent);
        finish();
    }
});

}
    @Override
    //מה שקורה כשהמסך נפתח
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rate);
        init();
    }
        };

