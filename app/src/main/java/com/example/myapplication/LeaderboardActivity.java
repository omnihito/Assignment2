package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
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

        List<ScoreEntry> entries = getTopScores();
        populateLeaderboard(entries);
    }

    private void populateLeaderboard(List<ScoreEntry> entries) {
        // Ensure sorted by score desc and limit to 5
        Collections.sort(entries, Comparator.comparingInt((ScoreEntry e) -> e.score).reversed());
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
                ScoreEntry e = entries.get(i);
                if (avatarView != null) {
                    avatarView.setImageResource(getAvatarDrawableResId(e.avatarColour));
                    avatarView.setVisibility(View.VISIBLE);
                }
                if (nameView != null) {
                    nameView.setText(e.playerName);
                    nameView.setVisibility(View.VISIBLE);
                }
                if (scoreView != null) {
                    scoreView.setText(String.valueOf(e.score));
                    scoreView.setVisibility(View.VISIBLE);
                }
            } else {
                if (avatarView != null) avatarView.setVisibility(View.GONE);
                if (nameView != null) nameView.setVisibility(View.GONE);
                if (scoreView != null) scoreView.setVisibility(View.GONE);
            }
        }
    }

    private int getAvatarDrawableResId(String colour) {
        if (colour == null) return R.drawable.img_grey_mole;
        switch (colour.toLowerCase()) {
            case "blue": return R.drawable.img_blue_mole;
            case "orange": return R.drawable.img_orange_mole;
            case "green": return R.drawable.img_green_mole;
            case "purple": return R.drawable.img_purple_mole;
            case "pink": return R.drawable.img_pink_mole;
            case "grey":
            case "gray": return R.drawable.img_grey_mole;
            default: return R.drawable.img_grey_mole;
        }
    }

    private List<ScoreEntry> getTopScores() {
        // TODO: Replace with real data source; using sample data for now
        List<ScoreEntry> list = new ArrayList<>();
        list.add(new ScoreEntry("Alice", 1200, "purple"));
        list.add(new ScoreEntry("Bob", 950, "blue"));
        list.add(new ScoreEntry("Carol", 1020, "green"));
        list.add(new ScoreEntry("Dave", 870, "orange"));
        list.add(new ScoreEntry("Eve", 1110, "pink"));
        return list;
    }

    private static class ScoreEntry {
        final String playerName;
        final int score;
        final String avatarColour;

        ScoreEntry(String playerName, int score, String avatarColour) {
            this.playerName = playerName;
            this.score = score;
            this.avatarColour = avatarColour;
        }
    }
}