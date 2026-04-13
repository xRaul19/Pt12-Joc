package com.exemple.jocs;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class MainMenuScreen extends ScreenAdapter {
    private final MainGame game;
    private final Stage stage;
    private final BitmapFont font;

    public MainMenuScreen(MainGame game) {
        this.game = game;
        this.stage = new Stage(new FitViewport(800, 480));
        this.font = new BitmapFont();

        Label.LabelStyle titleStyle = new Label.LabelStyle(font, Color.WHITE);
        Label title = new Label("DODGE DROP", titleStyle);
        title.setFontScale(2.0f);

        Label.LabelStyle infoStyle = new Label.LabelStyle(font, Color.LIGHT_GRAY);
        Label info = new Label("Toca la pantalla para jugar", infoStyle);
        info.setAlignment(Align.center);

        Table table = new Table();
        table.setFillParent(true);
        table.add(title).padBottom(30);
        table.row();
        table.add(info);
        stage.addActor(table);

        stage.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                game.setScreen(new GameScreen(game));
                return true;
            }
        });

        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.08f, 0.08f, 0.12f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void dispose() {
        stage.dispose();
        font.dispose();
    }
}
