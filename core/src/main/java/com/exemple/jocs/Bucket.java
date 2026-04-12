package com.exemple.jocs;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class Bucket extends Actor {
    private Texture texture;

    public Bucket(Texture texture) {
        this.texture = texture;
        setSize(64, 64);
        setPosition(400 - 32, 20);
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(texture, getX(), getY(), getWidth(), getHeight());
    }

    public void mover(float x) {
        setX(x - getWidth() / 2);
    }
}
