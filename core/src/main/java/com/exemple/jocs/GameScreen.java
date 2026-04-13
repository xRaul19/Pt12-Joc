package com.exemple.jocs;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.SnapshotArray;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class GameScreen extends ScreenAdapter {
    private final MainGame game;
    private final Stage stage;
    private final Bucket bucket;
    private final Group dropsGroup;
    private final Texture fondo;
    private final Music musica;
    private final BitmapFont font;

    private long lastDropTime;
    private int score = 0;
    private int lives = 3;

    private boolean gameOver = false;
    private boolean canReturnToMenu = false;

    public GameScreen(MainGame game) {
        this.game = game;
        this.stage = new Stage(new FitViewport(800, 480));

        Gdx.input.setInputProcessor(stage);

        fondo = game.manager.get(AssetDescriptors.FONDO);

        bucket = new Bucket(game.manager.get(AssetDescriptors.JUGADOR));
        stage.addActor(bucket);

        dropsGroup = new Group();
        stage.addActor(dropsGroup);

        BitmapFont generatedFont;
        try {
            FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/COMICATE.TTF"));
            FreeTypeFontParameter param = new FreeTypeFontParameter();
            param.size = 36;
            generatedFont = generator.generateFont(param);
            generator.dispose();
        } catch (Exception e) {
            generatedFont = new BitmapFont();
        }
        font = generatedFont;


        musica = game.manager.get(AssetDescriptors.MUSICA);
        musica.setLooping(true);
        musica.play();

        // Input Processor por eventos de Scene2D
        stage.getRoot().addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (gameOver) {
                    game.setScreen(new MainMenuScreen(game));
                } else {
                    moveBucket(x);
                }
                return true;
            }

            @Override
            public void touchDragged(InputEvent event, float x, float y, int pointer) {
                if (!gameOver) {
                    moveBucket(x);
                }
            }

        });

        spawnRaindrop();
    }

    private void moveBucket(float x) {
        float newX = MathUtils.clamp(x - bucket.getWidth() / 2f, 0f, 800f - bucket.getWidth());
        bucket.setX(newX);
    }

    private void spawnRaindrop() {
        Droplet drop = new Droplet(
            game.manager.get(AssetDescriptors.GOTA),
            MathUtils.random(0f, 800f - 48f),
            480f
        );
        dropsGroup.addActor(drop);
        lastDropTime = TimeUtils.nanoTime();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (!gameOver) {
            if (TimeUtils.nanoTime() - lastDropTime > 1_000_000_000L) {
                spawnRaindrop();
            }
            stage.act(delta);
            checkCollisions();
        }

        // Fondo
        game.batch.setProjectionMatrix(stage.getCamera().combined);
        game.batch.begin();
        game.batch.draw(fondo, 0, 0, 800, 480);
        game.batch.end();

        // Actors Scene2D (jugador + gotas)
        stage.draw();

        // HUD
        game.batch.setProjectionMatrix(stage.getCamera().combined);
        game.batch.begin();
        font.draw(game.batch, "PUNTS: " + score, 20, 460);
        font.draw(game.batch, "VIDES: " + lives, 20, 420);
        if (gameOver && canReturnToMenu) {
            font.draw(game.batch, "GAME OVER", 280, 280);
            font.draw(game.batch, "TOCA PARA VOLVER AL MENU", 210, 240);
        }
        game.batch.end();
    }


    private void checkCollisions() {
        Rectangle bucketRect = new Rectangle(bucket.getX(), bucket.getY(), bucket.getWidth(), bucket.getHeight());
        SnapshotArray<Actor> children = dropsGroup.getChildren();

        for (int i = children.size - 1; i >= 0; i--) {
            Actor actor = children.get(i);
            if (!(actor instanceof Droplet)) continue;

            Droplet drop = (Droplet) actor;
            Rectangle dropRect = new Rectangle(drop.getX(), drop.getY(), drop.getWidth(), drop.getHeight());

            // Si toca al jugador -> pierde vida
            if (dropRect.overlaps(bucketRect)) {
                lives--;
                game.manager.get(AssetDescriptors.SONIDO).play();
                drop.remove();

                if (lives <= 0) {
                    musica.stop();
                    gameOver = true;
                    canReturnToMenu = true;
                    return;
                }
            }
            // Si cae fuera sin tocar -> punto por esquivar
            else if (drop.getY() + drop.getHeight() < 0) {
                score++;
                drop.remove();
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void hide() {
        musica.stop();
    }

    @Override
    public void dispose() {
        stage.dispose();
        font.dispose();
    }
}
