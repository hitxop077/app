package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = dUI84(-1);
    public static final int zDWsfFRp = dUI84(0);
    public static final int ivfTYNl = dUI84(1);
    public static final int osx7Pl0E = dUI84(2);
    public static final int dUI84 = dUI84(3);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return H8UuVVi.zDWsfFRp;
        }

        public final int eLbhX59K() {
            return H8UuVVi.dUI84;
        }

        public final int eszJ2B0a() {
            return H8UuVVi.ivfTYNl;
        }

        public final int ivfTYNl() {
            return H8UuVVi.osx7Pl0E;
        }

        public final int zDWsfFRp() {
            return H8UuVVi.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ H8UuVVi(int i10) {
        this.eszJ2B0a = i10;
    }

    public static boolean oZ7qYn(int i10, Object obj) {
        return (obj instanceof H8UuVVi) && i10 == ((H8UuVVi) obj).q1ORKN();
    }

    public static final /* synthetic */ H8UuVVi osx7Pl0E(int i10) {
        return new H8UuVVi(i10);
    }

    public static String qLLw0g(int i10) {
        if (rjljd6i(i10, eLbhX59K)) {
            return "Unspecified";
        }
        if (rjljd6i(i10, zDWsfFRp)) {
            return "None";
        }
        if (rjljd6i(i10, ivfTYNl)) {
            return "Characters";
        }
        if (rjljd6i(i10, osx7Pl0E)) {
            return "Words";
        }
        return rjljd6i(i10, dUI84) ? "Sentences" : "Invalid";
    }

    public static final boolean rjljd6i(int i10, int i11) {
        return i10 == i11;
    }

    public static int zPJpxWz(int i10) {
        return Integer.hashCode(i10);
    }

    public boolean equals(Object obj) {
        return oZ7qYn(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return zPJpxWz(this.eszJ2B0a);
    }

    public final /* synthetic */ int q1ORKN() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return qLLw0g(this.eszJ2B0a);
    }

    public static int dUI84(int i10) {
        return i10;
    }
}
