package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = qLLw0g(-1);
    public static final int zDWsfFRp = qLLw0g(1);
    public static final int ivfTYNl = qLLw0g(0);
    public static final int osx7Pl0E = qLLw0g(2);
    public static final int dUI84 = qLLw0g(3);
    public static final int oZ7qYn = qLLw0g(4);
    public static final int rjljd6i = qLLw0g(5);
    public static final int zPJpxWz = qLLw0g(6);
    public static final int qLLw0g = qLLw0g(7);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return NUIvmoc.qLLw0g;
        }

        public final int dUI84() {
            return NUIvmoc.dUI84;
        }

        public final int eLbhX59K() {
            return NUIvmoc.osx7Pl0E;
        }

        public final int eszJ2B0a() {
            return NUIvmoc.zDWsfFRp;
        }

        public final int ivfTYNl() {
            return NUIvmoc.ivfTYNl;
        }

        public final int oZ7qYn() {
            return NUIvmoc.oZ7qYn;
        }

        public final int osx7Pl0E() {
            return NUIvmoc.rjljd6i;
        }

        public final int rjljd6i() {
            return NUIvmoc.eLbhX59K;
        }

        public final int zDWsfFRp() {
            return NUIvmoc.zPJpxWz;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ NUIvmoc(int i10) {
        this.eszJ2B0a = i10;
    }

    public static boolean q1ORKN(int i10, Object obj) {
        return (obj instanceof NUIvmoc) && i10 == ((NUIvmoc) obj).mTWLV();
    }

    public static final boolean uTIfLNK0(int i10, int i11) {
        return i10 == i11;
    }

    public static int uYRSwDm(int i10) {
        return Integer.hashCode(i10);
    }

    public static String yxejkub(int i10) {
        if (uTIfLNK0(i10, eLbhX59K)) {
            return "Unspecified";
        }
        if (uTIfLNK0(i10, ivfTYNl)) {
            return "None";
        }
        if (uTIfLNK0(i10, zDWsfFRp)) {
            return "Default";
        }
        if (uTIfLNK0(i10, osx7Pl0E)) {
            return "Go";
        }
        if (uTIfLNK0(i10, dUI84)) {
            return "Search";
        }
        if (uTIfLNK0(i10, oZ7qYn)) {
            return p497q7.SFMiYa.TAB_SEND_MONEY;
        }
        if (uTIfLNK0(i10, rjljd6i)) {
            return "Previous";
        }
        if (uTIfLNK0(i10, zPJpxWz)) {
            return "Next";
        }
        return uTIfLNK0(i10, qLLw0g) ? p497q7.SFMiYa.EDIT_DONE : "Invalid";
    }

    public static final /* synthetic */ NUIvmoc zPJpxWz(int i10) {
        return new NUIvmoc(i10);
    }

    public boolean equals(Object obj) {
        return q1ORKN(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return uYRSwDm(this.eszJ2B0a);
    }

    public final /* synthetic */ int mTWLV() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return yxejkub(this.eszJ2B0a);
    }

    public static int qLLw0g(int i10) {
        return i10;
    }
}
