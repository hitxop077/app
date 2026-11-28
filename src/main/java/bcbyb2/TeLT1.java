package bcbyb2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TeLT1 {
    public static final Object dUI84 = new Object();
    public final NrgHOGN aXYSYCVY;
    public final Object eLbhX59K;
    public final String eszJ2B0a;
    public volatile Object ivfTYNl;
    public volatile Object osx7Pl0E;
    public final Object zDWsfFRp;

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Object eszJ2B0a(Object obj) {
        synchronized (this.zDWsfFRp) {
        }
        if (obj != null) {
            return obj;
        }
        if (XyHtCm.eszJ2B0a == null) {
            return this.eLbhX59K;
        }
        synchronized (dUI84) {
            try {
                if (LNd998w.eszJ2B0a()) {
                    return this.osx7Pl0E == null ? this.eLbhX59K : this.osx7Pl0E;
                }
                try {
                    for (TeLT1 teLT1 : Qq2TyU2J.eszJ2B0a) {
                        if (LNd998w.eszJ2B0a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            NrgHOGN nrgHOGN = teLT1.aXYSYCVY;
                            if (nrgHOGN != null) {
                                objZza = nrgHOGN.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (dUI84) {
                            teLT1.osx7Pl0E = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                NrgHOGN nrgHOGN2 = this.aXYSYCVY;
                if (nrgHOGN2 == null) {
                    return this.eLbhX59K;
                }
                try {
                    return nrgHOGN2.zza();
                } catch (IllegalStateException unused3) {
                    return this.eLbhX59K;
                } catch (SecurityException unused4) {
                    return this.eLbhX59K;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public TeLT1(String str, Object obj, Object obj2, NrgHOGN nrgHOGN, boolean z10) {
        this.zDWsfFRp = new Object();
        this.ivfTYNl = null;
        this.osx7Pl0E = null;
        this.eszJ2B0a = str;
        this.eLbhX59K = obj;
        this.aXYSYCVY = nrgHOGN;
    }
}
