package com.google.crypto.tink.shaded.protobuf;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long aXYSYCVY;
        public Object eLbhX59K;
        public int eszJ2B0a;
        public final Gyx10a zDWsfFRp;

        public MY3jR(Gyx10a gyx10a) {
            gyx10a.getClass();
            this.zDWsfFRp = gyx10a;
        }
    }

    public static int aXYSYCVY(byte[] bArr, int i10, MY3jR mY3jR) throws PGzD6265 {
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a;
        if (i11 < 0) {
            throw PGzD6265.negativeSize();
        }
        if (i11 > bArr.length - iEgsKh) {
            throw PGzD6265.truncatedMessage();
        }
        if (i11 == 0) {
            mY3jR.eLbhX59K = HicDZW.EMPTY;
            return iEgsKh;
        }
        mY3jR.eLbhX59K = HicDZW.copyFrom(bArr, iEgsKh, i11);
        return iEgsKh + i11;
    }

    public static int bsO5Vo(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        RkdvoZ rkdvoZ = (RkdvoZ) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            iEgsKh = egsKh(bArr, iEgsKh, mY3jR);
            rkdvoZ.lJEvO(JQAVH.aXYSYCVY(mY3jR.eszJ2B0a));
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static int c1pvtY(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        RkdvoZ rkdvoZ = (RkdvoZ) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            iEgsKh = egsKh(bArr, iEgsKh, mY3jR);
            rkdvoZ.lJEvO(mY3jR.eszJ2B0a);
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static int ceTXybVl(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        RkdvoZ rkdvoZ = (RkdvoZ) lNd998w;
        int iEgsKh = egsKh(bArr, i11, mY3jR);
        rkdvoZ.lJEvO(mY3jR.eszJ2B0a);
        while (iEgsKh < i12) {
            int iEgsKh2 = egsKh(bArr, iEgsKh, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iEgsKh = egsKh(bArr, iEgsKh2, mY3jR);
            rkdvoZ.lJEvO(mY3jR.eszJ2B0a);
        }
        return iEgsKh;
    }

    public static int d3penA(long j10, byte[] bArr, int i10, MY3jR mY3jR) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        long j11 = (j10 & 127) | (((long) (b10 & ByteCompanionObject.MAX_VALUE)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j11 |= ((long) (b11 & ByteCompanionObject.MAX_VALUE)) << i12;
            i11 = i13;
            b10 = b11;
        }
        mY3jR.aXYSYCVY = j11;
        return i11;
    }

    public static int dUI84(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public static int eImdmIyv(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        EY5bX eY5bX = (EY5bX) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            iEgsKh = f4bPf(bArr, iEgsKh, mY3jR);
            eY5bX.eLbhX59K(mY3jR.aXYSYCVY);
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static int eLbhX59K(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        int iEgsKh = egsKh(bArr, i11, mY3jR);
        int i13 = mY3jR.eszJ2B0a;
        if (i13 < 0) {
            throw PGzD6265.negativeSize();
        }
        if (i13 > bArr.length - iEgsKh) {
            throw PGzD6265.truncatedMessage();
        }
        if (i13 == 0) {
            lNd998w.add(HicDZW.EMPTY);
        } else {
            lNd998w.add(HicDZW.copyFrom(bArr, iEgsKh, i13));
            iEgsKh += i13;
        }
        while (iEgsKh < i12) {
            int iEgsKh2 = egsKh(bArr, iEgsKh, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iEgsKh = egsKh(bArr, iEgsKh2, mY3jR);
            int i14 = mY3jR.eszJ2B0a;
            if (i14 < 0) {
                throw PGzD6265.negativeSize();
            }
            if (i14 > bArr.length - iEgsKh) {
                throw PGzD6265.truncatedMessage();
            }
            if (i14 == 0) {
                lNd998w.add(HicDZW.EMPTY);
            } else {
                lNd998w.add(HicDZW.copyFrom(bArr, iEgsKh, i14));
                iEgsKh += i14;
            }
        }
        return iEgsKh;
    }

    public static int eTQUrp(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        EY5bX eY5bX = (EY5bX) lNd998w;
        int iF4bPf = f4bPf(bArr, i11, mY3jR);
        eY5bX.eLbhX59K(JQAVH.eLbhX59K(mY3jR.aXYSYCVY));
        while (iF4bPf < i12) {
            int iEgsKh = egsKh(bArr, iF4bPf, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iF4bPf = f4bPf(bArr, iEgsKh, mY3jR);
            eY5bX.eLbhX59K(JQAVH.eLbhX59K(mY3jR.aXYSYCVY));
        }
        return iF4bPf;
    }

    public static int egsKh(byte[] bArr, int i10, MY3jR mY3jR) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return z3luKc(b10, bArr, i11, mY3jR);
        }
        mY3jR.eszJ2B0a = b10;
        return i11;
    }

    public static int eszJ2B0a(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        XbU7b xbU7b = (XbU7b) lNd998w;
        int iF4bPf = f4bPf(bArr, i11, mY3jR);
        xbU7b.eLbhX59K(mY3jR.aXYSYCVY != 0);
        while (iF4bPf < i12) {
            int iEgsKh = egsKh(bArr, iF4bPf, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iF4bPf = f4bPf(bArr, iEgsKh, mY3jR);
            xbU7b.eLbhX59K(mY3jR.aXYSYCVY != 0);
        }
        return iF4bPf;
    }

    public static int f4bPf(byte[] bArr, int i10, MY3jR mY3jR) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 < 0) {
            return d3penA(j10, bArr, i11, mY3jR);
        }
        mY3jR.aXYSYCVY = j10;
        return i11;
    }

    public static int fk0tr(int i10, byte[] bArr, int i11, int i12, ROakya rOakya, MY3jR mY3jR) throws PGzD6265 {
        if (ZIAa4n.eszJ2B0a(i10) == 0) {
            throw PGzD6265.invalidTag();
        }
        int iAXYSYCVY = ZIAa4n.aXYSYCVY(i10);
        if (iAXYSYCVY == 0) {
            int iF4bPf = f4bPf(bArr, i11, mY3jR);
            rOakya.uYRSwDm(i10, Long.valueOf(mY3jR.aXYSYCVY));
            return iF4bPf;
        }
        if (iAXYSYCVY == 1) {
            rOakya.uYRSwDm(i10, Long.valueOf(rjljd6i(bArr, i11)));
            return i11 + 8;
        }
        if (iAXYSYCVY == 2) {
            int iEgsKh = egsKh(bArr, i11, mY3jR);
            int i13 = mY3jR.eszJ2B0a;
            if (i13 < 0) {
                throw PGzD6265.negativeSize();
            }
            if (i13 > bArr.length - iEgsKh) {
                throw PGzD6265.truncatedMessage();
            }
            if (i13 == 0) {
                rOakya.uYRSwDm(i10, HicDZW.EMPTY);
            } else {
                rOakya.uYRSwDm(i10, HicDZW.copyFrom(bArr, iEgsKh, i13));
            }
            return iEgsKh + i13;
        }
        if (iAXYSYCVY != 3) {
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidTag();
            }
            rOakya.uYRSwDm(i10, Integer.valueOf(dUI84(bArr, i11)));
            return i11 + 4;
        }
        ROakya rOakyaQ1ORKN = ROakya.q1ORKN();
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            int iEgsKh2 = egsKh(bArr, i11, mY3jR);
            i15 = mY3jR.eszJ2B0a;
            if (i15 == i14) {
                i11 = iEgsKh2;
                break;
            }
            i11 = fk0tr(i15, bArr, iEgsKh2, i12, rOakyaQ1ORKN, mY3jR);
        }
        if (i11 > i12 || i15 != i14) {
            throw PGzD6265.parseFailure();
        }
        rOakya.uYRSwDm(i10, rOakyaQ1ORKN);
        return i11;
    }

    public static int gA0EO(byte[] bArr, int i10, MY3jR mY3jR) throws PGzD6265 {
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a;
        if (i11 < 0) {
            throw PGzD6265.negativeSize();
        }
        if (i11 == 0) {
            mY3jR.eLbhX59K = "";
            return iEgsKh;
        }
        mY3jR.eLbhX59K = Wg91SLQ.oZ7qYn(bArr, iEgsKh, i11);
        return iEgsKh + i11;
    }

    public static int ivfTYNl(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        SFMiYa sFMiYa = (SFMiYa) lNd998w;
        sFMiYa.eLbhX59K(zDWsfFRp(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iEgsKh = egsKh(bArr, i13, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            sFMiYa.eLbhX59K(zDWsfFRp(bArr, iEgsKh));
            i13 = iEgsKh + 8;
        }
        return i13;
    }

    public static int jAM6dcNA(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        SFMiYa sFMiYa = (SFMiYa) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            sFMiYa.eLbhX59K(zDWsfFRp(bArr, iEgsKh));
            iEgsKh += 8;
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static int jdF33N(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        int iEgsKh = egsKh(bArr, i11, mY3jR);
        int i13 = mY3jR.eszJ2B0a;
        if (i13 < 0) {
            throw PGzD6265.negativeSize();
        }
        if (i13 == 0) {
            lNd998w.add("");
        } else {
            int i14 = iEgsKh + i13;
            if (!Wg91SLQ.oyaOvpOs(bArr, iEgsKh, i14)) {
                throw PGzD6265.invalidUtf8();
            }
            lNd998w.add(new String(bArr, iEgsKh, i13, IMpOqqn.eszJ2B0a));
            iEgsKh = i14;
        }
        while (iEgsKh < i12) {
            int iEgsKh2 = egsKh(bArr, iEgsKh, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iEgsKh = egsKh(bArr, iEgsKh2, mY3jR);
            int i15 = mY3jR.eszJ2B0a;
            if (i15 < 0) {
                throw PGzD6265.negativeSize();
            }
            if (i15 == 0) {
                lNd998w.add("");
            } else {
                int i16 = iEgsKh + i15;
                if (!Wg91SLQ.oyaOvpOs(bArr, iEgsKh, i16)) {
                    throw PGzD6265.invalidUtf8();
                }
                lNd998w.add(new String(bArr, iEgsKh, i15, IMpOqqn.eszJ2B0a));
                iEgsKh = i16;
            }
        }
        return iEgsKh;
    }

    public static int mK94T(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        RkdvoZ rkdvoZ = (RkdvoZ) lNd998w;
        int iEgsKh = egsKh(bArr, i11, mY3jR);
        rkdvoZ.lJEvO(JQAVH.aXYSYCVY(mY3jR.eszJ2B0a));
        while (iEgsKh < i12) {
            int iEgsKh2 = egsKh(bArr, iEgsKh, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iEgsKh = egsKh(bArr, iEgsKh2, mY3jR);
            rkdvoZ.lJEvO(JQAVH.aXYSYCVY(mY3jR.eszJ2B0a));
        }
        return iEgsKh;
    }

    public static int mTWLV(CuakH3s9 cuakH3s9, int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        int iYxejkub = yxejkub(cuakH3s9, bArr, i11, i12, mY3jR);
        lNd998w.add(mY3jR.eLbhX59K);
        while (iYxejkub < i12) {
            int iEgsKh = egsKh(bArr, iYxejkub, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iYxejkub = yxejkub(cuakH3s9, bArr, iEgsKh, i12, mY3jR);
            lNd998w.add(mY3jR.eLbhX59K);
        }
        return iYxejkub;
    }

    public static int myMyVU(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        EY5bX eY5bX = (EY5bX) lNd998w;
        int iF4bPf = f4bPf(bArr, i11, mY3jR);
        eY5bX.eLbhX59K(mY3jR.aXYSYCVY);
        while (iF4bPf < i12) {
            int iEgsKh = egsKh(bArr, iF4bPf, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iF4bPf = f4bPf(bArr, iEgsKh, mY3jR);
            eY5bX.eLbhX59K(mY3jR.aXYSYCVY);
        }
        return iF4bPf;
    }

    public static int n84TFkA9(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        XR9Xco xR9Xco = (XR9Xco) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            xR9Xco.eLbhX59K(qLLw0g(bArr, iEgsKh));
            iEgsKh += 4;
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static int nyeBEo(byte[] bArr, int i10, MY3jR mY3jR) throws PGzD6265 {
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a;
        if (i11 < 0) {
            throw PGzD6265.negativeSize();
        }
        if (i11 == 0) {
            mY3jR.eLbhX59K = "";
            return iEgsKh;
        }
        mY3jR.eLbhX59K = new String(bArr, iEgsKh, i11, IMpOqqn.eszJ2B0a);
        return iEgsKh + i11;
    }

    public static int oZ7qYn(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        RkdvoZ rkdvoZ = (RkdvoZ) lNd998w;
        rkdvoZ.lJEvO(dUI84(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iEgsKh = egsKh(bArr, i13, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            rkdvoZ.lJEvO(dUI84(bArr, iEgsKh));
            i13 = iEgsKh + 4;
        }
        return i13;
    }

    public static int osx7Pl0E(int i10, byte[] bArr, int i11, int i12, Object obj, QLaNltKD qLaNltKD, VaiTyLF vaiTyLF, MY3jR mY3jR) {
        mY3jR.zDWsfFRp.eszJ2B0a(qLaNltKD, i10 >>> 3);
        return fk0tr(i10, bArr, i11, i12, BgOcqi.bsO5Vo(obj), mY3jR);
    }

    public static int oyaOvpOs(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        EY5bX eY5bX = (EY5bX) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            eY5bX.eLbhX59K(rjljd6i(bArr, iEgsKh));
            iEgsKh += 8;
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static int q1ORKN(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        XR9Xco xR9Xco = (XR9Xco) lNd998w;
        xR9Xco.eLbhX59K(qLLw0g(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int iEgsKh = egsKh(bArr, i13, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            xR9Xco.eLbhX59K(qLLw0g(bArr, iEgsKh));
            i13 = iEgsKh + 4;
        }
        return i13;
    }

    public static float qLLw0g(byte[] bArr, int i10) {
        return Float.intBitsToFloat(dUI84(bArr, i10));
    }

    public static int rJCQt16(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        XbU7b xbU7b = (XbU7b) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            iEgsKh = f4bPf(bArr, iEgsKh, mY3jR);
            xbU7b.eLbhX59K(mY3jR.aXYSYCVY != 0);
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static long rjljd6i(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public static int rtsRj(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        RkdvoZ rkdvoZ = (RkdvoZ) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            rkdvoZ.lJEvO(dUI84(bArr, iEgsKh));
            iEgsKh += 4;
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static int sMxPLer(byte[] bArr, int i10, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        EY5bX eY5bX = (EY5bX) lNd998w;
        int iEgsKh = egsKh(bArr, i10, mY3jR);
        int i11 = mY3jR.eszJ2B0a + iEgsKh;
        while (iEgsKh < i11) {
            iEgsKh = f4bPf(bArr, iEgsKh, mY3jR);
            eY5bX.eLbhX59K(JQAVH.eLbhX59K(mY3jR.aXYSYCVY));
        }
        if (iEgsKh == i11) {
            return iEgsKh;
        }
        throw PGzD6265.truncatedMessage();
    }

    public static int uTIfLNK0(CuakH3s9 cuakH3s9, byte[] bArr, int i10, int i11, int i12, MY3jR mY3jR) {
        BgOcqi bgOcqi = (BgOcqi) cuakH3s9;
        Object objDUI84 = bgOcqi.dUI84();
        int iHtsFy = bgOcqi.htsFy(objDUI84, bArr, i10, i11, i12, mY3jR);
        bgOcqi.ivfTYNl(objDUI84);
        mY3jR.eLbhX59K = objDUI84;
        return iHtsFy;
    }

    public static int uYRSwDm(CuakH3s9 cuakH3s9, int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        int i13 = (i10 & (-8)) | 4;
        int iUTIfLNK0 = uTIfLNK0(cuakH3s9, bArr, i11, i12, i13, mY3jR);
        lNd998w.add(mY3jR.eLbhX59K);
        while (iUTIfLNK0 < i12) {
            int iEgsKh = egsKh(bArr, iUTIfLNK0, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iUTIfLNK0 = uTIfLNK0(cuakH3s9, bArr, iEgsKh, i12, i13, mY3jR);
            lNd998w.add(mY3jR.eLbhX59K);
        }
        return iUTIfLNK0;
    }

    public static int wtGiK9b(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) throws PGzD6265 {
        int iEgsKh = egsKh(bArr, i11, mY3jR);
        int i13 = mY3jR.eszJ2B0a;
        if (i13 < 0) {
            throw PGzD6265.negativeSize();
        }
        if (i13 == 0) {
            lNd998w.add("");
        } else {
            lNd998w.add(new String(bArr, iEgsKh, i13, IMpOqqn.eszJ2B0a));
            iEgsKh += i13;
        }
        while (iEgsKh < i12) {
            int iEgsKh2 = egsKh(bArr, iEgsKh, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            iEgsKh = egsKh(bArr, iEgsKh2, mY3jR);
            int i14 = mY3jR.eszJ2B0a;
            if (i14 < 0) {
                throw PGzD6265.negativeSize();
            }
            if (i14 == 0) {
                lNd998w.add("");
            } else {
                lNd998w.add(new String(bArr, iEgsKh, i14, IMpOqqn.eszJ2B0a));
                iEgsKh += i14;
            }
        }
        return iEgsKh;
    }

    public static int yxejkub(CuakH3s9 cuakH3s9, byte[] bArr, int i10, int i11, MY3jR mY3jR) throws PGzD6265 {
        int iZ3luKc = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iZ3luKc = z3luKc(i12, bArr, iZ3luKc, mY3jR);
            i12 = mY3jR.eszJ2B0a;
        }
        int i13 = iZ3luKc;
        if (i12 < 0 || i12 > i11 - i13) {
            throw PGzD6265.truncatedMessage();
        }
        Object objDUI84 = cuakH3s9.dUI84();
        int i14 = i13 + i12;
        cuakH3s9.oZ7qYn(objDUI84, bArr, i13, i14, mY3jR);
        cuakH3s9.ivfTYNl(objDUI84);
        mY3jR.eLbhX59K = objDUI84;
        return i14;
    }

    public static int z3luKc(int i10, byte[] bArr, int i11, MY3jR mY3jR) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            mY3jR.eszJ2B0a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & ByteCompanionObject.MAX_VALUE) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            mY3jR.eszJ2B0a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            mY3jR.eszJ2B0a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & ByteCompanionObject.MAX_VALUE) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            mY3jR.eszJ2B0a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                mY3jR.eszJ2B0a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static double zDWsfFRp(byte[] bArr, int i10) {
        return Double.longBitsToDouble(rjljd6i(bArr, i10));
    }

    public static int zPJpxWz(int i10, byte[] bArr, int i11, int i12, IMpOqqn.LNd998w lNd998w, MY3jR mY3jR) {
        EY5bX eY5bX = (EY5bX) lNd998w;
        eY5bX.eLbhX59K(rjljd6i(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int iEgsKh = egsKh(bArr, i13, mY3jR);
            if (i10 != mY3jR.eszJ2B0a) {
                break;
            }
            eY5bX.eLbhX59K(rjljd6i(bArr, iEgsKh));
            i13 = iEgsKh + 8;
        }
        return i13;
    }
}
