package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    public final long eszJ2B0a;

    public /* synthetic */ RkdvoZ(long j10) {
        this.eszJ2B0a = j10;
    }

    public static boolean eLbhX59K(long j10, Object obj) {
        return (obj instanceof RkdvoZ) && j10 == ((RkdvoZ) obj).dUI84();
    }

    public static final /* synthetic */ RkdvoZ eszJ2B0a(long j10) {
        return new RkdvoZ(j10);
    }

    public static int ivfTYNl(long j10) {
        return Long.hashCode(j10);
    }

    public static String osx7Pl0E(long j10) {
        return "PointerId(value=" + j10 + ')';
    }

    public static final boolean zDWsfFRp(long j10, long j11) {
        return j10 == j11;
    }

    public final /* synthetic */ long dUI84() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return eLbhX59K(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return ivfTYNl(this.eszJ2B0a);
    }

    public String toString() {
        return osx7Pl0E(this.eszJ2B0a);
    }

    public static long aXYSYCVY(long j10) {
        return j10;
    }
}
