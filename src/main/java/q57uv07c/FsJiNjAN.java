package q57uv07c;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FsJiNjAN {
    public final int aXYSYCVY;
    public int bsO5Vo;
    public final int dUI84;
    public final float eLbhX59K;
    public final int eszJ2B0a;
    public final float ivfTYNl;
    public int jAM6dcNA;
    public int mTWLV;
    public int n84TFkA9;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public int oyaOvpOs;
    public short[] q1ORKN;
    public int qLLw0g;
    public int rJCQt16;
    public final short[] rjljd6i;
    public int rtsRj;
    public int uTIfLNK0;
    public short[] uYRSwDm;
    public int yxejkub;
    public final float zDWsfFRp;
    public short[] zPJpxWz;

    public FsJiNjAN(int i10, int i11, float f10, float f11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = f10;
        this.zDWsfFRp = f11;
        this.ivfTYNl = i10 / i12;
        this.osx7Pl0E = i10 / 400;
        int i13 = i10 / 65;
        this.dUI84 = i13;
        int i14 = i13 * 2;
        this.oZ7qYn = i14;
        this.rjljd6i = new short[i14];
        this.zPJpxWz = new short[i14 * i11];
        this.q1ORKN = new short[i14 * i11];
        this.uYRSwDm = new short[i14 * i11];
    }

    public static void mTWLV(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i16] = (short) (((sArr2[i18] * (i10 - i19)) + (sArr3[i17] * i19)) / i10);
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }

    public final void aXYSYCVY(float f10) {
        int iSMxPLer;
        int i10 = this.qLLw0g;
        if (i10 < this.oZ7qYn) {
            return;
        }
        int i11 = 0;
        do {
            if (this.jAM6dcNA > 0) {
                iSMxPLer = eLbhX59K(i11);
            } else {
                int iDUI84 = dUI84(this.zPJpxWz, i11);
                iSMxPLer = ((double) f10) > 1.0d ? iDUI84 + sMxPLer(this.zPJpxWz, i11, f10, iDUI84) : uTIfLNK0(this.zPJpxWz, i11, f10, iDUI84);
            }
            i11 += iSMxPLer;
        } while (this.oZ7qYn + i11 <= i10);
        bsO5Vo(i11);
    }

    public final void bsO5Vo(int i10) {
        int i11 = this.qLLw0g - i10;
        short[] sArr = this.zPJpxWz;
        int i12 = this.aXYSYCVY;
        System.arraycopy(sArr, i10 * i12, sArr, 0, i12 * i11);
        this.qLLw0g = i11;
    }

    public final int dUI84(short[] sArr, int i10) {
        int iOZ7qYn;
        int i11 = this.eszJ2B0a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.aXYSYCVY == 1 && i12 == 1) {
            iOZ7qYn = oZ7qYn(sArr, i10, this.osx7Pl0E, this.dUI84);
        } else {
            ivfTYNl(sArr, i10, i12);
            int iOZ7qYn2 = oZ7qYn(this.rjljd6i, 0, this.osx7Pl0E / i12, this.dUI84 / i12);
            if (i12 != 1) {
                int i13 = iOZ7qYn2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.osx7Pl0E;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.dUI84;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.aXYSYCVY == 1) {
                    iOZ7qYn = oZ7qYn(sArr, i10, i15, i16);
                } else {
                    ivfTYNl(sArr, i10, 1);
                    iOZ7qYn = oZ7qYn(this.rjljd6i, 0, i15, i16);
                }
            } else {
                iOZ7qYn = iOZ7qYn2;
            }
        }
        int i19 = rJCQt16(this.n84TFkA9, this.bsO5Vo) ? this.rtsRj : iOZ7qYn;
        this.oyaOvpOs = this.n84TFkA9;
        this.rtsRj = iOZ7qYn;
        return i19;
    }

    public final int eLbhX59K(int i10) {
        int iMin = Math.min(this.oZ7qYn, this.jAM6dcNA);
        zDWsfFRp(this.zPJpxWz, i10, iMin);
        this.jAM6dcNA -= iMin;
        return iMin;
    }

    public final void eszJ2B0a(float f10, int i10) {
        int i11;
        int i12;
        if (this.uTIfLNK0 == i10) {
            return;
        }
        int i13 = this.eszJ2B0a;
        int i14 = (int) (i13 / f10);
        while (true) {
            if (i14 <= 16384 && i13 <= 16384) {
                break;
            }
            i14 /= 2;
            i13 /= 2;
        }
        yxejkub(i10);
        int i15 = 0;
        while (true) {
            int i16 = this.yxejkub;
            if (i15 >= i16 - 1) {
                n84TFkA9(i16 - 1);
                return;
            }
            while (true) {
                i11 = this.mTWLV;
                int i17 = (i11 + 1) * i14;
                i12 = this.rJCQt16;
                if (i17 <= i12 * i13) {
                    break;
                }
                this.q1ORKN = osx7Pl0E(this.q1ORKN, this.uTIfLNK0, 1);
                int i18 = 0;
                while (true) {
                    int i19 = this.aXYSYCVY;
                    if (i18 < i19) {
                        this.q1ORKN[(this.uTIfLNK0 * i19) + i18] = uYRSwDm(this.uYRSwDm, (i19 * i15) + i18, i13, i14);
                        i18++;
                    }
                }
                this.rJCQt16++;
                this.uTIfLNK0++;
            }
            int i20 = i11 + 1;
            this.mTWLV = i20;
            if (i20 == i13) {
                this.mTWLV = 0;
                t3jmd7k.MY3jR.osx7Pl0E(i12 == i14);
                this.rJCQt16 = 0;
            }
            i15++;
        }
    }

    public final void ivfTYNl(short[] sArr, int i10, int i11) {
        int i12 = this.oZ7qYn / i11;
        int i13 = this.aXYSYCVY;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.rjljd6i[i16] = (short) (i17 / i14);
        }
    }

    public final void jAM6dcNA() {
        int i10 = this.uTIfLNK0;
        float f10 = this.eLbhX59K;
        float f11 = this.zDWsfFRp;
        float f12 = f10 / f11;
        float f13 = this.ivfTYNl * f11;
        double d10 = f12;
        if (d10 > 1.00001d || d10 < 0.99999d) {
            aXYSYCVY(f12);
        } else {
            zDWsfFRp(this.zPJpxWz, 0, this.qLLw0g);
            this.qLLw0g = 0;
        }
        if (f13 != 1.0f) {
            eszJ2B0a(f13, i10);
        }
    }

    public final void n84TFkA9(int i10) {
        if (i10 == 0) {
            return;
        }
        short[] sArr = this.uYRSwDm;
        int i11 = this.aXYSYCVY;
        System.arraycopy(sArr, i10 * i11, sArr, 0, (this.yxejkub - i10) * i11);
        this.yxejkub -= i10;
    }

    public final int oZ7qYn(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.aXYSYCVY;
        int i14 = 255;
        int i15 = 1;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int iAbs = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                iAbs += Math.abs(sArr[i13 + i18] - sArr[(i13 + i11) + i18]);
            }
            if (iAbs * i16 < i15 * i11) {
                i16 = i11;
                i15 = iAbs;
            }
            if (iAbs * i14 > i17 * i11) {
                i14 = i11;
                i17 = iAbs;
            }
            i11++;
        }
        this.n84TFkA9 = i15 / i16;
        this.bsO5Vo = i17 / i14;
        return i16;
    }

    public final short[] osx7Pl0E(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.aXYSYCVY;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    public void oyaOvpOs(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i10 = this.aXYSYCVY;
        int i11 = iRemaining / i10;
        short[] sArrOsx7Pl0E = osx7Pl0E(this.zPJpxWz, this.qLLw0g, i11);
        this.zPJpxWz = sArrOsx7Pl0E;
        shortBuffer.get(sArrOsx7Pl0E, this.qLLw0g * this.aXYSYCVY, ((i10 * i11) * 2) / 2);
        this.qLLw0g += i11;
        jAM6dcNA();
    }

    public int q1ORKN() {
        return this.qLLw0g * this.aXYSYCVY * 2;
    }

    public int qLLw0g() {
        return this.uTIfLNK0 * this.aXYSYCVY * 2;
    }

    public final boolean rJCQt16(int i10, int i11) {
        return i10 != 0 && this.rtsRj != 0 && i11 <= i10 * 3 && i10 * 2 > this.oyaOvpOs * 3;
    }

    public void rjljd6i() {
        this.qLLw0g = 0;
        this.uTIfLNK0 = 0;
        this.yxejkub = 0;
        this.mTWLV = 0;
        this.rJCQt16 = 0;
        this.jAM6dcNA = 0;
        this.rtsRj = 0;
        this.oyaOvpOs = 0;
        this.n84TFkA9 = 0;
        this.bsO5Vo = 0;
    }

    public void rtsRj() {
        int i10;
        int i11 = this.qLLw0g;
        float f10 = this.eLbhX59K;
        float f11 = this.zDWsfFRp;
        int i12 = this.uTIfLNK0 + ((int) ((((i11 / (f10 / f11)) + this.yxejkub) / (this.ivfTYNl * f11)) + 0.5f));
        this.zPJpxWz = osx7Pl0E(this.zPJpxWz, i11, (this.oZ7qYn * 2) + i11);
        int i13 = 0;
        while (true) {
            i10 = this.oZ7qYn;
            int i14 = this.aXYSYCVY;
            if (i13 >= i10 * 2 * i14) {
                break;
            }
            this.zPJpxWz[(i14 * i11) + i13] = 0;
            i13++;
        }
        this.qLLw0g += i10 * 2;
        jAM6dcNA();
        if (this.uTIfLNK0 > i12) {
            this.uTIfLNK0 = i12;
        }
        this.qLLw0g = 0;
        this.jAM6dcNA = 0;
        this.yxejkub = 0;
    }

    public final int sMxPLer(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 >= 2.0f) {
            i12 = (int) (i11 / (f10 - 1.0f));
        } else {
            this.jAM6dcNA = (int) ((i11 * (2.0f - f10)) / (f10 - 1.0f));
            i12 = i11;
        }
        short[] sArrOsx7Pl0E = osx7Pl0E(this.q1ORKN, this.uTIfLNK0, i12);
        this.q1ORKN = sArrOsx7Pl0E;
        mTWLV(i12, this.aXYSYCVY, sArrOsx7Pl0E, this.uTIfLNK0, sArr, i10, sArr, i10 + i11);
        this.uTIfLNK0 += i12;
        return i12;
    }

    public final int uTIfLNK0(short[] sArr, int i10, float f10, int i11) {
        int i12;
        if (f10 < 0.5f) {
            i12 = (int) ((i11 * f10) / (1.0f - f10));
        } else {
            this.jAM6dcNA = (int) ((i11 * ((2.0f * f10) - 1.0f)) / (1.0f - f10));
            i12 = i11;
        }
        int i13 = i11 + i12;
        short[] sArrOsx7Pl0E = osx7Pl0E(this.q1ORKN, this.uTIfLNK0, i13);
        this.q1ORKN = sArrOsx7Pl0E;
        int i14 = this.aXYSYCVY;
        System.arraycopy(sArr, i10 * i14, sArrOsx7Pl0E, this.uTIfLNK0 * i14, i14 * i11);
        mTWLV(i12, this.aXYSYCVY, this.q1ORKN, this.uTIfLNK0 + i11, sArr, i10 + i11, sArr, i10);
        this.uTIfLNK0 += i13;
        return i12;
    }

    public final short uYRSwDm(short[] sArr, int i10, int i11, int i12) {
        short s10 = sArr[i10];
        short s11 = sArr[i10 + this.aXYSYCVY];
        int i13 = this.rJCQt16 * i11;
        int i14 = this.mTWLV;
        int i15 = i14 * i12;
        int i16 = (i14 + 1) * i12;
        int i17 = i16 - i13;
        int i18 = i16 - i15;
        return (short) (((s10 * i17) + ((i18 - i17) * s11)) / i18);
    }

    public final void yxejkub(int i10) {
        int i11 = this.uTIfLNK0 - i10;
        short[] sArrOsx7Pl0E = osx7Pl0E(this.uYRSwDm, this.yxejkub, i11);
        this.uYRSwDm = sArrOsx7Pl0E;
        short[] sArr = this.q1ORKN;
        int i12 = this.aXYSYCVY;
        System.arraycopy(sArr, i10 * i12, sArrOsx7Pl0E, this.yxejkub * i12, i12 * i11);
        this.uTIfLNK0 = i10;
        this.yxejkub += i11;
    }

    public final void zDWsfFRp(short[] sArr, int i10, int i11) {
        short[] sArrOsx7Pl0E = osx7Pl0E(this.q1ORKN, this.uTIfLNK0, i11);
        this.q1ORKN = sArrOsx7Pl0E;
        int i12 = this.aXYSYCVY;
        System.arraycopy(sArr, i10 * i12, sArrOsx7Pl0E, this.uTIfLNK0 * i12, i12 * i11);
        this.uTIfLNK0 += i11;
    }

    public void zPJpxWz(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.aXYSYCVY, this.uTIfLNK0);
        shortBuffer.put(this.q1ORKN, 0, this.aXYSYCVY * iMin);
        int i10 = this.uTIfLNK0 - iMin;
        this.uTIfLNK0 = i10;
        short[] sArr = this.q1ORKN;
        int i11 = this.aXYSYCVY;
        System.arraycopy(sArr, iMin * i11, sArr, 0, i10 * i11);
    }
}
