package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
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
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_leaderboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Intent intent = new Intent(LeaderboardActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        populateFromPlayers(players);
    }

    private void populateFromPlayers(List<Player> entries) {
        // Ensure sorted by score desc and limit to 5
        Collections.sort(entries, Comparator.comparingInt(Player::getPlayerScore).reversed());
        if (entries.size() > 5) {
            entries = new ArrayList<>(entries.subList(0, 5));
        }

        int[] avatarIds = new int[] {
                R.id.iv_leaderboard_avatar1,
                R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3,
                R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };
        int[] nameIds = new int[] {
                R.id.tv_leaderboard_name1,
                R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3,
                R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };
        int[] scoreIds = new int[] {
                R.id.tv_leaderboard_score1,
                R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3,
                R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        for (int i = 0; i < 5; i++) {
            ImageView avatarView = findViewById(avatarIds[i]);
            TextView nameView = findViewById(nameIds[i]);
            TextView scoreView = findViewById(scoreIds[i]);

            if (i < entries.size()) {
                Player e = entries.get(i);
                if (avatarView != null) {
                    avatarView.setImageResource(e.getPlayerAvatarResId());
                    avatarView.setVisibility(View.VISIBLE);
                }
                if (nameView != null) {
                    nameView.setText(e.getPlayerName());
                    nameView.setVisibility(View.VISIBLE);
                }
                if (scoreView != null) {
                    scoreView.setText(String.valueOf(e.getPlayerScore()));
                    scoreView.setVisibility(View.VISIBLE);
                }
            } else {
                if (avatarView != null) avatarView.setVisibility(View.GONE);
                if (nameView != null) nameView.setVisibility(View.GONE);
                if (scoreView != null) scoreView.setVisibility(View.GONE);
            }
        }
    }

    // Back handling migrated to OnBackPressedDispatcher
}