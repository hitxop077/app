package com.google.android.gms.internal.measurement;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class X6H9XP {
    public static volatile int eszJ2B0a = 100;

    public static int aXYSYCVY(int i10, byte[] bArr, int i11, int i12, ND6vh nD6vh, PURLX purlx) {
        RImouE rImouE = (RImouE) nD6vh;
        int iJAM6dcNA = jAM6dcNA(bArr, i11, purlx);
        rImouE.ivfTYNl(purlx.eszJ2B0a);
        while (iJAM6dcNA < i12) {
            int iJAM6dcNA2 = jAM6dcNA(bArr, iJAM6dcNA, purlx);
            if (i10 != purlx.eszJ2B0a) {
                break;
            }
            iJAM6dcNA = jAM6dcNA(bArr, iJAM6dcNA2, purlx);
            rImouE.ivfTYNl(purlx.eszJ2B0a);
        }
        return iJAM6dcNA;
    }

    public static int dUI84(GJMKnq gJMKnq, byte[] bArr, int i10, int i11, int i12, PURLX purlx) {
        Object objZza = gJMKnq.zza();
        int iRjljd6i = rjljd6i(objZza, gJMKnq, bArr, i10, i11, i12, purlx);
        gJMKnq.ivfTYNl(objZza);
        purlx.eLbhX59K = objZza;
        return iRjljd6i;
    }

    public static int eLbhX59K(int i10, byte[] bArr, int i11, int i12, AuAu3wwL auAu3wwL, PURLX purlx) {
        if ((i10 >>> 3) == 0) {
            throw TcB7WRNu.zzc();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iRtsRj = rtsRj(bArr, i11, purlx);
            auAu3wwL.ivfTYNl(i10, Long.valueOf(purlx.aXYSYCVY));
            return iRtsRj;
        }
        if (i13 == 1) {
            auAu3wwL.ivfTYNl(i10, Long.valueOf(oyaOvpOs(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iJAM6dcNA = jAM6dcNA(bArr, i11, purlx);
            int i14 = purlx.eszJ2B0a;
            if (i14 < 0) {
                throw TcB7WRNu.zzf();
            }
            if (i14 > bArr.length - iJAM6dcNA) {
                throw TcB7WRNu.zzi();
            }
            if (i14 == 0) {
                auAu3wwL.ivfTYNl(i10, QYn9P.zza);
            } else {
                auAu3wwL.ivfTYNl(i10, QYn9P.zza(bArr, iJAM6dcNA, i14));
            }
            return iJAM6dcNA + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw TcB7WRNu.zzc();
            }
            auAu3wwL.ivfTYNl(i10, Integer.valueOf(rJCQt16(bArr, i11)));
            return i11 + 4;
        }
        AuAu3wwL auAu3wwLQ1ORKN = AuAu3wwL.q1ORKN();
        int i15 = (i10 & (-8)) | 4;
        int i16 = purlx.ivfTYNl + 1;
        purlx.ivfTYNl = i16;
        uTIfLNK0(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iJAM6dcNA2 = jAM6dcNA(bArr, i11, purlx);
            i17 = purlx.eszJ2B0a;
            if (i17 == i15) {
                i11 = iJAM6dcNA2;
                break;
            }
            i11 = eLbhX59K(i17, bArr, iJAM6dcNA2, i12, auAu3wwLQ1ORKN, purlx);
        }
        purlx.ivfTYNl--;
        if (i11 > i12 || i17 != i15) {
            throw TcB7WRNu.zzg();
        }
        auAu3wwL.ivfTYNl(i10, auAu3wwLQ1ORKN);
        return i11;
    }

    public static double eszJ2B0a(byte[] bArr, int i10) {
        return Double.longBitsToDouble(oyaOvpOs(bArr, i10));
    }

    public static int ivfTYNl(int i10, byte[] bArr, int i11, PURLX purlx) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            purlx.eszJ2B0a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & ByteCompanionObject.MAX_VALUE) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            purlx.eszJ2B0a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & ByteCompanionObject.MAX_VALUE) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            purlx.eszJ2B0a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & ByteCompanionObject.MAX_VALUE) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            purlx.eszJ2B0a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                purlx.eszJ2B0a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int jAM6dcNA(byte[] bArr, int i10, PURLX purlx) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return ivfTYNl(b10, bArr, i11, purlx);
        }
        purlx.eszJ2B0a = b10;
        return i11;
    }

    public static int mTWLV(byte[] bArr, int i10, PURLX purlx) {
        int iJAM6dcNA = jAM6dcNA(bArr, i10, purlx);
        int i11 = purlx.eszJ2B0a;
        if (i11 < 0) {
            throw TcB7WRNu.zzf();
        }
        if (i11 == 0) {
            purlx.eLbhX59K = "";
            return iJAM6dcNA;
        }
        purlx.eLbhX59K = R8q743X.zDWsfFRp(bArr, iJAM6dcNA, i11);
        return iJAM6dcNA + i11;
    }

    public static int oZ7qYn(GJMKnq gJMKnq, byte[] bArr, int i10, int i11, PURLX purlx) {
        Object objZza = gJMKnq.zza();
        int iZPJpxWz = zPJpxWz(objZza, gJMKnq, bArr, i10, i11, purlx);
        gJMKnq.ivfTYNl(objZza);
        purlx.eLbhX59K = objZza;
        return iZPJpxWz;
    }

    public static int osx7Pl0E(GJMKnq gJMKnq, int i10, byte[] bArr, int i11, int i12, ND6vh nD6vh, PURLX purlx) {
        int i13 = (i10 & (-8)) | 4;
        int iDUI84 = dUI84(gJMKnq, bArr, i11, i12, i13, purlx);
        nD6vh.add(purlx.eLbhX59K);
        while (iDUI84 < i12) {
            int iJAM6dcNA = jAM6dcNA(bArr, iDUI84, purlx);
            if (i10 != purlx.eszJ2B0a) {
                break;
            }
            iDUI84 = dUI84(gJMKnq, bArr, iJAM6dcNA, i12, i13, purlx);
            nD6vh.add(purlx.eLbhX59K);
        }
        return iDUI84;
    }

    public static long oyaOvpOs(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public static int q1ORKN(byte[] bArr, int i10, ND6vh nD6vh, PURLX purlx) {
        RImouE rImouE = (RImouE) nD6vh;
        int iJAM6dcNA = jAM6dcNA(bArr, i10, purlx);
        int i11 = purlx.eszJ2B0a + iJAM6dcNA;
        while (iJAM6dcNA < i11) {
            iJAM6dcNA = jAM6dcNA(bArr, iJAM6dcNA, purlx);
            rImouE.ivfTYNl(purlx.eszJ2B0a);
        }
        if (iJAM6dcNA == i11) {
            return iJAM6dcNA;
        }
        throw TcB7WRNu.zzi();
    }

    public static int qLLw0g(byte[] bArr, int i10, PURLX purlx) {
        int iJAM6dcNA = jAM6dcNA(bArr, i10, purlx);
        int i11 = purlx.eszJ2B0a;
        if (i11 < 0) {
            throw TcB7WRNu.zzf();
        }
        if (i11 > bArr.length - iJAM6dcNA) {
            throw TcB7WRNu.zzi();
        }
        if (i11 == 0) {
            purlx.eLbhX59K = QYn9P.zza;
            return iJAM6dcNA;
        }
        purlx.eLbhX59K = QYn9P.zza(bArr, iJAM6dcNA, i11);
        return iJAM6dcNA + i11;
    }

    public static int rJCQt16(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public static int rjljd6i(Object obj, GJMKnq gJMKnq, byte[] bArr, int i10, int i11, int i12, PURLX purlx) {
        int i13 = purlx.ivfTYNl + 1;
        purlx.ivfTYNl = i13;
        uTIfLNK0(i13);
        int iQLLw0g = ((N92vio) gJMKnq).qLLw0g(obj, bArr, i10, i11, i12, purlx);
        purlx.ivfTYNl--;
        purlx.eLbhX59K = obj;
        return iQLLw0g;
    }

    public static int rtsRj(byte[] bArr, int i10, PURLX purlx) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            purlx.aXYSYCVY = j10;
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
        purlx.aXYSYCVY = j11;
        return i12;
    }

    public static void uTIfLNK0(int i10) throws TcB7WRNu {
        if (i10 >= eszJ2B0a) {
            throw TcB7WRNu.zzh();
        }
    }

    public static float uYRSwDm(byte[] bArr, int i10) {
        return Float.intBitsToFloat(rJCQt16(bArr, i10));
    }

    public static int yxejkub(GJMKnq gJMKnq, int i10, byte[] bArr, int i11, int i12, ND6vh nD6vh, PURLX purlx) {
        int iOZ7qYn = oZ7qYn(gJMKnq, bArr, i11, i12, purlx);
        nD6vh.add(purlx.eLbhX59K);
        while (iOZ7qYn < i12) {
            int iJAM6dcNA = jAM6dcNA(bArr, iOZ7qYn, purlx);
            if (i10 != purlx.eszJ2B0a) {
                break;
            }
            iOZ7qYn = oZ7qYn(gJMKnq, bArr, iJAM6dcNA, i12, purlx);
            nD6vh.add(purlx.eLbhX59K);
        }
        return iOZ7qYn;
    }

    public static int zDWsfFRp(int i10, byte[] bArr, int i11, int i12, Object obj, Si68Zh si68Zh, JRn7sZ jRn7sZ, PURLX purlx) {
        purlx.zDWsfFRp.aXYSYCVY(si68Zh, i10 >>> 3);
        return eLbhX59K(i10, bArr, i11, i12, N92vio.z3luKc(obj), purlx);
    }

    public static int zPJpxWz(Object obj, GJMKnq gJMKnq, byte[] bArr, int i10, int i11, PURLX purlx) {
        int iIvfTYNl = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iIvfTYNl = ivfTYNl(i12, bArr, iIvfTYNl, purlx);
            i12 = purlx.eszJ2B0a;
        }
        int i13 = iIvfTYNl;
        if (i12 < 0 || i12 > i11 - i13) {
            throw TcB7WRNu.zzi();
        }
        int i14 = purlx.ivfTYNl + 1;
        purlx.ivfTYNl = i14;
        uTIfLNK0(i14);
        int i15 = i13 + i12;
        gJMKnq.osx7Pl0E(obj, bArr, i13, i15, purlx);
        purlx.ivfTYNl--;
        purlx.eLbhX59K = obj;
        return i15;
    }
}
