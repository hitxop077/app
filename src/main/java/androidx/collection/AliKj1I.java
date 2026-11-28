package androidx.collection;

import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I extends U080F {
    public int osx7Pl0E;

    public /* synthetic */ AliKj1I(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    public final Object jAM6dcNA(int i10) {
        this.ivfTYNl--;
        long[] jArr = this.eszJ2B0a;
        int i11 = this.zDWsfFRp;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        Object[] objArr = this.eLbhX59K;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    public final Object mTWLV(int i10, Object obj) {
        int iQLLw0g = qLLw0g(i10);
        Object[] objArr = this.eLbhX59K;
        Object obj2 = objArr[iQLLw0g];
        this.aXYSYCVY[iQLLw0g] = i10;
        objArr[iQLLw0g] = obj;
        return obj2;
    }

    public final void oZ7qYn() {
        if (this.zDWsfFRp <= 8 || Long.compare(ULong.m603constructorimpl(ULong.m603constructorimpl(this.ivfTYNl) * 32) ^ Long.MIN_VALUE, ULong.m603constructorimpl(ULong.m603constructorimpl(this.zDWsfFRp) * 25) ^ Long.MIN_VALUE) > 0) {
            rtsRj(Kuh1mAB7.ivfTYNl(this.zDWsfFRp));
        } else {
            zPJpxWz();
        }
    }

    public final void oyaOvpOs(int i10, Object obj) {
        int iQLLw0g = qLLw0g(i10);
        this.aXYSYCVY[iQLLw0g] = i10;
        this.eLbhX59K[iQLLw0g] = obj;
    }

    public final int q1ORKN(int i10) {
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

    public final int qLLw0g(int i10) {
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.zDWsfFRp;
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
                int iQ1ORKN = q1ORKN(i12);
                if (this.osx7Pl0E == 0 && ((this.eszJ2B0a[iQ1ORKN >> 3] >> ((iQ1ORKN & 7) << 3)) & 255) != 254) {
                    oZ7qYn();
                    iQ1ORKN = q1ORKN(i12);
                }
                this.ivfTYNl++;
                int i23 = this.osx7Pl0E;
                long[] jArr2 = this.eszJ2B0a;
                int i24 = iQ1ORKN >> 3;
                long j14 = jArr2[i24];
                int i25 = (iQ1ORKN & 7) << 3;
                this.osx7Pl0E = i23 - (((j14 >> i25) & 255) == 128 ? i22 : 0);
                int i26 = this.zDWsfFRp;
                long j15 = ((~(255 << i25)) & j14) | (j11 << i25);
                jArr2[i24] = j15;
                jArr2[(((iQ1ORKN - 7) & i26) + (i26 & 7)) >> 3] = j15;
                return iQ1ORKN;
            }
            i16 = i20 + 8;
            i15 = (i15 + i16) & i14;
        }
    }

    public final Object rJCQt16(int i10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.zDWsfFRp;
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
        if (iNumberOfTrailingZeros >= 0) {
            return jAM6dcNA(iNumberOfTrailingZeros);
        }
        return null;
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
        uTIfLNK0();
    }

    public final void rtsRj(int i10) {
        AliKj1I aliKj1I = this;
        long[] jArr = aliKj1I.eszJ2B0a;
        int[] iArr = aliKj1I.aXYSYCVY;
        Object[] objArr = aliKj1I.eLbhX59K;
        int i11 = aliKj1I.zDWsfFRp;
        yxejkub(i10);
        long[] jArr2 = aliKj1I.eszJ2B0a;
        int[] iArr2 = aliKj1I.aXYSYCVY;
        Object[] objArr2 = aliKj1I.eLbhX59K;
        int i12 = aliKj1I.zDWsfFRp;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                int i14 = iArr[i13];
                int iHashCode = Integer.hashCode(i14) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iQ1ORKN = aliKj1I.q1ORKN(i15 >>> 7);
                long j10 = i15 & 127;
                int i16 = iQ1ORKN >> 3;
                int i17 = (iQ1ORKN & 7) << 3;
                long j11 = (jArr2[i16] & (~(255 << i17))) | (j10 << i17);
                jArr2[i16] = j11;
                jArr2[(((iQ1ORKN - 7) & i12) + (i12 & 7)) >> 3] = j11;
                iArr2[iQ1ORKN] = i14;
                objArr2[iQ1ORKN] = objArr[i13];
            }
            i13++;
            aliKj1I = this;
            jArr = jArr;
        }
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
        this.aXYSYCVY = new int[iMax];
        this.eLbhX59K = new Object[iMax];
    }

    public final void zPJpxWz() {
        long[] jArr = this.eszJ2B0a;
        int i10 = this.zDWsfFRp;
        int[] iArr = this.aXYSYCVY;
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
                    int iHashCode = Integer.hashCode(iArr[i11]) * (-862048943);
                    int i14 = iHashCode ^ (iHashCode << 16);
                    int i15 = i14 >>> 7;
                    int iQ1ORKN = q1ORKN(i15);
                    int i16 = i15 & i10;
                    if (((iQ1ORKN - i16) & i10) / 8 == ((i11 - i16) & i10) / 8) {
                        jArr[i12] = (((long) (i14 & 127)) << i13) | ((~(255 << i13)) & jArr[i12]);
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i17 = iQ1ORKN >> 3;
                        long j11 = jArr[i17];
                        int i18 = (iQ1ORKN & 7) << 3;
                        if (((j11 >> i18) & 255) == 128) {
                            jArr[i17] = (j11 & (~(255 << i18))) | (((long) (i14 & 127)) << i18);
                            jArr[i12] = (jArr[i12] & (~(255 << i13))) | (128 << i13);
                            iArr[iQ1ORKN] = iArr[i11];
                            iArr[i11] = 0;
                            objArr[iQ1ORKN] = objArr[i11];
                            objArr[i11] = null;
                            iAXYSYCVY = i11;
                        } else {
                            jArr[i17] = (((long) (i14 & 127)) << i18) | (j11 & (~(255 << i18)));
                            if (iAXYSYCVY == -1) {
                                iAXYSYCVY = Kuh1mAB7.aXYSYCVY(jArr, i11 + 1, i10);
                            }
                            iArr[iAXYSYCVY] = iArr[iQ1ORKN];
                            iArr[iQ1ORKN] = iArr[i11];
                            iArr[i11] = iArr[iAXYSYCVY];
                            objArr[iAXYSYCVY] = objArr[iQ1ORKN];
                            objArr[iQ1ORKN] = objArr[i11];
                            objArr[i11] = objArr[iAXYSYCVY];
                            i11--;
                        }
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i11++;
            }
        }
        uTIfLNK0();
    }

    public AliKj1I(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            z4fg5.LNd998w.eszJ2B0a("Capacity must be a positive value.");
        }
        yxejkub(Kuh1mAB7.dUI84(i10));
    }
}
