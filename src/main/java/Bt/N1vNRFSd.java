package Bt;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd {
    public static final int[] eszJ2B0a = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static final int[] aXYSYCVY = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    public static final int[] eLbhX59K = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
    public static final int[] zDWsfFRp = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    public static void aXYSYCVY(Lx1jI lx1jI, int i10) {
        int i11;
        MY3jR mY3jR = lx1jI.eLbhX59K;
        int[] iArr = lx1jI.mTWLV;
        int i12 = i10 * 2;
        MY3jR.zDWsfFRp(mY3jR);
        int i13 = i10 * 1080;
        int iJAM6dcNA = jAM6dcNA(lx1jI.ivfTYNl, i13, mY3jR);
        lx1jI.uYRSwDm[i10] = uTIfLNK0(lx1jI.osx7Pl0E, i13, mY3jR);
        if (iJAM6dcNA == 1) {
            i11 = iArr[i12 + 1] + 1;
        } else {
            i11 = iJAM6dcNA == 0 ? iArr[i12] : iJAM6dcNA - 2;
        }
        int i14 = lx1jI.yxejkub[i10];
        if (i11 >= i14) {
            i11 -= i14;
        }
        int i15 = i12 + 1;
        iArr[i12] = iArr[i15];
        iArr[i15] = i11;
    }

    public static void dUI84(MY3jR mY3jR, Lx1jI lx1jI) {
        boolean z10 = MY3jR.rjljd6i(mY3jR, 1) == 1;
        lx1jI.oZ7qYn = z10;
        lx1jI.dUI84 = 0;
        lx1jI.rjljd6i = false;
        lx1jI.zPJpxWz = false;
        if (!z10 || MY3jR.rjljd6i(mY3jR, 1) == 0) {
            int iRjljd6i = MY3jR.rjljd6i(mY3jR, 2) + 4;
            if (iRjljd6i == 7) {
                lx1jI.zPJpxWz = true;
                if (MY3jR.rjljd6i(mY3jR, 1) != 0) {
                    throw new RFQ3AA8("Corrupted reserved bit");
                }
                int iRjljd6i2 = MY3jR.rjljd6i(mY3jR, 2);
                if (iRjljd6i2 == 0) {
                    return;
                }
                for (int i10 = 0; i10 < iRjljd6i2; i10++) {
                    int iRjljd6i3 = MY3jR.rjljd6i(mY3jR, 8);
                    if (iRjljd6i3 == 0 && i10 + 1 == iRjljd6i2 && iRjljd6i2 > 1) {
                        throw new RFQ3AA8("Exuberant nibble");
                    }
                    lx1jI.dUI84 = (iRjljd6i3 << (i10 * 8)) | lx1jI.dUI84;
                }
            } else {
                for (int i11 = 0; i11 < iRjljd6i; i11++) {
                    int iRjljd6i4 = MY3jR.rjljd6i(mY3jR, 4);
                    if (iRjljd6i4 == 0 && i11 + 1 == iRjljd6i && iRjljd6i > 4) {
                        throw new RFQ3AA8("Exuberant nibble");
                    }
                    lx1jI.dUI84 = (iRjljd6i4 << (i11 * 4)) | lx1jI.dUI84;
                }
            }
            lx1jI.dUI84++;
            if (lx1jI.oZ7qYn) {
                return;
            }
            lx1jI.rjljd6i = MY3jR.rjljd6i(mY3jR, 1) == 1;
        }
    }

    public static void eLbhX59K(Lx1jI lx1jI) {
        aXYSYCVY(lx1jI, 1);
        lx1jI.fk0tr = lx1jI.q1ORKN.eLbhX59K[lx1jI.mTWLV[3]];
    }

    public static void eszJ2B0a(Lx1jI lx1jI) {
        MY3jR mY3jR = lx1jI.eLbhX59K;
        byte[] bArr = lx1jI.zDWsfFRp;
        int i10 = lx1jI.dUI84;
        if (i10 <= 0) {
            MY3jR.qLLw0g(mY3jR);
            lx1jI.eszJ2B0a = 1;
            return;
        }
        int iMin = Math.min(lx1jI.sVizei - lx1jI.jAM6dcNA, i10);
        MY3jR.eLbhX59K(mY3jR, bArr, lx1jI.jAM6dcNA, iMin);
        lx1jI.dUI84 -= iMin;
        int i11 = lx1jI.jAM6dcNA + iMin;
        lx1jI.jAM6dcNA = i11;
        int i12 = lx1jI.sVizei;
        if (i11 != i12) {
            MY3jR.qLLw0g(mY3jR);
            lx1jI.eszJ2B0a = 1;
        } else {
            lx1jI.aXYSYCVY = 5;
            lx1jI.kOOHmYh = i12;
            lx1jI.jNLC3lHE = 0;
            lx1jI.eszJ2B0a = 12;
        }
    }

    public static void ivfTYNl(Lx1jI lx1jI) {
        aXYSYCVY(lx1jI, 2);
        lx1jI.wtGiK9b = lx1jI.mTWLV[5] << 2;
    }

    public static int jAM6dcNA(int[] iArr, int i10, MY3jR mY3jR) {
        long j10 = mY3jR.osx7Pl0E;
        int i11 = mY3jR.dUI84;
        int i12 = (int) (j10 >>> i11);
        int i13 = i10 + (i12 & 255);
        int i14 = iArr[i13];
        int i15 = i14 >> 16;
        int i16 = i14 & 65535;
        if (i15 <= 8) {
            mY3jR.dUI84 = i11 + i15;
            return i16;
        }
        int i17 = iArr[i13 + i16 + ((i12 & ((1 << i15) - 1)) >>> 8)];
        mY3jR.dUI84 = i11 + (i17 >> 16) + 8;
        return i17 & 65535;
    }

    public static void mTWLV(Lx1jI lx1jI) {
        int i10;
        int[] iArr;
        MY3jR mY3jR = lx1jI.eLbhX59K;
        for (int i11 = 0; i11 < 3; i11++) {
            lx1jI.yxejkub[i11] = oZ7qYn(mY3jR) + 1;
            lx1jI.uYRSwDm[i11] = 268435456;
            int i12 = lx1jI.yxejkub[i11];
            if (i12 > 1) {
                int i13 = i11 * 1080;
                uYRSwDm(i12 + 2, lx1jI.ivfTYNl, i13, mY3jR);
                uYRSwDm(26, lx1jI.osx7Pl0E, i13, mY3jR);
                lx1jI.uYRSwDm[i11] = uTIfLNK0(lx1jI.osx7Pl0E, i13, mY3jR);
            }
        }
        MY3jR.zPJpxWz(mY3jR);
        lx1jI.f4bPf = MY3jR.rjljd6i(mY3jR, 2);
        int iRjljd6i = MY3jR.rjljd6i(mY3jR, 4);
        int i14 = lx1jI.f4bPf;
        int i15 = (iRjljd6i << i14) + 16;
        lx1jI.ceTXybVl = i15;
        lx1jI.d3penA = (1 << i14) - 1;
        int i16 = i15 + (48 << i14);
        lx1jI.mK94T = new byte[lx1jI.yxejkub[0]];
        int i17 = 0;
        while (true) {
            i10 = lx1jI.yxejkub[0];
            if (i17 >= i10) {
                break;
            }
            int iMin = Math.min(i17 + 96, i10);
            while (i17 < iMin) {
                lx1jI.mK94T[i17] = (byte) (MY3jR.rjljd6i(mY3jR, 2) << 1);
                i17++;
            }
            MY3jR.zPJpxWz(mY3jR);
        }
        byte[] bArr = new byte[i10 << 6];
        lx1jI.eTQUrp = bArr;
        int iZDWsfFRp = zDWsfFRp(i10 << 6, bArr, mY3jR);
        lx1jI.n84TFkA9 = true;
        int i18 = 0;
        while (true) {
            iArr = lx1jI.yxejkub;
            if (i18 >= (iArr[0] << 6)) {
                break;
            }
            if (lx1jI.eTQUrp[i18] != (i18 >> 6)) {
                lx1jI.n84TFkA9 = false;
                break;
            }
            i18++;
        }
        int i19 = iArr[2];
        byte[] bArr2 = new byte[i19 << 2];
        lx1jI.egsKh = bArr2;
        int iZDWsfFRp2 = zDWsfFRp(i19 << 2, bArr2, mY3jR);
        GU39Hcg.aXYSYCVY(lx1jI.qLLw0g, 256, iZDWsfFRp);
        GU39Hcg.aXYSYCVY(lx1jI.q1ORKN, 704, lx1jI.yxejkub[1]);
        GU39Hcg.aXYSYCVY(lx1jI.uTIfLNK0, i16, iZDWsfFRp2);
        GU39Hcg.eszJ2B0a(lx1jI.qLLw0g, mY3jR);
        GU39Hcg.eszJ2B0a(lx1jI.q1ORKN, mY3jR);
        GU39Hcg.eszJ2B0a(lx1jI.uTIfLNK0, mY3jR);
        lx1jI.nyeBEo = 0;
        lx1jI.wtGiK9b = 0;
        int[] iArr2 = LNd998w.aXYSYCVY;
        byte b10 = lx1jI.mK94T[0];
        lx1jI.jdF33N = iArr2[b10];
        lx1jI.gA0EO = iArr2[b10 + 1];
        lx1jI.bsO5Vo = 0;
        lx1jI.sMxPLer = lx1jI.qLLw0g.eLbhX59K[0];
        lx1jI.fk0tr = lx1jI.q1ORKN.eLbhX59K[0];
        int[] iArr3 = lx1jI.mTWLV;
        iArr3[4] = 1;
        iArr3[2] = 1;
        iArr3[0] = 1;
        iArr3[5] = 0;
        iArr3[3] = 0;
        iArr3[1] = 0;
    }

    public static boolean n84TFkA9(Lx1jI lx1jI) {
        int i10 = lx1jI.hOK23P5;
        if (i10 != 0) {
            lx1jI.jNLC3lHE += i10;
            lx1jI.hOK23P5 = 0;
        }
        int iMin = Math.min(lx1jI.gOqrBax - lx1jI.bzHsCEa, lx1jI.kOOHmYh - lx1jI.jNLC3lHE);
        if (iMin != 0) {
            System.arraycopy(lx1jI.zDWsfFRp, lx1jI.jNLC3lHE, lx1jI.wZvYQ, lx1jI.yiLiUsMh + lx1jI.bzHsCEa, iMin);
            lx1jI.bzHsCEa += iMin;
            lx1jI.jNLC3lHE += iMin;
        }
        return lx1jI.bzHsCEa < lx1jI.gOqrBax;
    }

    public static int oZ7qYn(MY3jR mY3jR) {
        if (MY3jR.rjljd6i(mY3jR, 1) == 0) {
            return 0;
        }
        int iRjljd6i = MY3jR.rjljd6i(mY3jR, 3);
        if (iRjljd6i == 0) {
            return 1;
        }
        return MY3jR.rjljd6i(mY3jR, iRjljd6i) + (1 << iRjljd6i);
    }

    public static void osx7Pl0E(Lx1jI lx1jI) {
        aXYSYCVY(lx1jI, 0);
        int i10 = lx1jI.mTWLV[1];
        int i11 = i10 << 6;
        lx1jI.nyeBEo = i11;
        int i12 = lx1jI.eTQUrp[i11] & UByte.MAX_VALUE;
        lx1jI.bsO5Vo = i12;
        lx1jI.sMxPLer = lx1jI.qLLw0g.eLbhX59K[i12];
        byte b10 = lx1jI.mK94T[i10];
        int[] iArr = LNd998w.aXYSYCVY;
        lx1jI.jdF33N = iArr[b10];
        lx1jI.gA0EO = iArr[b10 + 1];
    }

    public static int oyaOvpOs(int i10, int[] iArr, int i11) {
        return i10 < 16 ? iArr[(i11 + aXYSYCVY[i10]) & 3] + eLbhX59K[i10] : i10 - 15;
    }

    public static void q1ORKN(int[] iArr, int i10) {
        int i11 = iArr[i10];
        while (i10 > 0) {
            iArr[i10] = iArr[i10 - 1];
            i10--;
        }
        iArr[0] = i11;
    }

    public static void qLLw0g(Lx1jI lx1jI) {
        int i10;
        int i11 = lx1jI.fIz14cTt;
        long j10 = i11;
        long j11 = lx1jI.m7KrVcu;
        if (j10 > j11) {
            while (true) {
                int i12 = i11 >> 1;
                if (i12 <= ((int) j11) + lx1jI.rrOpSI.length) {
                    break;
                } else {
                    i11 = i12;
                }
            }
            if (!lx1jI.oZ7qYn && i11 < 16384 && lx1jI.fIz14cTt >= 16384) {
                i11 = 16384;
            }
        }
        int i13 = lx1jI.sVizei;
        if (i11 <= i13) {
            return;
        }
        byte[] bArr = new byte[i11 + 37];
        byte[] bArr2 = lx1jI.zDWsfFRp;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, 0, i13);
        } else {
            byte[] bArr3 = lx1jI.rrOpSI;
            if (bArr3.length != 0) {
                int length = bArr3.length;
                int i14 = lx1jI.aNB31q;
                if (length > i14) {
                    i10 = length - i14;
                } else {
                    i14 = length;
                    i10 = 0;
                }
                System.arraycopy(bArr3, i10, bArr, 0, i14);
                lx1jI.jAM6dcNA = i14;
                lx1jI.hOK23P5 = i14;
            }
        }
        lx1jI.zDWsfFRp = bArr;
        lx1jI.sVizei = i11;
    }

    public static void rJCQt16(Lx1jI lx1jI) {
        MY3jR mY3jR = lx1jI.eLbhX59K;
        if (lx1jI.oZ7qYn) {
            lx1jI.aXYSYCVY = 10;
            lx1jI.kOOHmYh = lx1jI.jAM6dcNA;
            lx1jI.jNLC3lHE = 0;
            lx1jI.eszJ2B0a = 12;
            return;
        }
        GU39Hcg gU39Hcg = lx1jI.qLLw0g;
        gU39Hcg.aXYSYCVY = null;
        gU39Hcg.eLbhX59K = null;
        GU39Hcg gU39Hcg2 = lx1jI.q1ORKN;
        gU39Hcg2.aXYSYCVY = null;
        gU39Hcg2.eLbhX59K = null;
        GU39Hcg gU39Hcg3 = lx1jI.uTIfLNK0;
        gU39Hcg3.aXYSYCVY = null;
        gU39Hcg3.eLbhX59K = null;
        MY3jR.zPJpxWz(mY3jR);
        dUI84(mY3jR, lx1jI);
        if (lx1jI.dUI84 != 0 || lx1jI.zPJpxWz) {
            if (lx1jI.rjljd6i || lx1jI.zPJpxWz) {
                MY3jR.dUI84(mY3jR);
                lx1jI.eszJ2B0a = lx1jI.zPJpxWz ? 4 : 5;
            } else {
                lx1jI.eszJ2B0a = 2;
            }
            if (lx1jI.zPJpxWz) {
                return;
            }
            lx1jI.m7KrVcu += (long) lx1jI.dUI84;
            if (lx1jI.sVizei < lx1jI.fIz14cTt) {
                qLLw0g(lx1jI);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0298  */
    /* JADX WARN: Code duplicated, block: B:104:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:107:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:120:0x0313  */
    /* JADX WARN: Code duplicated, block: B:156:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[LOOP:2: B:113:0x02e3->B:172:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[LOOP:4: B:50:0x0139->B:176:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0139 A[LOOP:4: B:50:0x0139->B:176:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:52:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code duplicated, block: B:59:0x0181  */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ef A[LOOP:5: B:60:0x0190->B:68:0x01ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0208  */
    /* JADX WARN: Code duplicated, block: B:76:0x020c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0210  */
    /* JADX WARN: Code duplicated, block: B:80:0x0219  */
    /* JADX WARN: Code duplicated, block: B:83:0x0235  */
    /* JADX WARN: Code duplicated, block: B:84:0x0237  */
    /* JADX WARN: Code duplicated, block: B:87:0x024a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0277  */
    /* JADX WARN: Code duplicated, block: B:92:0x027d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0284  */
    /* JADX WARN: Code duplicated, block: B:98:0x028e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0294  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void rjljd6i(Lx1jI lx1jI) {
        int i10;
        int i11;
        int i12;
        char c10;
        int iJAM6dcNA;
        int i13;
        int i14;
        int iOyaOvpOs;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iJAM6dcNA2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28 = lx1jI.eszJ2B0a;
        if (i28 == 0) {
            throw new IllegalStateException("Can't decompress until initialized");
        }
        if (i28 == 11) {
            throw new IllegalStateException("Can't decompress after close");
        }
        MY3jR mY3jR = lx1jI.eLbhX59K;
        int i29 = 1;
        int i30 = lx1jI.sVizei - 1;
        byte[] bArr = lx1jI.zDWsfFRp;
        while (true) {
            int i31 = lx1jI.eszJ2B0a;
            if (i31 == 10) {
                boolean z10 = i29;
                if (i31 == 10) {
                    if (lx1jI.dUI84 < 0) {
                        throw new RFQ3AA8("Invalid metablock length");
                    }
                    MY3jR.dUI84(mY3jR);
                    MY3jR.eszJ2B0a(lx1jI.eLbhX59K, z10);
                    return;
                }
                return;
            }
            if (i31 != 12) {
                char c11 = 2;
                int i32 = 0;
                switch (i31) {
                    case 1:
                        i10 = i29;
                        if (lx1jI.dUI84 < 0) {
                            throw new RFQ3AA8("Invalid metablock length");
                        }
                        rJCQt16(lx1jI);
                        i30 = lx1jI.sVizei - 1;
                        bArr = lx1jI.zDWsfFRp;
                        break;
                        break;
                    case 2:
                        mTWLV(lx1jI);
                        lx1jI.eszJ2B0a = 3;
                        if (lx1jI.dUI84 <= 0) {
                            lx1jI.eszJ2B0a = i29;
                            i10 = i29;
                        } else {
                            MY3jR.zPJpxWz(mY3jR);
                            if (lx1jI.uYRSwDm[i29] == 0) {
                                eLbhX59K(lx1jI);
                            }
                            int[] iArr = lx1jI.uYRSwDm;
                            iArr[i29] = iArr[i29] - i29;
                            MY3jR.zDWsfFRp(mY3jR);
                            int iJAM6dcNA3 = jAM6dcNA(lx1jI.q1ORKN.aXYSYCVY, lx1jI.fk0tr, mY3jR);
                            i22 = iJAM6dcNA3 >>> 6;
                            lx1jI.z3luKc = 0;
                            if (i22 >= 2) {
                                i22 -= 2;
                                lx1jI.z3luKc = -1;
                            }
                            int i33 = JQAVH.dUI84[i22] + ((iJAM6dcNA3 >>> 3) & 7);
                            int i34 = JQAVH.oZ7qYn[i22] + (iJAM6dcNA3 & 7);
                            lx1jI.eImdmIyv = JQAVH.eLbhX59K[i33] + MY3jR.rjljd6i(mY3jR, JQAVH.zDWsfFRp[i33]);
                            lx1jI.sgXstV = JQAVH.ivfTYNl[i34] + MY3jR.rjljd6i(mY3jR, JQAVH.osx7Pl0E[i34]);
                            lx1jI.c1pvtY = 0;
                            lx1jI.eszJ2B0a = 6;
                            if (lx1jI.n84TFkA9) {
                                while (lx1jI.c1pvtY < lx1jI.eImdmIyv) {
                                    MY3jR.zPJpxWz(mY3jR);
                                    if (lx1jI.uYRSwDm[0] == 0) {
                                        osx7Pl0E(lx1jI);
                                    }
                                    int[] iArr2 = lx1jI.uYRSwDm;
                                    iArr2[0] = iArr2[0] - i29;
                                    MY3jR.zDWsfFRp(mY3jR);
                                    bArr[lx1jI.jAM6dcNA] = (byte) jAM6dcNA(lx1jI.qLLw0g.aXYSYCVY, lx1jI.sMxPLer, mY3jR);
                                    lx1jI.c1pvtY += i29;
                                    i21 = lx1jI.jAM6dcNA;
                                    lx1jI.jAM6dcNA = i21 + 1;
                                    if (i21 == i30) {
                                        lx1jI.aXYSYCVY = 6;
                                        lx1jI.kOOHmYh = lx1jI.sVizei;
                                        lx1jI.jNLC3lHE = 0;
                                        lx1jI.eszJ2B0a = 12;
                                        i10 = i29;
                                        c10 = 2;
                                    }
                                }
                                i10 = i29;
                                c10 = 2;
                            } else {
                                int i35 = lx1jI.jAM6dcNA;
                                i11 = bArr[(i35 - 1) & i30] & UByte.MAX_VALUE;
                                i12 = bArr[(i35 - 2) & i30] & UByte.MAX_VALUE;
                                while (true) {
                                    c10 = c11;
                                    if (lx1jI.c1pvtY < lx1jI.eImdmIyv) {
                                        MY3jR.zPJpxWz(mY3jR);
                                        if (lx1jI.uYRSwDm[0] == 0) {
                                            osx7Pl0E(lx1jI);
                                        }
                                        byte[] bArr2 = lx1jI.eTQUrp;
                                        int i36 = lx1jI.nyeBEo;
                                        int[] iArr3 = LNd998w.eszJ2B0a;
                                        i10 = i29;
                                        int i37 = bArr2[i36 + (iArr3[lx1jI.jdF33N + i11] | iArr3[lx1jI.gA0EO + i12])] & UByte.MAX_VALUE;
                                        int[] iArr4 = lx1jI.uYRSwDm;
                                        iArr4[0] = iArr4[0] - 1;
                                        MY3jR.zDWsfFRp(mY3jR);
                                        GU39Hcg gU39Hcg = lx1jI.qLLw0g;
                                        iJAM6dcNA = jAM6dcNA(gU39Hcg.aXYSYCVY, gU39Hcg.eLbhX59K[i37], mY3jR);
                                        i13 = lx1jI.jAM6dcNA;
                                        bArr[i13] = (byte) iJAM6dcNA;
                                        lx1jI.c1pvtY++;
                                        lx1jI.jAM6dcNA = i13 + 1;
                                        if (i13 == i30) {
                                            lx1jI.aXYSYCVY = 6;
                                            lx1jI.kOOHmYh = lx1jI.sVizei;
                                            lx1jI.jNLC3lHE = 0;
                                            lx1jI.eszJ2B0a = 12;
                                        } else {
                                            i12 = i11;
                                            c11 = c10;
                                            i11 = iJAM6dcNA;
                                            i29 = i10;
                                        }
                                    } else {
                                        i10 = i29;
                                    }
                                }
                            }
                            if (lx1jI.eszJ2B0a != 6) {
                                continue;
                            } else {
                                i14 = lx1jI.dUI84 - lx1jI.eImdmIyv;
                                lx1jI.dUI84 = i14;
                                if (i14 <= 0) {
                                    lx1jI.eszJ2B0a = 3;
                                } else {
                                    if (lx1jI.z3luKc < 0) {
                                        MY3jR.zPJpxWz(mY3jR);
                                        if (lx1jI.uYRSwDm[c10] == 0) {
                                            ivfTYNl(lx1jI);
                                        }
                                        int[] iArr5 = lx1jI.uYRSwDm;
                                        iArr5[c10] = iArr5[c10] - 1;
                                        MY3jR.zDWsfFRp(mY3jR);
                                        GU39Hcg gU39Hcg2 = lx1jI.uTIfLNK0;
                                        int[] iArr6 = gU39Hcg2.aXYSYCVY;
                                        int[] iArr7 = gU39Hcg2.eLbhX59K;
                                        byte[] bArr3 = lx1jI.egsKh;
                                        int i38 = lx1jI.wtGiK9b;
                                        i18 = lx1jI.sgXstV;
                                        if (i18 > 4) {
                                            i19 = 3;
                                        } else {
                                            i19 = i18 - 2;
                                        }
                                        iJAM6dcNA2 = jAM6dcNA(iArr6, iArr7[bArr3[i38 + i19] & UByte.MAX_VALUE], mY3jR);
                                        lx1jI.z3luKc = iJAM6dcNA2;
                                        i20 = lx1jI.ceTXybVl;
                                        if (iJAM6dcNA2 >= i20) {
                                            int i39 = iJAM6dcNA2 - i20;
                                            int i40 = lx1jI.d3penA & i39;
                                            int i41 = i39 >>> lx1jI.f4bPf;
                                            lx1jI.z3luKc = i41;
                                            int i42 = (i41 >>> 1) + 1;
                                            lx1jI.z3luKc = i20 + i40 + ((((((i41 & 1) + 2) << i42) - 4) + MY3jR.rjljd6i(mY3jR, i42)) << lx1jI.f4bPf);
                                        }
                                    }
                                    iOyaOvpOs = oyaOvpOs(lx1jI.z3luKc, lx1jI.rJCQt16, lx1jI.oyaOvpOs);
                                    lx1jI.myMyVU = iOyaOvpOs;
                                    if (iOyaOvpOs < 0) {
                                        throw new RFQ3AA8("Negative distance");
                                    }
                                    i15 = lx1jI.rtsRj;
                                    i16 = lx1jI.aNB31q;
                                    if (i15 != i16 || (i17 = lx1jI.jAM6dcNA) >= i16) {
                                        lx1jI.rtsRj = i16;
                                    } else {
                                        lx1jI.rtsRj = i17;
                                    }
                                    lx1jI.ydGaB1bU = lx1jI.jAM6dcNA;
                                    if (iOyaOvpOs > lx1jI.rtsRj) {
                                        lx1jI.eszJ2B0a = 9;
                                    } else {
                                        if (lx1jI.z3luKc > 0) {
                                            int[] iArr8 = lx1jI.rJCQt16;
                                            int i43 = lx1jI.oyaOvpOs;
                                            iArr8[i43 & 3] = iOyaOvpOs;
                                            lx1jI.oyaOvpOs = i43 + 1;
                                        }
                                        if (lx1jI.sgXstV > lx1jI.dUI84) {
                                            throw new RFQ3AA8("Invalid backward reference");
                                        }
                                        lx1jI.c1pvtY = 0;
                                        lx1jI.eszJ2B0a = 7;
                                        int i44 = lx1jI.jAM6dcNA;
                                        i23 = (i44 - lx1jI.myMyVU) & i30;
                                        i24 = lx1jI.sgXstV - lx1jI.c1pvtY;
                                        if (i23 + i24 < i30 || i44 + i24 >= i30) {
                                            while (true) {
                                                i25 = lx1jI.c1pvtY;
                                                if (i25 < lx1jI.sgXstV) {
                                                    i26 = lx1jI.jAM6dcNA;
                                                    bArr[i26] = bArr[(i26 - lx1jI.myMyVU) & i30];
                                                    lx1jI.dUI84--;
                                                    lx1jI.c1pvtY = i25 + 1;
                                                    lx1jI.jAM6dcNA = i26 + 1;
                                                    if (i26 == i30) {
                                                        i27 = 7;
                                                        lx1jI.aXYSYCVY = 7;
                                                        lx1jI.kOOHmYh = lx1jI.sVizei;
                                                        lx1jI.jNLC3lHE = 0;
                                                        lx1jI.eszJ2B0a = 12;
                                                    }
                                                }
                                            }
                                            if (lx1jI.eszJ2B0a == i27) {
                                                lx1jI.eszJ2B0a = 3;
                                            }
                                        } else {
                                            while (i32 < i24) {
                                                bArr[i44] = bArr[i23];
                                                i32++;
                                                i44++;
                                                i23++;
                                            }
                                            lx1jI.c1pvtY += i24;
                                            lx1jI.dUI84 -= i24;
                                            lx1jI.jAM6dcNA += i24;
                                        }
                                        i27 = 7;
                                        if (lx1jI.eszJ2B0a == i27) {
                                            lx1jI.eszJ2B0a = 3;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        if (lx1jI.dUI84 <= 0) {
                            lx1jI.eszJ2B0a = i29;
                            i10 = i29;
                        } else {
                            MY3jR.zPJpxWz(mY3jR);
                            if (lx1jI.uYRSwDm[i29] == 0) {
                                eLbhX59K(lx1jI);
                            }
                            int[] iArr9 = lx1jI.uYRSwDm;
                            iArr9[i29] = iArr9[i29] - i29;
                            MY3jR.zDWsfFRp(mY3jR);
                            int iJAM6dcNA4 = jAM6dcNA(lx1jI.q1ORKN.aXYSYCVY, lx1jI.fk0tr, mY3jR);
                            i22 = iJAM6dcNA4 >>> 6;
                            lx1jI.z3luKc = 0;
                            if (i22 >= 2) {
                                i22 -= 2;
                                lx1jI.z3luKc = -1;
                            }
                            int i310 = JQAVH.dUI84[i22] + ((iJAM6dcNA4 >>> 3) & 7);
                            int i311 = JQAVH.oZ7qYn[i22] + (iJAM6dcNA4 & 7);
                            lx1jI.eImdmIyv = JQAVH.eLbhX59K[i310] + MY3jR.rjljd6i(mY3jR, JQAVH.zDWsfFRp[i310]);
                            lx1jI.sgXstV = JQAVH.ivfTYNl[i311] + MY3jR.rjljd6i(mY3jR, JQAVH.osx7Pl0E[i311]);
                            lx1jI.c1pvtY = 0;
                            lx1jI.eszJ2B0a = 6;
                            if (lx1jI.n84TFkA9) {
                                while (lx1jI.c1pvtY < lx1jI.eImdmIyv) {
                                    MY3jR.zPJpxWz(mY3jR);
                                    if (lx1jI.uYRSwDm[0] == 0) {
                                        osx7Pl0E(lx1jI);
                                    }
                                    int[] iArr10 = lx1jI.uYRSwDm;
                                    iArr10[0] = iArr10[0] - i29;
                                    MY3jR.zDWsfFRp(mY3jR);
                                    bArr[lx1jI.jAM6dcNA] = (byte) jAM6dcNA(lx1jI.qLLw0g.aXYSYCVY, lx1jI.sMxPLer, mY3jR);
                                    lx1jI.c1pvtY += i29;
                                    i21 = lx1jI.jAM6dcNA;
                                    lx1jI.jAM6dcNA = i21 + 1;
                                    if (i21 == i30) {
                                        lx1jI.aXYSYCVY = 6;
                                        lx1jI.kOOHmYh = lx1jI.sVizei;
                                        lx1jI.jNLC3lHE = 0;
                                        lx1jI.eszJ2B0a = 12;
                                        i10 = i29;
                                        c10 = 2;
                                    }
                                }
                                i10 = i29;
                                c10 = 2;
                            } else {
                                int i312 = lx1jI.jAM6dcNA;
                                i11 = bArr[(i312 - 1) & i30] & UByte.MAX_VALUE;
                                i12 = bArr[(i312 - 2) & i30] & UByte.MAX_VALUE;
                                while (true) {
                                    c10 = c11;
                                    if (lx1jI.c1pvtY < lx1jI.eImdmIyv) {
                                        MY3jR.zPJpxWz(mY3jR);
                                        if (lx1jI.uYRSwDm[0] == 0) {
                                            osx7Pl0E(lx1jI);
                                        }
                                        byte[] bArr4 = lx1jI.eTQUrp;
                                        int i313 = lx1jI.nyeBEo;
                                        int[] iArr11 = LNd998w.eszJ2B0a;
                                        i10 = i29;
                                        int i314 = bArr4[i313 + (iArr11[lx1jI.jdF33N + i11] | iArr11[lx1jI.gA0EO + i12])] & UByte.MAX_VALUE;
                                        int[] iArr12 = lx1jI.uYRSwDm;
                                        iArr12[0] = iArr12[0] - 1;
                                        MY3jR.zDWsfFRp(mY3jR);
                                        GU39Hcg gU39Hcg3 = lx1jI.qLLw0g;
                                        iJAM6dcNA = jAM6dcNA(gU39Hcg3.aXYSYCVY, gU39Hcg3.eLbhX59K[i314], mY3jR);
                                        i13 = lx1jI.jAM6dcNA;
                                        bArr[i13] = (byte) iJAM6dcNA;
                                        lx1jI.c1pvtY++;
                                        lx1jI.jAM6dcNA = i13 + 1;
                                        if (i13 == i30) {
                                            lx1jI.aXYSYCVY = 6;
                                            lx1jI.kOOHmYh = lx1jI.sVizei;
                                            lx1jI.jNLC3lHE = 0;
                                            lx1jI.eszJ2B0a = 12;
                                        } else {
                                            i12 = i11;
                                            c11 = c10;
                                            i11 = iJAM6dcNA;
                                            i29 = i10;
                                        }
                                    } else {
                                        i10 = i29;
                                    }
                                }
                            }
                            if (lx1jI.eszJ2B0a != 6) {
                                continue;
                            } else {
                                i14 = lx1jI.dUI84 - lx1jI.eImdmIyv;
                                lx1jI.dUI84 = i14;
                                if (i14 <= 0) {
                                    lx1jI.eszJ2B0a = 3;
                                } else {
                                    if (lx1jI.z3luKc < 0) {
                                        MY3jR.zPJpxWz(mY3jR);
                                        if (lx1jI.uYRSwDm[c10] == 0) {
                                            ivfTYNl(lx1jI);
                                        }
                                        int[] iArr13 = lx1jI.uYRSwDm;
                                        iArr13[c10] = iArr13[c10] - 1;
                                        MY3jR.zDWsfFRp(mY3jR);
                                        GU39Hcg gU39Hcg4 = lx1jI.uTIfLNK0;
                                        int[] iArr14 = gU39Hcg4.aXYSYCVY;
                                        int[] iArr15 = gU39Hcg4.eLbhX59K;
                                        byte[] bArr5 = lx1jI.egsKh;
                                        int i315 = lx1jI.wtGiK9b;
                                        i18 = lx1jI.sgXstV;
                                        if (i18 > 4) {
                                            i19 = 3;
                                        } else {
                                            i19 = i18 - 2;
                                        }
                                        iJAM6dcNA2 = jAM6dcNA(iArr14, iArr15[bArr5[i315 + i19] & UByte.MAX_VALUE], mY3jR);
                                        lx1jI.z3luKc = iJAM6dcNA2;
                                        i20 = lx1jI.ceTXybVl;
                                        if (iJAM6dcNA2 >= i20) {
                                            int i316 = iJAM6dcNA2 - i20;
                                            int i45 = lx1jI.d3penA & i316;
                                            int i46 = i316 >>> lx1jI.f4bPf;
                                            lx1jI.z3luKc = i46;
                                            int i47 = (i46 >>> 1) + 1;
                                            lx1jI.z3luKc = i20 + i45 + ((((((i46 & 1) + 2) << i47) - 4) + MY3jR.rjljd6i(mY3jR, i47)) << lx1jI.f4bPf);
                                        }
                                    }
                                    iOyaOvpOs = oyaOvpOs(lx1jI.z3luKc, lx1jI.rJCQt16, lx1jI.oyaOvpOs);
                                    lx1jI.myMyVU = iOyaOvpOs;
                                    if (iOyaOvpOs < 0) {
                                        throw new RFQ3AA8("Negative distance");
                                    }
                                    i15 = lx1jI.rtsRj;
                                    i16 = lx1jI.aNB31q;
                                    if (i15 != i16) {
                                        lx1jI.rtsRj = i16;
                                    } else {
                                        lx1jI.rtsRj = i16;
                                    }
                                    lx1jI.ydGaB1bU = lx1jI.jAM6dcNA;
                                    if (iOyaOvpOs > lx1jI.rtsRj) {
                                        lx1jI.eszJ2B0a = 9;
                                    } else {
                                        if (lx1jI.z3luKc > 0) {
                                            int[] iArr16 = lx1jI.rJCQt16;
                                            int i48 = lx1jI.oyaOvpOs;
                                            iArr16[i48 & 3] = iOyaOvpOs;
                                            lx1jI.oyaOvpOs = i48 + 1;
                                        }
                                        if (lx1jI.sgXstV > lx1jI.dUI84) {
                                            throw new RFQ3AA8("Invalid backward reference");
                                        }
                                        lx1jI.c1pvtY = 0;
                                        lx1jI.eszJ2B0a = 7;
                                        int i49 = lx1jI.jAM6dcNA;
                                        i23 = (i49 - lx1jI.myMyVU) & i30;
                                        i24 = lx1jI.sgXstV - lx1jI.c1pvtY;
                                        if (i23 + i24 < i30) {
                                            while (true) {
                                                i25 = lx1jI.c1pvtY;
                                                if (i25 < lx1jI.sgXstV) {
                                                    i26 = lx1jI.jAM6dcNA;
                                                    bArr[i26] = bArr[(i26 - lx1jI.myMyVU) & i30];
                                                    lx1jI.dUI84--;
                                                    lx1jI.c1pvtY = i25 + 1;
                                                    lx1jI.jAM6dcNA = i26 + 1;
                                                    if (i26 == i30) {
                                                        i27 = 7;
                                                        lx1jI.aXYSYCVY = 7;
                                                        lx1jI.kOOHmYh = lx1jI.sVizei;
                                                        lx1jI.jNLC3lHE = 0;
                                                        lx1jI.eszJ2B0a = 12;
                                                    }
                                                } else {
                                                    i27 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i25 = lx1jI.c1pvtY;
                                                if (i25 < lx1jI.sgXstV) {
                                                    i26 = lx1jI.jAM6dcNA;
                                                    bArr[i26] = bArr[(i26 - lx1jI.myMyVU) & i30];
                                                    lx1jI.dUI84--;
                                                    lx1jI.c1pvtY = i25 + 1;
                                                    lx1jI.jAM6dcNA = i26 + 1;
                                                    if (i26 == i30) {
                                                        i27 = 7;
                                                        lx1jI.aXYSYCVY = 7;
                                                        lx1jI.kOOHmYh = lx1jI.sVizei;
                                                        lx1jI.jNLC3lHE = 0;
                                                        lx1jI.eszJ2B0a = 12;
                                                    }
                                                } else {
                                                    i27 = 7;
                                                }
                                            }
                                        }
                                        if (lx1jI.eszJ2B0a == i27) {
                                            lx1jI.eszJ2B0a = 3;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 4:
                        while (lx1jI.dUI84 > 0) {
                            MY3jR.zPJpxWz(mY3jR);
                            MY3jR.rjljd6i(mY3jR, 8);
                            lx1jI.dUI84 -= i29;
                        }
                        lx1jI.eszJ2B0a = i29;
                        i10 = i29;
                        break;
                    case 5:
                        eszJ2B0a(lx1jI);
                        i10 = i29;
                        break;
                    case 6:
                        if (lx1jI.n84TFkA9) {
                            while (lx1jI.c1pvtY < lx1jI.eImdmIyv) {
                                MY3jR.zPJpxWz(mY3jR);
                                if (lx1jI.uYRSwDm[0] == 0) {
                                    osx7Pl0E(lx1jI);
                                }
                                int[] iArr17 = lx1jI.uYRSwDm;
                                iArr17[0] = iArr17[0] - i29;
                                MY3jR.zDWsfFRp(mY3jR);
                                bArr[lx1jI.jAM6dcNA] = (byte) jAM6dcNA(lx1jI.qLLw0g.aXYSYCVY, lx1jI.sMxPLer, mY3jR);
                                lx1jI.c1pvtY += i29;
                                i21 = lx1jI.jAM6dcNA;
                                lx1jI.jAM6dcNA = i21 + 1;
                                if (i21 == i30) {
                                    lx1jI.aXYSYCVY = 6;
                                    lx1jI.kOOHmYh = lx1jI.sVizei;
                                    lx1jI.jNLC3lHE = 0;
                                    lx1jI.eszJ2B0a = 12;
                                    i10 = i29;
                                    c10 = 2;
                                }
                            }
                            i10 = i29;
                            c10 = 2;
                        } else {
                            int i317 = lx1jI.jAM6dcNA;
                            i11 = bArr[(i317 - 1) & i30] & UByte.MAX_VALUE;
                            i12 = bArr[(i317 - 2) & i30] & UByte.MAX_VALUE;
                            while (true) {
                                c10 = c11;
                                if (lx1jI.c1pvtY < lx1jI.eImdmIyv) {
                                    MY3jR.zPJpxWz(mY3jR);
                                    if (lx1jI.uYRSwDm[0] == 0) {
                                        osx7Pl0E(lx1jI);
                                    }
                                    byte[] bArr6 = lx1jI.eTQUrp;
                                    int i318 = lx1jI.nyeBEo;
                                    int[] iArr18 = LNd998w.eszJ2B0a;
                                    i10 = i29;
                                    int i319 = bArr6[i318 + (iArr18[lx1jI.jdF33N + i11] | iArr18[lx1jI.gA0EO + i12])] & UByte.MAX_VALUE;
                                    int[] iArr19 = lx1jI.uYRSwDm;
                                    iArr19[0] = iArr19[0] - 1;
                                    MY3jR.zDWsfFRp(mY3jR);
                                    GU39Hcg gU39Hcg5 = lx1jI.qLLw0g;
                                    iJAM6dcNA = jAM6dcNA(gU39Hcg5.aXYSYCVY, gU39Hcg5.eLbhX59K[i319], mY3jR);
                                    i13 = lx1jI.jAM6dcNA;
                                    bArr[i13] = (byte) iJAM6dcNA;
                                    lx1jI.c1pvtY++;
                                    lx1jI.jAM6dcNA = i13 + 1;
                                    if (i13 == i30) {
                                        lx1jI.aXYSYCVY = 6;
                                        lx1jI.kOOHmYh = lx1jI.sVizei;
                                        lx1jI.jNLC3lHE = 0;
                                        lx1jI.eszJ2B0a = 12;
                                    } else {
                                        i12 = i11;
                                        c11 = c10;
                                        i11 = iJAM6dcNA;
                                        i29 = i10;
                                    }
                                } else {
                                    i10 = i29;
                                }
                            }
                        }
                        if (lx1jI.eszJ2B0a != 6) {
                            continue;
                        } else {
                            i14 = lx1jI.dUI84 - lx1jI.eImdmIyv;
                            lx1jI.dUI84 = i14;
                            if (i14 <= 0) {
                                lx1jI.eszJ2B0a = 3;
                            } else {
                                if (lx1jI.z3luKc < 0) {
                                    MY3jR.zPJpxWz(mY3jR);
                                    if (lx1jI.uYRSwDm[c10] == 0) {
                                        ivfTYNl(lx1jI);
                                    }
                                    int[] iArr110 = lx1jI.uYRSwDm;
                                    iArr110[c10] = iArr110[c10] - 1;
                                    MY3jR.zDWsfFRp(mY3jR);
                                    GU39Hcg gU39Hcg6 = lx1jI.uTIfLNK0;
                                    int[] iArr111 = gU39Hcg6.aXYSYCVY;
                                    int[] iArr112 = gU39Hcg6.eLbhX59K;
                                    byte[] bArr7 = lx1jI.egsKh;
                                    int i3110 = lx1jI.wtGiK9b;
                                    i18 = lx1jI.sgXstV;
                                    if (i18 > 4) {
                                        i19 = 3;
                                    } else {
                                        i19 = i18 - 2;
                                    }
                                    iJAM6dcNA2 = jAM6dcNA(iArr111, iArr112[bArr7[i3110 + i19] & UByte.MAX_VALUE], mY3jR);
                                    lx1jI.z3luKc = iJAM6dcNA2;
                                    i20 = lx1jI.ceTXybVl;
                                    if (iJAM6dcNA2 >= i20) {
                                        int i3111 = iJAM6dcNA2 - i20;
                                        int i410 = lx1jI.d3penA & i3111;
                                        int i411 = i3111 >>> lx1jI.f4bPf;
                                        lx1jI.z3luKc = i411;
                                        int i412 = (i411 >>> 1) + 1;
                                        lx1jI.z3luKc = i20 + i410 + ((((((i411 & 1) + 2) << i412) - 4) + MY3jR.rjljd6i(mY3jR, i412)) << lx1jI.f4bPf);
                                    }
                                }
                                iOyaOvpOs = oyaOvpOs(lx1jI.z3luKc, lx1jI.rJCQt16, lx1jI.oyaOvpOs);
                                lx1jI.myMyVU = iOyaOvpOs;
                                if (iOyaOvpOs < 0) {
                                    throw new RFQ3AA8("Negative distance");
                                }
                                i15 = lx1jI.rtsRj;
                                i16 = lx1jI.aNB31q;
                                if (i15 != i16) {
                                    lx1jI.rtsRj = i16;
                                } else {
                                    lx1jI.rtsRj = i16;
                                }
                                lx1jI.ydGaB1bU = lx1jI.jAM6dcNA;
                                if (iOyaOvpOs > lx1jI.rtsRj) {
                                    lx1jI.eszJ2B0a = 9;
                                } else {
                                    if (lx1jI.z3luKc > 0) {
                                        int[] iArr113 = lx1jI.rJCQt16;
                                        int i413 = lx1jI.oyaOvpOs;
                                        iArr113[i413 & 3] = iOyaOvpOs;
                                        lx1jI.oyaOvpOs = i413 + 1;
                                    }
                                    if (lx1jI.sgXstV > lx1jI.dUI84) {
                                        throw new RFQ3AA8("Invalid backward reference");
                                    }
                                    lx1jI.c1pvtY = 0;
                                    lx1jI.eszJ2B0a = 7;
                                    int i414 = lx1jI.jAM6dcNA;
                                    i23 = (i414 - lx1jI.myMyVU) & i30;
                                    i24 = lx1jI.sgXstV - lx1jI.c1pvtY;
                                    if (i23 + i24 < i30) {
                                        while (true) {
                                            i25 = lx1jI.c1pvtY;
                                            if (i25 < lx1jI.sgXstV) {
                                                i26 = lx1jI.jAM6dcNA;
                                                bArr[i26] = bArr[(i26 - lx1jI.myMyVU) & i30];
                                                lx1jI.dUI84--;
                                                lx1jI.c1pvtY = i25 + 1;
                                                lx1jI.jAM6dcNA = i26 + 1;
                                                if (i26 == i30) {
                                                    i27 = 7;
                                                    lx1jI.aXYSYCVY = 7;
                                                    lx1jI.kOOHmYh = lx1jI.sVizei;
                                                    lx1jI.jNLC3lHE = 0;
                                                    lx1jI.eszJ2B0a = 12;
                                                }
                                            } else {
                                                i27 = 7;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i25 = lx1jI.c1pvtY;
                                            if (i25 < lx1jI.sgXstV) {
                                                i26 = lx1jI.jAM6dcNA;
                                                bArr[i26] = bArr[(i26 - lx1jI.myMyVU) & i30];
                                                lx1jI.dUI84--;
                                                lx1jI.c1pvtY = i25 + 1;
                                                lx1jI.jAM6dcNA = i26 + 1;
                                                if (i26 == i30) {
                                                    i27 = 7;
                                                    lx1jI.aXYSYCVY = 7;
                                                    lx1jI.kOOHmYh = lx1jI.sVizei;
                                                    lx1jI.jNLC3lHE = 0;
                                                    lx1jI.eszJ2B0a = 12;
                                                }
                                            } else {
                                                i27 = 7;
                                            }
                                        }
                                    }
                                    if (lx1jI.eszJ2B0a == i27) {
                                        lx1jI.eszJ2B0a = 3;
                                    }
                                }
                            }
                        }
                        break;
                    case 7:
                        i10 = i29;
                        int i415 = lx1jI.jAM6dcNA;
                        i23 = (i415 - lx1jI.myMyVU) & i30;
                        i24 = lx1jI.sgXstV - lx1jI.c1pvtY;
                        if (i23 + i24 < i30) {
                            while (true) {
                                i25 = lx1jI.c1pvtY;
                                if (i25 < lx1jI.sgXstV) {
                                    i26 = lx1jI.jAM6dcNA;
                                    bArr[i26] = bArr[(i26 - lx1jI.myMyVU) & i30];
                                    lx1jI.dUI84--;
                                    lx1jI.c1pvtY = i25 + 1;
                                    lx1jI.jAM6dcNA = i26 + 1;
                                    if (i26 == i30) {
                                        i27 = 7;
                                        lx1jI.aXYSYCVY = 7;
                                        lx1jI.kOOHmYh = lx1jI.sVizei;
                                        lx1jI.jNLC3lHE = 0;
                                        lx1jI.eszJ2B0a = 12;
                                    }
                                } else {
                                    i27 = 7;
                                }
                            }
                        } else {
                            while (true) {
                                i25 = lx1jI.c1pvtY;
                                if (i25 < lx1jI.sgXstV) {
                                    i26 = lx1jI.jAM6dcNA;
                                    bArr[i26] = bArr[(i26 - lx1jI.myMyVU) & i30];
                                    lx1jI.dUI84--;
                                    lx1jI.c1pvtY = i25 + 1;
                                    lx1jI.jAM6dcNA = i26 + 1;
                                    if (i26 == i30) {
                                        i27 = 7;
                                        lx1jI.aXYSYCVY = 7;
                                        lx1jI.kOOHmYh = lx1jI.sVizei;
                                        lx1jI.jNLC3lHE = 0;
                                        lx1jI.eszJ2B0a = 12;
                                    }
                                } else {
                                    i27 = 7;
                                }
                            }
                        }
                        if (lx1jI.eszJ2B0a == i27) {
                            lx1jI.eszJ2B0a = 3;
                        }
                        break;
                    case 8:
                        int i50 = lx1jI.sVizei;
                        System.arraycopy(bArr, i50, bArr, 0, lx1jI.ydGaB1bU - i50);
                        lx1jI.eszJ2B0a = 3;
                        i10 = i29;
                        break;
                    case 9:
                        int i51 = lx1jI.sgXstV;
                        if (i51 < 4 || i51 > 24) {
                            throw new RFQ3AA8("Invalid backward reference");
                        }
                        int i52 = XbU7b.eszJ2B0a[i51];
                        int i53 = (lx1jI.myMyVU - lx1jI.rtsRj) - i29;
                        int i54 = XbU7b.aXYSYCVY[i51];
                        int i55 = ((i29 << i54) - i29) & i53;
                        int i56 = i53 >>> i54;
                        int i57 = i52 + (i55 * i51);
                        Bv3FS[] bv3FSArr = Bv3FS.zDWsfFRp;
                        if (i56 >= bv3FSArr.length) {
                            throw new RFQ3AA8("Invalid backward reference");
                        }
                        int iAXYSYCVY = Bv3FS.aXYSYCVY(bArr, lx1jI.ydGaB1bU, XbU7b.eszJ2B0a(), i57, lx1jI.sgXstV, bv3FSArr[i56]);
                        int i58 = lx1jI.ydGaB1bU + iAXYSYCVY;
                        lx1jI.ydGaB1bU = i58;
                        lx1jI.jAM6dcNA += iAXYSYCVY;
                        lx1jI.dUI84 -= iAXYSYCVY;
                        int i59 = lx1jI.sVizei;
                        if (i58 >= i59) {
                            lx1jI.aXYSYCVY = 8;
                            lx1jI.kOOHmYh = i59;
                            lx1jI.jNLC3lHE = 0;
                            lx1jI.eszJ2B0a = 12;
                        } else {
                            lx1jI.eszJ2B0a = 3;
                        }
                        i10 = i29;
                        break;
                        break;
                    default:
                        throw new RFQ3AA8("Unexpected state " + lx1jI.eszJ2B0a);
                }
            } else {
                i10 = i29;
                if (!n84TFkA9(lx1jI)) {
                    return;
                }
                int i60 = lx1jI.jAM6dcNA;
                int i61 = lx1jI.aNB31q;
                if (i60 >= i61) {
                    lx1jI.rtsRj = i61;
                }
                lx1jI.jAM6dcNA = i60 & i30;
                lx1jI.eszJ2B0a = lx1jI.aXYSYCVY;
            }
            i29 = i10;
        }
    }

    public static void rtsRj(Lx1jI lx1jI, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        lx1jI.rrOpSI = bArr;
    }

    public static int uTIfLNK0(int[] iArr, int i10, MY3jR mY3jR) {
        MY3jR.zDWsfFRp(mY3jR);
        int iJAM6dcNA = jAM6dcNA(iArr, i10, mY3jR);
        return JQAVH.eszJ2B0a[iJAM6dcNA] + MY3jR.rjljd6i(mY3jR, JQAVH.aXYSYCVY[iJAM6dcNA]);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    public static void uYRSwDm(int i10, int[] iArr, int i11, MY3jR mY3jR) {
        int i12;
        int i13;
        int i14;
        MY3jR.zPJpxWz(mY3jR);
        int[] iArr2 = new int[i10];
        int iRjljd6i = MY3jR.rjljd6i(mY3jR, 2);
        boolean z10 = false;
        boolean z11 = true;
        if (iRjljd6i == 1) {
            int i15 = i10 - 1;
            int[] iArr3 = new int[4];
            int iRjljd6i2 = MY3jR.rjljd6i(mY3jR, 2) + 1;
            int i16 = 0;
            while (i15 != 0) {
                i15 >>= 1;
                i16++;
            }
            for (int i17 = 0; i17 < iRjljd6i2; i17++) {
                int iRjljd6i3 = MY3jR.rjljd6i(mY3jR, i16) % i10;
                iArr3[i17] = iRjljd6i3;
                iArr2[iRjljd6i3] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (iRjljd6i2 != 1) {
                if (iRjljd6i2 == 2) {
                    int i18 = iArr3[0];
                    int i19 = iArr3[1];
                    z10 = i18 != i19;
                    iArr2[i19] = 1;
                } else if (iRjljd6i2 != 3) {
                    int i20 = iArr3[0];
                    int i21 = iArr3[1];
                    boolean z12 = (i20 == i21 || i20 == (i13 = iArr3[2]) || i20 == (i14 = iArr3[3]) || i21 == i13 || i21 == i14 || i13 == i14) ? false : true;
                    if (MY3jR.rjljd6i(mY3jR, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z11 = z12;
                } else {
                    int i22 = iArr3[0];
                    int i23 = iArr3[1];
                    if (i22 != i23 && i22 != (i12 = iArr3[2]) && i23 != i12) {
                        z10 = true;
                    }
                }
            }
            if (z11) {
                throw new RFQ3AA8("Can't readHuffmanCode");
            }
            W7Cnq5.eszJ2B0a(iArr, i11, 8, iArr2, i10);
        }
        int[] iArr4 = new int[18];
        int i24 = 0;
        int i25 = 32;
        while (iRjljd6i < 18 && i25 > 0) {
            int i26 = eszJ2B0a[iRjljd6i];
            MY3jR.zDWsfFRp(mY3jR);
            long j10 = mY3jR.osx7Pl0E;
            int i27 = mY3jR.dUI84;
            int i28 = zDWsfFRp[((int) (j10 >>> i27)) & 15];
            mY3jR.dUI84 = i27 + (i28 >> 16);
            int i29 = i28 & 65535;
            iArr4[i26] = i29;
            if (i29 != 0) {
                i25 -= 32 >> i29;
                i24++;
            }
            iRjljd6i++;
        }
        z10 = i24 == 1 || i25 == 0;
        yxejkub(iArr4, i10, iArr2, mY3jR);
        z11 = z10;
        if (z11) {
            throw new RFQ3AA8("Can't readHuffmanCode");
        }
        W7Cnq5.eszJ2B0a(iArr, i11, 8, iArr2, i10);
    }

    public static void yxejkub(int[] iArr, int i10, int[] iArr2, MY3jR mY3jR) {
        int[] iArr3 = new int[32];
        W7Cnq5.eszJ2B0a(iArr3, 0, 5, iArr, 18);
        int i11 = 8;
        int i12 = 32768;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < i10 && i12 > 0) {
            MY3jR.zPJpxWz(mY3jR);
            MY3jR.zDWsfFRp(mY3jR);
            long j10 = mY3jR.osx7Pl0E;
            int i16 = mY3jR.dUI84;
            int i17 = iArr3[((int) (j10 >>> i16)) & 31];
            mY3jR.dUI84 = i16 + (i17 >> 16);
            int i18 = i17 & 65535;
            if (i18 < 16) {
                i13++;
                iArr2[i13] = i18;
                if (i18 != 0) {
                    i12 -= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE >> i18;
                    i11 = i18;
                }
                i15 = 0;
            } else {
                int i19 = i18 - 14;
                int i20 = i18 == 16 ? i11 : 0;
                if (i14 != i20) {
                    i15 = 0;
                    i14 = i20;
                }
                int iRjljd6i = (i15 > 0 ? (i15 - 2) << i19 : i15) + MY3jR.rjljd6i(mY3jR, i19) + 3;
                int i21 = iRjljd6i - i15;
                if (i13 + i21 > i10) {
                    throw new RFQ3AA8("symbol + repeatDelta > numSymbols");
                }
                int i22 = 0;
                while (i22 < i21) {
                    iArr2[i13] = i14;
                    i22++;
                    i13++;
                }
                if (i14 != 0) {
                    i12 -= i21 << (15 - i14);
                }
                i15 = iRjljd6i;
            }
        }
        if (i12 != 0) {
            throw new RFQ3AA8("Unused space");
        }
        VVpVRy.aXYSYCVY(iArr2, i13, i10 - i13);
    }

    public static int zDWsfFRp(int i10, byte[] bArr, MY3jR mY3jR) {
        MY3jR.zPJpxWz(mY3jR);
        int iOZ7qYn = oZ7qYn(mY3jR) + 1;
        if (iOZ7qYn == 1) {
            VVpVRy.eszJ2B0a(bArr, 0, i10);
            return iOZ7qYn;
        }
        int iRjljd6i = MY3jR.rjljd6i(mY3jR, 1) == 1 ? MY3jR.rjljd6i(mY3jR, 4) + 1 : 0;
        int[] iArr = new int[1080];
        uYRSwDm(iOZ7qYn + iRjljd6i, iArr, 0, mY3jR);
        int i11 = 0;
        while (i11 < i10) {
            MY3jR.zPJpxWz(mY3jR);
            MY3jR.zDWsfFRp(mY3jR);
            int iJAM6dcNA = jAM6dcNA(iArr, 0, mY3jR);
            if (iJAM6dcNA == 0) {
                bArr[i11] = 0;
            } else if (iJAM6dcNA <= iRjljd6i) {
                for (int iRjljd6i2 = (1 << iJAM6dcNA) + MY3jR.rjljd6i(mY3jR, iJAM6dcNA); iRjljd6i2 != 0; iRjljd6i2--) {
                    if (i11 >= i10) {
                        throw new RFQ3AA8("Corrupted context map");
                    }
                    bArr[i11] = 0;
                    i11++;
                }
            } else {
                bArr[i11] = (byte) (iJAM6dcNA - iRjljd6i);
            }
            i11++;
        }
        if (MY3jR.rjljd6i(mY3jR, 1) == 1) {
            zPJpxWz(bArr, i10);
        }
        return iOZ7qYn;
    }

    public static void zPJpxWz(byte[] bArr, int i10) {
        int[] iArr = new int[256];
        for (int i11 = 0; i11 < 256; i11++) {
            iArr[i11] = i11;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = bArr[i12] & UByte.MAX_VALUE;
            bArr[i12] = (byte) iArr[i13];
            if (i13 != 0) {
                q1ORKN(iArr, i13);
            }
        }
    }
}
