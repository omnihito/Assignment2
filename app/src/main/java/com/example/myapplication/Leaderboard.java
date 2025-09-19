package com.example.myapplication;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;
    private final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    public synchronized void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        Collections.sort(leaderboard, Comparator.comparingInt(Player::getPlayerScore).reversed());
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
                leaderboard.remove(leaderboard.size() - 1);
            }
        }
    }

    public synchronized ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}


