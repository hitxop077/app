package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZnYtB8l {
    public static long aXYSYCVY(long j10, long j11) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j10) + Long.numberOfLeadingZeros(~j10) + Long.numberOfLeadingZeros(j11) + Long.numberOfLeadingZeros(~j11);
        long j12 = j10 * j11;
        if (iNumberOfLeadingZeros > 65) {
            return j12;
        }
        zDWsfFRp(iNumberOfLeadingZeros >= 64, "checkedMultiply", j10, j11);
        zDWsfFRp((j10 >= 0) | (j11 != Long.MIN_VALUE), "checkedMultiply", j10, j11);
        zDWsfFRp(j10 == 0 || j12 / j10 == j11, "checkedMultiply", j10, j11);
        return j12;
    }

    public static long eLbhX59K(long j10, long j11) {
        long j12 = j10 - j11;
        zDWsfFRp(((j10 ^ j11) >= 0) | ((j10 ^ j12) >= 0), "checkedSubtract", j10, j11);
        return j12;
    }

    public static long eszJ2B0a(long j10, long j11) {
        long j12 = j10 + j11;
        zDWsfFRp(((j10 ^ j11) < 0) | ((j10 ^ j12) >= 0), "checkedAdd", j10, j11);
        return j12;
    }

    public static void zDWsfFRp(boolean z10, String str, long j10, long j11) {
        if (z10) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j10 + ", " + j11 + ")");
    }
}
