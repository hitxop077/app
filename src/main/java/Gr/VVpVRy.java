package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy extends ECK8f {
    public static void rJCQt16(int i10, int[] iArr, int[] iArr2) {
        int i11 = 16;
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i10 % 2 != 0) {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        char c10 = 3;
        int i15 = iArr[3];
        char c11 = 4;
        int i16 = iArr[4];
        char c12 = 5;
        int i17 = iArr[5];
        char c13 = 6;
        int i18 = iArr[6];
        int i19 = 7;
        int i20 = iArr[7];
        int i21 = 8;
        int i22 = iArr[8];
        int i23 = iArr[9];
        int i24 = iArr[10];
        int i25 = iArr[11];
        int i26 = 12;
        int i27 = iArr[12];
        int i28 = iArr[13];
        int i29 = iArr[14];
        int iELbhX59K = iArr[15];
        int iELbhX59K2 = i29;
        int iELbhX59K3 = i28;
        int iELbhX59K4 = i27;
        int i30 = i25;
        int i31 = i24;
        int i32 = i23;
        int i33 = i22;
        int iELbhX59K5 = i20;
        int iELbhX59K6 = i18;
        int iELbhX59K7 = i17;
        int iELbhX59K8 = i16;
        int i34 = i15;
        int i35 = i14;
        int i36 = i13;
        int i37 = i12;
        int i38 = i10;
        while (i38 > 0) {
            int i39 = i37 + iELbhX59K8;
            char c14 = c10;
            int iELbhX59K9 = wt.HicDZW.eLbhX59K(iELbhX59K4 ^ i39, i11);
            int i40 = i33 + iELbhX59K9;
            int iELbhX59K10 = wt.HicDZW.eLbhX59K(iELbhX59K8 ^ i40, i26);
            int i41 = i39 + iELbhX59K10;
            int iELbhX59K11 = wt.HicDZW.eLbhX59K(iELbhX59K9 ^ i41, i21);
            int i42 = i40 + iELbhX59K11;
            int iELbhX59K12 = wt.HicDZW.eLbhX59K(iELbhX59K10 ^ i42, i19);
            int i43 = i36 + iELbhX59K7;
            char c15 = c11;
            int iELbhX59K13 = wt.HicDZW.eLbhX59K(iELbhX59K3 ^ i43, i11);
            int i44 = i32 + iELbhX59K13;
            char c16 = c12;
            int iELbhX59K14 = wt.HicDZW.eLbhX59K(iELbhX59K7 ^ i44, i26);
            int i45 = i43 + iELbhX59K14;
            int iELbhX59K15 = wt.HicDZW.eLbhX59K(iELbhX59K13 ^ i45, i21);
            int i46 = i44 + iELbhX59K15;
            int iELbhX59K16 = wt.HicDZW.eLbhX59K(iELbhX59K14 ^ i46, i19);
            int i47 = i35 + iELbhX59K6;
            char c17 = c13;
            int iELbhX59K17 = wt.HicDZW.eLbhX59K(iELbhX59K2 ^ i47, i11);
            int i48 = i31 + iELbhX59K17;
            int iELbhX59K18 = wt.HicDZW.eLbhX59K(iELbhX59K6 ^ i48, i26);
            int i49 = i47 + iELbhX59K18;
            int iELbhX59K19 = wt.HicDZW.eLbhX59K(iELbhX59K17 ^ i49, i21);
            int i50 = i48 + iELbhX59K19;
            int iELbhX59K20 = wt.HicDZW.eLbhX59K(iELbhX59K18 ^ i50, i19);
            int i51 = i34 + iELbhX59K5;
            int iELbhX59K21 = wt.HicDZW.eLbhX59K(iELbhX59K ^ i51, 16);
            int i52 = i30 + iELbhX59K21;
            int iELbhX59K22 = wt.HicDZW.eLbhX59K(iELbhX59K5 ^ i52, i26);
            int i53 = i51 + iELbhX59K22;
            int iELbhX59K23 = wt.HicDZW.eLbhX59K(iELbhX59K21 ^ i53, 8);
            int i54 = i52 + iELbhX59K23;
            int iELbhX59K24 = wt.HicDZW.eLbhX59K(iELbhX59K22 ^ i54, 7);
            int i55 = i41 + iELbhX59K16;
            int iELbhX59K25 = wt.HicDZW.eLbhX59K(iELbhX59K23 ^ i55, 16);
            int i56 = i50 + iELbhX59K25;
            int iELbhX59K26 = wt.HicDZW.eLbhX59K(iELbhX59K16 ^ i56, 12);
            i37 = i55 + iELbhX59K26;
            iELbhX59K = wt.HicDZW.eLbhX59K(iELbhX59K25 ^ i37, 8);
            i31 = i56 + iELbhX59K;
            iELbhX59K7 = wt.HicDZW.eLbhX59K(iELbhX59K26 ^ i31, 7);
            int i57 = i45 + iELbhX59K20;
            int iELbhX59K27 = wt.HicDZW.eLbhX59K(iELbhX59K11 ^ i57, 16);
            int i58 = i54 + iELbhX59K27;
            int iELbhX59K28 = wt.HicDZW.eLbhX59K(iELbhX59K20 ^ i58, 12);
            i36 = i57 + iELbhX59K28;
            iELbhX59K4 = wt.HicDZW.eLbhX59K(iELbhX59K27 ^ i36, 8);
            i30 = i58 + iELbhX59K4;
            iELbhX59K6 = wt.HicDZW.eLbhX59K(iELbhX59K28 ^ i30, 7);
            int i59 = i49 + iELbhX59K24;
            int iELbhX59K29 = wt.HicDZW.eLbhX59K(iELbhX59K15 ^ i59, 16);
            int i60 = i42 + iELbhX59K29;
            int iELbhX59K30 = wt.HicDZW.eLbhX59K(iELbhX59K24 ^ i60, 12);
            i35 = i59 + iELbhX59K30;
            iELbhX59K3 = wt.HicDZW.eLbhX59K(iELbhX59K29 ^ i35, 8);
            i33 = i60 + iELbhX59K3;
            iELbhX59K5 = wt.HicDZW.eLbhX59K(iELbhX59K30 ^ i33, 7);
            int i61 = i53 + iELbhX59K12;
            int iELbhX59K31 = wt.HicDZW.eLbhX59K(iELbhX59K19 ^ i61, 16);
            int i62 = i46 + iELbhX59K31;
            int iELbhX59K32 = wt.HicDZW.eLbhX59K(iELbhX59K12 ^ i62, 12);
            i34 = i61 + iELbhX59K32;
            iELbhX59K2 = wt.HicDZW.eLbhX59K(iELbhX59K31 ^ i34, 8);
            i32 = i62 + iELbhX59K2;
            iELbhX59K8 = wt.HicDZW.eLbhX59K(iELbhX59K32 ^ i32, 7);
            i38 -= 2;
            i11 = 16;
            c10 = c14;
            c11 = c15;
            c12 = c16;
            c13 = c17;
            i19 = 7;
            i21 = 8;
            i26 = 12;
        }
        char c18 = c10;
        char c19 = c11;
        char c20 = c12;
        char c21 = c13;
        iArr2[0] = i37 + iArr[0];
        iArr2[1] = i36 + iArr[1];
        iArr2[2] = i35 + iArr[2];
        iArr2[c18] = i34 + iArr[c18];
        iArr2[c19] = iELbhX59K8 + iArr[c19];
        iArr2[c20] = iELbhX59K7 + iArr[c20];
        iArr2[c21] = iELbhX59K6 + iArr[c21];
        iArr2[7] = iELbhX59K5 + iArr[7];
        iArr2[8] = i33 + iArr[8];
        iArr2[9] = i32 + iArr[9];
        iArr2[10] = i31 + iArr[10];
        iArr2[11] = i30 + iArr[11];
        iArr2[12] = iELbhX59K4 + iArr[12];
        iArr2[13] = iELbhX59K3 + iArr[13];
        iArr2[14] = iELbhX59K2 + iArr[14];
        iArr2[15] = iELbhX59K + iArr[15];
    }

    @Override // Gr.ECK8f
    public void aXYSYCVY(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 > 0) {
            int[] iArr = this.eLbhX59K;
            iArr[13] = iArr[13] + i10;
        }
        int[] iArr2 = this.eLbhX59K;
        int i12 = iArr2[12];
        int i13 = i11 + i12;
        iArr2[12] = i13;
        if (i12 == 0 || i13 >= i12) {
            return;
        }
        iArr2[13] = iArr2[13] + 1;
    }

    @Override // Gr.ECK8f
    public void eLbhX59K(byte[] bArr) {
        rJCQt16(this.eszJ2B0a, this.eLbhX59K, this.zDWsfFRp);
        wt.SFMiYa.q1ORKN(this.zDWsfFRp, bArr, 0);
    }

    @Override // Gr.ECK8f
    public void eszJ2B0a() {
        int[] iArr = this.eLbhX59K;
        int i10 = iArr[12] + 1;
        iArr[12] = i10;
        if (i10 == 0) {
            iArr[13] = iArr[13] + 1;
        }
    }

    @Override // Gr.ECK8f, org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "ChaCha" + this.eszJ2B0a;
    }

    @Override // Gr.ECK8f
    public void mTWLV(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                throw new IllegalArgumentException(getAlgorithmName() + " requires 128 bit or 256 bit key");
            }
            zPJpxWz(bArr.length, this.eLbhX59K, 0);
            wt.SFMiYa.yxejkub(bArr, 0, this.eLbhX59K, 4, 4);
            wt.SFMiYa.yxejkub(bArr, bArr.length - 16, this.eLbhX59K, 8, 4);
        }
        wt.SFMiYa.yxejkub(bArr2, 0, this.eLbhX59K, 14, 2);
    }

    @Override // Gr.ECK8f
    public void qLLw0g() {
        int[] iArr = this.eLbhX59K;
        iArr[13] = 0;
        iArr[12] = 0;
    }

    @Override // Gr.ECK8f
    public void uTIfLNK0() {
        int[] iArr = this.eLbhX59K;
        int i10 = iArr[12];
        if (i10 == 0 && iArr[13] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i11 = i10 - 1;
        iArr[12] = i11;
        if (i11 == -1) {
            iArr[13] = iArr[13] - 1;
        }
    }

    @Override // Gr.ECK8f
    public void uYRSwDm(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 != 0) {
            int[] iArr = this.eLbhX59K;
            int i12 = iArr[13];
            if ((((long) i12) & 4294967295L) < (((long) i10) & 4294967295L)) {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
            iArr[13] = i12 - i10;
        }
        int[] iArr2 = this.eLbhX59K;
        int i13 = iArr2[12];
        if ((((long) i13) & 4294967295L) >= (4294967295L & ((long) i11))) {
            iArr2[12] = i13 - i11;
            return;
        }
        int i14 = iArr2[13];
        if (i14 == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        iArr2[13] = i14 - 1;
        iArr2[12] = i13 - i11;
    }

    @Override // Gr.ECK8f
    public long zDWsfFRp() {
        int[] iArr = this.eLbhX59K;
        return (((long) iArr[13]) << 32) | (((long) iArr[12]) & 4294967295L);
    }
}
