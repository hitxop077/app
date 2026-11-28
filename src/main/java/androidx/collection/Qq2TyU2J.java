package androidx.collection;

import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J extends UvR31Td {
    public int osx7Pl0E;

    public /* synthetic */ Qq2TyU2J(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    public final void jAM6dcNA(Object obj, int i10) {
        int iQLLw0g = qLLw0g(obj);
        if (iQLLw0g < 0) {
            iQLLw0g = ~iQLLw0g;
        }
        this.aXYSYCVY[iQLLw0g] = obj;
        this.eLbhX59K[iQLLw0g] = i10;
    }

    public final void mTWLV(int i10) {
        this.ivfTYNl--;
        long[] jArr = this.eszJ2B0a;
        int i11 = this.zDWsfFRp;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.aXYSYCVY[i10] = null;
    }

    public final void oZ7qYn() {
        if (this.zDWsfFRp <= 8 || Long.compare(ULong.m603constructorimpl(ULong.m603constructorimpl(this.ivfTYNl) * 32) ^ Long.MIN_VALUE, ULong.m603constructorimpl(ULong.m603constructorimpl(this.zDWsfFRp) * 25) ^ Long.MIN_VALUE) > 0) {
            rJCQt16(Kuh1mAB7.ivfTYNl(this.zDWsfFRp));
        } else {
            rjljd6i();
        }
    }

    public final void q1ORKN() {
        this.osx7Pl0E = Kuh1mAB7.eLbhX59K(eLbhX59K()) - this.ivfTYNl;
    }

    public final int qLLw0g(Object obj) {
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
                int iZPJpxWz = zPJpxWz(i11);
                if (this.osx7Pl0E == 0 && ((this.eszJ2B0a[iZPJpxWz >> 3] >> ((iZPJpxWz & 7) << 3)) & 255) != 254) {
                    oZ7qYn();
                    iZPJpxWz = zPJpxWz(i11);
                }
                this.ivfTYNl++;
                int i19 = this.osx7Pl0E;
                long[] jArr2 = this.eszJ2B0a;
                int i20 = iZPJpxWz >> 3;
                long j14 = jArr2[i20];
                int i21 = (iZPJpxWz & 7) << 3;
                this.osx7Pl0E = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.zDWsfFRp;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iZPJpxWz - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return ~iZPJpxWz;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
        }
    }

    public final void rJCQt16(int i10) {
        int i11;
        long[] jArr = this.eszJ2B0a;
        Object[] objArr = this.aXYSYCVY;
        int[] iArr = this.eLbhX59K;
        int i12 = this.zDWsfFRp;
        uYRSwDm(i10);
        long[] jArr2 = this.eszJ2B0a;
        Object[] objArr2 = this.aXYSYCVY;
        int[] iArr2 = this.eLbhX59K;
        int i13 = this.zDWsfFRp;
        int i14 = 0;
        while (i14 < i12) {
            if (((jArr[i14 >> 3] >> ((i14 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i14];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iZPJpxWz = zPJpxWz(i15 >>> 7);
                i11 = i14;
                long j10 = i15 & 127;
                int i16 = iZPJpxWz >> 3;
                int i17 = (iZPJpxWz & 7) << 3;
                long j11 = (j10 << i17) | (jArr2[i16] & (~(255 << i17)));
                jArr2[i16] = j11;
                jArr2[(((iZPJpxWz - 7) & i13) + (i13 & 7)) >> 3] = j11;
                objArr2[iZPJpxWz] = obj;
                iArr2[iZPJpxWz] = iArr[i11];
            } else {
                i11 = i14;
            }
            i14 = i11 + 1;
        }
    }

    public final void rjljd6i() {
        long[] jArr = this.eszJ2B0a;
        int i10 = this.zDWsfFRp;
        Object[] objArr = this.aXYSYCVY;
        int[] iArr = this.eLbhX59K;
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
                    int iZPJpxWz = zPJpxWz(i15);
                    int i16 = i15 & i10;
                    if (((iZPJpxWz - i16) & i10) / 8 == ((i11 - i16) & i10) / 8) {
                        jArr[i12] = (((long) (i14 & 127)) << i13) | ((~(255 << i13)) & jArr[i12]);
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i17 = iZPJpxWz >> 3;
                        long j11 = jArr[i17];
                        int i18 = (iZPJpxWz & 7) << 3;
                        if (((j11 >> i18) & 255) == 128) {
                            jArr[i17] = (j11 & (~(255 << i18))) | (((long) (i14 & 127)) << i18);
                            jArr[i12] = (jArr[i12] & (~(255 << i13))) | (128 << i13);
                            objArr[iZPJpxWz] = objArr[i11];
                            objArr[i11] = null;
                            iArr[iZPJpxWz] = iArr[i11];
                            iArr[i11] = 0;
                            iAXYSYCVY = i11;
                        } else {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            if (iAXYSYCVY == -1) {
                                iAXYSYCVY = Kuh1mAB7.aXYSYCVY(jArr, i11 + 1, i10);
                            }
                            objArr[iAXYSYCVY] = objArr[iZPJpxWz];
                            objArr[iZPJpxWz] = objArr[i11];
                            objArr[i11] = objArr[iAXYSYCVY];
                            iArr[iAXYSYCVY] = iArr[iZPJpxWz];
                            iArr[iZPJpxWz] = iArr[i11];
                            iArr[i11] = iArr[iAXYSYCVY];
                            i11--;
                        }
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i11++;
            }
        }
        q1ORKN();
    }

    public final void uTIfLNK0(int i10) {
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
        q1ORKN();
    }

    public final void uYRSwDm(int i10) {
        int iMax = i10 > 0 ? Math.max(7, Kuh1mAB7.osx7Pl0E(i10)) : 0;
        this.zDWsfFRp = iMax;
        uTIfLNK0(iMax);
        this.aXYSYCVY = new Object[iMax];
        this.eLbhX59K = new int[iMax];
    }

    public final int yxejkub(Object obj, int i10, int i11) {
        int iQLLw0g = qLLw0g(obj);
        if (iQLLw0g < 0) {
            iQLLw0g = ~iQLLw0g;
        } else {
            i11 = this.eLbhX59K[iQLLw0g];
        }
        this.aXYSYCVY[iQLLw0g] = obj;
        this.eLbhX59K[iQLLw0g] = i10;
        return i11;
    }

    public final int zPJpxWz(int i10) {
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

    public Qq2TyU2J(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            z4fg5.LNd998w.eszJ2B0a("Capacity must be a positive value.");
        }
        uYRSwDm(Kuh1mAB7.dUI84(i10));
    }
}
