package olb60wb;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class JQAVH implements AAnYcst.MY3jR {
    public static float uYRSwDm = 0.001f;
    public final AAnYcst q1ORKN;
    public final RFQ3AA8 uTIfLNK0;
    public final int eszJ2B0a = -1;
    public int aXYSYCVY = 16;
    public int eLbhX59K = 16;
    public int[] zDWsfFRp = new int[16];
    public int[] ivfTYNl = new int[16];
    public int[] osx7Pl0E = new int[16];
    public float[] dUI84 = new float[16];
    public int[] oZ7qYn = new int[16];
    public int[] rjljd6i = new int[16];
    public int zPJpxWz = 0;
    public int qLLw0g = -1;

    public JQAVH(AAnYcst aAnYcst, RFQ3AA8 rfq3aa8) {
        this.q1ORKN = aAnYcst;
        this.uTIfLNK0 = rfq3aa8;
        clear();
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public void aXYSYCVY(HicDZW hicDZW, float f10) {
        float f11 = uYRSwDm;
        if (f10 > (-f11) && f10 < f11) {
            oZ7qYn(hicDZW, true);
            return;
        }
        if (this.zPJpxWz == 0) {
            uTIfLNK0(0, hicDZW, f10);
            q1ORKN(hicDZW, 0);
            this.qLLw0g = 0;
            return;
        }
        int iMTWLV = mTWLV(hicDZW);
        if (iMTWLV != -1) {
            this.dUI84[iMTWLV] = f10;
            return;
        }
        if (this.zPJpxWz + 1 >= this.aXYSYCVY) {
            yxejkub();
        }
        int i10 = this.zPJpxWz;
        int i11 = this.qLLw0g;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.osx7Pl0E[i11];
            int i15 = hicDZW.gmzPK;
            if (i14 == i15) {
                this.dUI84[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.rjljd6i[i11];
            if (i11 == -1) {
                break;
            }
        }
        rJCQt16(i12, hicDZW, f10);
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public void clear() {
        int i10 = this.zPJpxWz;
        for (int i11 = 0; i11 < i10; i11++) {
            HicDZW hicDZWEszJ2B0a = eszJ2B0a(i11);
            if (hicDZWEszJ2B0a != null) {
                hicDZWEszJ2B0a.oZ7qYn(this.q1ORKN);
            }
        }
        for (int i12 = 0; i12 < this.aXYSYCVY; i12++) {
            this.osx7Pl0E[i12] = -1;
            this.ivfTYNl[i12] = -1;
        }
        for (int i13 = 0; i13 < this.eLbhX59K; i13++) {
            this.zDWsfFRp[i13] = -1;
        }
        this.zPJpxWz = 0;
        this.qLLw0g = -1;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public int dUI84() {
        return this.zPJpxWz;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public boolean eLbhX59K(HicDZW hicDZW) {
        return mTWLV(hicDZW) != -1;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public HicDZW eszJ2B0a(int i10) {
        int i11 = this.zPJpxWz;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.qLLw0g;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.uTIfLNK0.zDWsfFRp[this.osx7Pl0E[i12]];
            }
            i12 = this.rjljd6i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public void ivfTYNl() {
        int i10 = this.zPJpxWz;
        int i11 = this.qLLw0g;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.dUI84;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.rjljd6i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public final void jAM6dcNA(HicDZW hicDZW) {
        int[] iArr;
        int i10;
        int i11 = hicDZW.gmzPK;
        int i12 = i11 % this.eLbhX59K;
        int[] iArr2 = this.zDWsfFRp;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.osx7Pl0E[i13] == i11) {
            int[] iArr3 = this.ivfTYNl;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.ivfTYNl;
            i10 = iArr[i13];
            if (i10 == -1 || this.osx7Pl0E[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.osx7Pl0E[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    public int mTWLV(HicDZW hicDZW) {
        if (this.zPJpxWz != 0 && hicDZW != null) {
            int i10 = hicDZW.gmzPK;
            int i11 = this.zDWsfFRp[i10 % this.eLbhX59K];
            if (i11 == -1) {
                return -1;
            }
            if (this.osx7Pl0E[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.ivfTYNl[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.osx7Pl0E[i11] != i10);
            if (i11 != -1 && this.osx7Pl0E[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public float oZ7qYn(HicDZW hicDZW, boolean z10) {
        int iMTWLV = mTWLV(hicDZW);
        if (iMTWLV == -1) {
            return 0.0f;
        }
        jAM6dcNA(hicDZW);
        float f10 = this.dUI84[iMTWLV];
        if (this.qLLw0g == iMTWLV) {
            this.qLLw0g = this.rjljd6i[iMTWLV];
        }
        this.osx7Pl0E[iMTWLV] = -1;
        int[] iArr = this.oZ7qYn;
        int i10 = iArr[iMTWLV];
        if (i10 != -1) {
            int[] iArr2 = this.rjljd6i;
            iArr2[i10] = iArr2[iMTWLV];
        }
        int i11 = this.rjljd6i[iMTWLV];
        if (i11 != -1) {
            iArr[i11] = iArr[iMTWLV];
        }
        this.zPJpxWz--;
        hicDZW.bBHqyf--;
        if (z10) {
            hicDZW.oZ7qYn(this.q1ORKN);
        }
        return f10;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public float osx7Pl0E(AAnYcst aAnYcst, boolean z10) {
        float fZPJpxWz = zPJpxWz(aAnYcst.eszJ2B0a);
        oZ7qYn(aAnYcst.eszJ2B0a, z10);
        JQAVH jqavh = (JQAVH) aAnYcst.ivfTYNl;
        int iDUI84 = jqavh.dUI84();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iDUI84) {
            int i12 = jqavh.osx7Pl0E[i11];
            if (i12 != -1) {
                qLLw0g(this.uTIfLNK0.zDWsfFRp[i12], jqavh.dUI84[i11] * fZPJpxWz, z10);
                i10++;
            }
            i11++;
        }
        return fZPJpxWz;
    }

    public final void q1ORKN(HicDZW hicDZW, int i10) {
        int[] iArr;
        int i11 = hicDZW.gmzPK % this.eLbhX59K;
        int[] iArr2 = this.zDWsfFRp;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.ivfTYNl;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.ivfTYNl[i10] = -1;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public void qLLw0g(HicDZW hicDZW, float f10, boolean z10) {
        float f11 = uYRSwDm;
        if (f10 <= (-f11) || f10 >= f11) {
            int iMTWLV = mTWLV(hicDZW);
            if (iMTWLV == -1) {
                aXYSYCVY(hicDZW, f10);
                return;
            }
            float[] fArr = this.dUI84;
            float f12 = fArr[iMTWLV] + f10;
            fArr[iMTWLV] = f12;
            float f13 = uYRSwDm;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iMTWLV] = 0.0f;
            oZ7qYn(hicDZW, z10);
        }
    }

    public final void rJCQt16(int i10, HicDZW hicDZW, float f10) {
        int iUYRSwDm = uYRSwDm();
        uTIfLNK0(iUYRSwDm, hicDZW, f10);
        if (i10 != -1) {
            this.oZ7qYn[iUYRSwDm] = i10;
            int[] iArr = this.rjljd6i;
            iArr[iUYRSwDm] = iArr[i10];
            iArr[i10] = iUYRSwDm;
        } else {
            this.oZ7qYn[iUYRSwDm] = -1;
            if (this.zPJpxWz > 0) {
                this.rjljd6i[iUYRSwDm] = this.qLLw0g;
                this.qLLw0g = iUYRSwDm;
            } else {
                this.rjljd6i[iUYRSwDm] = -1;
            }
        }
        int i11 = this.rjljd6i[iUYRSwDm];
        if (i11 != -1) {
            this.oZ7qYn[i11] = iUYRSwDm;
        }
        q1ORKN(hicDZW, iUYRSwDm);
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public float rjljd6i(int i10) {
        int i11 = this.zPJpxWz;
        int i12 = this.qLLw0g;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.dUI84[i12];
            }
            i12 = this.rjljd6i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.zPJpxWz;
        for (int i11 = 0; i11 < i10; i11++) {
            HicDZW hicDZWEszJ2B0a = eszJ2B0a(i11);
            if (hicDZWEszJ2B0a != null) {
                String str2 = str + hicDZWEszJ2B0a + " = " + rjljd6i(i11) + " ";
                int iMTWLV = mTWLV(hicDZWEszJ2B0a);
                String str3 = str2 + "[p: ";
                String str4 = (this.oZ7qYn[iMTWLV] != -1 ? str3 + this.uTIfLNK0.zDWsfFRp[this.osx7Pl0E[this.oZ7qYn[iMTWLV]]] : str3 + "none") + ", n: ";
                str = (this.rjljd6i[iMTWLV] != -1 ? str4 + this.uTIfLNK0.zDWsfFRp[this.osx7Pl0E[this.rjljd6i[iMTWLV]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    public final void uTIfLNK0(int i10, HicDZW hicDZW, float f10) {
        this.osx7Pl0E[i10] = hicDZW.gmzPK;
        this.dUI84[i10] = f10;
        this.oZ7qYn[i10] = -1;
        this.rjljd6i[i10] = -1;
        hicDZW.eszJ2B0a(this.q1ORKN);
        hicDZW.bBHqyf++;
        this.zPJpxWz++;
    }

    public final int uYRSwDm() {
        for (int i10 = 0; i10 < this.aXYSYCVY; i10++) {
            if (this.osx7Pl0E[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    public final void yxejkub() {
        int i10 = this.aXYSYCVY * 2;
        this.osx7Pl0E = Arrays.copyOf(this.osx7Pl0E, i10);
        this.dUI84 = Arrays.copyOf(this.dUI84, i10);
        this.oZ7qYn = Arrays.copyOf(this.oZ7qYn, i10);
        this.rjljd6i = Arrays.copyOf(this.rjljd6i, i10);
        this.ivfTYNl = Arrays.copyOf(this.ivfTYNl, i10);
        for (int i11 = this.aXYSYCVY; i11 < i10; i11++) {
            this.osx7Pl0E[i11] = -1;
            this.ivfTYNl[i11] = -1;
        }
        this.aXYSYCVY = i10;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public void zDWsfFRp(float f10) {
        int i10 = this.zPJpxWz;
        int i11 = this.qLLw0g;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.dUI84;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.rjljd6i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public float zPJpxWz(HicDZW hicDZW) {
        int iMTWLV = mTWLV(hicDZW);
        if (iMTWLV != -1) {
            return this.dUI84[iMTWLV];
        }
        return 0.0f;
    }
}
