package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final H8UuVVi[] eLbhX59K;
    public static final long zDWsfFRp;
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return Jg4Z0Io9.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    static {
        H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
        eLbhX59K = new H8UuVVi[]{H8UuVVi.zDWsfFRp(mY3jR.eLbhX59K()), H8UuVVi.zDWsfFRp(mY3jR.aXYSYCVY()), H8UuVVi.zDWsfFRp(mY3jR.eszJ2B0a())};
        zDWsfFRp = XR9Xco.q1ORKN(0L, Float.NaN);
    }

    public /* synthetic */ Jg4Z0Io9(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final /* synthetic */ Jg4Z0Io9 aXYSYCVY(long j10) {
        return new Jg4Z0Io9(j10);
    }

    public static final long dUI84(long j10) {
        return eLbhX59K[(int) (osx7Pl0E(j10) >>> 32)].zPJpxWz();
    }

    public static final boolean ivfTYNl(long j10, long j11) {
        return j10 == j11;
    }

    public static final float oZ7qYn(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final long osx7Pl0E(long j10) {
        return j10 & 1095216660480L;
    }

    public static int rjljd6i(long j10) {
        return Long.hashCode(j10);
    }

    public static boolean zDWsfFRp(long j10, Object obj) {
        return (obj instanceof Jg4Z0Io9) && j10 == ((Jg4Z0Io9) obj).qLLw0g();
    }

    public static String zPJpxWz(long j10) {
        long jDUI84 = dUI84(j10);
        H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
        if (H8UuVVi.dUI84(jDUI84, mY3jR.eLbhX59K())) {
            return "Unspecified";
        }
        if (H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY())) {
            return oZ7qYn(j10) + ".sp";
        }
        if (!H8UuVVi.dUI84(jDUI84, mY3jR.eszJ2B0a())) {
            return "Invalid";
        }
        return oZ7qYn(j10) + ".em";
    }

    public boolean equals(Object obj) {
        return zDWsfFRp(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return rjljd6i(this.eszJ2B0a);
    }

    public final /* synthetic */ long qLLw0g() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return zPJpxWz(this.eszJ2B0a);
    }

    public static long eLbhX59K(long j10) {
        return j10;
    }
}
