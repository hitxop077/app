package Gr;

/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW extends GU39Hcg {
    public int[] uYRSwDm = new int[48];
    public int[] yxejkub = new int[48];
    public int[] mTWLV = new int[192];
    public int[] rJCQt16 = new int[192];
    public int[] jAM6dcNA = new int[8];

    @Override // Gr.GU39Hcg, org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 16;
    }

    @Override // Gr.GU39Hcg, org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "CAST6";
    }

    @Override // Gr.GU39Hcg
    public void jAM6dcNA(byte[] bArr) {
        int i10 = 1518500249;
        int i11 = 19;
        char c10 = 0;
        for (int i12 = 0; i12 < 24; i12++) {
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = (i12 * 8) + i13;
                this.rJCQt16[i14] = i10;
                i10 += 1859775393;
                this.mTWLV[i14] = i11;
                i11 = (i11 + 17) & 31;
            }
        }
        byte[] bArr2 = new byte[64];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        for (int i15 = 0; i15 < 8; i15++) {
            this.jAM6dcNA[i15] = dUI84(bArr2, i15 * 4);
        }
        int i16 = 0;
        while (i16 < 12) {
            int i17 = i16 * 16;
            int[] iArr = this.jAM6dcNA;
            iArr[6] = iArr[6] ^ zPJpxWz(iArr[7], this.rJCQt16[i17], this.mTWLV[i17]);
            int[] iArr2 = this.jAM6dcNA;
            int i18 = i17 + 1;
            iArr2[5] = iArr2[5] ^ qLLw0g(iArr2[6], this.rJCQt16[i18], this.mTWLV[i18]);
            int[] iArr3 = this.jAM6dcNA;
            int i19 = i17 + 2;
            iArr3[4] = iArr3[4] ^ q1ORKN(iArr3[5], this.rJCQt16[i19], this.mTWLV[i19]);
            int[] iArr4 = this.jAM6dcNA;
            int i20 = i17 + 3;
            char c11 = c10;
            iArr4[3] = zPJpxWz(iArr4[4], this.rJCQt16[i20], this.mTWLV[i20]) ^ iArr4[3];
            int[] iArr5 = this.jAM6dcNA;
            int i21 = i17 + 4;
            iArr5[2] = qLLw0g(iArr5[3], this.rJCQt16[i21], this.mTWLV[i21]) ^ iArr5[2];
            int[] iArr6 = this.jAM6dcNA;
            int i22 = i17 + 5;
            iArr6[1] = q1ORKN(iArr6[2], this.rJCQt16[i22], this.mTWLV[i22]) ^ iArr6[1];
            int[] iArr7 = this.jAM6dcNA;
            int i23 = i17 + 6;
            iArr7[c11] = iArr7[c11] ^ zPJpxWz(iArr7[1], this.rJCQt16[i23], this.mTWLV[i23]);
            int[] iArr8 = this.jAM6dcNA;
            int i24 = i17 + 7;
            iArr8[7] = qLLw0g(iArr8[c11], this.rJCQt16[i24], this.mTWLV[i24]) ^ iArr8[7];
            int i25 = ((i16 * 2) + 1) * 8;
            int[] iArr9 = this.jAM6dcNA;
            iArr9[6] = iArr9[6] ^ zPJpxWz(iArr9[7], this.rJCQt16[i25], this.mTWLV[i25]);
            int[] iArr10 = this.jAM6dcNA;
            int i26 = i25 + 1;
            iArr10[5] = iArr10[5] ^ qLLw0g(iArr10[6], this.rJCQt16[i26], this.mTWLV[i26]);
            int[] iArr11 = this.jAM6dcNA;
            int i27 = i25 + 2;
            iArr11[4] = iArr11[4] ^ q1ORKN(iArr11[5], this.rJCQt16[i27], this.mTWLV[i27]);
            int[] iArr12 = this.jAM6dcNA;
            int i28 = i25 + 3;
            iArr12[3] = iArr12[3] ^ zPJpxWz(iArr12[4], this.rJCQt16[i28], this.mTWLV[i28]);
            int[] iArr13 = this.jAM6dcNA;
            int i29 = i25 + 4;
            iArr13[2] = iArr13[2] ^ qLLw0g(iArr13[3], this.rJCQt16[i29], this.mTWLV[i29]);
            int[] iArr14 = this.jAM6dcNA;
            int i30 = i25 + 5;
            iArr14[1] = iArr14[1] ^ q1ORKN(iArr14[2], this.rJCQt16[i30], this.mTWLV[i30]);
            int[] iArr15 = this.jAM6dcNA;
            int i31 = i25 + 6;
            iArr15[c11] = iArr15[c11] ^ zPJpxWz(iArr15[1], this.rJCQt16[i31], this.mTWLV[i31]);
            int[] iArr16 = this.jAM6dcNA;
            int i32 = i25 + 7;
            iArr16[7] = qLLw0g(iArr16[c11], this.rJCQt16[i32], this.mTWLV[i32]) ^ iArr16[7];
            int[] iArr17 = this.uYRSwDm;
            int i33 = i16 * 4;
            int[] iArr18 = this.jAM6dcNA;
            iArr17[i33] = iArr18[c11] & 31;
            int i34 = i33 + 1;
            iArr17[i34] = iArr18[2] & 31;
            int i35 = i33 + 2;
            iArr17[i35] = iArr18[4] & 31;
            int i36 = i33 + 3;
            iArr17[i36] = iArr18[6] & 31;
            int[] iArr19 = this.yxejkub;
            iArr19[i33] = iArr18[7];
            iArr19[i34] = iArr18[5];
            iArr19[i35] = iArr18[3];
            iArr19[i36] = iArr18[1];
            i16++;
            c10 = c11;
        }
    }

    @Override // Gr.GU39Hcg
    public int mTWLV(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = new int[4];
        oyaOvpOs(dUI84(bArr, i10), dUI84(bArr, i10 + 4), dUI84(bArr, i10 + 8), dUI84(bArr, i10 + 12), iArr);
        ivfTYNl(iArr[0], bArr2, i11);
        ivfTYNl(iArr[1], bArr2, i11 + 4);
        ivfTYNl(iArr[2], bArr2, i11 + 8);
        ivfTYNl(iArr[3], bArr2, i11 + 12);
        return 16;
    }

    public final void oyaOvpOs(int i10, int i11, int i12, int i13, int[] iArr) {
        int i14;
        int i15 = 0;
        while (true) {
            if (i15 >= 6) {
                break;
            }
            int i16 = i15 * 4;
            i12 ^= zPJpxWz(i13, this.yxejkub[i16], this.uYRSwDm[i16]);
            int i17 = i16 + 1;
            i11 ^= qLLw0g(i12, this.yxejkub[i17], this.uYRSwDm[i17]);
            int i18 = i16 + 2;
            i10 ^= q1ORKN(i11, this.yxejkub[i18], this.uYRSwDm[i18]);
            int i19 = i16 + 3;
            i13 ^= zPJpxWz(i10, this.yxejkub[i19], this.uYRSwDm[i19]);
            i15++;
        }
        for (i14 = 6; i14 < 12; i14++) {
            int i20 = i14 * 4;
            int i21 = i20 + 3;
            i13 ^= zPJpxWz(i10, this.yxejkub[i21], this.uYRSwDm[i21]);
            int i22 = i20 + 2;
            i10 ^= q1ORKN(i11, this.yxejkub[i22], this.uYRSwDm[i22]);
            int i23 = i20 + 1;
            i11 ^= qLLw0g(i12, this.yxejkub[i23], this.uYRSwDm[i23]);
            i12 ^= zPJpxWz(i13, this.yxejkub[i20], this.uYRSwDm[i20]);
        }
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
    }

    public final void rtsRj(int i10, int i11, int i12, int i13, int[] iArr) {
        int i14;
        int i15 = 0;
        while (true) {
            if (i15 >= 6) {
                break;
            }
            int i16 = (11 - i15) * 4;
            i12 ^= zPJpxWz(i13, this.yxejkub[i16], this.uYRSwDm[i16]);
            int i17 = i16 + 1;
            i11 ^= qLLw0g(i12, this.yxejkub[i17], this.uYRSwDm[i17]);
            int i18 = i16 + 2;
            i10 ^= q1ORKN(i11, this.yxejkub[i18], this.uYRSwDm[i18]);
            int i19 = i16 + 3;
            i13 ^= zPJpxWz(i10, this.yxejkub[i19], this.uYRSwDm[i19]);
            i15++;
        }
        for (i14 = 6; i14 < 12; i14++) {
            int i20 = (11 - i14) * 4;
            int i21 = i20 + 3;
            i13 ^= zPJpxWz(i10, this.yxejkub[i21], this.uYRSwDm[i21]);
            int i22 = i20 + 2;
            i10 ^= q1ORKN(i11, this.yxejkub[i22], this.uYRSwDm[i22]);
            int i23 = i20 + 1;
            i11 ^= qLLw0g(i12, this.yxejkub[i23], this.uYRSwDm[i23]);
            i12 ^= zPJpxWz(i13, this.yxejkub[i20], this.uYRSwDm[i20]);
        }
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
    }

    @Override // Gr.GU39Hcg
    public int yxejkub(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = new int[4];
        rtsRj(dUI84(bArr, i10), dUI84(bArr, i10 + 4), dUI84(bArr, i10 + 8), dUI84(bArr, i10 + 12), iArr);
        ivfTYNl(iArr[0], bArr2, i11);
        ivfTYNl(iArr[1], bArr2, i11 + 4);
        ivfTYNl(iArr[2], bArr2, i11 + 8);
        ivfTYNl(iArr[3], bArr2, i11 + 12);
        return 16;
    }

    @Override // Gr.GU39Hcg, org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
