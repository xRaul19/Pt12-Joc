package com.exemple.jocs;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;

public class AssetDescriptors {
    public static final AssetDescriptor<Texture> JUGADOR = new AssetDescriptor<>("bucket.png", Texture.class);
    public static final AssetDescriptor<Texture> GOTA = new AssetDescriptor<>("drop.png", Texture.class);
    public static final AssetDescriptor<Texture> FONDO = new AssetDescriptor<>("background.png", Texture.class);
    public static final AssetDescriptor<Music> MUSICA = new AssetDescriptor<>("music.mp3", Music.class);
    public static final AssetDescriptor<Sound> SONIDO = new AssetDescriptor<>("drop.mp3", Sound.class);
    // He quitado el SKIN para evitar el cierre directo
}
