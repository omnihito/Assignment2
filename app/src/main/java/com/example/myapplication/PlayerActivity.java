package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore = 0;
    private Leaderboard leaderboardInstance;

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
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Intent intent = new Intent(PlayerActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });
        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();

        Intent intent = getIntent();
        if (intent != null) {
            finalScore = intent.getIntExtra("FINAL_SCORE", 0);
        }
        if (tv_playerscore != null) {
            tv_playerscore.setText("Score: " + finalScore);
        }
    }

    public void onclickSubmit(View view) {
        String playerName = et_playername != null ? et_playername.getText().toString().trim() : "";
        if (TextUtils.isEmpty(playerName)) {
            Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
            return;
        }

        int checkedId = rg_avatar != null ? rg_avatar.getCheckedRadioButtonId() : View.NO_ID;
        if (checkedId == View.NO_ID) {
            Toast.makeText(this, "Please select an avatar colour", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selected = findViewById(checkedId);
        String avatarColour = "";
        if (selected != null) {
            Object tag = selected.getTag();
            if (tag != null) {
                avatarColour = String.valueOf(tag).trim();
            } else {
                avatarColour = String.valueOf(selected.getText()).trim();
            }
        }

        int avatarResId = getResIdForColour(avatarColour);
        Player player = new Player(playerName, avatarResId, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        Intent toLeaderboard = new Intent(this, LeaderboardActivity.class);
        startActivity(toLeaderboard);
        finish();
    }

    // Back handling migrated to OnBackPressedDispatcher

    private int getResIdForColour(String colour) {
        if (colour == null) return R.drawable.img_grey_mole;
        switch (colour.toLowerCase()) {
            case "blue": return R.drawable.img_blue_mole;
            case "orange": return R.drawable.img_orange_mole;
            case "green": return R.drawable.img_green_mole;
            case "purple": return R.drawable.img_purple_mole;
            case "pink": return R.drawable.img_pink_mole;
            case "grey":
            case "gray":
            default: return R.drawable.img_grey_mole;
        }
    }
}