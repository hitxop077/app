package W4;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static XbU7b eLbhX59K;
    public static boolean zDWsfFRp;
    public p465p5.AAnYcst aXYSYCVY;
    public Context eszJ2B0a;

    public static XbU7b eLbhX59K() {
        XbU7b xbU7b = eLbhX59K;
        if (xbU7b != null) {
            return xbU7b;
        }
        throw new IllegalStateException("You need to call init() at least once to create the singleton");
    }

    public static boolean osx7Pl0E() {
        return eLbhX59K == null || zDWsfFRp;
    }

    public static void zDWsfFRp(Context context, boolean z10, p465p5.AAnYcst aAnYcst, int i10) {
        try {
            synchronized (XbU7b.class) {
                try {
                    if (eLbhX59K == null) {
                        XbU7b xbU7b = new XbU7b();
                        eLbhX59K = xbU7b;
                        xbU7b.ivfTYNl(context, z10, aAnYcst, i10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (p159f5.MY3jR e10) {
            XbU7b xbU7b2 = eLbhX59K;
            if (xbU7b2 != null) {
                xbU7b2.eszJ2B0a();
            }
            eLbhX59K = null;
            throw e10;
        }
    }

    public AAnYcst aXYSYCVY() {
        return HicDZW.osx7Pl0E();
    }

    public LNd998w dUI84() {
        return N1vNRFSd.eszJ2B0a();
    }

    public final void ivfTYNl(Context context, boolean z10, p465p5.AAnYcst aAnYcst, int i10) {
        this.eszJ2B0a = context;
        HicDZW.ivfTYNl().zDWsfFRp(context, i10);
        N1vNRFSd.aXYSYCVY(context);
        p128e5.XbU7b.dUI84(context);
        this.aXYSYCVY = aAnYcst;
    }

    public synchronized void oZ7qYn(p220h5.MY3jR mY3jR) {
        dUI84().zDWsfFRp(mY3jR);
    }

    public final void eszJ2B0a() {
    }
}
