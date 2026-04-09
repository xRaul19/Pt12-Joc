package com.exemple.jocs;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;

public class Personatge extends Image {
    public Personatge(Texture tex) {
        super(tex);
        // El posem al mig a baix
        setPosition(800 / 2 - 64 / 2, 20);
        setSize(64, 64);
    }
}
