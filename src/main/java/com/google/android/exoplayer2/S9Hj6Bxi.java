package com.google.android.exoplayer2;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class S9Hj6Bxi {
    public static final S9Hj6Bxi dUI84;
    public static final S9Hj6Bxi eLbhX59K;
    public static final S9Hj6Bxi ivfTYNl;
    public static final S9Hj6Bxi osx7Pl0E;
    public static final S9Hj6Bxi zDWsfFRp;
    public final long aXYSYCVY;
    public final long eszJ2B0a;

    static {
        S9Hj6Bxi s9Hj6Bxi = new S9Hj6Bxi(0L, 0L);
        eLbhX59K = s9Hj6Bxi;
        zDWsfFRp = new S9Hj6Bxi(LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE);
        ivfTYNl = new S9Hj6Bxi(LongCompanionObject.MAX_VALUE, 0L);
        osx7Pl0E = new S9Hj6Bxi(0L, LongCompanionObject.MAX_VALUE);
        dUI84 = s9Hj6Bxi;
    }

    public S9Hj6Bxi(long j10, long j11) {
        t3jmd7k.MY3jR.eszJ2B0a(j10 >= 0);
        t3jmd7k.MY3jR.eszJ2B0a(j11 >= 0);
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && S9Hj6Bxi.class == obj.getClass()) {
            S9Hj6Bxi s9Hj6Bxi = (S9Hj6Bxi) obj;
            if (this.eszJ2B0a == s9Hj6Bxi.eszJ2B0a && this.aXYSYCVY == s9Hj6Bxi.aXYSYCVY) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    public long eszJ2B0a(long j10, long j11, long j12) {
        long j13 = this.eszJ2B0a;
        if (j13 == 0 && this.aXYSYCVY == 0) {
            return j10;
        }
        long jPfHToxF = t3jmd7k.YcaGN.pfHToxF(j10, j13, Long.MIN_VALUE);
        long jAXYSYCVY = t3jmd7k.YcaGN.aXYSYCVY(j10, this.aXYSYCVY, LongCompanionObject.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jPfHToxF <= j11 && j11 <= jAXYSYCVY;
        if (jPfHToxF <= j12 && j12 <= jAXYSYCVY) {
            z10 = true;
        }
        if (z11 && z10) {
            if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
                return j11;
            }
            return j12;
        }
        if (!z11) {
            if (z10) {
                return j12;
            }
            return jPfHToxF;
        }
        return j11;
    }

    public int hashCode() {
        return (((int) this.eszJ2B0a) * 31) + ((int) this.aXYSYCVY);
    }
}
