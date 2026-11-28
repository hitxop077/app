package androidx.collection;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CWlPQz9u {
    public Object[] aXYSYCVY;
    public long[] eLbhX59K;
    public long[] eszJ2B0a;
    public int ivfTYNl;
    public int zDWsfFRp;

    public /* synthetic */ CWlPQz9u(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final int aXYSYCVY(Object obj) {
        int i10 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.zDWsfFRp;
        int i14 = i11 >>> 7;
        while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.eszJ2B0a;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (Intrinsics.areEqual(this.aXYSYCVY[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i10 += 8;
            i14 = i15 + i10;
        }
    }

    public final boolean dUI84() {
        return this.ivfTYNl == 0;
    }

    public final long eLbhX59K(Object obj) {
        int iAXYSYCVY = aXYSYCVY(obj);
        if (iAXYSYCVY >= 0) {
            return this.eLbhX59K[iAXYSYCVY];
        }
        throw new NoSuchElementException("There is no key " + obj + " in the map");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0064 A[LOOP:0: B:14:0x0027->B:26:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[SYNTHETIC] */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CWlPQz9u)) {
            return false;
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
        if (cWlPQz9u.osx7Pl0E() != osx7Pl0E()) {
            return false;
        }
        Object[] objArr = this.aXYSYCVY;
        long[] jArr = this.eLbhX59K;
        long[] jArr2 = this.eszJ2B0a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr2[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            if (jArr[i13] != cWlPQz9u.eLbhX59K(objArr[i13])) {
                                return false;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 != length) {
                            i10++;
                        }
                    }
                } else if (i10 != length) {
                    i10++;
                }
            }
        }
        return true;
    }

    public final boolean eszJ2B0a(Object obj) {
        return aXYSYCVY(obj) >= 0;
    }

    public int hashCode() {
        Object[] objArr = this.aXYSYCVY;
        long[] jArr = this.eLbhX59K;
        long[] jArr2 = this.eszJ2B0a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i10 = 0;
        int iHashCode = 0;
        while (true) {
            long j10 = jArr2[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(jArr[i13]);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return iHashCode;
                }
            }
            if (i10 == length) {
                return iHashCode;
            }
            i10++;
        }
    }

    public final long ivfTYNl(Object obj, long j10) {
        int iAXYSYCVY = aXYSYCVY(obj);
        return iAXYSYCVY >= 0 ? this.eLbhX59K[iAXYSYCVY] : j10;
    }

    public final int osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        int i10;
        int i11;
        if (dUI84()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('{');
        Object[] objArr = this.aXYSYCVY;
        long[] jArr = this.eLbhX59K;
        long[] jArr2 = this.eszJ2B0a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i12 = 0;
            int i13 = 0;
            while (true) {
                long j10 = jArr2[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((255 & j10) < 128) {
                            int i16 = (i12 << 3) + i15;
                            Object obj = objArr[i16];
                            i11 = i12;
                            long j11 = jArr[i16];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append(p497q7.SFMiYa.EQUAL_TO);
                            sb2.append(j11);
                            i13++;
                            if (i13 < this.ivfTYNl) {
                                sb2.append(',');
                                sb2.append(' ');
                            }
                        } else {
                            i11 = i12;
                        }
                        j10 >>= 8;
                        i15++;
                        i12 = i11;
                    }
                    int i17 = i12;
                    if (i14 != 8) {
                        break;
                    }
                    i10 = i17;
                } else {
                    i10 = i12;
                }
                if (i10 == length) {
                    break;
                }
                i12 = i10 + 1;
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "s.append('}').toString()");
        return string;
    }

    public final int zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public CWlPQz9u() {
        this.eszJ2B0a = Kuh1mAB7.eszJ2B0a;
        this.aXYSYCVY = z4fg5.MY3jR.eLbhX59K;
        this.eLbhX59K = JmXmcSi.eszJ2B0a();
    }
}
