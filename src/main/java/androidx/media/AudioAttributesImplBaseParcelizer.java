package androidx.media;

import oa53b.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AAnYcst aAnYcst) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.eszJ2B0a = aAnYcst.mTWLV(audioAttributesImplBase.eszJ2B0a, 1);
        audioAttributesImplBase.aXYSYCVY = aAnYcst.mTWLV(audioAttributesImplBase.aXYSYCVY, 2);
        audioAttributesImplBase.eLbhX59K = aAnYcst.mTWLV(audioAttributesImplBase.eLbhX59K, 3);
        audioAttributesImplBase.zDWsfFRp = aAnYcst.mTWLV(audioAttributesImplBase.zDWsfFRp, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AAnYcst aAnYcst) {
        aAnYcst.c1pvtY(false, false);
        aAnYcst.fk0tr(audioAttributesImplBase.eszJ2B0a, 1);
        aAnYcst.fk0tr(audioAttributesImplBase.aXYSYCVY, 2);
        aAnYcst.fk0tr(audioAttributesImplBase.eLbhX59K, 3);
        aAnYcst.fk0tr(audioAttributesImplBase.zDWsfFRp, 4);
    }
}
