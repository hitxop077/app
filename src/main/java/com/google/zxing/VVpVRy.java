package com.google.zxing;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy extends HicDZW {
    public final int dUI84;
    public final byte[] eLbhX59K;
    public final int ivfTYNl;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    public VVpVRy(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10) {
        super(i14, i15);
        if (i12 + i14 > i10 || i13 + i15 > i11) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.eLbhX59K = bArr;
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
        this.osx7Pl0E = i12;
        this.dUI84 = i13;
        if (z10) {
            zPJpxWz(i14, i15);
        }
    }

    @Override // com.google.zxing.HicDZW
    public byte[] aXYSYCVY() {
        int iZDWsfFRp = zDWsfFRp();
        int iEszJ2B0a = eszJ2B0a();
        int i10 = this.zDWsfFRp;
        if (iZDWsfFRp == i10 && iEszJ2B0a == this.ivfTYNl) {
            return this.eLbhX59K;
        }
        int i11 = iZDWsfFRp * iEszJ2B0a;
        byte[] bArr = new byte[i11];
        int i12 = (this.dUI84 * i10) + this.osx7Pl0E;
        if (iZDWsfFRp == i10) {
            System.arraycopy(this.eLbhX59K, i12, bArr, 0, i11);
            return bArr;
        }
        for (int i13 = 0; i13 < iEszJ2B0a; i13++) {
            System.arraycopy(this.eLbhX59K, i12, bArr, i13 * iZDWsfFRp, iZDWsfFRp);
            i12 += this.zDWsfFRp;
        }
        return bArr;
    }

    public int dUI84() {
        return eszJ2B0a() / 2;
    }

    @Override // com.google.zxing.HicDZW
    public byte[] eLbhX59K(int i10, byte[] bArr) {
        if (i10 < 0 || i10 >= eszJ2B0a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i10)));
        }
        int iZDWsfFRp = zDWsfFRp();
        if (bArr == null || bArr.length < iZDWsfFRp) {
            bArr = new byte[iZDWsfFRp];
        }
        System.arraycopy(this.eLbhX59K, ((i10 + this.dUI84) * this.zDWsfFRp) + this.osx7Pl0E, bArr, 0, iZDWsfFRp);
        return bArr;
    }

    public int oZ7qYn() {
        return zDWsfFRp() / 2;
    }

    public int[] rjljd6i() {
        int iZDWsfFRp = zDWsfFRp() / 2;
        int iEszJ2B0a = eszJ2B0a() / 2;
        int[] iArr = new int[iZDWsfFRp * iEszJ2B0a];
        byte[] bArr = this.eLbhX59K;
        int i10 = (this.dUI84 * this.zDWsfFRp) + this.osx7Pl0E;
        for (int i11 = 0; i11 < iEszJ2B0a; i11++) {
            int i12 = i11 * iZDWsfFRp;
            for (int i13 = 0; i13 < iZDWsfFRp; i13++) {
                iArr[i12 + i13] = ((bArr[(i13 << 1) + i10] & UByte.MAX_VALUE) * 65793) | p497q7.SFMiYa.QR_KEY_BLACK;
            }
            i10 += this.zDWsfFRp << 1;
        }
        return iArr;
    }

    public final void zPJpxWz(int i10, int i11) {
        byte[] bArr = this.eLbhX59K;
        int i12 = (this.dUI84 * this.zDWsfFRp) + this.osx7Pl0E;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = (i10 / 2) + i12;
            int i15 = (i12 + i10) - 1;
            int i16 = i12;
            while (i16 < i14) {
                byte b10 = bArr[i16];
                bArr[i16] = bArr[i15];
                bArr[i15] = b10;
                i16++;
                i15--;
            }
            i13++;
            i12 += this.zDWsfFRp;
        }
    }
}
