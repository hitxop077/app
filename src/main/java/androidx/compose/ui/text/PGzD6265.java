package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PGzD6265 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final int aXYSYCVY = oZ7qYn(1);
    public static final int eLbhX59K = oZ7qYn(2);
    public static final int zDWsfFRp = oZ7qYn(3);
    public static final int ivfTYNl = oZ7qYn(4);
    public static final int osx7Pl0E = oZ7qYn(5);
    public static final int dUI84 = oZ7qYn(6);
    public static final int oZ7qYn = oZ7qYn(7);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return PGzD6265.zDWsfFRp;
        }

        public final int dUI84() {
            return PGzD6265.eLbhX59K;
        }

        public final int eLbhX59K() {
            return PGzD6265.ivfTYNl;
        }

        public final int eszJ2B0a() {
            return PGzD6265.aXYSYCVY;
        }

        public final int ivfTYNl() {
            return PGzD6265.oZ7qYn;
        }

        public final int osx7Pl0E() {
            return PGzD6265.osx7Pl0E;
        }

        public final int zDWsfFRp() {
            return PGzD6265.dUI84;
        }

        public MY3jR() {
        }
    }

    public static String qLLw0g(int i10) {
        if (rjljd6i(i10, aXYSYCVY)) {
            return "AboveBaseline";
        }
        if (rjljd6i(i10, eLbhX59K)) {
            return "Top";
        }
        if (rjljd6i(i10, zDWsfFRp)) {
            return "Bottom";
        }
        if (rjljd6i(i10, ivfTYNl)) {
            return "Center";
        }
        if (rjljd6i(i10, osx7Pl0E)) {
            return "TextTop";
        }
        if (rjljd6i(i10, dUI84)) {
            return "TextBottom";
        }
        return rjljd6i(i10, oZ7qYn) ? "TextCenter" : "Invalid";
    }

    public static final boolean rjljd6i(int i10, int i11) {
        return i10 == i11;
    }

    public static int zPJpxWz(int i10) {
        return Integer.hashCode(i10);
    }

    public static int oZ7qYn(int i10) {
        return i10;
    }
}
