package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface IDClkQ0 extends ArqY6z {
    public static final D4KLUvX.MY3jR q1ORKN;
    public static final D4KLUvX.MY3jR qLLw0g;
    public static final D4KLUvX.MY3jR zPJpxWz;

    static {
        Class cls = Integer.TYPE;
        zPJpxWz = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageInput.inputFormat", cls);
        qLLw0g = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageInput.secondaryInputFormat", cls);
        q1ORKN = D4KLUvX.MY3jR.eszJ2B0a("camerax.core.imageInput.inputDynamicRange", nuw20tz.AfGFIA.class);
    }

    default nuw20tz.AfGFIA c1pvtY() {
        return (nuw20tz.AfGFIA) wodoxfe.HicDZW.dUI84((nuw20tz.AfGFIA) zDWsfFRp(q1ORKN, nuw20tz.AfGFIA.eLbhX59K));
    }

    default int getInputFormat() {
        return ((Integer) eszJ2B0a(zPJpxWz)).intValue();
    }

    default boolean mK94T() {
        return ivfTYNl(q1ORKN);
    }

    default int wZvYQ() {
        return ((Integer) zDWsfFRp(qLLw0g, 0)).intValue();
    }
}
