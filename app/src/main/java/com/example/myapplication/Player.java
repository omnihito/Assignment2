package com.example.myapplication;

public class Player {

    public String playerName;
    public int playerAvatarResId;
    public int playerScore;

    public Player(String name, int avatarResId, int score) {
        this.playerName = name;
        this.playerAvatarResId = avatarResId;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getPlayerAvatarResId() {
        return playerAvatarResId;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}


