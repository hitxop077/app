package com.google.zxing;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public HicDZW(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public abstract byte[] aXYSYCVY();

    public abstract byte[] eLbhX59K(int i10, byte[] bArr);

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public boolean ivfTYNl() {
        return false;
    }

    public HicDZW osx7Pl0E() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c10;
        int i10 = this.eszJ2B0a;
        byte[] bArrELbhX59K = new byte[i10];
        StringBuilder sb2 = new StringBuilder(this.aXYSYCVY * (i10 + 1));
        for (int i11 = 0; i11 < this.aXYSYCVY; i11++) {
            bArrELbhX59K = eLbhX59K(i11, bArrELbhX59K);
            for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
                int i13 = bArrELbhX59K[i12] & UByte.MAX_VALUE;
                if (i13 < 64) {
                    c10 = '#';
                } else if (i13 < 128) {
                    c10 = '+';
                } else {
                    c10 = i13 < 192 ? '.' : ' ';
                }
                sb2.append(c10);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
