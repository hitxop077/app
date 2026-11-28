package androidx.collection;

import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class I1KGSb0S extends FsJiNjAN {
    public int osx7Pl0E;

    public /* synthetic */ I1KGSb0S(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    public final void jAM6dcNA(int i10) {
        int i11;
        long[] jArr = this.eszJ2B0a;
        Object[] objArr = this.aXYSYCVY;
        Object[] objArr2 = this.eLbhX59K;
        int i12 = this.zDWsfFRp;
        yxejkub(i10);
        long[] jArr2 = this.eszJ2B0a;
        Object[] objArr3 = this.aXYSYCVY;
        Object[] objArr4 = this.eLbhX59K;
        int i13 = this.zDWsfFRp;
        int i14 = 0;
        while (i14 < i12) {
            if (((jArr[i14 >> 3] >> ((i14 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i14];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iQLLw0g = qLLw0g(i15 >>> 7);
                i11 = i14;
                long j10 = i15 & 127;
                int i16 = iQLLw0g >> 3;
                int i17 = (iQLLw0g & 7) << 3;
                long j11 = (j10 << i17) | (jArr2[i16] & (~(255 << i17)));
                jArr2[i16] = j11;
                jArr2[(((iQLLw0g - 7) & i13) + (i13 & 7)) >> 3] = j11;
                objArr3[iQLLw0g] = obj;
                objArr4[iQLLw0g] = objArr2[i11];
            } else {
                i11 = i14;
            }
            i14 = i11 + 1;
        }
    }

    public final Object mTWLV(Object obj) {
        int iNumberOfTrailingZeros;
        int i10 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.zDWsfFRp;
        int i14 = i11 >>> 7;
        loop0: while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.eszJ2B0a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (Intrinsics.areEqual(this.aXYSYCVY[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i10 += 8;
            i14 = i15 + i10;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return rJCQt16(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final void oZ7qYn() {
        if (this.zDWsfFRp <= 8 || Long.compare(ULong.m603constructorimpl(ULong.m603constructorimpl(this.ivfTYNl) * 32) ^ Long.MIN_VALUE, ULong.m603constructorimpl(ULong.m603constructorimpl(this.zDWsfFRp) * 25) ^ Long.MIN_VALUE) > 0) {
            jAM6dcNA(Kuh1mAB7.ivfTYNl(this.zDWsfFRp));
        } else {
            zPJpxWz();
        }
    }

    public final int q1ORKN(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.zDWsfFRp;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.eszJ2B0a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = i12;
            int i18 = i12;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j13) >> 3)) & i13;
                if (Intrinsics.areEqual(this.aXYSYCVY[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iQLLw0g = qLLw0g(i11);
                if (this.osx7Pl0E == 0 && ((this.eszJ2B0a[iQLLw0g >> 3] >> ((iQLLw0g & 7) << 3)) & 255) != 254) {
                    oZ7qYn();
                    iQLLw0g = qLLw0g(i11);
                }
                this.ivfTYNl++;
                int i19 = this.osx7Pl0E;
                long[] jArr2 = this.eszJ2B0a;
                int i20 = iQLLw0g >> 3;
                long j14 = jArr2[i20];
                int i21 = (iQLLw0g & 7) << 3;
                this.osx7Pl0E = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.zDWsfFRp;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iQLLw0g - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return ~iQLLw0g;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
        }
    }

    public final int qLLw0g(int i10) {
        int i11 = this.zDWsfFRp;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.eszJ2B0a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    public final Object rJCQt16(int i10) {
        this.ivfTYNl--;
        long[] jArr = this.eszJ2B0a;
        int i11 = this.zDWsfFRp;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.aXYSYCVY[i10] = null;
        Object[] objArr = this.eLbhX59K;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    public final void rjljd6i() {
        this.ivfTYNl = 0;
        long[] jArr = this.eszJ2B0a;
        if (jArr != Kuh1mAB7.eszJ2B0a) {
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
            long[] jArr2 = this.eszJ2B0a;
            int i10 = this.zDWsfFRp;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        ArraysKt.fill(this.eLbhX59K, (Object) null, 0, this.zDWsfFRp);
        ArraysKt.fill(this.aXYSYCVY, (Object) null, 0, this.zDWsfFRp);
        uTIfLNK0();
    }

    public final void rtsRj(Object obj, Object obj2) {
        int iQ1ORKN = q1ORKN(obj);
        if (iQ1ORKN < 0) {
            iQ1ORKN = ~iQ1ORKN;
        }
        this.aXYSYCVY[iQ1ORKN] = obj;
        this.eLbhX59K[iQ1ORKN] = obj2;
    }

    public final void uTIfLNK0() {
        this.osx7Pl0E = Kuh1mAB7.eLbhX59K(zDWsfFRp()) - this.ivfTYNl;
    }

    public final void uYRSwDm(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = Kuh1mAB7.eszJ2B0a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.eszJ2B0a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        uTIfLNK0();
    }

    public final void yxejkub(int i10) {
        int iMax = i10 > 0 ? Math.max(7, Kuh1mAB7.osx7Pl0E(i10)) : 0;
        this.zDWsfFRp = iMax;
        uYRSwDm(iMax);
        this.aXYSYCVY = new Object[iMax];
        this.eLbhX59K = new Object[iMax];
    }

    public final void zPJpxWz() {
        long[] jArr = this.eszJ2B0a;
        int i10 = this.zDWsfFRp;
        Object[] objArr = this.aXYSYCVY;
        Object[] objArr2 = this.eLbhX59K;
        Kuh1mAB7.eszJ2B0a(jArr, i10);
        int i11 = 0;
        int iAXYSYCVY = -1;
        while (i11 != i10) {
            int i12 = i11 >> 3;
            int i13 = (i11 & 7) << 3;
            long j10 = (jArr[i12] >> i13) & 255;
            if (j10 == 128) {
                iAXYSYCVY = i11;
                i11++;
            } else {
                if (j10 == 254) {
                    Object obj = objArr[i11];
                    int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                    int i14 = iHashCode ^ (iHashCode << 16);
                    int i15 = i14 >>> 7;
                    int iQLLw0g = qLLw0g(i15);
                    int i16 = i15 & i10;
                    if (((iQLLw0g - i16) & i10) / 8 == ((i11 - i16) & i10) / 8) {
                        jArr[i12] = (((long) (i14 & 127)) << i13) | ((~(255 << i13)) & jArr[i12]);
                        jArr[ArraysKt.getLastIndex(jArr)] = jArr[0];
                    } else {
                        int i17 = iQLLw0g >> 3;
                        long j11 = jArr[i17];
                        int i18 = (iQLLw0g & 7) << 3;
                        if (((j11 >> i18) & 255) == 128) {
                            jArr[i17] = (j11 & (~(255 << i18))) | (((long) (i14 & 127)) << i18);
                            jArr[i12] = (jArr[i12] & (~(255 << i13))) | (128 << i13);
                            objArr[iQLLw0g] = objArr[i11];
                            objArr[i11] = null;
                            objArr2[iQLLw0g] = objArr2[i11];
                            objArr2[i11] = null;
                            iAXYSYCVY = i11;
                        } else {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            if (iAXYSYCVY == -1) {
                                iAXYSYCVY = Kuh1mAB7.aXYSYCVY(jArr, i11 + 1, i10);
                            }
                            objArr[iAXYSYCVY] = objArr[iQLLw0g];
                            objArr[iQLLw0g] = objArr[i11];
                            objArr[i11] = objArr[iAXYSYCVY];
                            objArr2[iAXYSYCVY] = objArr2[iQLLw0g];
                            objArr2[iQLLw0g] = objArr2[i11];
                            objArr2[i11] = objArr2[iAXYSYCVY];
                            i11--;
                        }
                        jArr[ArraysKt.getLastIndex(jArr)] = jArr[0];
                    }
                }
                i11++;
            }
        }
        uTIfLNK0();
    }

    public I1KGSb0S(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            z4fg5.LNd998w.eszJ2B0a("Capacity must be a positive value.");
        }
        yxejkub(Kuh1mAB7.dUI84(i10));
    }
}
