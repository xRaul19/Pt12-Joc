package com.exemple.jocs;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class GameScreen implements Screen {
    final Drop game;
    Stage escena;
    AssetManager manager;

    Personatge jugador;
    BitmapFont fontText;
    long ultimTempsBomba;

    int vides = 3;
    int punts = 0;

    public GameScreen(Drop game) {
        this.game = game;
        this.manager = new AssetManager();
        this.fontText = new BitmapFont(); // Font per defecte

        // Creem l'escenari
        escena = new Stage(new FitViewport(800, 480));
    }

    @Override
    public void show() {
        // Carregar coses
        manager.load(AssetDescriptors.personatge);
        manager.load(AssetDescriptors.obstacle);
        manager.load(AssetDescriptors.musicaFons);
        manager.load(AssetDescriptors.soExplosio);
        manager.finishLoading();

        jugador = new Personatge(manager.get(AssetDescriptors.personatge));
        escena.addActor(jugador);

        // Musica
        Music m = manager.get(AssetDescriptors.musicaFons);
        m.setLooping(true);
        m.play();

        // Control de ratolí/dedo
        Gdx.input.setInputProcessor(new InputHandler(this));
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1); // fons negre

        // Crear bombes cada segon
        if (TimeUtils.nanoTime() - ultimTempsBomba > 1000000000) {
            Bomba b = new Bomba(manager.get(AssetDescriptors.obstacle));
            escena.addActor(b);
            ultimTempsBomba = TimeUtils.nanoTime();
            punts++; // Punts per sobreviure
        }

        // Comprovar col·lisions (recorrem els actors de l'escena)
        for (int i = 0; i < escena.getActors().size; i++) {
            if (escena.getActors().get(i) instanceof Bomba) {
                Bomba b = (Bomba) escena.getActors().get(i);
                if (b.tocaPersonatge(jugador)) {
                    manager.get(AssetDescriptors.soExplosio).play();
                    vides--;
                    b.remove(); // esborrem la bomba que ens ha donat
                }
            }
        }

        escena.act(delta);
        escena.draw();

        // Dibuixem el text a sobre de tot
        game.batch.begin();
        fontText.draw(game.batch, "Vides: " + vides, 20, 460);
        fontText.draw(game.batch, "Puntuacio: " + punts, 20, 440);
        game.batch.end();

        // Si perdem...
        if (vides <= 0) {
            game.setScreen(new Main(game)); // Tornar al menú (o fer una pantalla de GameOver)
            dispose();
        }
    }

    // Cal omplir els altres mètodes buits per la interfície Screen
    @Override public void resize(int width, int height) { escena.getViewport().update(width, height, true); }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() { escena.dispose(); manager.dispose(); }
}
