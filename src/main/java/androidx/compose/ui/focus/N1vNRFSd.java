package androidx.compose.ui.focus;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = zPJpxWz(1);
    public static final int zDWsfFRp = zPJpxWz(2);
    public static final int ivfTYNl = zPJpxWz(3);
    public static final int osx7Pl0E = zPJpxWz(4);
    public static final int dUI84 = zPJpxWz(5);
    public static final int oZ7qYn = zPJpxWz(6);
    public static final int rjljd6i = zPJpxWz(7);
    public static final int zPJpxWz = zPJpxWz(8);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return N1vNRFSd.rjljd6i;
        }

        public final int dUI84() {
            return N1vNRFSd.osx7Pl0E;
        }

        public final int eLbhX59K() {
            return N1vNRFSd.zPJpxWz;
        }

        public final int eszJ2B0a() {
            return N1vNRFSd.oZ7qYn;
        }

        public final int ivfTYNl() {
            return N1vNRFSd.eLbhX59K;
        }

        public final int oZ7qYn() {
            return N1vNRFSd.dUI84;
        }

        public final int osx7Pl0E() {
            return N1vNRFSd.zDWsfFRp;
        }

        public final int zDWsfFRp() {
            return N1vNRFSd.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ N1vNRFSd(int i10) {
        this.eszJ2B0a = i10;
    }

    public static final boolean q1ORKN(int i10, int i11) {
        return i10 == i11;
    }

    public static boolean qLLw0g(int i10, Object obj) {
        return (obj instanceof N1vNRFSd) && i10 == ((N1vNRFSd) obj).yxejkub();
    }

    public static final /* synthetic */ N1vNRFSd rjljd6i(int i10) {
        return new N1vNRFSd(i10);
    }

    public static int uTIfLNK0(int i10) {
        return Integer.hashCode(i10);
    }

    public static String uYRSwDm(int i10) {
        if (q1ORKN(i10, eLbhX59K)) {
            return "Next";
        }
        if (q1ORKN(i10, zDWsfFRp)) {
            return "Previous";
        }
        if (q1ORKN(i10, ivfTYNl)) {
            return "Left";
        }
        if (q1ORKN(i10, osx7Pl0E)) {
            return "Right";
        }
        if (q1ORKN(i10, dUI84)) {
            return "Up";
        }
        if (q1ORKN(i10, oZ7qYn)) {
            return "Down";
        }
        if (q1ORKN(i10, rjljd6i)) {
            return "Enter";
        }
        return q1ORKN(i10, zPJpxWz) ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return qLLw0g(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return uTIfLNK0(this.eszJ2B0a);
    }

    public String toString() {
        return uYRSwDm(this.eszJ2B0a);
    }

    public final /* synthetic */ int yxejkub() {
        return this.eszJ2B0a;
    }

    public static int zPJpxWz(int i10) {
        return i10;
    }
}
