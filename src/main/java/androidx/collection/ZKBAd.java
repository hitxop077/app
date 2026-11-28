package androidx.collection;

import kotlin.ULong;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZKBAd extends AXWzg4r {
    public int ivfTYNl;

    public ZKBAd(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            z4fg5.LNd998w.eszJ2B0a("Capacity must be a positive value.");
        }
        qLLw0g(Kuh1mAB7.dUI84(i10));
    }

    public final int dUI84(long j10) {
        int iHashCode = Long.hashCode(j10) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.eLbhX59K;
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
                int iOZ7qYn = oZ7qYn(i11);
                if (this.ivfTYNl == 0 && ((this.eszJ2B0a[iOZ7qYn >> 3] >> ((iOZ7qYn & 7) << 3)) & 255) != 254) {
                    ivfTYNl();
                    iOZ7qYn = oZ7qYn(i11);
                }
                this.zDWsfFRp++;
                int i19 = this.ivfTYNl;
                long[] jArr2 = this.eszJ2B0a;
                int i20 = iOZ7qYn >> 3;
                long j15 = jArr2[i20];
                int i21 = (iOZ7qYn & 7) << 3;
                this.ivfTYNl = i19 - (((j15 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.eLbhX59K;
                long j16 = ((~(255 << i21)) & j15) | (j12 << i21);
                jArr2[i20] = j16;
                jArr2[(((iOZ7qYn - 7) & i22) + (i22 & 7)) >> 3] = j16;
                return iOZ7qYn;
            }
            i15 = i18 + 8;
            i14 = (i14 + i15) & i13;
        }
    }

    public final void ivfTYNl() {
        if (this.eLbhX59K <= 8 || Long.compare(ULong.m603constructorimpl(ULong.m603constructorimpl(this.zDWsfFRp) * 32) ^ Long.MIN_VALUE, ULong.m603constructorimpl(ULong.m603constructorimpl(this.eLbhX59K) * 25) ^ Long.MIN_VALUE) > 0) {
            yxejkub(Kuh1mAB7.ivfTYNl(this.eLbhX59K));
        } else {
            osx7Pl0E();
        }
    }

    public final int oZ7qYn(int i10) {
        int i11 = this.eLbhX59K;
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

    public final void osx7Pl0E() {
        long[] jArr = this.eszJ2B0a;
        int i10 = this.eLbhX59K;
        long[] jArr2 = this.aXYSYCVY;
        Kuh1mAB7.eszJ2B0a(jArr, i10);
        int iAXYSYCVY = -1;
        int i11 = 0;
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
                    int iOZ7qYn = oZ7qYn(i15);
                    int i16 = i15 & i10;
                    if (((iOZ7qYn - i16) & i10) / 8 == ((i11 - i16) & i10) / 8) {
                        jArr[i12] = (((long) (i14 & 127)) << i13) | ((~(255 << i13)) & jArr[i12]);
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i17 = iOZ7qYn >> 3;
                        long j11 = jArr[i17];
                        int i18 = (iOZ7qYn & 7) << 3;
                        if (((j11 >> i18) & 255) == 128) {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            jArr[i12] = (jArr[i12] & (~(255 << i13))) | (128 << i13);
                            jArr2[iOZ7qYn] = jArr2[i11];
                            jArr2[i11] = 0;
                            iAXYSYCVY = i11;
                        } else {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            if (iAXYSYCVY == -1) {
                                iAXYSYCVY = Kuh1mAB7.aXYSYCVY(jArr, i11 + 1, i10);
                            }
                            jArr2[iAXYSYCVY] = jArr2[iOZ7qYn];
                            jArr2[iOZ7qYn] = jArr2[i11];
                            jArr2[i11] = jArr2[iAXYSYCVY];
                            i11--;
                        }
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i11++;
            }
        }
        rjljd6i();
    }

    public final void q1ORKN(long j10) {
        this.aXYSYCVY[dUI84(j10)] = j10;
    }

    public final void qLLw0g(int i10) {
        int iMax = i10 > 0 ? Math.max(7, Kuh1mAB7.osx7Pl0E(i10)) : 0;
        this.eLbhX59K = iMax;
        zPJpxWz(iMax);
        this.aXYSYCVY = new long[iMax];
    }

    public final void rjljd6i() {
        this.ivfTYNl = Kuh1mAB7.eLbhX59K(aXYSYCVY()) - this.zDWsfFRp;
    }

    public final boolean uTIfLNK0(long j10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j10) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.eLbhX59K;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.eszJ2B0a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j11 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j12 = (((long) i11) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i13) & i12;
                if (this.aXYSYCVY[iNumberOfTrailingZeros] == j10) {
                    break loop0;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0;
        if (z10) {
            uYRSwDm(iNumberOfTrailingZeros);
        }
        return z10;
    }

    public final void uYRSwDm(int i10) {
        this.zDWsfFRp--;
        long[] jArr = this.eszJ2B0a;
        int i11 = this.eLbhX59K;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
    }

    public final void yxejkub(int i10) {
        long[] jArr = this.eszJ2B0a;
        long[] jArr2 = this.aXYSYCVY;
        int i11 = this.eLbhX59K;
        qLLw0g(i10);
        long[] jArr3 = this.eszJ2B0a;
        long[] jArr4 = this.aXYSYCVY;
        int i12 = this.eLbhX59K;
        for (int i13 = 0; i13 < i11; i13++) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                long j10 = jArr2[i13];
                int iHashCode = Long.hashCode(j10) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int iOZ7qYn = oZ7qYn(i14 >>> 7);
                long j11 = i14 & 127;
                int i15 = iOZ7qYn >> 3;
                int i16 = (iOZ7qYn & 7) << 3;
                long j12 = (jArr3[i15] & (~(255 << i16))) | (j11 << i16);
                jArr3[i15] = j12;
                jArr3[(((iOZ7qYn - 7) & i12) + (i12 & 7)) >> 3] = j12;
                jArr4[iOZ7qYn] = j10;
            }
        }
    }

    public final void zPJpxWz(int i10) {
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
        rjljd6i();
    }
}
