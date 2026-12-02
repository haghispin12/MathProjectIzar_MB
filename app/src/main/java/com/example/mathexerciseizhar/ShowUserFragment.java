package com.example.mathexerciseizhar;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.Gson;


public class ShowUserFragment extends Fragment {

    EditText etUserName;
    TextView tvScore;
    TextView tvRate;
    Button btnAddPicture;
    ImageView ivProfile;
    Button btnAddUser;
    Uri uri; //הכתובת שבו התמונה תישמר
    ActivityResultLauncher<Intent> startCamera = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {//קורה כאשר המצלמה נסגרת
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        ivProfile.setImageURI(uri);   // מראה את התמונה
                    }
                }
            });

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fregmant, container, false);
        String user=getArguments().getString("user");
        Gson gson=new Gson();
        User myuser=gson.fromJson(user,User.class);
        etUserName=view.findViewById(R.id.etUserName);
        tvScore=view.findViewById(R.id.tvScore);
        tvRate=view.findViewById(R.id.tvRate);
        btnAddPicture=view.findViewById(R.id.btnAddPicture);
        ivProfile=view.findViewById(R.id.ivProfile);
        btnAddUser=view.findViewById(R.id.btnAddUser);
        String username1=String.valueOf(myuser.getUsername());
        etUserName.setText("שם:"+username1);
        String score1=String.valueOf(myuser.getScore());
        tvScore.setText("ניקוד:"+score1);
        String rate1=String.valueOf(myuser.getRate());
        tvRate.setText("דירוג:"+rate1);
        return view;
    }
}