package com.google.android.gms.internal.fido;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 {
    public final char[] aXYSYCVY;
    public final byte[] dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final boolean oZ7qYn;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX WARN: Illegal instructions before constructor call */
    public LksRT6(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i10 = 0; i10 < cArr.length; i10++) {
            char c10 = cArr[i10];
            boolean z10 = true;
            JQAVH.zDWsfFRp(c10 < 128, "Non-ASCII character: %s", c10);
            if (bArr[c10] != -1) {
                z10 = false;
            }
            JQAVH.zDWsfFRp(z10, "Duplicate character: %s", c10);
            bArr[c10] = (byte) i10;
        }
        this(str, cArr, bArr, false);
    }

    public final boolean aXYSYCVY(char c10) {
        return this.dUI84[61] != -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LksRT6) {
            LksRT6 lksRT6 = (LksRT6) obj;
            boolean z10 = lksRT6.oZ7qYn;
            if (Arrays.equals(this.aXYSYCVY, lksRT6.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    public final char eszJ2B0a(int i10) {
        return this.aXYSYCVY[i10];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.aXYSYCVY) + 1237;
    }

    public final String toString() {
        return this.eszJ2B0a;
    }

    public LksRT6(String str, char[] cArr, byte[] bArr, boolean z10) {
        this.eszJ2B0a = str;
        cArr.getClass();
        this.aXYSYCVY = cArr;
        try {
            int length = cArr.length;
            int iAXYSYCVY = GMtmhHQ.aXYSYCVY(length, RoundingMode.UNNECESSARY);
            this.zDWsfFRp = iAXYSYCVY;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iAXYSYCVY);
            int i10 = 1 << (3 - iNumberOfTrailingZeros);
            this.ivfTYNl = i10;
            this.osx7Pl0E = iAXYSYCVY >> iNumberOfTrailingZeros;
            this.eLbhX59K = length - 1;
            this.dUI84 = bArr;
            boolean[] zArr = new boolean[i10];
            for (int i11 = 0; i11 < this.osx7Pl0E; i11++) {
                zArr[GMtmhHQ.eszJ2B0a(i11 * 8, this.zDWsfFRp, RoundingMode.CEILING)] = true;
            }
            this.oZ7qYn = false;
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
        }
    }
}
