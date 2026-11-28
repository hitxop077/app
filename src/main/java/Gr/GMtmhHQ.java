package Gr;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class GMtmhHQ implements org.bouncycastle.crypto.N1vNRFSd {
    public static final byte[] zDWsfFRp = {ByteCompanionObject.MIN_VALUE, 27, 54, 108, -40, -85, 77, -102, 47, 94, -68, 99, -58, -105, 53, 106, -44};
    public boolean eLbhX59K;
    public final int[] eszJ2B0a = new int[4];
    public boolean aXYSYCVY = false;

    private int ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iEszJ2B0a = wt.SFMiYa.eszJ2B0a(bArr, i10);
        int iEszJ2B0a2 = wt.SFMiYa.eszJ2B0a(bArr, i10 + 4);
        int iEszJ2B0a3 = wt.SFMiYa.eszJ2B0a(bArr, i10 + 8);
        int iEszJ2B0a4 = wt.SFMiYa.eszJ2B0a(bArr, i10 + 12);
        int[] iArr = this.eszJ2B0a;
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        int i15 = iArr[3];
        int i16 = 16;
        while (true) {
            int i17 = iEszJ2B0a ^ iEszJ2B0a3;
            int iELbhX59K = i17 ^ (wt.HicDZW.eLbhX59K(i17, 8) ^ wt.HicDZW.eLbhX59K(i17, 24));
            int i18 = iEszJ2B0a2 ^ i13;
            int i19 = iEszJ2B0a4 ^ i15;
            int i20 = i18 ^ i19;
            int iELbhX59K2 = i20 ^ (wt.HicDZW.eLbhX59K(i20, 24) ^ wt.HicDZW.eLbhX59K(i20, 8));
            int i21 = i18 ^ iELbhX59K;
            int i22 = (iEszJ2B0a3 ^ i14) ^ iELbhX59K2;
            int i23 = i19 ^ iELbhX59K;
            int i24 = ((iEszJ2B0a ^ i12) ^ iELbhX59K2) ^ (zDWsfFRp[i16] & UByte.MAX_VALUE);
            i16--;
            if (i16 < 0) {
                wt.SFMiYa.dUI84(i24, bArr2, i11);
                wt.SFMiYa.dUI84(i21, bArr2, i11 + 4);
                wt.SFMiYa.dUI84(i22, bArr2, i11 + 8);
                wt.SFMiYa.dUI84(i23, bArr2, i11 + 12);
                return 16;
            }
            int iELbhX59K3 = wt.HicDZW.eLbhX59K(i21, 1);
            int iELbhX59K4 = wt.HicDZW.eLbhX59K(i22, 5);
            int iELbhX59K5 = wt.HicDZW.eLbhX59K(i23, 2);
            int i25 = iELbhX59K3 ^ (iELbhX59K5 | iELbhX59K4);
            int i26 = ~i25;
            int i27 = i24 ^ (iELbhX59K4 & i26);
            int i28 = (iELbhX59K4 ^ (i26 ^ iELbhX59K5)) ^ i27;
            int i29 = i25 ^ (i27 | i28);
            int i30 = iELbhX59K5 ^ (i28 & i29);
            iEszJ2B0a2 = wt.HicDZW.eLbhX59K(i29, 31);
            iEszJ2B0a3 = wt.HicDZW.eLbhX59K(i28, 27);
            int iELbhX59K6 = wt.HicDZW.eLbhX59K(i27, 30);
            iEszJ2B0a = i30;
            iEszJ2B0a4 = iELbhX59K6;
        }
    }

    private int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int iEszJ2B0a = wt.SFMiYa.eszJ2B0a(bArr, i10);
        int iEszJ2B0a2 = wt.SFMiYa.eszJ2B0a(bArr, i10 + 4);
        int iEszJ2B0a3 = wt.SFMiYa.eszJ2B0a(bArr, i10 + 8);
        int iEszJ2B0a4 = wt.SFMiYa.eszJ2B0a(bArr, i10 + 12);
        int[] iArr = this.eszJ2B0a;
        int i12 = 0;
        int i13 = iArr[0];
        int i14 = 1;
        int i15 = iArr[1];
        int i16 = iArr[2];
        int i17 = iArr[3];
        while (true) {
            int i18 = iEszJ2B0a ^ (zDWsfFRp[i12] & UByte.MAX_VALUE);
            int i19 = i18 ^ iEszJ2B0a3;
            int iELbhX59K = i19 ^ (wt.HicDZW.eLbhX59K(i19, 8) ^ wt.HicDZW.eLbhX59K(i19, 24));
            int i20 = iEszJ2B0a2 ^ i15;
            int i21 = iEszJ2B0a4 ^ i17;
            int i22 = i14;
            int i23 = i20 ^ i21;
            int iELbhX59K2 = i23 ^ (wt.HicDZW.eLbhX59K(i23, 24) ^ wt.HicDZW.eLbhX59K(i23, 8));
            int i24 = (i18 ^ i13) ^ iELbhX59K2;
            int i25 = i20 ^ iELbhX59K;
            int i26 = (iEszJ2B0a3 ^ i16) ^ iELbhX59K2;
            int i27 = i21 ^ iELbhX59K;
            i12++;
            if (i12 > 16) {
                wt.SFMiYa.dUI84(i24, bArr2, i11);
                wt.SFMiYa.dUI84(i25, bArr2, i11 + 4);
                wt.SFMiYa.dUI84(i26, bArr2, i11 + 8);
                wt.SFMiYa.dUI84(i27, bArr2, i11 + 12);
                return 16;
            }
            i14 = i22;
            int iELbhX59K3 = wt.HicDZW.eLbhX59K(i25, i14);
            int iELbhX59K4 = wt.HicDZW.eLbhX59K(i26, 5);
            int iELbhX59K5 = wt.HicDZW.eLbhX59K(i27, 2);
            int i28 = iELbhX59K3 ^ (iELbhX59K5 | iELbhX59K4);
            int i29 = ~i28;
            int i30 = i24 ^ (iELbhX59K4 & i29);
            int i31 = (iELbhX59K4 ^ (i29 ^ iELbhX59K5)) ^ i30;
            int i32 = i28 ^ (i30 | i31);
            int i33 = iELbhX59K5 ^ (i31 & i32);
            iEszJ2B0a2 = wt.HicDZW.eLbhX59K(i32, 31);
            iEszJ2B0a3 = wt.HicDZW.eLbhX59K(i31, 27);
            int iELbhX59K6 = wt.HicDZW.eLbhX59K(i30, 30);
            iEszJ2B0a = i33;
            iEszJ2B0a4 = iELbhX59K6;
        }
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (!this.aXYSYCVY) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 > bArr.length - 16) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        if (i11 <= bArr2.length - 16) {
            return this.eLbhX59K ? osx7Pl0E(bArr, i10, bArr2, i11) : ivfTYNl(bArr, i10, bArr2, i11);
        }
        throw new org.bouncycastle.crypto.AfGFIA("output buffer too short");
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "Noekeon";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameter passed to Noekeon init - " + jqavh.getClass().getName());
        }
        byte[] bArrAXYSYCVY = ((Or.VX4rr) jqavh).aXYSYCVY();
        if (bArrAXYSYCVY.length != 16) {
            throw new IllegalArgumentException("Key length not 128 bits.");
        }
        wt.SFMiYa.aXYSYCVY(bArrAXYSYCVY, 0, this.eszJ2B0a, 0, 4);
        if (!z10) {
            int[] iArr = this.eszJ2B0a;
            int i10 = iArr[0];
            int i11 = iArr[1];
            int i12 = iArr[2];
            int i13 = iArr[3];
            int i14 = i10 ^ i12;
            int iELbhX59K = i14 ^ (wt.HicDZW.eLbhX59K(i14, 8) ^ wt.HicDZW.eLbhX59K(i14, 24));
            int i15 = i11 ^ i13;
            int iELbhX59K2 = (wt.HicDZW.eLbhX59K(i15, 8) ^ wt.HicDZW.eLbhX59K(i15, 24)) ^ i15;
            int i16 = i11 ^ iELbhX59K;
            int i17 = i13 ^ iELbhX59K;
            int[] iArr2 = this.eszJ2B0a;
            iArr2[0] = i10 ^ iELbhX59K2;
            iArr2[1] = i16;
            iArr2[2] = i12 ^ iELbhX59K2;
            iArr2[3] = i17;
        }
        this.eLbhX59K = z10;
        this.aXYSYCVY = true;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), 128, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
