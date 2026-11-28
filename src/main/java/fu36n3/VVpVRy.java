package fu36n3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = zDWsfFRp(0);
    public static final long zDWsfFRp = zDWsfFRp(9205357640488583168L);
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long aXYSYCVY() {
            return VVpVRy.eLbhX59K;
        }

        public final long eszJ2B0a() {
            return VVpVRy.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ VVpVRy(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final float dUI84(long j10) {
        if (j10 == 9205357640488583168L) {
            LNd998w.eszJ2B0a("Size is unspecified");
        }
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final /* synthetic */ VVpVRy eLbhX59K(long j10) {
        return new VVpVRy(j10);
    }

    public static boolean ivfTYNl(long j10, Object obj) {
        return (obj instanceof VVpVRy) && j10 == ((VVpVRy) obj).uTIfLNK0();
    }

    public static final float oZ7qYn(long j10) {
        if (j10 == 9205357640488583168L) {
            LNd998w.eszJ2B0a("Size is unspecified");
        }
        return Math.min(Float.intBitsToFloat((int) ((j10 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j10 & 2147483647L)));
    }

    public static final boolean osx7Pl0E(long j10, long j11) {
        return j10 == j11;
    }

    public static String q1ORKN(long j10) {
        if (j10 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + RFQ3AA8.eszJ2B0a(rjljd6i(j10), 1) + ", " + RFQ3AA8.eszJ2B0a(dUI84(j10), 1) + ')';
    }

    public static final boolean qLLw0g(long j10) {
        if (j10 == 9205357640488583168L) {
            LNd998w.eszJ2B0a("Size is unspecified");
        }
        long j11 = j10 & (~((((-9223372034707292160L) & j10) >>> 31) * ((long) (-1))));
        return ((j11 & 4294967295L) & (j11 >>> 32)) == 0;
    }

    public static final float rjljd6i(long j10) {
        if (j10 == 9205357640488583168L) {
            LNd998w.eszJ2B0a("Size is unspecified");
        }
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static int zPJpxWz(long j10) {
        return Long.hashCode(j10);
    }

    public boolean equals(Object obj) {
        return ivfTYNl(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return zPJpxWz(this.eszJ2B0a);
    }

    public String toString() {
        return q1ORKN(this.eszJ2B0a);
    }

    public final /* synthetic */ long uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public static long zDWsfFRp(long j10) {
        return j10;
    }
}
