package androidx.media;

import oa53b.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AAnYcst aAnYcst) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.eszJ2B0a = (AudioAttributesImpl) aAnYcst.bsO5Vo(audioAttributesCompat.eszJ2B0a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AAnYcst aAnYcst) {
        aAnYcst.c1pvtY(false, false);
        aAnYcst.sgXstV(audioAttributesCompat.eszJ2B0a, 1);
    }
}
