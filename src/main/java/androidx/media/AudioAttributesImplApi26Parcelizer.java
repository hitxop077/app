package androidx.media;

import android.media.AudioAttributes;
import oa53b.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(AAnYcst aAnYcst) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.eszJ2B0a = (AudioAttributes) aAnYcst.jAM6dcNA(audioAttributesImplApi26.eszJ2B0a, 1);
        audioAttributesImplApi26.aXYSYCVY = aAnYcst.mTWLV(audioAttributesImplApi26.aXYSYCVY, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AAnYcst aAnYcst) {
        aAnYcst.c1pvtY(false, false);
        aAnYcst.egsKh(audioAttributesImplApi26.eszJ2B0a, 1);
        aAnYcst.fk0tr(audioAttributesImplApi26.aXYSYCVY, 2);
    }
}
