package com.example.mathexerciseizhar;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Telephony;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;

import java.security.PrivateKey;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private Button profil;
    private Button mygame;
    private TextView hello;
    private Button place;
    private Button kefel;
    private Button to20;
    private Button cullenge;
    private TextView tvNum1;
    private TextView mult;
    private TextView tvNum2;
    private EditText answer;
    private Button check;
    private TextView grade;
    private Exercise exercise;
    private User user;
    private ActivityResultLauncher<Intent> rateLauncher;
private static final String TAG="Lifecycle";
    private ShowUserFragment myProfile;

    public void init() {
        profil = findViewById(R.id.profil);
        mygame = findViewById(R.id.mygame);
        hello = findViewById(R.id.hello);
        place = findViewById(R.id.place);
        kefel = findViewById(R.id.kefel);
        to20 = findViewById(R.id.to20);
        cullenge = findViewById(R.id.cullenge);
        tvNum1 = findViewById(R.id.tvNum1);
        mult = findViewById(R.id.mult);
        tvNum2 = findViewById(R.id.tvNum2);
        answer = findViewById(R.id.answer);
        check = findViewById(R.id.check);
        grade = findViewById(R.id.sagay);
        exercise=new Exercise();
        user=new User("userName");
        //כאן מאזינים לRateActivity
        rateLauncher=registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            Intent data = result.getData();
                            int rate = data.getIntExtra("rate", 0);
                            user.setRate(rate);
                            Toast.makeText(MainActivity.this, "your rate " + rate, Toast.LENGTH_SHORT).show();
                            place.setText("הדירוג שלך: " + String.valueOf(rate));
                            Log.d(TAG, "rate");
                        }
                    }
                });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layoutest);
        init();
        Intent intent=getIntent();
        String userName=intent.getStringExtra("userName");
        user=new User(userName);
                hello.setText("hello "+user.getUsername());
        Log.d(TAG, "Main: onCreate");
                place.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Intent intent1=new Intent(MainActivity.this,RateActivity.class);
  //כאן נפתח מסך הדיורג
        rateLauncher.launch(intent1);
    }
});

        profil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myProfile=new ShowUserFragment();
                Gson gson=new Gson();
                String json=gson.toJson(user);
                Bundle bundle=new Bundle();
                bundle.putString("user",json);
                myProfile.setArguments(bundle);
                //פתיחת הפרגמנט
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.containFragment, myProfile, "anyTagName")
                        .commit();
            }
        });
        mygame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //סגירת הפרגמנט
if(myProfile!=null) {
    getSupportFragmentManager().beginTransaction()
            .remove(myProfile)
            .commit();
}
            }
        });
        hello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        kefel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                exercise.generateMulti();
                tvNum1.setText(String.valueOf(exercise.getNum1()));
                tvNum2.setText(String.valueOf(exercise.getNum2()));
            }
        });
        to20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                exercise.generateTill20();
                tvNum1.setText(String.valueOf(exercise.getNum1()));
                tvNum2.setText(String.valueOf(exercise.getNum2()));
            }
        });
        cullenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
exercise.generateChallengeNumbers();
                tvNum1.setText(String.valueOf(exercise.getNum1()));
                tvNum2.setText(String.valueOf(exercise.getNum2()));
            }
        });
        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int useranswer = Integer.parseInt(answer.getText().toString());
                if (exercise.checkAnswer(useranswer)==true) {
                    Toast.makeText(MainActivity.this, "success", Toast.LENGTH_LONG).show();
                    grade.setText(String.valueOf(exercise.getGameScore()));
                    user.setScore(exercise.getGameScore());
                }
                    else
                    Toast.makeText(MainActivity.this, "fail", Toast.LENGTH_LONG).show();
                    tvNum1.setText("");
                    tvNum2.setText("");
                    answer.setText("");

            }

        });
    }

    public void showViews(int num1, int num2){
        tvNum1.setText(String.valueOf(num1));
        tvNum2.setText(String.valueOf(num2));
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "Main: onStart");
    }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "Main: onResume");
    }
    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "Main: onPause");
    }
    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "Main: onStop");
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "Main: onRestart");
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "Main: onDestroy");
    }


}