package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    // UML-specified attributes
    public final long MOLE_DISPLAY_TIME = 800L; // ms
    public final long GAME_DURATION = 30_000L; // ms
    public int currentScore = 0;
    public int timeRemaining = 30; // seconds
    public int currentMoleIndex = -1;
    public Handler moleHandler;
    public Runnable moleRunnable;
    public CountDownTimer gameTimer;
    public Random random;
    public ArrayList<Mole> moles;
    public TextView scoreTextView;
    public TextView timerTextView;
    public boolean isGameRunning = false;
    public Context context;

    // Constructor (as specified)
    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.random = new Random();
        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            ImageView iv = moleViews.get(i);
            Mole mole = new Mole(i, iv);
            // Attach click listener per UML behavior (no extra public methods)
            final int index = i;
            iv.setOnClickListener(v -> {
                if (!isGameRunning) return;
                if (currentMoleIndex == index && mole.isVisible()) {
                    currentScore += 1;
                    updateScoreText();
                    hideMole();
                }
            });
            this.moles.add(mole);
        }
        updateScoreText();
        if (timerTextView != null) timerTextView.setText("Timer: " + timeRemaining);
    }

    // Methods per UML
    public void startGame() {
        if (isGameRunning) return;
        isGameRunning = true;
        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) Math.ceil(millisUntilFinished / 1000.0);
                if (timerTextView != null) timerTextView.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                if (timerTextView != null) timerTextView.setText("Timer: 0");
                isGameRunning = false;
                stopMoleLoop();
                if (context instanceof GameActivity) {
                    ((GameActivity) context).onGameComplete(currentScore);
                }
            }
        };
        gameTimer.start();
    }

    public void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) return;
                int nextIndex = random.nextInt(moles.size());
                // avoid repeating same index if possible
                if (moles.size() > 1) {
                    while (nextIndex == currentMoleIndex) {
                        nextIndex = random.nextInt(moles.size());
                    }
                }
                showMole(nextIndex);
                moleHandler.postDelayed(() -> {
                    hideMole();
                    if (isGameRunning) {
                        moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
                    }
                }, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    public void stopMoleLoop() {
        if (moleHandler != null && moleRunnable != null) {
            moleHandler.removeCallbacksAndMessages(null);
        }
        hideMole();
        if (gameTimer != null) {
            gameTimer.cancel();
        }
    }

    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
    }

    public void showMole(int index) {
        hideMole();
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.setVisible(true);
    }

    public void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            Mole current = moles.get(currentMoleIndex);
            current.setVisible(false);
        }
        currentMoleIndex = -1;
    }

    public void updateScoreText() {
        if (scoreTextView != null) {
            scoreTextView.setText("Score: " + currentScore);
        }
    }
}


