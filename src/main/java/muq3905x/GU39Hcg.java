package muq3905x;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg implements Kuh1mAB7 {
    public final Kuh1mAB7[] njNibPNp;

    public GU39Hcg(Kuh1mAB7[] kuh1mAB7Arr) {
        this.njNibPNp = kuh1mAB7Arr;
    }

    @Override // muq3905x.Kuh1mAB7
    public final long aXYSYCVY() {
        long jMin = Long.MAX_VALUE;
        for (Kuh1mAB7 kuh1mAB7 : this.njNibPNp) {
            long jAXYSYCVY = kuh1mAB7.aXYSYCVY();
            if (jAXYSYCVY != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jAXYSYCVY);
            }
        }
        if (jMin == LongCompanionObject.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // muq3905x.Kuh1mAB7
    public final void eLbhX59K(long j10) {
        for (Kuh1mAB7 kuh1mAB7 : this.njNibPNp) {
            kuh1mAB7.eLbhX59K(j10);
        }
    }

    @Override // muq3905x.Kuh1mAB7
    public boolean eszJ2B0a(long j10) {
        boolean zEszJ2B0a;
        boolean z10 = false;
        do {
            long jZDWsfFRp = zDWsfFRp();
            if (jZDWsfFRp == Long.MIN_VALUE) {
                return z10;
            }
            zEszJ2B0a = false;
            for (Kuh1mAB7 kuh1mAB7 : this.njNibPNp) {
                long jZDWsfFRp2 = kuh1mAB7.zDWsfFRp();
                boolean z11 = jZDWsfFRp2 != Long.MIN_VALUE && jZDWsfFRp2 <= j10;
                if (jZDWsfFRp2 == jZDWsfFRp || z11) {
                    zEszJ2B0a |= kuh1mAB7.eszJ2B0a(j10);
                }
            }
            z10 |= zEszJ2B0a;
        } while (zEszJ2B0a);
        return z10;
    }

    @Override // muq3905x.Kuh1mAB7
    public boolean ivfTYNl() {
        for (Kuh1mAB7 kuh1mAB7 : this.njNibPNp) {
            if (kuh1mAB7.ivfTYNl()) {
                return true;
            }
        }
        return false;
    }

    @Override // muq3905x.Kuh1mAB7
    public final long zDWsfFRp() {
        long jMin = Long.MAX_VALUE;
        for (Kuh1mAB7 kuh1mAB7 : this.njNibPNp) {
            long jZDWsfFRp = kuh1mAB7.zDWsfFRp();
            if (jZDWsfFRp != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZDWsfFRp);
            }
        }
        if (jMin == LongCompanionObject.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
