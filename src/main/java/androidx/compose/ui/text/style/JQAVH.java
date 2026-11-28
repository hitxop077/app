package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = rjljd6i(1);
    public static final int zDWsfFRp = rjljd6i(2);
    public static final int ivfTYNl = rjljd6i(3);
    public static final int osx7Pl0E = rjljd6i(4);
    public static final int dUI84 = rjljd6i(5);
    public static final int oZ7qYn = rjljd6i(6);
    public static final int rjljd6i = rjljd6i(Integer.MIN_VALUE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return JQAVH.oZ7qYn;
        }

        public final int dUI84() {
            return JQAVH.rjljd6i;
        }

        public final int eLbhX59K() {
            return JQAVH.osx7Pl0E;
        }

        public final int eszJ2B0a() {
            return JQAVH.ivfTYNl;
        }

        public final int ivfTYNl() {
            return JQAVH.zDWsfFRp;
        }

        public final int osx7Pl0E() {
            return JQAVH.dUI84;
        }

        public final int zDWsfFRp() {
            return JQAVH.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ JQAVH(int i10) {
        this.eszJ2B0a = i10;
    }

    public static final /* synthetic */ JQAVH oZ7qYn(int i10) {
        return new JQAVH(i10);
    }

    public static int q1ORKN(int i10) {
        return Integer.hashCode(i10);
    }

    public static final boolean qLLw0g(int i10, int i11) {
        return i10 == i11;
    }

    public static String uTIfLNK0(int i10) {
        if (qLLw0g(i10, eLbhX59K)) {
            return "Left";
        }
        if (qLLw0g(i10, zDWsfFRp)) {
            return "Right";
        }
        if (qLLw0g(i10, ivfTYNl)) {
            return "Center";
        }
        if (qLLw0g(i10, osx7Pl0E)) {
            return "Justify";
        }
        if (qLLw0g(i10, dUI84)) {
            return "Start";
        }
        if (qLLw0g(i10, oZ7qYn)) {
            return "End";
        }
        return qLLw0g(i10, rjljd6i) ? "Unspecified" : "Invalid";
    }

    public static boolean zPJpxWz(int i10, Object obj) {
        return (obj instanceof JQAVH) && i10 == ((JQAVH) obj).uYRSwDm();
    }

    public boolean equals(Object obj) {
        return zPJpxWz(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return q1ORKN(this.eszJ2B0a);
    }

    public String toString() {
        return uTIfLNK0(this.eszJ2B0a);
    }

    public final /* synthetic */ int uYRSwDm() {
        return this.eszJ2B0a;
    }

    public static int rjljd6i(int i10) {
        return i10;
    }
}
