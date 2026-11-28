package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FjjWA4N extends MCUSO {
    public final int ivfTYNl;
    public int osx7Pl0E;
    public final byte[] zDWsfFRp;

    public FjjWA4N(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.zDWsfFRp = bArr;
        this.osx7Pl0E = 0;
        this.ivfTYNl = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void bsO5Vo(int i10, int i11) throws Ctz0A {
        sMxPLer(i10 << 3);
        sMxPLer(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void c1pvtY(int i10, long j10) throws Ctz0A {
        sMxPLer(i10 << 3);
        eImdmIyv(j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void dUI84(byte b10) throws Ctz0A {
        try {
            byte[] bArr = this.zDWsfFRp;
            int i10 = this.osx7Pl0E;
            this.osx7Pl0E = i10 + 1;
            bArr[i10] = b10;
        } catch (IndexOutOfBoundsException e10) {
            throw new Ctz0A(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void eImdmIyv(long j10) throws Ctz0A {
        if (!MCUSO.eLbhX59K || this.ivfTYNl - this.osx7Pl0E < 10) {
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.zDWsfFRp;
                    int i10 = this.osx7Pl0E;
                    this.osx7Pl0E = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new Ctz0A(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
                }
            }
            byte[] bArr2 = this.zDWsfFRp;
            int i11 = this.osx7Pl0E;
            this.osx7Pl0E = i11 + 1;
            bArr2[i11] = (byte) j10;
            return;
        }
        while (true) {
            int i12 = (int) j10;
            if ((j10 & (-128)) == 0) {
                byte[] bArr3 = this.zDWsfFRp;
                int i13 = this.osx7Pl0E;
                this.osx7Pl0E = i13 + 1;
                NkLCk.rtsRj(bArr3, i13, (byte) i12);
                return;
            }
            byte[] bArr4 = this.zDWsfFRp;
            int i14 = this.osx7Pl0E;
            this.osx7Pl0E = i14 + 1;
            NkLCk.rtsRj(bArr4, i14, (byte) ((i12 | 128) & 255));
            j10 >>>= 7;
        }
    }

    public final void gA0EO(String str) throws Ctz0A {
        int i10 = this.osx7Pl0E;
        try {
            int iEszJ2B0a = MCUSO.eszJ2B0a(str.length() * 3);
            int iEszJ2B0a2 = MCUSO.eszJ2B0a(str.length());
            if (iEszJ2B0a2 != iEszJ2B0a) {
                sMxPLer(SSStvurU.ivfTYNl(str));
                byte[] bArr = this.zDWsfFRp;
                int i11 = this.osx7Pl0E;
                this.osx7Pl0E = SSStvurU.zDWsfFRp(str, bArr, i11, this.ivfTYNl - i11);
                return;
            }
            int i12 = i10 + iEszJ2B0a2;
            this.osx7Pl0E = i12;
            int iZDWsfFRp = SSStvurU.zDWsfFRp(str, this.zDWsfFRp, i12, this.ivfTYNl - i12);
            this.osx7Pl0E = i10;
            sMxPLer((iZDWsfFRp - i10) - iEszJ2B0a2);
            this.osx7Pl0E = iZDWsfFRp;
        } catch (O4dWSEah e10) {
            this.osx7Pl0E = i10;
            zDWsfFRp(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new Ctz0A(e11);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void jAM6dcNA(int i10, FgkUs1 fgkUs1) throws Ctz0A {
        sMxPLer(11);
        bsO5Vo(2, i10);
        sMxPLer(26);
        sMxPLer(fgkUs1.eszJ2B0a());
        fgkUs1.aXYSYCVY(this);
        sMxPLer(12);
    }

    public final void jdF33N(byte[] bArr, int i10, int i11) {
        try {
            System.arraycopy(bArr, i10, this.zDWsfFRp, this.osx7Pl0E, i11);
            this.osx7Pl0E += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new Ctz0A(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), Integer.valueOf(i11)), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void mTWLV(byte[] bArr, int i10, int i11) {
        jdF33N(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void n84TFkA9(int i10, int i11) throws Ctz0A {
        sMxPLer((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void oZ7qYn(int i10, boolean z10) throws Ctz0A {
        sMxPLer(i10 << 3);
        dUI84(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final int osx7Pl0E() {
        return this.ivfTYNl - this.osx7Pl0E;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void oyaOvpOs(int i10, String str) throws Ctz0A {
        sMxPLer((i10 << 3) | 2);
        gA0EO(str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void q1ORKN(int i10, long j10) throws Ctz0A {
        sMxPLer((i10 << 3) | 1);
        uTIfLNK0(j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void qLLw0g(int i10) throws Ctz0A {
        try {
            byte[] bArr = this.zDWsfFRp;
            int i11 = this.osx7Pl0E;
            int i12 = i11 + 1;
            this.osx7Pl0E = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.osx7Pl0E = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.osx7Pl0E = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.osx7Pl0E = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new Ctz0A(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void rJCQt16(int i10, FgkUs1 fgkUs1, SUkpKn2 sUkpKn2) throws Ctz0A {
        sMxPLer((i10 << 3) | 2);
        sMxPLer(((VX4rr) fgkUs1).zDWsfFRp(sUkpKn2));
        sUkpKn2.ivfTYNl(fgkUs1, this.eszJ2B0a);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void rjljd6i(int i10, CPitRVD cPitRVD) throws IOException {
        sMxPLer((i10 << 3) | 2);
        sMxPLer(cPitRVD.zzd());
        cPitRVD.zzm(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void rtsRj(int i10, CPitRVD cPitRVD) throws IOException {
        sMxPLer(11);
        bsO5Vo(2, i10);
        rjljd6i(3, cPitRVD);
        sMxPLer(12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void sMxPLer(int i10) throws Ctz0A {
        while ((i10 & (-128)) != 0) {
            try {
                byte[] bArr = this.zDWsfFRp;
                int i11 = this.osx7Pl0E;
                this.osx7Pl0E = i11 + 1;
                bArr[i11] = (byte) ((i10 | 128) & 255);
                i10 >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new Ctz0A(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
            }
        }
        byte[] bArr2 = this.zDWsfFRp;
        int i12 = this.osx7Pl0E;
        this.osx7Pl0E = i12 + 1;
        bArr2[i12] = (byte) i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void uTIfLNK0(long j10) throws Ctz0A {
        try {
            byte[] bArr = this.zDWsfFRp;
            int i10 = this.osx7Pl0E;
            int i11 = i10 + 1;
            this.osx7Pl0E = i11;
            bArr[i10] = (byte) (((int) j10) & 255);
            int i12 = i10 + 2;
            this.osx7Pl0E = i12;
            bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
            int i13 = i10 + 3;
            this.osx7Pl0E = i13;
            bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
            int i14 = i10 + 4;
            this.osx7Pl0E = i14;
            bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
            int i15 = i10 + 5;
            this.osx7Pl0E = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.osx7Pl0E = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.osx7Pl0E = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.osx7Pl0E = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new Ctz0A(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.ivfTYNl), 1), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void uYRSwDm(int i10, int i11) throws Ctz0A {
        sMxPLer(i10 << 3);
        yxejkub(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void yxejkub(int i10) throws Ctz0A {
        if (i10 >= 0) {
            sMxPLer(i10);
        } else {
            eImdmIyv(i10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.MCUSO
    public final void zPJpxWz(int i10, int i11) throws Ctz0A {
        sMxPLer((i10 << 3) | 5);
        qLLw0g(i11);
    }
}
