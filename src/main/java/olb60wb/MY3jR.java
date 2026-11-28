package olb60wb;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements AAnYcst.MY3jR {
    public static float q1ORKN = 0.001f;
    public final AAnYcst aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public int eszJ2B0a = 0;
    public int zDWsfFRp = 8;
    public HicDZW ivfTYNl = null;
    public int[] osx7Pl0E = new int[8];
    public int[] dUI84 = new int[8];
    public float[] oZ7qYn = new float[8];
    public int rjljd6i = -1;
    public int zPJpxWz = -1;
    public boolean qLLw0g = false;

    public MY3jR(AAnYcst aAnYcst, RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = rfq3aa8;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public final void aXYSYCVY(HicDZW hicDZW, float f10) {
        if (f10 == 0.0f) {
            oZ7qYn(hicDZW, true);
            return;
        }
        int i10 = this.rjljd6i;
        if (i10 == -1) {
            this.rjljd6i = 0;
            this.oZ7qYn[0] = f10;
            this.osx7Pl0E[0] = hicDZW.gmzPK;
            this.dUI84[0] = -1;
            hicDZW.bBHqyf++;
            hicDZW.eszJ2B0a(this.aXYSYCVY);
            this.eszJ2B0a++;
            if (this.qLLw0g) {
                return;
            }
            int i11 = this.zPJpxWz + 1;
            this.zPJpxWz = i11;
            int[] iArr = this.osx7Pl0E;
            if (i11 >= iArr.length) {
                this.qLLw0g = true;
                this.zPJpxWz = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.eszJ2B0a; i13++) {
            int i14 = this.osx7Pl0E[i10];
            int i15 = hicDZW.gmzPK;
            if (i14 == i15) {
                this.oZ7qYn[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.dUI84[i10];
        }
        int length = this.zPJpxWz;
        int i16 = length + 1;
        if (this.qLLw0g) {
            int[] iArr2 = this.osx7Pl0E;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.osx7Pl0E;
        if (length >= iArr3.length && this.eszJ2B0a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.osx7Pl0E;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.osx7Pl0E;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.zDWsfFRp * 2;
            this.zDWsfFRp = i18;
            this.qLLw0g = false;
            this.zPJpxWz = length - 1;
            this.oZ7qYn = Arrays.copyOf(this.oZ7qYn, i18);
            this.osx7Pl0E = Arrays.copyOf(this.osx7Pl0E, this.zDWsfFRp);
            this.dUI84 = Arrays.copyOf(this.dUI84, this.zDWsfFRp);
        }
        this.osx7Pl0E[length] = hicDZW.gmzPK;
        this.oZ7qYn[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.dUI84;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.dUI84[length] = this.rjljd6i;
            this.rjljd6i = length;
        }
        hicDZW.bBHqyf++;
        hicDZW.eszJ2B0a(this.aXYSYCVY);
        int i19 = this.eszJ2B0a + 1;
        this.eszJ2B0a = i19;
        if (!this.qLLw0g) {
            this.zPJpxWz++;
        }
        int[] iArr7 = this.osx7Pl0E;
        if (i19 >= iArr7.length) {
            this.qLLw0g = true;
        }
        if (this.zPJpxWz >= iArr7.length) {
            this.qLLw0g = true;
            this.zPJpxWz = iArr7.length - 1;
        }
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public final void clear() {
        int i10 = this.rjljd6i;
        for (int i11 = 0; i10 != -1 && i11 < this.eszJ2B0a; i11++) {
            HicDZW hicDZW = this.eLbhX59K.zDWsfFRp[this.osx7Pl0E[i10]];
            if (hicDZW != null) {
                hicDZW.oZ7qYn(this.aXYSYCVY);
            }
            i10 = this.dUI84[i10];
        }
        this.rjljd6i = -1;
        this.zPJpxWz = -1;
        this.qLLw0g = false;
        this.eszJ2B0a = 0;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public int dUI84() {
        return this.eszJ2B0a;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public boolean eLbhX59K(HicDZW hicDZW) {
        int i10 = this.rjljd6i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.eszJ2B0a; i11++) {
            if (this.osx7Pl0E[i10] == hicDZW.gmzPK) {
                return true;
            }
            i10 = this.dUI84[i10];
        }
        return false;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public HicDZW eszJ2B0a(int i10) {
        int i11 = this.rjljd6i;
        for (int i12 = 0; i11 != -1 && i12 < this.eszJ2B0a; i12++) {
            if (i12 == i10) {
                return this.eLbhX59K.zDWsfFRp[this.osx7Pl0E[i11]];
            }
            i11 = this.dUI84[i11];
        }
        return null;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public void ivfTYNl() {
        int i10 = this.rjljd6i;
        for (int i11 = 0; i10 != -1 && i11 < this.eszJ2B0a; i11++) {
            float[] fArr = this.oZ7qYn;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.dUI84[i10];
        }
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public final float oZ7qYn(HicDZW hicDZW, boolean z10) {
        if (this.ivfTYNl == hicDZW) {
            this.ivfTYNl = null;
        }
        int i10 = this.rjljd6i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.eszJ2B0a) {
            if (this.osx7Pl0E[i10] == hicDZW.gmzPK) {
                if (i10 == this.rjljd6i) {
                    this.rjljd6i = this.dUI84[i10];
                } else {
                    int[] iArr = this.dUI84;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    hicDZW.oZ7qYn(this.aXYSYCVY);
                }
                hicDZW.bBHqyf--;
                this.eszJ2B0a--;
                this.osx7Pl0E[i10] = -1;
                if (this.qLLw0g) {
                    this.zPJpxWz = i10;
                }
                return this.oZ7qYn[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.dUI84[i10];
        }
        return 0.0f;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public float osx7Pl0E(AAnYcst aAnYcst, boolean z10) {
        float fZPJpxWz = zPJpxWz(aAnYcst.eszJ2B0a);
        oZ7qYn(aAnYcst.eszJ2B0a, z10);
        AAnYcst.MY3jR mY3jR = aAnYcst.ivfTYNl;
        int iDUI84 = mY3jR.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            HicDZW hicDZWEszJ2B0a = mY3jR.eszJ2B0a(i10);
            qLLw0g(hicDZWEszJ2B0a, mY3jR.zPJpxWz(hicDZWEszJ2B0a) * fZPJpxWz, z10);
        }
        return fZPJpxWz;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public void qLLw0g(HicDZW hicDZW, float f10, boolean z10) {
        float f11 = q1ORKN;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.rjljd6i;
            if (i10 == -1) {
                this.rjljd6i = 0;
                this.oZ7qYn[0] = f10;
                this.osx7Pl0E[0] = hicDZW.gmzPK;
                this.dUI84[0] = -1;
                hicDZW.bBHqyf++;
                hicDZW.eszJ2B0a(this.aXYSYCVY);
                this.eszJ2B0a++;
                if (this.qLLw0g) {
                    return;
                }
                int i11 = this.zPJpxWz + 1;
                this.zPJpxWz = i11;
                int[] iArr = this.osx7Pl0E;
                if (i11 >= iArr.length) {
                    this.qLLw0g = true;
                    this.zPJpxWz = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.eszJ2B0a; i13++) {
                int i14 = this.osx7Pl0E[i10];
                int i15 = hicDZW.gmzPK;
                if (i14 == i15) {
                    float[] fArr = this.oZ7qYn;
                    float f12 = fArr[i10] + f10;
                    float f13 = q1ORKN;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.rjljd6i) {
                            this.rjljd6i = this.dUI84[i10];
                        } else {
                            int[] iArr2 = this.dUI84;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            hicDZW.oZ7qYn(this.aXYSYCVY);
                        }
                        if (this.qLLw0g) {
                            this.zPJpxWz = i10;
                        }
                        hicDZW.bBHqyf--;
                        this.eszJ2B0a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.dUI84[i10];
            }
            int length = this.zPJpxWz;
            int i16 = length + 1;
            if (this.qLLw0g) {
                int[] iArr3 = this.osx7Pl0E;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.osx7Pl0E;
            if (length >= iArr4.length && this.eszJ2B0a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.osx7Pl0E;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.osx7Pl0E;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.zDWsfFRp * 2;
                this.zDWsfFRp = i18;
                this.qLLw0g = false;
                this.zPJpxWz = length - 1;
                this.oZ7qYn = Arrays.copyOf(this.oZ7qYn, i18);
                this.osx7Pl0E = Arrays.copyOf(this.osx7Pl0E, this.zDWsfFRp);
                this.dUI84 = Arrays.copyOf(this.dUI84, this.zDWsfFRp);
            }
            this.osx7Pl0E[length] = hicDZW.gmzPK;
            this.oZ7qYn[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.dUI84;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.dUI84[length] = this.rjljd6i;
                this.rjljd6i = length;
            }
            hicDZW.bBHqyf++;
            hicDZW.eszJ2B0a(this.aXYSYCVY);
            this.eszJ2B0a++;
            if (!this.qLLw0g) {
                this.zPJpxWz++;
            }
            int i19 = this.zPJpxWz;
            int[] iArr8 = this.osx7Pl0E;
            if (i19 >= iArr8.length) {
                this.qLLw0g = true;
                this.zPJpxWz = iArr8.length - 1;
            }
        }
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public float rjljd6i(int i10) {
        int i11 = this.rjljd6i;
        for (int i12 = 0; i11 != -1 && i12 < this.eszJ2B0a; i12++) {
            if (i12 == i10) {
                return this.oZ7qYn[i11];
            }
            i11 = this.dUI84[i11];
        }
        return 0.0f;
    }

    public String toString() {
        int i10 = this.rjljd6i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.eszJ2B0a; i11++) {
            str = ((str + " -> ") + this.oZ7qYn[i10] + " : ") + this.eLbhX59K.zDWsfFRp[this.osx7Pl0E[i10]];
            i10 = this.dUI84[i10];
        }
        return str;
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public void zDWsfFRp(float f10) {
        int i10 = this.rjljd6i;
        for (int i11 = 0; i10 != -1 && i11 < this.eszJ2B0a; i11++) {
            float[] fArr = this.oZ7qYn;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.dUI84[i10];
        }
    }

    @Override // olb60wb.AAnYcst.MY3jR
    public final float zPJpxWz(HicDZW hicDZW) {
        int i10 = this.rjljd6i;
        for (int i11 = 0; i10 != -1 && i11 < this.eszJ2B0a; i11++) {
            if (this.osx7Pl0E[i10] == hicDZW.gmzPK) {
                return this.oZ7qYn[i10];
            }
            i10 = this.dUI84[i10];
        }
        return 0.0f;
    }
}
