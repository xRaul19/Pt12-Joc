package com.exemple.jocs;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector3;

public class InputHandler extends InputAdapter {
    GameScreen gs;

    public InputHandler(GameScreen gs) {
        this.gs = gs;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        // Convertir coordenades de pantalla a coordenades del joc
        Vector3 v = gs.escena.getCamera().unproject(new Vector3(screenX, screenY, 0));
        gs.jugador.setX(v.x - gs.jugador.getWidth() / 2);
        return true;
    }
}
