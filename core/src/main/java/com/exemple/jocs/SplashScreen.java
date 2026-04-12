package com.exemple.jocs;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;

public class SplashScreen extends ScreenAdapter {
    private final MainGame game;

    public SplashScreen(MainGame game) {
        this.game = game;
        game.manager.load(AssetDescriptors.JUGADOR);
        game.manager.load(AssetDescriptors.GOTA);
        game.manager.load(AssetDescriptors.FONDO);
        game.manager.load(AssetDescriptors.MUSICA);
        game.manager.load(AssetDescriptors.SONIDO);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (game.manager.update()) {
            // ¡OJO! Vamos directo a GameScreen para saltarnos el error del menú
            game.setScreen(new GameScreen(game));
        }
    }
}
