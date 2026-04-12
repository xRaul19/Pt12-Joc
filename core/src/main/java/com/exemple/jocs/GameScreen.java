package com.exemple.jocs;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class GameScreen extends ScreenAdapter {
    private final MainGame game;
    private Stage stage;
    private Bucket bucket;
    private Array<Rectangle> raindrops;
    private long lastDropTime;
    private Texture fondo;
    private Music musica;
    private int score = 0;
    private int lives = 3;
    private BitmapFont font;
    private Vector3 touchPos = new Vector3();

    public GameScreen(MainGame game) {
        this.game = game;
        stage = new Stage(new FitViewport(800, 480));
        Gdx.input.setInputProcessor(stage);

        fondo = game.manager.get(AssetDescriptors.FONDO);
        bucket = new Bucket(game.manager.get(AssetDescriptors.JUGADOR));
        stage.addActor(bucket);

        raindrops = new Array<>();
        font = new BitmapFont();

        musica = game.manager.get(AssetDescriptors.MUSICA);
        musica.setLooping(true);
        musica.play(); // Intentamos arrancar aquí

        spawnRaindrop();
    }

    private void spawnRaindrop() {
        Rectangle raindrop = new Rectangle();
        raindrop.x = MathUtils.random(0, 800 - 64);
        raindrop.y = 480;
        raindrop.width = 64;
        raindrop.height = 64;
        raindrops.add(raindrop);
        lastDropTime = TimeUtils.nanoTime();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.getViewport().apply();

        // 1. MOVIMIENTO
        if (Gdx.input.isTouched()) {
            touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            stage.getViewport().unproject(touchPos);
            bucket.setX(touchPos.x - 32);
        }

        // 2. GENERAR GOTAS
        if (TimeUtils.nanoTime() - lastDropTime > 1000000000) {
            spawnRaindrop();
        }

        // 3. LÓGICA DE COLISIONES (ATRAPAR GOTAS)
        checkCollisions(delta);

        // 4. DIBUJADO
        game.batch.setProjectionMatrix(stage.getCamera().combined);
        game.batch.begin();
        game.batch.draw(fondo, 0, 0, 800, 480);

        for (Rectangle drop : raindrops) {
            game.batch.draw(game.manager.get(AssetDescriptors.GOTA), drop.x, drop.y, drop.width, drop.height);
        }

        font.draw(game.batch, "PUNTS: " + score, 20, 460);
        font.draw(game.batch, "VIDES: " + lives, 20, 440);
        game.batch.end();

        stage.act(delta);
        stage.draw();
    }

    private void checkCollisions(float delta) {
        // Creamos el rectángulo del cubo usando su posición actual de Actor
        Rectangle bucketRect = new Rectangle(bucket.getX(), bucket.getY(), bucket.getWidth(), bucket.getHeight());

        for (int i = 0; i < raindrops.size; i++) {
            Rectangle drop = raindrops.get(i);
            drop.y -= 250 * delta;

            // SI TOCAS LA GOTA: ¡PUNTO!
            if (drop.overlaps(bucketRect)) {
                score++;
                game.manager.get(AssetDescriptors.SONIDO).play();
                raindrops.removeIndex(i);
            }
            // SI LA GOTA SE TE ESCAPA Y CAE AL SUELO: ¡PIERDES VIDA!
            else if (drop.y + 64 < 0) {
                lives--;
                raindrops.removeIndex(i);
                if (lives <= 0) {
                    game.setScreen(new MainMenuScreen(game));
                }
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
