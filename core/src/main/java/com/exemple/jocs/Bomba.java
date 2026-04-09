package com.exemple.jocs;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.ui.Image;

public class Bomba extends Image {
    public Bomba(Texture tex) {
        super(tex);
        // Apareix dalt en una X aleatòria
        setPosition(MathUtils.random(0, 800 - 64), 480);
        setSize(64, 64);
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        // Mou la bomba cap avall (velocitat simple)
        setY(getY() - 250 * delta);

        // Si surt per sota, l'esborrem de l'escena
        if (getY() + getHeight() < 0) {
            this.remove();
        }
    }

    // Per saber si ens ha donat
    public boolean tocaPersonatge(Personatge p) {
        Rectangle rectBomba = new Rectangle(getX(), getY(), getWidth(), getHeight());
        Rectangle rectPerso = new Rectangle(p.getX(), p.getY(), p.getWidth(), p.getHeight());
        return rectBomba.overlaps(rectPerso);
    }
}
