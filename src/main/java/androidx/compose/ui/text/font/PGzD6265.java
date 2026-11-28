package androidx.compose.ui.text.font;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PGzD6265 {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = osx7Pl0E(0);
    public static final int zDWsfFRp = osx7Pl0E(1);
    public static final int ivfTYNl = osx7Pl0E(2);
    public static final int osx7Pl0E = osx7Pl0E(3);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return PGzD6265.eLbhX59K;
        }

        public final int eLbhX59K() {
            return PGzD6265.osx7Pl0E;
        }

        public final int eszJ2B0a() {
            return PGzD6265.zDWsfFRp;
        }

        public final int zDWsfFRp() {
            return PGzD6265.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ PGzD6265(int i10) {
        this.eszJ2B0a = i10;
    }

    public static boolean dUI84(int i10, Object obj) {
        return (obj instanceof PGzD6265) && i10 == ((PGzD6265) obj).uTIfLNK0();
    }

    public static final /* synthetic */ PGzD6265 ivfTYNl(int i10) {
        return new PGzD6265(i10);
    }

    public static final boolean oZ7qYn(int i10, int i11) {
        return i10 == i11;
    }

    public static String q1ORKN(int i10) {
        if (oZ7qYn(i10, eLbhX59K)) {
            return "None";
        }
        if (oZ7qYn(i10, zDWsfFRp)) {
            return p497q7.SFMiYa.YOUR_ORDERS_ALL_LIST;
        }
        if (oZ7qYn(i10, ivfTYNl)) {
            return "Weight";
        }
        return oZ7qYn(i10, osx7Pl0E) ? "Style" : "Invalid";
    }

    public static final boolean qLLw0g(int i10) {
        return oZ7qYn(i10, zDWsfFRp) || oZ7qYn(i10, ivfTYNl);
    }

    public static int rjljd6i(int i10) {
        return Integer.hashCode(i10);
    }

    public static final boolean zPJpxWz(int i10) {
        return oZ7qYn(i10, zDWsfFRp) || oZ7qYn(i10, osx7Pl0E);
    }

    public boolean equals(Object obj) {
        return dUI84(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return rjljd6i(this.eszJ2B0a);
    }

    public String toString() {
        return q1ORKN(this.eszJ2B0a);
    }

    public final /* synthetic */ int uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public static int osx7Pl0E(int i10) {
        return i10;
    }
}
