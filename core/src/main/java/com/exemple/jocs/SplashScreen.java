package com.exemple.jocs;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.utils.TimeUtils;

public class SplashScreen extends ScreenAdapter {
    private final MainGame game;
    private final BitmapFont font;
    private final long startTimeMs;

    public SplashScreen(MainGame game) {
        this.game = game;

        game.manager.load(AssetDescriptors.JUGADOR);
        game.manager.load(AssetDescriptors.GOTA);
        game.manager.load(AssetDescriptors.FONDO);
        game.manager.load(AssetDescriptors.MUSICA);
        game.manager.load(AssetDescriptors.SONIDO);

        font = new BitmapFont();
        startTimeMs = TimeUtils.millis();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        boolean loaded = game.manager.update();
        float progress = game.manager.getProgress();
        long elapsed = TimeUtils.timeSinceMillis(startTimeMs);

        game.batch.begin();
        font.draw(game.batch, "Cargando... " + (int)(progress * 100) + "%", 320, 150);
        game.batch.end();

        if (loaded && elapsed > 1200) {
            game.setScreen(new MainMenuScreen(game));
        }
    }

    @Override
    public void dispose() {
        font.dispose();
    }
}
