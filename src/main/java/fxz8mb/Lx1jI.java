package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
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
            return Lx1jI.eLbhX59K;
        }

        public final long eszJ2B0a() {
            return Lx1jI.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Lx1jI(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final float dUI84(long j10) {
        return GU39Hcg.qLLw0g(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static final /* synthetic */ Lx1jI eLbhX59K(long j10) {
        return new Lx1jI(j10);
    }

    public static boolean ivfTYNl(long j10, Object obj) {
        return (obj instanceof Lx1jI) && j10 == ((Lx1jI) obj).qLLw0g();
    }

    public static final float oZ7qYn(long j10) {
        return GU39Hcg.qLLw0g(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    public static final boolean osx7Pl0E(long j10, long j11) {
        return j10 == j11;
    }

    public static int rjljd6i(long j10) {
        return Long.hashCode(j10);
    }

    public static String zPJpxWz(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) GU39Hcg.yxejkub(oZ7qYn(j10))) + " x " + ((Object) GU39Hcg.yxejkub(dUI84(j10)));
    }

    public boolean equals(Object obj) {
        return ivfTYNl(this.eszJ2B0a, obj);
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

    public static long zDWsfFRp(long j10) {
        return j10;
    }
}
