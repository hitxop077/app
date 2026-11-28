package p581t1;

import com.google.zxing.Bv3FS;
import com.google.zxing.GU39Hcg;
import com.google.zxing.LNd998w;
import com.google.zxing.NUIvmoc;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p095d1.AAnYcst;
import p095d1.N1vNRFSd;
import p612u1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static void aXYSYCVY(XbU7b xbU7b, AAnYcst[][] aAnYcstArr) throws Bv3FS {
        AAnYcst aAnYcst = aAnYcstArr[0][1];
        int[] iArrEszJ2B0a = aAnYcst.eszJ2B0a();
        int iZPJpxWz = (xbU7b.zPJpxWz() * xbU7b.q1ORKN()) - jAM6dcNA(xbU7b.qLLw0g());
        if (iArrEszJ2B0a.length != 0) {
            if (iArrEszJ2B0a[0] != iZPJpxWz) {
                aAnYcst.aXYSYCVY(iZPJpxWz);
            }
        } else {
            if (iZPJpxWz <= 0 || iZPJpxWz > 928) {
                throw Bv3FS.getNotFoundInstance();
            }
            aAnYcst.aXYSYCVY(iZPJpxWz);
        }
    }

    public static XbU7b bsO5Vo(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
        MY3jR mY3jRQ1ORKN;
        if ((gU39Hcg == null && gU39Hcg2 == null) || (mY3jRQ1ORKN = q1ORKN(gU39Hcg, gU39Hcg2)) == null) {
            return null;
        }
        return new XbU7b(mY3jRQ1ORKN, RFQ3AA8.zPJpxWz(eszJ2B0a(gU39Hcg), eszJ2B0a(gU39Hcg2)));
    }

    public static N1vNRFSd dUI84(XbU7b xbU7b) throws Bv3FS {
        AAnYcst[][] aAnYcstArrOsx7Pl0E = osx7Pl0E(xbU7b);
        aXYSYCVY(xbU7b, aAnYcstArrOsx7Pl0E);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[xbU7b.q1ORKN() * xbU7b.zPJpxWz()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i10 = 0; i10 < xbU7b.q1ORKN(); i10++) {
            int i11 = 0;
            while (i11 < xbU7b.zPJpxWz()) {
                int i12 = i11 + 1;
                int[] iArrEszJ2B0a = aAnYcstArrOsx7Pl0E[i10][i12].eszJ2B0a();
                int iZPJpxWz = (xbU7b.zPJpxWz() * i10) + i11;
                if (iArrEszJ2B0a.length == 0) {
                    arrayList.add(Integer.valueOf(iZPJpxWz));
                } else if (iArrEszJ2B0a.length == 1) {
                    iArr[iZPJpxWz] = iArrEszJ2B0a[0];
                } else {
                    arrayList3.add(Integer.valueOf(iZPJpxWz));
                    arrayList2.add(iArrEszJ2B0a);
                }
                i11 = i12;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i13 = 0; i13 < size; i13++) {
            iArr2[i13] = (int[]) arrayList2.get(i13);
        }
        return oZ7qYn(xbU7b.qLLw0g(), iArr, p551s1.MY3jR.aXYSYCVY(arrayList), p551s1.MY3jR.aXYSYCVY(arrayList3), iArr2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011  */
    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[LOOP:1: B:8:0x000a->B:17:0x0020, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0022 A[EDGE_INSN: B:24:0x0022->B:18:0x0022 BREAK  A[LOOP:1: B:8:0x000a->B:17:0x0020], SYNTHETIC] */
    public static int eLbhX59K(AAnYcst aAnYcst, int i10, int i11, boolean z10, int i12, int i13) {
        int i14 = z10 ? -1 : 1;
        int i15 = i12;
        for (int i16 = 0; i16 < 2; i16++) {
            while (true) {
                if (!z10) {
                    if (i15 >= i11) {
                        break;
                    }
                    if (z10 == aAnYcst.ivfTYNl(i15, i13)) {
                        break;
                        break;
                    }
                    if (Math.abs(i12 - i15) > 2) {
                        return i12;
                    }
                    i15 += i14;
                } else {
                    if (i15 < i10) {
                        break;
                    }
                    if (z10 == aAnYcst.ivfTYNl(i15, i13)) {
                        break;
                    }
                    if (Math.abs(i12 - i15) > 2) {
                        return i12;
                    }
                    i15 += i14;
                }
            }
            i14 = -i14;
            z10 = !z10;
        }
        return i15;
    }

    public static RFQ3AA8 eszJ2B0a(GU39Hcg gU39Hcg) {
        int[] iArrZPJpxWz;
        if (gU39Hcg == null || (iArrZPJpxWz = gU39Hcg.zPJpxWz()) == null) {
            return null;
        }
        int iMTWLV = mTWLV(iArrZPJpxWz);
        int i10 = 0;
        int i11 = 0;
        for (int i12 : iArrZPJpxWz) {
            i11 += iMTWLV - i12;
            if (i12 > 0) {
                break;
            }
        }
        LNd998w[] lNd998wArrZDWsfFRp = gU39Hcg.zDWsfFRp();
        for (int i13 = 0; i11 > 0 && lNd998wArrZDWsfFRp[i13] == null; i13++) {
            i11--;
        }
        for (int length = iArrZPJpxWz.length - 1; length >= 0; length--) {
            int i14 = iArrZPJpxWz[length];
            i10 += iMTWLV - i14;
            if (i14 > 0) {
                break;
            }
        }
        for (int length2 = lNd998wArrZDWsfFRp.length - 1; i10 > 0 && lNd998wArrZDWsfFRp[length2] == null; length2--) {
            i10--;
        }
        return gU39Hcg.eszJ2B0a().eszJ2B0a(i11, i10, gU39Hcg.qLLw0g());
    }

    public static int ivfTYNl(int[] iArr, int[] iArr2, int i10) throws LNd998w {
        if ((iArr2 == null || iArr2.length <= (i10 / 2) + 3) && i10 >= 0 && i10 <= 512) {
            return eszJ2B0a.eszJ2B0a(iArr, i10, iArr2);
        }
        throw LNd998w.getChecksumInstance();
    }

    public static int jAM6dcNA(int i10) {
        return 2 << i10;
    }

    public static int mTWLV(int[] iArr) {
        int iMax = -1;
        for (int i10 : iArr) {
            iMax = Math.max(iMax, i10);
        }
        return iMax;
    }

    public static boolean n84TFkA9(XbU7b xbU7b, int i10) {
        return i10 >= 0 && i10 <= xbU7b.zPJpxWz() + 1;
    }

    public static N1vNRFSd oZ7qYn(int i10, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws LNd998w {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i11 = 100;
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                throw LNd998w.getChecksumInstance();
            }
            for (int i13 = 0; i13 < length; i13++) {
                iArr[iArr3[i13]] = iArr4[i13][iArr5[i13]];
            }
            try {
                return zPJpxWz(iArr, i10, iArr2);
            } catch (LNd998w unused) {
                if (length == 0) {
                    throw LNd998w.getChecksumInstance();
                }
                for (int i14 = 0; i14 < length; i14++) {
                    int i15 = iArr5[i14];
                    if (i15 < iArr4[i14].length - 1) {
                        iArr5[i14] = i15 + 1;
                        break;
                    }
                    iArr5[i14] = 0;
                    if (i14 == length - 1) {
                        throw LNd998w.getChecksumInstance();
                    }
                }
                i11 = i12;
            }
        }
    }

    public static AAnYcst[][] osx7Pl0E(XbU7b xbU7b) {
        int iELbhX59K;
        AAnYcst[][] aAnYcstArr = (AAnYcst[][]) Array.newInstance((Class<?>) AAnYcst.class, xbU7b.q1ORKN(), xbU7b.zPJpxWz() + 2);
        for (AAnYcst[] aAnYcstArr2 : aAnYcstArr) {
            int i10 = 0;
            while (true) {
                if (i10 < aAnYcstArr2.length) {
                    aAnYcstArr2[i10] = new AAnYcst();
                    i10++;
                }
            }
        }
        int i11 = 0;
        for (W7Cnq5 w7Cnq5 : xbU7b.yxejkub()) {
            if (w7Cnq5 != null) {
                for (LNd998w lNd998w : w7Cnq5.zDWsfFRp()) {
                    if (lNd998w != null && (iELbhX59K = lNd998w.eLbhX59K()) >= 0 && iELbhX59K < aAnYcstArr.length) {
                        aAnYcstArr[iELbhX59K][i11].aXYSYCVY(lNd998w.ivfTYNl());
                    }
                }
            }
            i11++;
        }
        return aAnYcstArr;
    }

    public static int oyaOvpOs(XbU7b xbU7b, int i10, int i11, boolean z10) {
        int i12 = z10 ? 1 : -1;
        int i13 = i10 - i12;
        LNd998w lNd998wAXYSYCVY = n84TFkA9(xbU7b, i13) ? xbU7b.uYRSwDm(i13).aXYSYCVY(i11) : null;
        if (lNd998wAXYSYCVY != null) {
            return z10 ? lNd998wAXYSYCVY.aXYSYCVY() : lNd998wAXYSYCVY.zDWsfFRp();
        }
        LNd998w lNd998wELbhX59K = xbU7b.uYRSwDm(i10).eLbhX59K(i11);
        if (lNd998wELbhX59K != null) {
            return z10 ? lNd998wELbhX59K.zDWsfFRp() : lNd998wELbhX59K.aXYSYCVY();
        }
        if (n84TFkA9(xbU7b, i13)) {
            lNd998wELbhX59K = xbU7b.uYRSwDm(i13).eLbhX59K(i11);
        }
        if (lNd998wELbhX59K != null) {
            return z10 ? lNd998wELbhX59K.aXYSYCVY() : lNd998wELbhX59K.zDWsfFRp();
        }
        int i14 = 0;
        while (true) {
            i10 -= i12;
            if (!n84TFkA9(xbU7b, i10)) {
                RFQ3AA8 rfq3aa8UTIfLNK0 = xbU7b.uTIfLNK0();
                return z10 ? rfq3aa8UTIfLNK0.osx7Pl0E() : rfq3aa8UTIfLNK0.zDWsfFRp();
            }
            for (LNd998w lNd998w : xbU7b.uYRSwDm(i10).zDWsfFRp()) {
                if (lNd998w != null) {
                    return (z10 ? lNd998w.aXYSYCVY() : lNd998w.zDWsfFRp()) + (i12 * i14 * (lNd998w.aXYSYCVY() - lNd998w.zDWsfFRp()));
                }
            }
            i14++;
        }
    }

    public static MY3jR q1ORKN(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
        MY3jR mY3jRRjljd6i;
        MY3jR mY3jRRjljd6i2;
        if (gU39Hcg == null || (mY3jRRjljd6i = gU39Hcg.rjljd6i()) == null) {
            if (gU39Hcg2 == null) {
                return null;
            }
            return gU39Hcg2.rjljd6i();
        }
        if (gU39Hcg2 == null || (mY3jRRjljd6i2 = gU39Hcg2.rjljd6i()) == null || mY3jRRjljd6i.eszJ2B0a() == mY3jRRjljd6i2.eszJ2B0a() || mY3jRRjljd6i.aXYSYCVY() == mY3jRRjljd6i2.aXYSYCVY() || mY3jRRjljd6i.eLbhX59K() == mY3jRRjljd6i2.eLbhX59K()) {
            return mY3jRRjljd6i;
        }
        return null;
    }

    public static LNd998w qLLw0g(AAnYcst aAnYcst, int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
        int i16;
        int iZDWsfFRp;
        int iEszJ2B0a;
        int iELbhX59K = eLbhX59K(aAnYcst, i10, i11, z10, i12, i13);
        int[] iArrRJCQt16 = rJCQt16(aAnYcst, i10, i11, z10, iELbhX59K, i13);
        if (iArrRJCQt16 == null) {
            return null;
        }
        int iZDWsfFRp2 = p124e1.MY3jR.zDWsfFRp(iArrRJCQt16);
        if (z10) {
            i16 = iELbhX59K + iZDWsfFRp2;
        } else {
            for (int i17 = 0; i17 < iArrRJCQt16.length / 2; i17++) {
                int i18 = iArrRJCQt16[i17];
                iArrRJCQt16[i17] = iArrRJCQt16[(iArrRJCQt16.length - 1) - i17];
                iArrRJCQt16[(iArrRJCQt16.length - 1) - i17] = i18;
            }
            iELbhX59K -= iZDWsfFRp2;
            i16 = iELbhX59K;
        }
        if (zDWsfFRp(iZDWsfFRp2, i14, i15) && (iEszJ2B0a = p551s1.MY3jR.eszJ2B0a((iZDWsfFRp = HicDZW.zDWsfFRp(iArrRJCQt16)))) != -1) {
            return new LNd998w(iELbhX59K, i16, uYRSwDm(iZDWsfFRp), iEszJ2B0a);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:28:0x0027 A[EDGE_INSN: B:28:0x0027->B:16:0x0027 BREAK  A[LOOP:0: B:7:0x000c->B:31:0x000c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x001b A[SYNTHETIC] */
    public static int[] rJCQt16(AAnYcst aAnYcst, int i10, int i11, boolean z10, int i12, int i13) {
        int[] iArr = new int[8];
        int i14 = z10 ? 1 : -1;
        int i15 = 0;
        boolean z11 = z10;
        while (true) {
            if (!z10) {
                if (i12 < i10) {
                    break;
                }
                if (i15 < 8) {
                    break;
                    break;
                }
                if (aAnYcst.ivfTYNl(i12, i13) == z11) {
                    iArr[i15] = iArr[i15] + 1;
                    i12 += i14;
                } else {
                    i15++;
                    z11 = !z11;
                }
            } else {
                if (i12 >= i11) {
                    break;
                }
                if (i15 < 8) {
                    break;
                }
                if (aAnYcst.ivfTYNl(i12, i13) == z11) {
                    iArr[i15] = iArr[i15] + 1;
                    i12 += i14;
                } else {
                    i15++;
                    z11 = !z11;
                }
            }
        }
        if (i15 != 8) {
            if (z10) {
                i10 = i11;
            }
            if (i12 != i10 || i15 != 7) {
                return null;
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x010a A[SYNTHETIC] */
    public static N1vNRFSd rjljd6i(AAnYcst aAnYcst, NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, NUIvmoc nUIvmoc4, int i10, int i11) throws Bv3FS {
        RFQ3AA8 rfq3aa8;
        W7Cnq5 gU39Hcg;
        W7Cnq5 w7Cnq5;
        int i12;
        int i13;
        LNd998w lNd998wQLLw0g;
        GU39Hcg gU39Hcg2 = null;
        boolean z10 = false;
        RFQ3AA8 rfq3aa9 = new RFQ3AA8(aAnYcst, nUIvmoc, nUIvmoc2, nUIvmoc3, nUIvmoc4);
        GU39Hcg gU39HcgRtsRj = null;
        XbU7b xbU7bBsO5Vo = null;
        int i14 = 0;
        while (true) {
            if (i14 >= 2) {
                rfq3aa8 = rfq3aa9;
                break;
            }
            GU39Hcg gU39HcgRtsRj2 = nUIvmoc != null ? rtsRj(aAnYcst, rfq3aa9, nUIvmoc, true, i10, i11) : gU39Hcg2;
            if (nUIvmoc3 != null) {
                gU39HcgRtsRj = rtsRj(aAnYcst, rfq3aa9, nUIvmoc3, false, i10, i11);
            }
            rfq3aa8 = rfq3aa9;
            xbU7bBsO5Vo = bsO5Vo(gU39HcgRtsRj2, gU39HcgRtsRj);
            if (xbU7bBsO5Vo == null) {
                throw Bv3FS.getNotFoundInstance();
            }
            if (i14 != 0 || xbU7bBsO5Vo.uTIfLNK0() == null || (xbU7bBsO5Vo.uTIfLNK0().dUI84() >= rfq3aa8.dUI84() && xbU7bBsO5Vo.uTIfLNK0().ivfTYNl() <= rfq3aa8.ivfTYNl())) {
                xbU7bBsO5Vo.mTWLV(rfq3aa8);
                gU39Hcg2 = gU39HcgRtsRj2;
                break;
            }
            rfq3aa9 = xbU7bBsO5Vo.uTIfLNK0();
            i14++;
            gU39Hcg2 = gU39HcgRtsRj2;
        }
        XbU7b xbU7b = xbU7bBsO5Vo;
        int iZPJpxWz = xbU7b.zPJpxWz() + 1;
        xbU7b.rJCQt16(0, gU39Hcg2);
        xbU7b.rJCQt16(iZPJpxWz, gU39HcgRtsRj);
        boolean z11 = gU39Hcg2 != null;
        int i15 = i10;
        int i16 = i11;
        int i17 = 1;
        while (i17 <= iZPJpxWz) {
            int i18 = z11 ? i17 : iZPJpxWz - i17;
            if (xbU7b.uYRSwDm(i18) == null) {
                if (i18 == 0 || i18 == iZPJpxWz) {
                    gU39Hcg = new GU39Hcg(rfq3aa8, i18 == 0 ? true : z10);
                } else {
                    gU39Hcg = new W7Cnq5(rfq3aa8);
                }
                xbU7b.rJCQt16(i18, gU39Hcg);
                int i19 = -1;
                int iMin = i15;
                int iMax = i16;
                int iDUI84 = rfq3aa8.dUI84();
                int i20 = -1;
                while (iDUI84 <= rfq3aa8.ivfTYNl()) {
                    int iOyaOvpOs = oyaOvpOs(xbU7b, i18, iDUI84, z11);
                    if (iOyaOvpOs >= 0 && iOyaOvpOs <= rfq3aa8.zDWsfFRp()) {
                        w7Cnq5 = gU39Hcg;
                        i12 = i19;
                        i13 = iOyaOvpOs;
                        lNd998wQLLw0g = qLLw0g(aAnYcst, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp(), z11, i13, iDUI84, iMin, iMax);
                        if (lNd998wQLLw0g != null) {
                            w7Cnq5.osx7Pl0E(iDUI84, lNd998wQLLw0g);
                            iMin = Math.min(iMin, lNd998wQLLw0g.osx7Pl0E());
                            iMax = Math.max(iMax, lNd998wQLLw0g.osx7Pl0E());
                            i20 = i13;
                        }
                    } else if (i20 != i19) {
                        iOyaOvpOs = i20;
                        w7Cnq5 = gU39Hcg;
                        i12 = i19;
                        i13 = iOyaOvpOs;
                        lNd998wQLLw0g = qLLw0g(aAnYcst, rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp(), z11, i13, iDUI84, iMin, iMax);
                        if (lNd998wQLLw0g != null) {
                            w7Cnq5.osx7Pl0E(iDUI84, lNd998wQLLw0g);
                            iMin = Math.min(iMin, lNd998wQLLw0g.osx7Pl0E());
                            iMax = Math.max(iMax, lNd998wQLLw0g.osx7Pl0E());
                            i20 = i13;
                        }
                    } else {
                        w7Cnq5 = gU39Hcg;
                        i12 = i19;
                    }
                    iDUI84++;
                    gU39Hcg = w7Cnq5;
                    i19 = i12;
                }
                i15 = iMin;
                i16 = iMax;
            }
            i17++;
            z10 = false;
        }
        return dUI84(xbU7b);
    }

    public static GU39Hcg rtsRj(AAnYcst aAnYcst, RFQ3AA8 rfq3aa8, NUIvmoc nUIvmoc, boolean z10, int i10, int i11) {
        GU39Hcg gU39Hcg = new GU39Hcg(rfq3aa8, z10);
        int i12 = 0;
        while (i12 < 2) {
            int i13 = i12 == 0 ? 1 : -1;
            int iELbhX59K = (int) nUIvmoc.eLbhX59K();
            for (int iZDWsfFRp = (int) nUIvmoc.zDWsfFRp(); iZDWsfFRp <= rfq3aa8.ivfTYNl() && iZDWsfFRp >= rfq3aa8.dUI84(); iZDWsfFRp += i13) {
                LNd998w lNd998wQLLw0g = qLLw0g(aAnYcst, 0, aAnYcst.uYRSwDm(), z10, iELbhX59K, iZDWsfFRp, i10, i11);
                if (lNd998wQLLw0g != null) {
                    gU39Hcg.osx7Pl0E(iZDWsfFRp, lNd998wQLLw0g);
                    iELbhX59K = z10 ? lNd998wQLLw0g.zDWsfFRp() : lNd998wQLLw0g.aXYSYCVY();
                }
            }
            i12++;
        }
        return gU39Hcg;
    }

    public static void sMxPLer(int[] iArr, int i10) throws GU39Hcg {
        if (iArr.length < 4) {
            throw GU39Hcg.getFormatInstance();
        }
        int i11 = iArr[0];
        if (i11 > iArr.length) {
            throw GU39Hcg.getFormatInstance();
        }
        if (i11 == 0) {
            if (i10 >= iArr.length) {
                throw GU39Hcg.getFormatInstance();
            }
            iArr[0] = iArr.length - i10;
        }
    }

    public static int[] uTIfLNK0(int i10) {
        int[] iArr = new int[8];
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i10 & 1;
            if (i13 != i11) {
                i12--;
                if (i12 < 0) {
                    return iArr;
                }
                i11 = i13;
            }
            iArr[i12] = iArr[i12] + 1;
            i10 >>= 1;
        }
    }

    public static int uYRSwDm(int i10) {
        return yxejkub(uTIfLNK0(i10));
    }

    public static int yxejkub(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    public static boolean zDWsfFRp(int i10, int i11, int i12) {
        return i11 + (-2) <= i10 && i10 <= i12 + 2;
    }

    public static N1vNRFSd zPJpxWz(int[] iArr, int i10, int[] iArr2) throws GU39Hcg, LNd998w {
        if (iArr.length == 0) {
            throw GU39Hcg.getFormatInstance();
        }
        int i11 = 1 << (i10 + 1);
        int iIvfTYNl = ivfTYNl(iArr, iArr2, i11);
        sMxPLer(iArr, i11);
        N1vNRFSd n1vNRFSdAXYSYCVY = N1vNRFSd.aXYSYCVY(iArr, String.valueOf(i10));
        n1vNRFSdAXYSYCVY.qLLw0g(Integer.valueOf(iIvfTYNl));
        n1vNRFSdAXYSYCVY.zPJpxWz(Integer.valueOf(iArr2.length));
        return n1vNRFSdAXYSYCVY;
    }
}
