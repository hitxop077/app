package com.airbnb.lottie;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static boolean aXYSYCVY = false;
    public static eaebvt.N1vNRFSd dUI84 = null;
    public static boolean eLbhX59K = true;
    public static boolean eszJ2B0a = false;
    public static volatile eaebvt.GU39Hcg oZ7qYn = null;
    public static eaebvt.XbU7b osx7Pl0E = null;
    public static volatile eaebvt.W7Cnq5 rjljd6i = null;
    public static boolean zDWsfFRp = true;
    public static ThreadLocal zPJpxWz;
    public static MY3jR ivfTYNl = MY3jR.AUTOMATIC;
    public static osq5k5x.AAnYcst qLLw0g = new osq5k5x.RFQ3AA8();

    public static void aXYSYCVY(String str) {
        if (aXYSYCVY) {
            dUI84().eszJ2B0a(str);
        }
    }

    public static j05nfv3.GU39Hcg dUI84() {
        j05nfv3.GU39Hcg gU39Hcg = (j05nfv3.GU39Hcg) zPJpxWz.get();
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        j05nfv3.GU39Hcg gU39Hcg2 = new j05nfv3.GU39Hcg();
        zPJpxWz.set(gU39Hcg2);
        return gU39Hcg2;
    }

    public static float eLbhX59K(String str) {
        if (aXYSYCVY) {
            return dUI84().aXYSYCVY(str);
        }
        return 0.0f;
    }

    public static /* synthetic */ File eszJ2B0a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static boolean ivfTYNl() {
        return zDWsfFRp;
    }

    public static boolean oZ7qYn() {
        return aXYSYCVY;
    }

    public static osq5k5x.AAnYcst osx7Pl0E() {
        return qLLw0g;
    }

    public static eaebvt.W7Cnq5 rjljd6i(Context context) {
        eaebvt.W7Cnq5 w7Cnq5;
        if (!eLbhX59K) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        eaebvt.W7Cnq5 w7Cnq6 = rjljd6i;
        if (w7Cnq6 != null) {
            return w7Cnq6;
        }
        synchronized (eaebvt.W7Cnq5.class) {
            try {
                w7Cnq5 = rjljd6i;
                if (w7Cnq5 == null) {
                    eaebvt.N1vNRFSd n1vNRFSd = dUI84;
                    if (n1vNRFSd == null) {
                        n1vNRFSd = new eaebvt.N1vNRFSd() { // from class: com.airbnb.lottie.LNd998w
                            @Override // eaebvt.N1vNRFSd
                            public final File eszJ2B0a() {
                                return N1vNRFSd.eszJ2B0a(applicationContext);
                            }
                        };
                    }
                    w7Cnq5 = new eaebvt.W7Cnq5(n1vNRFSd);
                    rjljd6i = w7Cnq5;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return w7Cnq5;
    }

    public static MY3jR zDWsfFRp() {
        return ivfTYNl;
    }

    public static eaebvt.GU39Hcg zPJpxWz(Context context) {
        eaebvt.GU39Hcg gU39Hcg;
        eaebvt.GU39Hcg gU39Hcg2 = oZ7qYn;
        if (gU39Hcg2 != null) {
            return gU39Hcg2;
        }
        synchronized (eaebvt.GU39Hcg.class) {
            try {
                gU39Hcg = oZ7qYn;
                if (gU39Hcg == null) {
                    eaebvt.W7Cnq5 w7Cnq5Rjljd6i = rjljd6i(context);
                    eaebvt.XbU7b aAnYcst = osx7Pl0E;
                    if (aAnYcst == null) {
                        aAnYcst = new eaebvt.AAnYcst();
                    }
                    gU39Hcg = new eaebvt.GU39Hcg(w7Cnq5Rjljd6i, aAnYcst);
                    oZ7qYn = gU39Hcg;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gU39Hcg;
    }
}
