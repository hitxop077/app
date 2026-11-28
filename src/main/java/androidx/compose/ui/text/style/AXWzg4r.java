package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final int aXYSYCVY = zDWsfFRp(1);
    public static final int eLbhX59K = zDWsfFRp(2);
    public static final int zDWsfFRp = zDWsfFRp(3);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return AXWzg4r.eLbhX59K;
        }

        public final int eLbhX59K() {
            return AXWzg4r.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return AXWzg4r.aXYSYCVY;
        }

        public MY3jR() {
        }
    }

    public static String dUI84(int i10) {
        if (ivfTYNl(i10, aXYSYCVY)) {
            return "Clip";
        }
        if (ivfTYNl(i10, eLbhX59K)) {
            return "Ellipsis";
        }
        return ivfTYNl(i10, zDWsfFRp) ? "Visible" : "Invalid";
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
