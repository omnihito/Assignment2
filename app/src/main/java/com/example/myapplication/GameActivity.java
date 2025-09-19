package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameActivity extends AppCompatActivity {

    private TextView tv_timer_text;
    private TextView tv_score_text;
    private ArrayList<ImageView> moleImageViews;
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (gameLogic != null) {
                    gameLogic.stopGame();
                }
                finish();
            }
        });

        tv_timer_text = findViewById(R.id.tv_timer_text);
        tv_score_text = findViewById(R.id.tv_score_text);
        initializeMoleImageViews();

        gameLogic = new GameLogic(this, moleImageViews, tv_score_text, tv_timer_text);
        gameLogic.startGame();
    }

    private void initializeMoleImageViews() {
        List<Integer> ids = Arrays.asList(
                R.id.iv_without_mole_01,
                R.id.iv_without_mole_02,
                R.id.iv_without_mole_03,
                R.id.iv_without_mole_04,
                R.id.iv_without_mole_05,
                R.id.iv_without_mole_06,
                R.id.iv_without_mole_07,
                R.id.iv_without_mole_08,
                R.id.iv_without_mole_09
        );
        moleImageViews = new ArrayList<>();
        for (int id : ids) {
            ImageView iv = findViewById(id);
            moleImageViews.add(iv);
            iv.setClickable(true);
            iv.setOnClickListener(this::onMoleClicked);
        }
    }

    private void onMoleClicked(View view) { /* handled inside GameLogic constructor */ }

    public void onGameComplete(int finalScore) {
        Intent intent = new Intent(this, PlayerActivity.class);
        intent.putExtra("FINAL_SCORE", finalScore);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
        super.onDestroy();
    }
}