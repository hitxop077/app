package androidx.compose.ui.text.font;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final int aXYSYCVY = zDWsfFRp(0);
    public static final int eLbhX59K = zDWsfFRp(1);
    public static final int zDWsfFRp = zDWsfFRp(2);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return LksRT6.aXYSYCVY;
        }

        public final int eLbhX59K() {
            return LksRT6.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return LksRT6.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public static String dUI84(int i10) {
        if (ivfTYNl(i10, aXYSYCVY)) {
            return "Blocking";
        }
        if (ivfTYNl(i10, eLbhX59K)) {
            return "Optional";
        }
        if (ivfTYNl(i10, zDWsfFRp)) {
            return "Async";
        }
        return "Invalid(value=" + i10 + ')';
    }

    public static final boolean ivfTYNl(int i10, int i11) {
        return i10 == i11;
    }

    public static int osx7Pl0E(int i10) {
        return Integer.hashCode(i10);
    }

    public static int zDWsfFRp(int i10) {
        return i10;
    }
}
