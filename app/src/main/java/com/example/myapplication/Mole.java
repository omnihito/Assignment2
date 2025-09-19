package com.example.myapplication;

import android.widget.ImageView;

public class Mole {

    public int index;
    public ImageView imageView;
    public boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
        setVisible(false);
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
        if (imageView != null) {
            imageView.setImageResource(visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);
        }
    }
}


