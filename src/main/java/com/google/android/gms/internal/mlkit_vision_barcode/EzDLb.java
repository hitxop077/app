package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EzDLb extends S104V {
    public /* synthetic */ EzDLb(S9Hj6Bxi s9Hj6Bxi) {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final LV4CzgpJ aXYSYCVY(GAJbYy gAJbYy, LV4CzgpJ lV4CzgpJ) {
        LV4CzgpJ lV4CzgpJ2;
        synchronized (gAJbYy) {
            try {
                lV4CzgpJ2 = gAJbYy.gmzPK;
                if (lV4CzgpJ2 != lV4CzgpJ) {
                    gAJbYy.gmzPK = lV4CzgpJ;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lV4CzgpJ2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean dUI84(GAJbYy gAJbYy, LV4CzgpJ lV4CzgpJ, LV4CzgpJ lV4CzgpJ2) {
        synchronized (gAJbYy) {
            try {
                if (gAJbYy.gmzPK != lV4CzgpJ) {
                    return false;
                }
                gAJbYy.gmzPK = lV4CzgpJ2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final void eLbhX59K(LV4CzgpJ lV4CzgpJ, LV4CzgpJ lV4CzgpJ2) {
        lV4CzgpJ.aXYSYCVY = lV4CzgpJ2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final DuA2vx eszJ2B0a(GAJbYy gAJbYy, DuA2vx duA2vx) {
        DuA2vx duA2vx2;
        synchronized (gAJbYy) {
            try {
                duA2vx2 = gAJbYy.vo5p9AUA;
                if (duA2vx2 != duA2vx) {
                    gAJbYy.vo5p9AUA = duA2vx;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return duA2vx2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean ivfTYNl(GAJbYy gAJbYy, DuA2vx duA2vx, DuA2vx duA2vx2) {
        synchronized (gAJbYy) {
            try {
                if (gAJbYy.vo5p9AUA != duA2vx) {
                    return false;
                }
                gAJbYy.vo5p9AUA = duA2vx2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean osx7Pl0E(GAJbYy gAJbYy, Object obj, Object obj2) {
        synchronized (gAJbYy) {
            try {
                if (gAJbYy.njNibPNp != obj) {
                    return false;
                }
                gAJbYy.njNibPNp = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final void zDWsfFRp(LV4CzgpJ lV4CzgpJ, Thread thread) {
        lV4CzgpJ.eszJ2B0a = thread;
    }
}
