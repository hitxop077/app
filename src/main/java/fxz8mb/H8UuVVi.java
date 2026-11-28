package fxz8mb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi {
    public final long eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = ivfTYNl(0);
    public static final long zDWsfFRp = ivfTYNl(4294967296L);
    public static final long ivfTYNl = ivfTYNl(8589934592L);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long aXYSYCVY() {
            return H8UuVVi.zDWsfFRp;
        }

        public final long eLbhX59K() {
            return H8UuVVi.eLbhX59K;
        }

        public final long eszJ2B0a() {
            return H8UuVVi.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ H8UuVVi(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final boolean dUI84(long j10, long j11) {
        return j10 == j11;
    }

    public static int oZ7qYn(long j10) {
        return Long.hashCode(j10);
    }

    public static boolean osx7Pl0E(long j10, Object obj) {
        return (obj instanceof H8UuVVi) && j10 == ((H8UuVVi) obj).zPJpxWz();
    }

    public static String rjljd6i(long j10) {
        if (dUI84(j10, eLbhX59K)) {
            return "Unspecified";
        }
        if (dUI84(j10, zDWsfFRp)) {
            return "Sp";
        }
        return dUI84(j10, ivfTYNl) ? "Em" : "Invalid";
    }

    public static final /* synthetic */ H8UuVVi zDWsfFRp(long j10) {
        return new H8UuVVi(j10);
    }

    public boolean equals(Object obj) {
        return osx7Pl0E(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return oZ7qYn(this.eszJ2B0a);
    }

    public String toString() {
        return rjljd6i(this.eszJ2B0a);
    }

    public final /* synthetic */ long zPJpxWz() {
        return this.eszJ2B0a;
    }

    public static long ivfTYNl(long j10) {
        return j10;
    }
}
