package Cb;

import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Jg4Z0Io9 {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final long[] osx7Pl0E = new long[0];
    public final Function2 aXYSYCVY;
    public long eLbhX59K;
    public final Ab.XbU7b eszJ2B0a;
    public final long[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Jg4Z0Io9(Ab.XbU7b descriptor, Function2 readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.eszJ2B0a = descriptor;
        this.aXYSYCVY = readIfAbsent;
        int iIvfTYNl = descriptor.ivfTYNl();
        if (iIvfTYNl <= 64) {
            this.eLbhX59K = iIvfTYNl != 64 ? (-1) << iIvfTYNl : 0L;
            this.zDWsfFRp = osx7Pl0E;
        } else {
            this.eLbhX59K = 0L;
            this.zDWsfFRp = ivfTYNl(iIvfTYNl);
        }
    }

    public final void aXYSYCVY(int i10) {
        int i11 = (i10 >>> 6) - 1;
        long[] jArr = this.zDWsfFRp;
        jArr[i11] = jArr[i11] | (1 << (i10 & 63));
    }

    public final int eLbhX59K() {
        int length = this.zDWsfFRp.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            int i12 = i11 * 64;
            long j10 = this.zDWsfFRp[i10];
            while (j10 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                j10 |= 1 << iNumberOfTrailingZeros;
                int i13 = iNumberOfTrailingZeros + i12;
                if (((Boolean) this.aXYSYCVY.invoke(this.eszJ2B0a, Integer.valueOf(i13))).booleanValue()) {
                    this.zDWsfFRp[i10] = j10;
                    return i13;
                }
            }
            this.zDWsfFRp[i10] = j10;
            i10 = i11;
        }
        return -1;
    }

    public final void eszJ2B0a(int i10) {
        if (i10 < 64) {
            this.eLbhX59K |= 1 << i10;
        } else {
            aXYSYCVY(i10);
        }
    }

    public final long[] ivfTYNl(int i10) {
        long[] jArr = new long[(i10 - 1) >>> 6];
        if ((i10 & 63) != 0) {
            jArr[ArraysKt.getLastIndex(jArr)] = (-1) << i10;
        }
        return jArr;
    }

    public final int zDWsfFRp() {
        int iNumberOfTrailingZeros;
        int iIvfTYNl = this.eszJ2B0a.ivfTYNl();
        do {
            long j10 = this.eLbhX59K;
            if (j10 == -1) {
                if (iIvfTYNl > 64) {
                    return eLbhX59K();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
            this.eLbhX59K |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.aXYSYCVY.invoke(this.eszJ2B0a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
