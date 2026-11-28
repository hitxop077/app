package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Db8eU7XV {
    public static volatile int eszJ2B0a = 100;

    public static int aXYSYCVY(int i10, byte[] bArr, int i11, int i12, XaeRKn xaeRKn, CadWAic cadWAic, NrgHOGN nrgHOGN, B7egvu b7egvu) throws MHwrO {
        HUx1xD hUx1xD = xaeRKn.zzb;
        IY86dI iY86dI = cadWAic.aXYSYCVY.vo5p9AUA;
        Object objValueOf = null;
        if (iY86dI == IY86dI.zzn) {
            zPJpxWz(bArr, i11, b7egvu);
            throw null;
        }
        switch (iY86dI.ordinal()) {
            case 0:
                i11 += 8;
                objValueOf = Double.valueOf(Double.longBitsToDouble(rJCQt16(bArr, i11)));
                break;
            case 1:
                i11 += 4;
                objValueOf = Float.valueOf(Float.intBitsToFloat(eLbhX59K(bArr, i11)));
                break;
            case 2:
            case 3:
                i11 = uTIfLNK0(bArr, i11, b7egvu);
                objValueOf = Long.valueOf(b7egvu.aXYSYCVY);
                break;
            case 4:
            case 12:
                i11 = zPJpxWz(bArr, i11, b7egvu);
                objValueOf = Integer.valueOf(b7egvu.eszJ2B0a);
                break;
            case 5:
            case 15:
                i11 += 8;
                objValueOf = Long.valueOf(rJCQt16(bArr, i11));
                break;
            case 6:
            case 14:
                i11 += 4;
                objValueOf = Integer.valueOf(eLbhX59K(bArr, i11));
                break;
            case 7:
                i11 = uTIfLNK0(bArr, i11, b7egvu);
                objValueOf = Boolean.valueOf(b7egvu.aXYSYCVY != 0);
                break;
            case 8:
                i11 = oZ7qYn(bArr, i11, b7egvu);
                objValueOf = b7egvu.eLbhX59K;
                break;
            case 9:
                int i13 = ((i10 >>> 3) << 3) | 4;
                SUkpKn2 sUkpKn2AXYSYCVY = JyjRhy.eszJ2B0a().aXYSYCVY(cadWAic.eszJ2B0a.getClass());
                Object objIvfTYNl = hUx1xD.ivfTYNl(cadWAic.aXYSYCVY);
                if (objIvfTYNl == null) {
                    objIvfTYNl = sUkpKn2AXYSYCVY.eLbhX59K();
                    hUx1xD.rjljd6i(cadWAic.aXYSYCVY, objIvfTYNl);
                }
                return uYRSwDm(objIvfTYNl, sUkpKn2AXYSYCVY, bArr, i11, i12, i13, b7egvu);
            case 10:
                SUkpKn2 sUkpKn2AXYSYCVY2 = JyjRhy.eszJ2B0a().aXYSYCVY(cadWAic.eszJ2B0a.getClass());
                Object objIvfTYNl2 = hUx1xD.ivfTYNl(cadWAic.aXYSYCVY);
                if (objIvfTYNl2 == null) {
                    objIvfTYNl2 = sUkpKn2AXYSYCVY2.eLbhX59K();
                    hUx1xD.rjljd6i(cadWAic.aXYSYCVY, objIvfTYNl2);
                }
                return yxejkub(objIvfTYNl2, sUkpKn2AXYSYCVY2, bArr, i11, i12, b7egvu);
            case 11:
                i11 = eszJ2B0a(bArr, i11, b7egvu);
                objValueOf = b7egvu.eLbhX59K;
                break;
            case 13:
                throw new IllegalStateException("Shouldn't reach here.");
            case 16:
                i11 = zPJpxWz(bArr, i11, b7egvu);
                objValueOf = Integer.valueOf(ZIAa4n.eszJ2B0a(b7egvu.eszJ2B0a));
                break;
            case 17:
                i11 = uTIfLNK0(bArr, i11, b7egvu);
                objValueOf = Long.valueOf(ZIAa4n.aXYSYCVY(b7egvu.aXYSYCVY));
                break;
        }
        hUx1xD.rjljd6i(cadWAic.aXYSYCVY, objValueOf);
        return i11;
    }

    public static int dUI84(byte[] bArr, int i10, QeEV5ji qeEV5ji, B7egvu b7egvu) throws MHwrO {
        B7jyquGm b7jyquGm = (B7jyquGm) qeEV5ji;
        int iZPJpxWz = zPJpxWz(bArr, i10, b7egvu);
        int i11 = b7egvu.eszJ2B0a + iZPJpxWz;
        while (iZPJpxWz < i11) {
            iZPJpxWz = zPJpxWz(bArr, iZPJpxWz, b7egvu);
            b7jyquGm.ivfTYNl(b7egvu.eszJ2B0a);
        }
        if (iZPJpxWz == i11) {
            return iZPJpxWz;
        }
        throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int eLbhX59K(byte[] bArr, int i10) {
        int i11 = bArr[i10] & UByte.MAX_VALUE;
        int i12 = bArr[i10 + 1] & UByte.MAX_VALUE;
        int i13 = bArr[i10 + 2] & UByte.MAX_VALUE;
        return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static int eszJ2B0a(byte[] bArr, int i10, B7egvu b7egvu) throws MHwrO {
        int iZPJpxWz = zPJpxWz(bArr, i10, b7egvu);
        int i11 = b7egvu.eszJ2B0a;
        if (i11 < 0) {
            throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iZPJpxWz) {
            throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            b7egvu.eLbhX59K = CPitRVD.zzb;
            return iZPJpxWz;
        }
        b7egvu.eLbhX59K = CPitRVD.zzr(bArr, iZPJpxWz, i11);
        return iZPJpxWz + i11;
    }

    public static int ivfTYNl(SUkpKn2 sUkpKn2, byte[] bArr, int i10, int i11, B7egvu b7egvu) throws MHwrO {
        Object objELbhX59K = sUkpKn2.eLbhX59K();
        int iYxejkub = yxejkub(objELbhX59K, sUkpKn2, bArr, i10, i11, b7egvu);
        sUkpKn2.zDWsfFRp(objELbhX59K);
        b7egvu.eLbhX59K = objELbhX59K;
        return iYxejkub;
    }

    public static void jAM6dcNA(int i10) throws MHwrO {
        if (i10 >= eszJ2B0a) {
            throw new MHwrO("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    public static int mTWLV(int i10, byte[] bArr, int i11, int i12, B7egvu b7egvu) throws MHwrO {
        if ((i10 >>> 3) == 0) {
            throw new MHwrO("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return uTIfLNK0(bArr, i11, b7egvu);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return zPJpxWz(bArr, i11, b7egvu) + b7egvu.eszJ2B0a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new MHwrO("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = zPJpxWz(bArr, i11, b7egvu);
            i15 = b7egvu.eszJ2B0a;
            if (i15 == i14) {
                break;
            }
            i11 = mTWLV(i15, bArr, i11, i12, b7egvu);
        }
        if (i11 > i12 || i15 != i14) {
            throw new MHwrO("Failed to parse the message.");
        }
        return i11;
    }

    public static int oZ7qYn(byte[] bArr, int i10, B7egvu b7egvu) throws MHwrO {
        int iZPJpxWz = zPJpxWz(bArr, i10, b7egvu);
        int i11 = b7egvu.eszJ2B0a;
        if (i11 < 0) {
            throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 == 0) {
            b7egvu.eLbhX59K = "";
            return iZPJpxWz;
        }
        b7egvu.eLbhX59K = new String(bArr, iZPJpxWz, i11, S104V.eszJ2B0a);
        return iZPJpxWz + i11;
    }

    public static int osx7Pl0E(SUkpKn2 sUkpKn2, int i10, byte[] bArr, int i11, int i12, QeEV5ji qeEV5ji, B7egvu b7egvu) throws MHwrO {
        int iIvfTYNl = ivfTYNl(sUkpKn2, bArr, i11, i12, b7egvu);
        qeEV5ji.add(b7egvu.eLbhX59K);
        while (iIvfTYNl < i12) {
            int iZPJpxWz = zPJpxWz(bArr, iIvfTYNl, b7egvu);
            if (i10 != b7egvu.eszJ2B0a) {
                break;
            }
            iIvfTYNl = ivfTYNl(sUkpKn2, bArr, iZPJpxWz, i12, b7egvu);
            qeEV5ji.add(b7egvu.eLbhX59K);
        }
        return iIvfTYNl;
    }

    public static int q1ORKN(int i10, byte[] bArr, int i11, int i12, QeEV5ji qeEV5ji, B7egvu b7egvu) {
        B7jyquGm b7jyquGm = (B7jyquGm) qeEV5ji;
        int iZPJpxWz = zPJpxWz(bArr, i11, b7egvu);
        b7jyquGm.ivfTYNl(b7egvu.eszJ2B0a);
        while (iZPJpxWz < i12) {
            int iZPJpxWz2 = zPJpxWz(bArr, iZPJpxWz, b7egvu);
            if (i10 != b7egvu.eszJ2B0a) {
                break;
            }
            iZPJpxWz = zPJpxWz(bArr, iZPJpxWz2, b7egvu);
            b7jyquGm.ivfTYNl(b7egvu.eszJ2B0a);
        }
        return iZPJpxWz;
    }

    public static int qLLw0g(int i10, byte[] bArr, int i11, B7egvu b7egvu) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            b7egvu.eszJ2B0a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & ByteCompanionObject.MAX_VALUE) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            b7egvu.eszJ2B0a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            b7egvu.eszJ2B0a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & ByteCompanionObject.MAX_VALUE) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            b7egvu.eszJ2B0a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                b7egvu.eszJ2B0a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static long rJCQt16(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    public static int rjljd6i(int i10, byte[] bArr, int i11, int i12, IWl30kg iWl30kg, B7egvu b7egvu) throws MHwrO {
        if ((i10 >>> 3) == 0) {
            throw new MHwrO("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iUTIfLNK0 = uTIfLNK0(bArr, i11, b7egvu);
            iWl30kg.zPJpxWz(i10, Long.valueOf(b7egvu.aXYSYCVY));
            return iUTIfLNK0;
        }
        if (i13 == 1) {
            iWl30kg.zPJpxWz(i10, Long.valueOf(rJCQt16(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iZPJpxWz = zPJpxWz(bArr, i11, b7egvu);
            int i14 = b7egvu.eszJ2B0a;
            if (i14 < 0) {
                throw new MHwrO("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iZPJpxWz) {
                throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                iWl30kg.zPJpxWz(i10, CPitRVD.zzb);
            } else {
                iWl30kg.zPJpxWz(i10, CPitRVD.zzr(bArr, iZPJpxWz, i14));
            }
            return iZPJpxWz + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new MHwrO("Protocol message contained an invalid tag (zero).");
            }
            iWl30kg.zPJpxWz(i10, Integer.valueOf(eLbhX59K(bArr, i11)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        IWl30kg iWl30kgOsx7Pl0E = IWl30kg.osx7Pl0E();
        int i16 = b7egvu.ivfTYNl + 1;
        b7egvu.ivfTYNl = i16;
        jAM6dcNA(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iZPJpxWz2 = zPJpxWz(bArr, i11, b7egvu);
            int i18 = b7egvu.eszJ2B0a;
            if (i18 == i15) {
                i17 = i18;
                i11 = iZPJpxWz2;
                break;
            }
            i11 = rjljd6i(i18, bArr, iZPJpxWz2, i12, iWl30kgOsx7Pl0E, b7egvu);
            i17 = i18;
        }
        b7egvu.ivfTYNl--;
        if (i11 > i12 || i17 != i15) {
            throw new MHwrO("Failed to parse the message.");
        }
        iWl30kg.zPJpxWz(i10, iWl30kgOsx7Pl0E);
        return i11;
    }

    public static int uTIfLNK0(byte[] bArr, int i10, B7egvu b7egvu) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            b7egvu.aXYSYCVY = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & ByteCompanionObject.MAX_VALUE)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & ByteCompanionObject.MAX_VALUE)) << i13;
            b10 = b11;
            i12 = i14;
        }
        b7egvu.aXYSYCVY = j11;
        return i12;
    }

    public static int uYRSwDm(Object obj, SUkpKn2 sUkpKn2, byte[] bArr, int i10, int i11, int i12, B7egvu b7egvu) throws MHwrO {
        int i13 = b7egvu.ivfTYNl + 1;
        b7egvu.ivfTYNl = i13;
        jAM6dcNA(i13);
        int iEImdmIyv = ((Ncz6mJ) sUkpKn2).eImdmIyv(obj, bArr, i10, i11, i12, b7egvu);
        b7egvu.ivfTYNl--;
        b7egvu.eLbhX59K = obj;
        return iEImdmIyv;
    }

    public static int yxejkub(Object obj, SUkpKn2 sUkpKn2, byte[] bArr, int i10, int i11, B7egvu b7egvu) throws MHwrO {
        int iQLLw0g = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iQLLw0g = qLLw0g(i12, bArr, iQLLw0g, b7egvu);
            i12 = b7egvu.eszJ2B0a;
        }
        int i13 = iQLLw0g;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new MHwrO("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = b7egvu.ivfTYNl + 1;
        b7egvu.ivfTYNl = i14;
        jAM6dcNA(i14);
        int i15 = i13 + i12;
        sUkpKn2.oZ7qYn(obj, bArr, i13, i15, b7egvu);
        b7egvu.ivfTYNl--;
        b7egvu.eLbhX59K = obj;
        return i15;
    }

    public static int zDWsfFRp(SUkpKn2 sUkpKn2, byte[] bArr, int i10, int i11, int i12, B7egvu b7egvu) throws MHwrO {
        Object objELbhX59K = sUkpKn2.eLbhX59K();
        int iUYRSwDm = uYRSwDm(objELbhX59K, sUkpKn2, bArr, i10, i11, i12, b7egvu);
        sUkpKn2.zDWsfFRp(objELbhX59K);
        b7egvu.eLbhX59K = objELbhX59K;
        return iUYRSwDm;
    }

    public static int zPJpxWz(byte[] bArr, int i10, B7egvu b7egvu) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return qLLw0g(b10, bArr, i11, b7egvu);
        }
        b7egvu.eszJ2B0a = b10;
        return i11;
    }
}
