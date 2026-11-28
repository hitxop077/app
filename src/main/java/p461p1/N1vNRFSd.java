package p461p1;

import com.google.zxing.Bv3FS;
import com.google.zxing.MY3jR;
import com.google.zxing.NUIvmoc;
import com.google.zxing.O5Z56VT6;
import com.google.zxing.VI3TfJlk;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends MY3jR {
    public final List dUI84 = new ArrayList();
    public final List oZ7qYn = new ArrayList();
    public static final int[] rjljd6i = {1, 10, 34, 70, 126};
    public static final int[] zPJpxWz = {4, 20, 48, 81};
    public static final int[] qLLw0g = {0, Constants.ACTION_NB_WV_LOGIN_CLICKED, 961, 2015, 2715};
    public static final int[] q1ORKN = {0, 336, 1036, 1516};
    public static final int[] uTIfLNK0 = {8, 6, 4, 3, 1};
    public static final int[] uYRSwDm = {2, 4, 6, 8};
    public static final int[][] yxejkub = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    public static VI3TfJlk oyaOvpOs(LNd998w lNd998w, LNd998w lNd998w2) {
        String strValueOf = String.valueOf((((long) lNd998w.aXYSYCVY()) * 4537077) + ((long) lNd998w2.aXYSYCVY()));
        StringBuilder sb2 = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(strValueOf);
        int i10 = 0;
        for (int i11 = 0; i11 < 13; i11++) {
            int iCharAt = sb2.charAt(i11) - '0';
            if ((i11 & 1) == 0) {
                iCharAt *= 3;
            }
            i10 += iCharAt;
        }
        int i12 = 10 - (i10 % 10);
        if (i12 == 10) {
            i12 = 0;
        }
        sb2.append(i12);
        NUIvmoc[] nUIvmocArrEszJ2B0a = lNd998w.zDWsfFRp().eszJ2B0a();
        NUIvmoc[] nUIvmocArrEszJ2B0a2 = lNd998w2.zDWsfFRp().eszJ2B0a();
        return new VI3TfJlk(sb2.toString(), null, new NUIvmoc[]{nUIvmocArrEszJ2B0a[0], nUIvmocArrEszJ2B0a[1], nUIvmocArrEszJ2B0a2[0], nUIvmocArrEszJ2B0a2[1]}, MY3jR.RSS_14);
    }

    public static void rJCQt16(Collection collection, LNd998w lNd998w) {
        if (lNd998w == null) {
            return;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            LNd998w lNd998w2 = (LNd998w) it2.next();
            if (lNd998w2.aXYSYCVY() == lNd998w.aXYSYCVY()) {
                lNd998w2.ivfTYNl();
                return;
            }
        }
        collection.add(lNd998w);
    }

    public static boolean rtsRj(LNd998w lNd998w, LNd998w lNd998w2) {
        int iEszJ2B0a = (lNd998w.eszJ2B0a() + (lNd998w2.eszJ2B0a() * 16)) % 79;
        int iELbhX59K = (lNd998w.zDWsfFRp().eLbhX59K() * 9) + lNd998w2.zDWsfFRp().eLbhX59K();
        if (iELbhX59K > 72) {
            iELbhX59K--;
        }
        if (iELbhX59K > 8) {
            iELbhX59K--;
        }
        return iEszJ2B0a == iELbhX59K;
    }

    @Override // p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, p095d1.MY3jR mY3jR, Map map) throws Bv3FS {
        rJCQt16(this.dUI84, bsO5Vo(mY3jR, false, i10, map));
        mY3jR.rtsRj();
        rJCQt16(this.oZ7qYn, bsO5Vo(mY3jR, true, i10, map));
        mY3jR.rtsRj();
        for (LNd998w lNd998w : this.dUI84) {
            if (lNd998w.eLbhX59K() > 1) {
                for (LNd998w lNd998w2 : this.oZ7qYn) {
                    if (lNd998w2.eLbhX59K() > 1 && rtsRj(lNd998w, lNd998w2)) {
                        return oyaOvpOs(lNd998w, lNd998w2);
                    }
                }
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public final LNd998w bsO5Vo(p095d1.MY3jR mY3jR, boolean z10, int i10, Map map) {
        try {
            int[] iArrSMxPLer = sMxPLer(mY3jR, z10);
            RFQ3AA8 rfq3aa8C1pvtY = c1pvtY(mY3jR, i10, z10, iArrSMxPLer);
            O5Z56VT6 o5z56vt6 = map == null ? null : (O5Z56VT6) map.get(com.google.zxing.N1vNRFSd.NEED_RESULT_POINT_CALLBACK);
            if (o5z56vt6 != null) {
                float fUYRSwDm = (iArrSMxPLer[0] + iArrSMxPLer[1]) / 2.0f;
                if (z10) {
                    fUYRSwDm = (mY3jR.uYRSwDm() - 1) - fUYRSwDm;
                }
                o5z56vt6.eszJ2B0a(new NUIvmoc(fUYRSwDm, i10));
            }
            AAnYcst aAnYcstN84TFkA9 = n84TFkA9(mY3jR, rfq3aa8C1pvtY, true);
            AAnYcst aAnYcstN84TFkA10 = n84TFkA9(mY3jR, rfq3aa8C1pvtY, false);
            return new LNd998w((aAnYcstN84TFkA9.aXYSYCVY() * 1597) + aAnYcstN84TFkA10.aXYSYCVY(), aAnYcstN84TFkA9.eszJ2B0a() + (aAnYcstN84TFkA10.eszJ2B0a() * 4), rfq3aa8C1pvtY);
        } catch (Bv3FS unused) {
            return null;
        }
    }

    public final RFQ3AA8 c1pvtY(p095d1.MY3jR mY3jR, int i10, boolean z10, int[] iArr) throws Bv3FS {
        int i11;
        boolean zOZ7qYn = mY3jR.oZ7qYn(iArr[0]);
        int i12 = iArr[0] - 1;
        while (i12 >= 0 && zOZ7qYn != mY3jR.oZ7qYn(i12)) {
            i12--;
        }
        int i13 = i12 + 1;
        int i14 = iArr[0] - i13;
        int[] iArrRjljd6i = rjljd6i();
        System.arraycopy(iArrRjljd6i, 0, iArrRjljd6i, 1, iArrRjljd6i.length - 1);
        iArrRjljd6i[0] = i14;
        int iMTWLV = MY3jR.mTWLV(iArrRjljd6i, yxejkub);
        int iUYRSwDm = iArr[1];
        if (z10) {
            int iUYRSwDm2 = (mY3jR.uYRSwDm() - 1) - i13;
            iUYRSwDm = (mY3jR.uYRSwDm() - 1) - iUYRSwDm;
            i11 = iUYRSwDm2;
        } else {
            i11 = i13;
        }
        return new RFQ3AA8(iMTWLV, new int[]{i13, iArr[1]}, i11, iUYRSwDm, i10);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[PHI: r6 r7
  0x0025: PHI (r6v7 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0025: PHI (r7v11 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a A[PHI: r6 r7
  0x002a: PHI (r6v5 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002a: PHI (r7v5 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r6 r7
  0x002d: PHI (r6v4 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r7v4 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x009c  */
    /* JADX WARN: Code duplicated, block: B:69:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00af  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00be  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public final void jAM6dcNA(boolean z10, int i10) throws Bv3FS {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int iZDWsfFRp = p124e1.MY3jR.zDWsfFRp(q1ORKN());
        int iZDWsfFRp2 = p124e1.MY3jR.zDWsfFRp(zPJpxWz());
        boolean z15 = true;
        if (z10) {
            if (iZDWsfFRp > 12) {
                z12 = true;
                z11 = false;
            } else if (iZDWsfFRp < 4) {
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                z12 = false;
            }
            if (iZDWsfFRp2 > 12) {
                z14 = true;
                z13 = false;
            } else if (iZDWsfFRp2 < 4) {
                z13 = true;
                z14 = false;
            } else {
                z13 = false;
                z14 = false;
            }
        } else {
            if (iZDWsfFRp > 11) {
                z12 = true;
                z11 = false;
            } else if (iZDWsfFRp < 5) {
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                z12 = false;
            }
            if (iZDWsfFRp2 > 10) {
                z14 = true;
                z13 = false;
            } else if (iZDWsfFRp2 < 4) {
                z13 = true;
                z14 = false;
            } else {
                z13 = false;
                z14 = false;
            }
        }
        int i11 = (iZDWsfFRp + iZDWsfFRp2) - i10;
        boolean z16 = (iZDWsfFRp & 1) == z10;
        boolean z17 = (iZDWsfFRp2 & 1) == 1;
        if (i11 != 1) {
            if (i11 == -1) {
                if (z16) {
                    if (z17) {
                        throw Bv3FS.getNotFoundInstance();
                    }
                } else {
                    if (!z17) {
                        throw Bv3FS.getNotFoundInstance();
                    }
                    z13 = true;
                }
            } else {
                if (i11 != 0) {
                    throw Bv3FS.getNotFoundInstance();
                }
                if (z16) {
                    if (!z17) {
                        throw Bv3FS.getNotFoundInstance();
                    }
                    if (iZDWsfFRp < iZDWsfFRp2) {
                        z14 = true;
                    } else {
                        z13 = true;
                        z12 = true;
                    }
                } else if (z17) {
                    throw Bv3FS.getNotFoundInstance();
                }
            }
            if (z15) {
                if (!z12) {
                    throw Bv3FS.getNotFoundInstance();
                }
                MY3jR.uYRSwDm(q1ORKN(), uTIfLNK0());
            }
            if (z12) {
                MY3jR.dUI84(q1ORKN(), uTIfLNK0());
            }
            if (z13) {
                if (!z14) {
                    throw Bv3FS.getNotFoundInstance();
                }
                MY3jR.uYRSwDm(zPJpxWz(), uTIfLNK0());
            }
            if (z14) {
                MY3jR.dUI84(zPJpxWz(), qLLw0g());
            }
        }
        if (z16) {
            if (z17) {
                throw Bv3FS.getNotFoundInstance();
            }
            z12 = true;
        } else {
            if (!z17) {
                throw Bv3FS.getNotFoundInstance();
            }
            z14 = true;
        }
        z15 = z11;
        if (z15) {
            if (!z12) {
                throw Bv3FS.getNotFoundInstance();
            }
            MY3jR.uYRSwDm(q1ORKN(), uTIfLNK0());
        }
        if (z12) {
            MY3jR.dUI84(q1ORKN(), uTIfLNK0());
        }
        if (z13) {
            if (!z14) {
                throw Bv3FS.getNotFoundInstance();
            }
            MY3jR.uYRSwDm(zPJpxWz(), uTIfLNK0());
        }
        if (z14) {
            MY3jR.dUI84(zPJpxWz(), qLLw0g());
        }
    }

    public final AAnYcst n84TFkA9(p095d1.MY3jR mY3jR, RFQ3AA8 rfq3aa8, boolean z10) throws Bv3FS {
        int[] iArrOZ7qYn = oZ7qYn();
        for (int i10 = 0; i10 < iArrOZ7qYn.length; i10++) {
            iArrOZ7qYn[i10] = 0;
        }
        if (z10) {
            p432o1.NUIvmoc.osx7Pl0E(mY3jR, rfq3aa8.aXYSYCVY()[0], iArrOZ7qYn);
        } else {
            p432o1.NUIvmoc.ivfTYNl(mY3jR, rfq3aa8.aXYSYCVY()[1] + 1, iArrOZ7qYn);
            int i11 = 0;
            for (int length = iArrOZ7qYn.length - 1; i11 < length; length--) {
                int i12 = iArrOZ7qYn[i11];
                iArrOZ7qYn[i11] = iArrOZ7qYn[length];
                iArrOZ7qYn[length] = i12;
                i11++;
            }
        }
        int i13 = z10 ? 16 : 15;
        float fZDWsfFRp = p124e1.MY3jR.zDWsfFRp(iArrOZ7qYn) / i13;
        int[] iArrQ1ORKN = q1ORKN();
        int[] iArrZPJpxWz = zPJpxWz();
        float[] fArrUTIfLNK0 = uTIfLNK0();
        float[] fArrQLLw0g = qLLw0g();
        for (int i14 = 0; i14 < iArrOZ7qYn.length; i14++) {
            float f10 = iArrOZ7qYn[i14] / fZDWsfFRp;
            int i15 = (int) (0.5f + f10);
            if (i15 <= 0) {
                i15 = 1;
            } else if (i15 > 8) {
                i15 = 8;
            }
            int i16 = i14 / 2;
            if ((i14 & 1) == 0) {
                iArrQ1ORKN[i16] = i15;
                fArrUTIfLNK0[i16] = f10 - i15;
            } else {
                iArrZPJpxWz[i16] = i15;
                fArrQLLw0g[i16] = f10 - i15;
            }
        }
        jAM6dcNA(z10, i13);
        int i17 = 0;
        int i18 = 0;
        for (int length2 = iArrQ1ORKN.length - 1; length2 >= 0; length2--) {
            int i19 = iArrQ1ORKN[length2];
            i17 = (i17 * 9) + i19;
            i18 += i19;
        }
        int i20 = 0;
        int i21 = 0;
        for (int length3 = iArrZPJpxWz.length - 1; length3 >= 0; length3--) {
            int i22 = iArrZPJpxWz[length3];
            i20 = (i20 * 9) + i22;
            i21 += i22;
        }
        int i23 = i17 + (i20 * 3);
        if (!z10) {
            if ((i21 & 1) != 0 || i21 > 10 || i21 < 4) {
                throw Bv3FS.getNotFoundInstance();
            }
            int i24 = (10 - i21) / 2;
            int i25 = uYRSwDm[i24];
            return new AAnYcst((XbU7b.aXYSYCVY(iArrZPJpxWz, 9 - i25, false) * zPJpxWz[i24]) + XbU7b.aXYSYCVY(iArrQ1ORKN, i25, true) + q1ORKN[i24], i23);
        }
        if ((i18 & 1) != 0 || i18 > 12 || i18 < 4) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i26 = (12 - i18) / 2;
        int i27 = uTIfLNK0[i26];
        return new AAnYcst((XbU7b.aXYSYCVY(iArrQ1ORKN, i27, false) * rjljd6i[i26]) + XbU7b.aXYSYCVY(iArrZPJpxWz, 9 - i27, true) + qLLw0g[i26], i23);
    }

    @Override // p432o1.NUIvmoc, com.google.zxing.SFMiYa
    public void reset() {
        this.dUI84.clear();
        this.oZ7qYn.clear();
    }

    public final int[] sMxPLer(p095d1.MY3jR mY3jR, boolean z10) throws Bv3FS {
        int[] iArrRjljd6i = rjljd6i();
        iArrRjljd6i[0] = 0;
        iArrRjljd6i[1] = 0;
        iArrRjljd6i[2] = 0;
        iArrRjljd6i[3] = 0;
        int iUYRSwDm = mY3jR.uYRSwDm();
        int i10 = 0;
        boolean z11 = false;
        while (i10 < iUYRSwDm) {
            z11 = !mY3jR.oZ7qYn(i10);
            if (z10 == z11) {
                break;
            }
            i10++;
        }
        int i11 = 0;
        int i12 = i10;
        while (i10 < iUYRSwDm) {
            if (mY3jR.oZ7qYn(i10) != z11) {
                iArrRjljd6i[i11] = iArrRjljd6i[i11] + 1;
            } else {
                if (i11 != 3) {
                    i11++;
                } else {
                    if (MY3jR.yxejkub(iArrRjljd6i)) {
                        return new int[]{i12, i10};
                    }
                    i12 += iArrRjljd6i[0] + iArrRjljd6i[1];
                    iArrRjljd6i[0] = iArrRjljd6i[2];
                    iArrRjljd6i[1] = iArrRjljd6i[3];
                    iArrRjljd6i[2] = 0;
                    iArrRjljd6i[3] = 0;
                    i11--;
                }
                iArrRjljd6i[i11] = 1;
                z11 = !z11;
            }
            i10++;
        }
        throw Bv3FS.getNotFoundInstance();
    }
}
