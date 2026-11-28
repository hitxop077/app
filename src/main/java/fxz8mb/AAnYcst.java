package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long aXYSYCVY(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i10, 262142);
            int iMin2 = IntCompanionObject.MAX_VALUE;
            int iMin3 = i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i11, 262142);
            int iUYRSwDm = RFQ3AA8.uYRSwDm(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i13 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iUYRSwDm, i13);
            }
            return RFQ3AA8.eszJ2B0a(iMin, iMin3, Math.min(iUYRSwDm, i12), iMin2);
        }

        public final long eLbhX59K(int i10, int i11) {
            if (!(i10 >= 0 && i11 >= 0)) {
                VVpVRy.eszJ2B0a("width(" + i10 + ") and height(" + i11 + ") must be >= 0");
            }
            return RFQ3AA8.zPJpxWz(i10, i10, i11, i11);
        }

        public final long eszJ2B0a(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i12, 262142);
            int iMin2 = IntCompanionObject.MAX_VALUE;
            int iMin3 = i13 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i13, 262142);
            int iUYRSwDm = RFQ3AA8.uYRSwDm(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i11 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iUYRSwDm, i11);
            }
            return RFQ3AA8.eszJ2B0a(Math.min(iUYRSwDm, i10), iMin2, iMin, iMin3);
        }

        public final long ivfTYNl(int i10) {
            if (!(i10 >= 0)) {
                VVpVRy.eszJ2B0a("width(" + i10 + ") must be >= 0");
            }
            return RFQ3AA8.zPJpxWz(i10, i10, 0, IntCompanionObject.MAX_VALUE);
        }

        public final long zDWsfFRp(int i10) {
            if (!(i10 >= 0)) {
                VVpVRy.eszJ2B0a("height(" + i10 + ") must be >= 0");
            }
            return RFQ3AA8.zPJpxWz(0, IntCompanionObject.MAX_VALUE, i10, i10);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ AAnYcst(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final boolean dUI84(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = ((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3);
        return (((int) (j10 >> (i11 + 46))) & ((1 << (18 - i11)) - 1)) != 0;
    }

    public static final long eLbhX59K(long j10, int i10, int i11, int i12, int i13) {
        if (!(i12 >= 0 && i10 >= 0)) {
            VVpVRy.eszJ2B0a("minHeight(" + i12 + ") and minWidth(" + i10 + ") must be >= 0");
        }
        if (!(i11 >= i10)) {
            VVpVRy.eszJ2B0a("maxWidth(" + i11 + ") must be >= minWidth(" + i10 + ')');
        }
        if (!(i13 >= i12)) {
            VVpVRy.eszJ2B0a("maxHeight(" + i13 + ") must be >= minHeight(" + i12 + ')');
        }
        return RFQ3AA8.zPJpxWz(i10, i11, i12, i13);
    }

    public static final /* synthetic */ AAnYcst eszJ2B0a(long j10) {
        return new AAnYcst(j10);
    }

    public static boolean ivfTYNl(long j10, Object obj) {
        return (obj instanceof AAnYcst) && j10 == ((AAnYcst) obj).jAM6dcNA();
    }

    public static final boolean mTWLV(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = ((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3);
        return (((int) (j10 >> 33)) & ((1 << (i11 + 13)) - 1)) - 1 == 0 || (((int) (j10 >> (i11 + 46))) & ((1 << (18 - i11)) - 1)) - 1 == 0;
    }

    public static final boolean oZ7qYn(long j10) {
        int i10 = (int) (3 & j10);
        return (((int) (j10 >> 33)) & ((1 << ((((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3)) + 13)) - 1)) != 0;
    }

    public static final boolean osx7Pl0E(long j10, long j11) {
        return j10 == j11;
    }

    public static final int q1ORKN(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = ((int) (j10 >> 33)) & ((1 << ((((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3)) + 13)) - 1);
        return i11 == 0 ? IntCompanionObject.MAX_VALUE : i11 - 1;
    }

    public static final int qLLw0g(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = ((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3);
        int i12 = ((int) (j10 >> (i11 + 46))) & ((1 << (18 - i11)) - 1);
        return i12 == 0 ? IntCompanionObject.MAX_VALUE : i12 - 1;
    }

    public static String rJCQt16(long j10) {
        int iQ1ORKN = q1ORKN(j10);
        String strValueOf = iQ1ORKN == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iQ1ORKN);
        int iQLLw0g = qLLw0g(j10);
        return "Constraints(minWidth = " + uYRSwDm(j10) + ", maxWidth = " + strValueOf + ", minHeight = " + uTIfLNK0(j10) + ", maxHeight = " + (iQLLw0g != Integer.MAX_VALUE ? String.valueOf(iQLLw0g) : "Infinity") + ')';
    }

    public static final boolean rjljd6i(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = ((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3);
        int i12 = (1 << (18 - i11)) - 1;
        int i13 = ((int) (j10 >> (i11 + 15))) & i12;
        int i14 = ((int) (j10 >> (i11 + 46))) & i12;
        return i13 == (i14 == 0 ? IntCompanionObject.MAX_VALUE : i14 - 1);
    }

    public static final int uTIfLNK0(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = ((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3);
        return ((int) (j10 >> (i11 + 15))) & ((1 << (18 - i11)) - 1);
    }

    public static final int uYRSwDm(long j10) {
        int i10 = (int) (3 & j10);
        return ((int) (j10 >> 2)) & ((1 << ((((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3)) + 13)) - 1);
    }

    public static int yxejkub(long j10) {
        return Long.hashCode(j10);
    }

    public static /* synthetic */ long zDWsfFRp(long j10, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = uYRSwDm(j10);
        }
        int i15 = i10;
        if ((i14 & 2) != 0) {
            i11 = q1ORKN(j10);
        }
        int i16 = i11;
        if ((i14 & 4) != 0) {
            i12 = uTIfLNK0(j10);
        }
        int i17 = i12;
        if ((i14 & 8) != 0) {
            i13 = qLLw0g(j10);
        }
        return eLbhX59K(j10, i15, i16, i17, i13);
    }

    public static final boolean zPJpxWz(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = (1 << ((((i10 & 1) << 1) + (((i10 & 2) >> 1) * 3)) + 13)) - 1;
        int i12 = ((int) (j10 >> 2)) & i11;
        int i13 = ((int) (j10 >> 33)) & i11;
        return i12 == (i13 == 0 ? IntCompanionObject.MAX_VALUE : i13 - 1);
    }

    public boolean equals(Object obj) {
        return ivfTYNl(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return yxejkub(this.eszJ2B0a);
    }

    public final /* synthetic */ long jAM6dcNA() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return rJCQt16(this.eszJ2B0a);
    }

    public static long aXYSYCVY(long j10) {
        return j10;
    }
}
