package com.exemple.jocs;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;

public class MainMenuScreen extends ScreenAdapter {
    private final MainGame game;

    public MainMenuScreen(MainGame game) {
        this.game = game;
    }

    @Override
    public void render(float delta) {
        // Pintamos el fondo de un color para saber que estamos en el menú
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // De momento, hacemos que al tocar la pantalla salte al juego
        if (Gdx.input.isTouched()) {
            game.setScreen(new GameScreen(game));
        }
    }
}
