package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface GMtmhHQ extends ArqY6z {
    public static final D4KLUvX.MY3jR eszJ2B0a = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.camera.useCaseConfigFactory", CkUmZ9.class);
    public static final D4KLUvX.MY3jR aXYSYCVY = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.camera.compatibilityId", ANa7XE.class);
    public static final D4KLUvX.MY3jR eLbhX59K = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);
    public static final D4KLUvX.MY3jR zDWsfFRp = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.camera.SessionProcessor", SiyNFU.class);
    public static final D4KLUvX.MY3jR ivfTYNl = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.camera.isZslDisabled", Boolean.class);
    public static final D4KLUvX.MY3jR osx7Pl0E = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.camera.isPostviewSupported", Boolean.class);
    public static final D4KLUvX.MY3jR dUI84 = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.camera.PostviewFormatSelector", MY3jR.class);
    public static final D4KLUvX.MY3jR oZ7qYn = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);
    public static final MY3jR rjljd6i = new MY3jR() { // from class: androidx.camera.core.impl.ItX6BnZf
    };

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
    }

    default boolean akPTh9t() {
        return ((Boolean) zDWsfFRp(oZ7qYn, Boolean.FALSE)).booleanValue();
    }

    default SiyNFU ceTXybVl(SiyNFU siyNFU) {
        android.support.v4.media.MY3jR.eszJ2B0a(zDWsfFRp(zDWsfFRp, siyNFU));
        return null;
    }

    ANa7XE gA0EO();

    default boolean nyeBEo() {
        return ((Boolean) zDWsfFRp(osx7Pl0E, Boolean.FALSE)).booleanValue();
    }

    default int ydGaB1bU() {
        return ((Integer) zDWsfFRp(eLbhX59K, 0)).intValue();
    }

    default CkUmZ9 zPJpxWz() {
        return (CkUmZ9) zDWsfFRp(eszJ2B0a, CkUmZ9.eszJ2B0a);
    }
}
