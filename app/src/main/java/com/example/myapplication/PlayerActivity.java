package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_player);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void onclickSubmit(View view) {
        EditText nameInput = findViewById(R.id.et_playername);
        RadioGroup avatarGroup = findViewById(R.id.rg_avator);

        String playerName = nameInput != null ? nameInput.getText().toString().trim() : "";
        if (TextUtils.isEmpty(playerName)) {
            Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
            return;
        }

        int checkedId = avatarGroup != null ? avatarGroup.getCheckedRadioButtonId() : View.NO_ID;
        if (checkedId == View.NO_ID) {
            Toast.makeText(this, "Please select an avatar colour", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selected = findViewById(checkedId);
        String avatarColour = selected != null ? String.valueOf(selected.getText()) : "";

        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra("player_name", playerName);
        intent.putExtra("avatar_colour", avatarColour);
        startActivity(intent);
    }
}