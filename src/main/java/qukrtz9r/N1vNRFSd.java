package qukrtz9r;

import java.util.ArrayList;
import java.util.zip.Inflater;
import t3jmd7k.GMtmhHQ;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static int aXYSYCVY(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    public static ArrayList dUI84(ZKBAd zKBAd) {
        ArrayList arrayList = new ArrayList();
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        while (iIvfTYNl < iOsx7Pl0E) {
            int iUYRSwDm = zKBAd.uYRSwDm() + iIvfTYNl;
            if (iUYRSwDm <= iIvfTYNl || iUYRSwDm > iOsx7Pl0E) {
                return null;
            }
            if (zKBAd.uYRSwDm() == 1835365224) {
                LNd998w.MY3jR mY3jRZDWsfFRp = zDWsfFRp(zKBAd);
                if (mY3jRZDWsfFRp == null) {
                    return null;
                }
                arrayList.add(mY3jRZDWsfFRp);
            }
            zKBAd.fIz14cTt(iUYRSwDm);
            iIvfTYNl = iUYRSwDm;
        }
        return arrayList;
    }

    public static boolean eLbhX59K(ZKBAd zKBAd) {
        zKBAd.sVizei(4);
        int iUYRSwDm = zKBAd.uYRSwDm();
        zKBAd.fIz14cTt(0);
        return iUYRSwDm == 1886547818;
    }

    public static LNd998w eszJ2B0a(byte[] bArr, int i10) {
        ArrayList arrayListOsx7Pl0E;
        ZKBAd zKBAd = new ZKBAd(bArr);
        try {
            arrayListOsx7Pl0E = eLbhX59K(zKBAd) ? osx7Pl0E(zKBAd) : ivfTYNl(zKBAd);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListOsx7Pl0E = null;
        }
        if (arrayListOsx7Pl0E == null) {
            return null;
        }
        int size = arrayListOsx7Pl0E.size();
        if (size == 1) {
            return new LNd998w((LNd998w.MY3jR) arrayListOsx7Pl0E.get(0), i10);
        }
        if (size != 2) {
            return null;
        }
        return new LNd998w((LNd998w.MY3jR) arrayListOsx7Pl0E.get(0), (LNd998w.MY3jR) arrayListOsx7Pl0E.get(1), i10);
    }

    public static ArrayList ivfTYNl(ZKBAd zKBAd) {
        if (zKBAd.jdF33N() != 0) {
            return null;
        }
        zKBAd.sVizei(7);
        int iUYRSwDm = zKBAd.uYRSwDm();
        if (iUYRSwDm == 1684433976) {
            ZKBAd zKBAd2 = new ZKBAd();
            Inflater inflater = new Inflater(true);
            try {
                if (!YcaGN.qCP0O(zKBAd, zKBAd2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                zKBAd = zKBAd2;
            } catch (Throwable th2) {
                inflater.end();
                throw th2;
            }
        } else if (iUYRSwDm != 1918990112) {
            return null;
        }
        return dUI84(zKBAd);
    }

    public static ArrayList osx7Pl0E(ZKBAd zKBAd) {
        int iUYRSwDm;
        zKBAd.sVizei(8);
        int iIvfTYNl = zKBAd.ivfTYNl();
        int iOsx7Pl0E = zKBAd.osx7Pl0E();
        while (iIvfTYNl < iOsx7Pl0E && (iUYRSwDm = zKBAd.uYRSwDm() + iIvfTYNl) > iIvfTYNl && iUYRSwDm <= iOsx7Pl0E) {
            int iUYRSwDm2 = zKBAd.uYRSwDm();
            if (iUYRSwDm2 == 2037673328 || iUYRSwDm2 == 1836279920) {
                zKBAd.aNB31q(iUYRSwDm);
                return ivfTYNl(zKBAd);
            }
            zKBAd.fIz14cTt(iUYRSwDm);
            iIvfTYNl = iUYRSwDm;
        }
        return null;
    }

    public static LNd998w.MY3jR zDWsfFRp(ZKBAd zKBAd) {
        int iUYRSwDm = zKBAd.uYRSwDm();
        LNd998w.MY3jR mY3jR = null;
        if (iUYRSwDm > 10000) {
            return null;
        }
        float[] fArr = new float[iUYRSwDm];
        for (int i10 = 0; i10 < iUYRSwDm; i10++) {
            fArr[i10] = zKBAd.uTIfLNK0();
        }
        int iUYRSwDm2 = zKBAd.uYRSwDm();
        if (iUYRSwDm2 > 32000) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iUYRSwDm) * 2.0d) / dLog);
        GMtmhHQ gMtmhHQ = new GMtmhHQ(zKBAd.zDWsfFRp());
        int i11 = 8;
        gMtmhHQ.mTWLV(zKBAd.ivfTYNl() * 8);
        float[] fArr2 = new float[iUYRSwDm2 * 5];
        int[] iArr = new int[5];
        int i12 = 0;
        int i13 = 0;
        while (i12 < iUYRSwDm2) {
            LNd998w.MY3jR mY3jR2 = mY3jR;
            int i14 = 0;
            while (i14 < 5) {
                int iAXYSYCVY = iArr[i14] + aXYSYCVY(gMtmhHQ.oZ7qYn(iCeil));
                if (iAXYSYCVY >= iUYRSwDm || iAXYSYCVY < 0) {
                    return mY3jR2;
                }
                fArr2[i13] = fArr[iAXYSYCVY];
                iArr[i14] = iAXYSYCVY;
                i14++;
                i13++;
            }
            i12++;
            mY3jR = mY3jR2;
        }
        LNd998w.MY3jR mY3jR3 = mY3jR;
        gMtmhHQ.mTWLV((gMtmhHQ.ivfTYNl() + 7) & (-8));
        int i15 = 32;
        int iOZ7qYn = gMtmhHQ.oZ7qYn(32);
        LNd998w.AAnYcst[] aAnYcstArr = new LNd998w.AAnYcst[iOZ7qYn];
        int i16 = 0;
        while (i16 < iOZ7qYn) {
            int iOZ7qYn2 = gMtmhHQ.oZ7qYn(i11);
            int iOZ7qYn3 = gMtmhHQ.oZ7qYn(i11);
            int iOZ7qYn4 = gMtmhHQ.oZ7qYn(i15);
            if (iOZ7qYn4 > 128000) {
                return mY3jR3;
            }
            int i17 = iOZ7qYn;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iUYRSwDm2) * d10) / dLog);
            float[] fArr3 = new float[iOZ7qYn4 * 3];
            float[] fArr4 = new float[iOZ7qYn4 * 2];
            int i18 = 0;
            int i19 = 0;
            while (i18 < iOZ7qYn4) {
                int iAXYSYCVY2 = i19 + aXYSYCVY(gMtmhHQ.oZ7qYn(iCeil2));
                if (iAXYSYCVY2 < 0 || iAXYSYCVY2 >= iUYRSwDm2) {
                    return mY3jR3;
                }
                int i20 = i18 * 3;
                int i21 = iAXYSYCVY2 * 5;
                fArr3[i20] = fArr2[i21];
                fArr3[i20 + 1] = fArr2[i21 + 1];
                fArr3[i20 + 2] = fArr2[i21 + 2];
                int i22 = i18 * 2;
                fArr4[i22] = fArr2[i21 + 3];
                fArr4[i22 + 1] = fArr2[i21 + 4];
                i18++;
                i19 = iAXYSYCVY2;
            }
            aAnYcstArr[i16] = new LNd998w.AAnYcst(iOZ7qYn2, fArr3, fArr4, iOZ7qYn3);
            i16++;
            iOZ7qYn = i17;
            i15 = 32;
            d10 = 2.0d;
            i11 = 8;
        }
        return new LNd998w.MY3jR(aAnYcstArr);
    }
}
