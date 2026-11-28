package androidx.collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public final long eszJ2B0a;

    public /* synthetic */ Bv3FS(long j10) {
        this.eszJ2B0a = j10;
    }

    public static long aXYSYCVY(int i10, int i11) {
        return eLbhX59K((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    public static int dUI84(long j10) {
        return Long.hashCode(j10);
    }

    public static final /* synthetic */ Bv3FS eszJ2B0a(long j10) {
        return new Bv3FS(j10);
    }

    public static final int ivfTYNl(long j10) {
        return (int) (j10 >> 32);
    }

    public static String oZ7qYn(long j10) {
        return '(' + ivfTYNl(j10) + ", " + osx7Pl0E(j10) + ')';
    }

    public static final int osx7Pl0E(long j10) {
        return (int) (j10 & 4294967295L);
    }

    public static boolean zDWsfFRp(long j10, Object obj) {
        return (obj instanceof Bv3FS) && j10 == ((Bv3FS) obj).rjljd6i();
    }

    public boolean equals(Object obj) {
        return zDWsfFRp(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return dUI84(this.eszJ2B0a);
    }

    public final /* synthetic */ long rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return oZ7qYn(this.eszJ2B0a);
    }

    public static long eLbhX59K(long j10) {
        return j10;
    }
}
