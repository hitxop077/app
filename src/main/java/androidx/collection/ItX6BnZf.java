package androidx.collection;

import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf extends Gyx10a {
    public int ivfTYNl;

    public /* synthetic */ ItX6BnZf(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    public final void dUI84() {
        if (this.eLbhX59K <= 8 || Long.compare(ULong.m603constructorimpl(ULong.m603constructorimpl(this.zDWsfFRp) * 32) ^ Long.MIN_VALUE, ULong.m603constructorimpl(ULong.m603constructorimpl(this.eLbhX59K) * 25) ^ Long.MIN_VALUE) > 0) {
            oyaOvpOs(Kuh1mAB7.ivfTYNl(this.eLbhX59K));
        } else {
            rjljd6i();
        }
    }

    public final boolean jAM6dcNA(Gyx10a elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i10 = this.zDWsfFRp;
        mTWLV(elements);
        return i10 != this.zDWsfFRp;
    }

    public final void mTWLV(Gyx10a elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int[] iArr = elements.aXYSYCVY;
        long[] jArr = elements.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        yxejkub(iArr[(i10 << 3) + i12]);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void oZ7qYn() {
        this.zDWsfFRp = 0;
        long[] jArr = this.eszJ2B0a;
        if (jArr != Kuh1mAB7.eszJ2B0a) {
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
            long[] jArr2 = this.eszJ2B0a;
            int i10 = this.eLbhX59K;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        q1ORKN();
    }

    public final boolean osx7Pl0E(int i10) {
        int i11 = this.zDWsfFRp;
        this.aXYSYCVY[zPJpxWz(i10)] = i10;
        return this.zDWsfFRp != i11;
    }

    public final void oyaOvpOs(int i10) {
        long[] jArr = this.eszJ2B0a;
        int[] iArr = this.aXYSYCVY;
        int i11 = this.eLbhX59K;
        uYRSwDm(i10);
        long[] jArr2 = this.eszJ2B0a;
        int[] iArr2 = this.aXYSYCVY;
        int i12 = this.eLbhX59K;
        for (int i13 = 0; i13 < i11; i13++) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                int i14 = iArr[i13];
                int iHashCode = Integer.hashCode(i14) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iQLLw0g = qLLw0g(i15 >>> 7);
                long j10 = i15 & 127;
                int i16 = iQLLw0g >> 3;
                int i17 = (iQLLw0g & 7) << 3;
                long j11 = (jArr2[i16] & (~(255 << i17))) | (j10 << i17);
                jArr2[i16] = j11;
                jArr2[(((iQLLw0g - 7) & i12) + (i12 & 7)) >> 3] = j11;
                iArr2[iQLLw0g] = i14;
            }
        }
    }

    public final void q1ORKN() {
        this.ivfTYNl = Kuh1mAB7.eLbhX59K(aXYSYCVY()) - this.zDWsfFRp;
    }

    public final int qLLw0g(int i10) {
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

    public final boolean rJCQt16(int i10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.eLbhX59K;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.eszJ2B0a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                if (this.aXYSYCVY[iNumberOfTrailingZeros] == i10) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0;
        if (z10) {
            rtsRj(iNumberOfTrailingZeros);
        }
        return z10;
    }

    public final void rjljd6i() {
        long[] jArr = this.eszJ2B0a;
        int i10 = this.eLbhX59K;
        int[] iArr = this.aXYSYCVY;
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
                    int iHashCode = Integer.hashCode(iArr[i11]) * (-862048943);
                    int i14 = iHashCode ^ (iHashCode << 16);
                    int i15 = i14 >>> 7;
                    int iQLLw0g = qLLw0g(i15);
                    int i16 = i15 & i10;
                    if (((iQLLw0g - i16) & i10) / 8 == ((i11 - i16) & i10) / 8) {
                        jArr[i12] = (((long) (i14 & 127)) << i13) | ((~(255 << i13)) & jArr[i12]);
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i17 = iQLLw0g >> 3;
                        long j11 = jArr[i17];
                        int i18 = (iQLLw0g & 7) << 3;
                        if (((j11 >> i18) & 255) == 128) {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            jArr[i12] = (jArr[i12] & (~(255 << i13))) | (128 << i13);
                            iArr[iQLLw0g] = iArr[i11];
                            iArr[i11] = 0;
                            iAXYSYCVY = i11;
                        } else {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            if (iAXYSYCVY == -1) {
                                iAXYSYCVY = Kuh1mAB7.aXYSYCVY(jArr, i11 + 1, i10);
                            }
                            iArr[iAXYSYCVY] = iArr[iQLLw0g];
                            iArr[iQLLw0g] = iArr[i11];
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

    public final void rtsRj(int i10) {
        this.zDWsfFRp--;
        long[] jArr = this.eszJ2B0a;
        int i11 = this.eLbhX59K;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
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
        this.eLbhX59K = iMax;
        uTIfLNK0(iMax);
        this.aXYSYCVY = new int[iMax];
    }

    public final void yxejkub(int i10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.eLbhX59K;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.eszJ2B0a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                if (this.aXYSYCVY[iNumberOfTrailingZeros] == i10) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i15 += 8;
                i14 = (i14 + i15) & i13;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            rtsRj(iNumberOfTrailingZeros);
        }
    }

    public final int zPJpxWz(int i10) {
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.eLbhX59K;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr = this.eszJ2B0a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            int i19 = 1;
            long j10 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j11 = i13;
            int i20 = i16;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L);
            while (j13 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i15) & i14;
                int i21 = i19;
                if (this.aXYSYCVY[iNumberOfTrailingZeros] == i10) {
                    return iNumberOfTrailingZeros;
                }
                j13 &= j13 - 1;
                i19 = i21;
            }
            int i22 = i19;
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iQLLw0g = qLLw0g(i12);
                if (this.ivfTYNl == 0 && ((this.eszJ2B0a[iQLLw0g >> 3] >> ((iQLLw0g & 7) << 3)) & 255) != 254) {
                    dUI84();
                    iQLLw0g = qLLw0g(i12);
                }
                this.zDWsfFRp++;
                int i23 = this.ivfTYNl;
                long[] jArr2 = this.eszJ2B0a;
                int i24 = iQLLw0g >> 3;
                long j14 = jArr2[i24];
                int i25 = (iQLLw0g & 7) << 3;
                this.ivfTYNl = i23 - (((j14 >> i25) & 255) == 128 ? i22 : 0);
                int i26 = this.eLbhX59K;
                long j15 = ((~(255 << i25)) & j14) | (j11 << i25);
                jArr2[i24] = j15;
                jArr2[(((iQLLw0g - 7) & i26) + (i26 & 7)) >> 3] = j15;
                return iQLLw0g;
            }
            i16 = i20 + 8;
            i15 = (i15 + i16) & i14;
        }
    }

    public ItX6BnZf(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            z4fg5.LNd998w.eszJ2B0a("Capacity must be a positive value.");
        }
        uYRSwDm(Kuh1mAB7.dUI84(i10));
    }
}
