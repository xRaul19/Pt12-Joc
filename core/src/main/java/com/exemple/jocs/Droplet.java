package com.exemple.jocs;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class Droplet extends Actor {
    private Texture texture;

    public Droplet(Texture texture, float x, float y) {
        this.texture = texture;
        setPosition(x, y);
        setSize(48, 48);
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        setY(getY() - 250 * delta);
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(texture, getX(), getY(), getWidth(), getHeight());
    }
}
