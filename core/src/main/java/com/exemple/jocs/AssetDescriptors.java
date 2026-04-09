package com.exemple.jocs;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;

public class AssetDescriptors {
    // Imatges
    public static final AssetDescriptor<Texture> personatge = new AssetDescriptor<>("gat.png", Texture.class);
    public static final AssetDescriptor<Texture> obstacle = new AssetDescriptor<>("bomba.png", Texture.class);
    public static final AssetDescriptor<Texture> fons = new AssetDescriptor<>("background.png", Texture.class);

    // Sons
    public static final AssetDescriptor<Music> musicaFons = new AssetDescriptor<>("music.mp3", Music.class);
    public static final AssetDescriptor<Sound> soExplosio = new AssetDescriptor<>("drop.mp3", Sound.class);
}
