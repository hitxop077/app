package androidx.collection;

import kotlin.ULong;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ extends O5Z56VT6 {
    public int osx7Pl0E;

    public GMtmhHQ(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            z4fg5.LNd998w.eszJ2B0a("Capacity must be a positive value.");
        }
        uTIfLNK0(Kuh1mAB7.dUI84(i10));
    }

    public final void dUI84() {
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
        qLLw0g();
    }

    public final void oZ7qYn() {
        long[] jArr = this.eszJ2B0a;
        int i10 = this.zDWsfFRp;
        long[] jArr2 = this.aXYSYCVY;
        Object[] objArr = this.eLbhX59K;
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
                    int iHashCode = Long.hashCode(jArr2[i11]) * (-862048943);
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
                            jArr2[iZPJpxWz] = jArr2[i11];
                            jArr2[i11] = 0;
                            objArr[iZPJpxWz] = objArr[i11];
                            objArr[i11] = null;
                            iAXYSYCVY = i11;
                        } else {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            if (iAXYSYCVY == -1) {
                                iAXYSYCVY = Kuh1mAB7.aXYSYCVY(jArr, i11 + 1, i10);
                            }
                            jArr2[iAXYSYCVY] = jArr2[iZPJpxWz];
                            jArr2[iZPJpxWz] = jArr2[i11];
                            jArr2[i11] = jArr2[iAXYSYCVY];
                            objArr[iAXYSYCVY] = objArr[iZPJpxWz];
                            objArr[iZPJpxWz] = objArr[i11];
                            objArr[i11] = objArr[iAXYSYCVY];
                            i11--;
                        }
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i11++;
            }
        }
        qLLw0g();
    }

    public final void osx7Pl0E() {
        if (this.zDWsfFRp <= 8 || Long.compare(ULong.m603constructorimpl(ULong.m603constructorimpl(this.ivfTYNl) * 32) ^ Long.MIN_VALUE, ULong.m603constructorimpl(ULong.m603constructorimpl(this.zDWsfFRp) * 25) ^ Long.MIN_VALUE) > 0) {
            uYRSwDm(Kuh1mAB7.ivfTYNl(this.zDWsfFRp));
        } else {
            oZ7qYn();
        }
    }

    public final void q1ORKN(int i10) {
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
        qLLw0g();
    }

    public final void qLLw0g() {
        this.osx7Pl0E = Kuh1mAB7.eLbhX59K(eLbhX59K()) - this.ivfTYNl;
    }

    public final int rjljd6i(long j10) {
        int iHashCode = Long.hashCode(j10) * (-862048943);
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
            long j11 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j12 = i12;
            int i18 = i15;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j14) >> 3) + i14) & i13;
                if (this.aXYSYCVY[iNumberOfTrailingZeros] == j10) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int iZPJpxWz = zPJpxWz(i11);
                if (this.osx7Pl0E == 0 && ((this.eszJ2B0a[iZPJpxWz >> 3] >> ((iZPJpxWz & 7) << 3)) & 255) != 254) {
                    osx7Pl0E();
                    iZPJpxWz = zPJpxWz(i11);
                }
                this.ivfTYNl++;
                int i19 = this.osx7Pl0E;
                long[] jArr2 = this.eszJ2B0a;
                int i20 = iZPJpxWz >> 3;
                long j15 = jArr2[i20];
                int i21 = (iZPJpxWz & 7) << 3;
                this.osx7Pl0E = i19 - (((j15 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.zDWsfFRp;
                long j16 = ((~(255 << i21)) & j15) | (j12 << i21);
                jArr2[i20] = j16;
                jArr2[(((iZPJpxWz - 7) & i22) + (i22 & 7)) >> 3] = j16;
                return iZPJpxWz;
            }
            i15 = i18 + 8;
            i14 = (i14 + i15) & i13;
        }
    }

    public final void uTIfLNK0(int i10) {
        int iMax = i10 > 0 ? Math.max(7, Kuh1mAB7.osx7Pl0E(i10)) : 0;
        this.zDWsfFRp = iMax;
        q1ORKN(iMax);
        this.aXYSYCVY = new long[iMax];
        this.eLbhX59K = new Object[iMax];
    }

    public final void uYRSwDm(int i10) {
        GMtmhHQ gMtmhHQ = this;
        long[] jArr = gMtmhHQ.eszJ2B0a;
        long[] jArr2 = gMtmhHQ.aXYSYCVY;
        Object[] objArr = gMtmhHQ.eLbhX59K;
        int i11 = gMtmhHQ.zDWsfFRp;
        uTIfLNK0(i10);
        long[] jArr3 = gMtmhHQ.eszJ2B0a;
        long[] jArr4 = gMtmhHQ.aXYSYCVY;
        Object[] objArr2 = gMtmhHQ.eLbhX59K;
        int i12 = gMtmhHQ.zDWsfFRp;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                long j10 = jArr2[i13];
                int iHashCode = Long.hashCode(j10) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int iZPJpxWz = gMtmhHQ.zPJpxWz(i14 >>> 7);
                long j11 = i14 & 127;
                int i15 = iZPJpxWz >> 3;
                int i16 = (iZPJpxWz & 7) << 3;
                long j12 = (jArr3[i15] & (~(255 << i16))) | (j11 << i16);
                jArr3[i15] = j12;
                jArr3[(((iZPJpxWz - 7) & i12) + (i12 & 7)) >> 3] = j12;
                jArr4[iZPJpxWz] = j10;
                objArr2[iZPJpxWz] = objArr[i13];
            }
            i13++;
            gMtmhHQ = this;
            jArr = jArr;
        }
    }

    public final void yxejkub(long j10, Object obj) {
        int iRjljd6i = rjljd6i(j10);
        this.aXYSYCVY[iRjljd6i] = j10;
        this.eLbhX59K[iRjljd6i] = obj;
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
}
