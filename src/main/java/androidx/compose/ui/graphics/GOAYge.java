package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GOAYge {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final long eLbhX59K = Y1YjOjK6.eszJ2B0a(0.5f, 0.5f);
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return GOAYge.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ GOAYge(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final /* synthetic */ GOAYge aXYSYCVY(long j10) {
        return new GOAYge(j10);
    }

    public static final float dUI84(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final boolean ivfTYNl(long j10, long j11) {
        return j10 == j11;
    }

    public static int oZ7qYn(long j10) {
        return Long.hashCode(j10);
    }

    public static final float osx7Pl0E(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static String rjljd6i(long j10) {
        return "TransformOrigin(packedValue=" + j10 + ')';
    }

    public static boolean zDWsfFRp(long j10, Object obj) {
        return (obj instanceof GOAYge) && j10 == ((GOAYge) obj).zPJpxWz();
    }

    public boolean equals(Object obj) {
        return zDWsfFRp(this.eszJ2B0a, obj);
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

    public static long eLbhX59K(long j10) {
        return j10;
    }
}
