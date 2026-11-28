package androidx.media;

import android.media.AudioAttributes;
import oa53b.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AAnYcst aAnYcst) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.eszJ2B0a = (AudioAttributes) aAnYcst.jAM6dcNA(audioAttributesImplApi21.eszJ2B0a, 1);
        audioAttributesImplApi21.aXYSYCVY = aAnYcst.mTWLV(audioAttributesImplApi21.aXYSYCVY, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AAnYcst aAnYcst) {
        aAnYcst.c1pvtY(false, false);
        aAnYcst.egsKh(audioAttributesImplApi21.eszJ2B0a, 1);
        aAnYcst.fk0tr(audioAttributesImplApi21.aXYSYCVY, 2);
    }
}
