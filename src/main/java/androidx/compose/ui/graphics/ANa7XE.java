package androidx.compose.ui.graphics;

import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ANa7XE {
    public final long eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = IvVqPzQ.zDWsfFRp(4278190080L);
    public static final long zDWsfFRp = IvVqPzQ.zDWsfFRp(4282664004L);
    public static final long ivfTYNl = IvVqPzQ.zDWsfFRp(4287137928L);
    public static final long osx7Pl0E = IvVqPzQ.zDWsfFRp(4291611852L);
    public static final long dUI84 = IvVqPzQ.zDWsfFRp(4294967295L);
    public static final long oZ7qYn = IvVqPzQ.zDWsfFRp(4294901760L);
    public static final long rjljd6i = IvVqPzQ.zDWsfFRp(4278255360L);
    public static final long zPJpxWz = IvVqPzQ.zDWsfFRp(4278190335L);
    public static final long qLLw0g = IvVqPzQ.zDWsfFRp(4294967040L);
    public static final long q1ORKN = IvVqPzQ.zDWsfFRp(4278255615L);
    public static final long uTIfLNK0 = IvVqPzQ.zDWsfFRp(4294902015L);
    public static final long uYRSwDm = IvVqPzQ.aXYSYCVY(0);
    public static final long yxejkub = IvVqPzQ.eszJ2B0a(0.0f, 0.0f, 0.0f, 0.0f, androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.eImdmIyv());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long aXYSYCVY() {
            return ANa7XE.zPJpxWz;
        }

        public final long dUI84() {
            return ANa7XE.dUI84;
        }

        public final long eLbhX59K() {
            return ANa7XE.ivfTYNl;
        }

        public final long eszJ2B0a() {
            return ANa7XE.eLbhX59K;
        }

        public final long ivfTYNl() {
            return ANa7XE.uYRSwDm;
        }

        public final long oZ7qYn() {
            return ANa7XE.qLLw0g;
        }

        public final long osx7Pl0E() {
            return ANa7XE.yxejkub;
        }

        public final long zDWsfFRp() {
            return ANa7XE.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ ANa7XE(long j10) {
        this.eszJ2B0a = j10;
    }

    public static String bsO5Vo(long j10) {
        return "Color(" + oyaOvpOs(j10) + ", " + rtsRj(j10) + ", " + rJCQt16(j10) + ", " + mTWLV(j10) + ", " + jAM6dcNA(j10).osx7Pl0E() + ')';
    }

    public static final androidx.compose.ui.graphics.colorspace.RFQ3AA8 jAM6dcNA(long j10) {
        androidx.compose.ui.graphics.colorspace.W7Cnq5 w7Cnq5 = androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a;
        return w7Cnq5.q1ORKN()[(int) ULong.m603constructorimpl(j10 & 63)];
    }

    public static final float mTWLV(long j10) {
        float fUlongToDouble;
        float f10;
        if (ULong.m603constructorimpl(63 & j10) == 0) {
            fUlongToDouble = (float) UnsignedKt.ulongToDouble(ULong.m603constructorimpl(ULong.m603constructorimpl(j10 >>> 56) & 255));
            f10 = 255.0f;
        } else {
            fUlongToDouble = (float) UnsignedKt.ulongToDouble(ULong.m603constructorimpl(ULong.m603constructorimpl(j10 >>> 6) & 1023));
            f10 = 1023.0f;
        }
        return fUlongToDouble / f10;
    }

    public static int n84TFkA9(long j10) {
        return ULong.m615hashCodeimpl(j10);
    }

    public static final float oyaOvpOs(long j10) {
        int i10;
        int i11;
        int i12;
        if (ULong.m603constructorimpl(63 & j10) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.m603constructorimpl(ULong.m603constructorimpl(j10 >>> 48) & 255))) / 255.0f;
        }
        short sM603constructorimpl = (short) ULong.m603constructorimpl(ULong.m603constructorimpl(j10 >>> 48) & 65535);
        int i13 = Short.MIN_VALUE & sM603constructorimpl;
        int i14 = ((65535 & sM603constructorimpl) >>> 10) & 31;
        int i15 = sM603constructorimpl & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - PUGL0nwi.eLbhX59K;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final long q1ORKN(long j10, float f10, float f11, float f12, float f13) {
        return IvVqPzQ.eszJ2B0a(f11, f12, f13, f10, jAM6dcNA(j10));
    }

    public static final long qLLw0g(long j10, androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
        return androidx.compose.ui.graphics.colorspace.LNd998w.rjljd6i(jAM6dcNA(j10), rfq3aa8, 0, 2, null).eszJ2B0a(j10);
    }

    public static final float rJCQt16(long j10) {
        int i10;
        int i11;
        int i12;
        if (ULong.m603constructorimpl(63 & j10) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.m603constructorimpl(ULong.m603constructorimpl(j10 >>> 32) & 255))) / 255.0f;
        }
        short sM603constructorimpl = (short) ULong.m603constructorimpl(ULong.m603constructorimpl(j10 >>> 16) & 65535);
        int i13 = Short.MIN_VALUE & sM603constructorimpl;
        int i14 = ((65535 & sM603constructorimpl) >>> 10) & 31;
        int i15 = sM603constructorimpl & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - PUGL0nwi.eLbhX59K;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final /* synthetic */ ANa7XE rjljd6i(long j10) {
        return new ANa7XE(j10);
    }

    public static final float rtsRj(long j10) {
        int i10;
        int i11;
        int i12;
        if (ULong.m603constructorimpl(63 & j10) == 0) {
            return ((float) UnsignedKt.ulongToDouble(ULong.m603constructorimpl(ULong.m603constructorimpl(j10 >>> 40) & 255))) / 255.0f;
        }
        short sM603constructorimpl = (short) ULong.m603constructorimpl(ULong.m603constructorimpl(j10 >>> 32) & 65535);
        int i13 = Short.MIN_VALUE & sM603constructorimpl;
        int i14 = ((65535 & sM603constructorimpl) >>> 10) & 31;
        int i15 = sM603constructorimpl & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - PUGL0nwi.eLbhX59K;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static /* synthetic */ long uTIfLNK0(long j10, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = mTWLV(j10);
        }
        float f14 = f10;
        if ((i10 & 2) != 0) {
            f11 = oyaOvpOs(j10);
        }
        float f15 = f11;
        if ((i10 & 4) != 0) {
            f12 = rtsRj(j10);
        }
        float f16 = f12;
        if ((i10 & 8) != 0) {
            f13 = rJCQt16(j10);
        }
        return q1ORKN(j10, f14, f15, f16, f13);
    }

    public static boolean uYRSwDm(long j10, Object obj) {
        return (obj instanceof ANa7XE) && j10 == ((ANa7XE) obj).sMxPLer();
    }

    public static final boolean yxejkub(long j10, long j11) {
        return ULong.m610equalsimpl0(j10, j11);
    }

    public boolean equals(Object obj) {
        return uYRSwDm(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return n84TFkA9(this.eszJ2B0a);
    }

    public final /* synthetic */ long sMxPLer() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return bsO5Vo(this.eszJ2B0a);
    }

    public static long zPJpxWz(long j10) {
        return j10;
    }
}
