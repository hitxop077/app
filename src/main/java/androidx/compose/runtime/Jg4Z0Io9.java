package androidx.compose.runtime;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Jg4Z0Io9 {
    public static final Object eszJ2B0a = new Object();
    public static final ItX6BnZf aXYSYCVY = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ItX6BnZf {
    }

    public static final Wl27nX2 aXYSYCVY(XbU7b xbU7b, O5Z56VT6 o5z56vt6) {
        return new JmXmcSi(o5z56vt6, xbU7b, null, 4, null);
    }

    public static final void dUI84(List list, int i10, int i11) {
        Object obj = list.get(i10);
        list.set(i10, list.get(i11));
        list.set(i11, obj);
    }

    public static final NUIvmoc eszJ2B0a(XbU7b xbU7b, O5Z56VT6 o5z56vt6) {
        return new JmXmcSi(o5z56vt6, xbU7b, null, 4, null);
    }

    public static final void osx7Pl0E(androidx.collection.PGzD6265 pGzD6265, int i10, int i11) {
        int iEszJ2B0a = pGzD6265.eszJ2B0a(i10);
        pGzD6265.uTIfLNK0(i10, pGzD6265.eszJ2B0a(i11));
        pGzD6265.uTIfLNK0(i11, iEszJ2B0a);
    }
}
