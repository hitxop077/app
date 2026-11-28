package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = oZ7qYn(1);
    public static final int zDWsfFRp = oZ7qYn(2);
    public static final int ivfTYNl = oZ7qYn(3);
    public static final int osx7Pl0E = oZ7qYn(4);
    public static final int dUI84 = oZ7qYn(5);
    public static final int oZ7qYn = oZ7qYn(Integer.MIN_VALUE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return Bv3FS.osx7Pl0E;
        }

        public final int eLbhX59K() {
            return Bv3FS.dUI84;
        }

        public final int eszJ2B0a() {
            return Bv3FS.ivfTYNl;
        }

        public final int ivfTYNl() {
            return Bv3FS.zDWsfFRp;
        }

        public final int osx7Pl0E() {
            return Bv3FS.oZ7qYn;
        }

        public final int zDWsfFRp() {
            return Bv3FS.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Bv3FS(int i10) {
        this.eszJ2B0a = i10;
    }

    public static final /* synthetic */ Bv3FS dUI84(int i10) {
        return new Bv3FS(i10);
    }

    public static String q1ORKN(int i10) {
        if (zPJpxWz(i10, eLbhX59K)) {
            return "Ltr";
        }
        if (zPJpxWz(i10, zDWsfFRp)) {
            return "Rtl";
        }
        if (zPJpxWz(i10, ivfTYNl)) {
            return "Content";
        }
        if (zPJpxWz(i10, osx7Pl0E)) {
            return "ContentOrLtr";
        }
        if (zPJpxWz(i10, dUI84)) {
            return "ContentOrRtl";
        }
        return zPJpxWz(i10, oZ7qYn) ? "Unspecified" : "Invalid";
    }

    public static int qLLw0g(int i10) {
        return Integer.hashCode(i10);
    }

    public static boolean rjljd6i(int i10, Object obj) {
        return (obj instanceof Bv3FS) && i10 == ((Bv3FS) obj).uTIfLNK0();
    }

    public static final boolean zPJpxWz(int i10, int i11) {
        return i10 == i11;
    }

    public boolean equals(Object obj) {
        return rjljd6i(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return qLLw0g(this.eszJ2B0a);
    }

    public String toString() {
        return q1ORKN(this.eszJ2B0a);
    }

    public final /* synthetic */ int uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public static int oZ7qYn(int i10) {
        return i10;
    }
}
