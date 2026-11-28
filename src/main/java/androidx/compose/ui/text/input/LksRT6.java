package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = q1ORKN(0);
    public static final int zDWsfFRp = q1ORKN(1);
    public static final int ivfTYNl = q1ORKN(2);
    public static final int osx7Pl0E = q1ORKN(3);
    public static final int dUI84 = q1ORKN(4);
    public static final int oZ7qYn = q1ORKN(5);
    public static final int rjljd6i = q1ORKN(6);
    public static final int zPJpxWz = q1ORKN(7);
    public static final int qLLw0g = q1ORKN(8);
    public static final int q1ORKN = q1ORKN(9);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return LksRT6.q1ORKN;
        }

        public final int dUI84() {
            return LksRT6.dUI84;
        }

        public final int eLbhX59K() {
            return LksRT6.rjljd6i;
        }

        public final int eszJ2B0a() {
            return LksRT6.ivfTYNl;
        }

        public final int ivfTYNl() {
            return LksRT6.qLLw0g;
        }

        public final int oZ7qYn() {
            return LksRT6.zDWsfFRp;
        }

        public final int osx7Pl0E() {
            return LksRT6.zPJpxWz;
        }

        public final int rjljd6i() {
            return LksRT6.eLbhX59K;
        }

        public final int zDWsfFRp() {
            return LksRT6.osx7Pl0E;
        }

        public final int zPJpxWz() {
            return LksRT6.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ LksRT6(int i10) {
        this.eszJ2B0a = i10;
    }

    public static String mTWLV(int i10) {
        if (uYRSwDm(i10, eLbhX59K)) {
            return "Unspecified";
        }
        if (uYRSwDm(i10, zDWsfFRp)) {
            return "Text";
        }
        if (uYRSwDm(i10, ivfTYNl)) {
            return "Ascii";
        }
        if (uYRSwDm(i10, osx7Pl0E)) {
            return "Number";
        }
        if (uYRSwDm(i10, dUI84)) {
            return "Phone";
        }
        if (uYRSwDm(i10, oZ7qYn)) {
            return "Uri";
        }
        if (uYRSwDm(i10, rjljd6i)) {
            return "Email";
        }
        if (uYRSwDm(i10, zPJpxWz)) {
            return "Password";
        }
        if (uYRSwDm(i10, qLLw0g)) {
            return "NumberPassword";
        }
        return uYRSwDm(i10, q1ORKN) ? "Decimal" : "Invalid";
    }

    public static final /* synthetic */ LksRT6 qLLw0g(int i10) {
        return new LksRT6(i10);
    }

    public static boolean uTIfLNK0(int i10, Object obj) {
        return (obj instanceof LksRT6) && i10 == ((LksRT6) obj).rJCQt16();
    }

    public static final boolean uYRSwDm(int i10, int i11) {
        return i10 == i11;
    }

    public static int yxejkub(int i10) {
        return Integer.hashCode(i10);
    }

    public boolean equals(Object obj) {
        return uTIfLNK0(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return yxejkub(this.eszJ2B0a);
    }

    public final /* synthetic */ int rJCQt16() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return mTWLV(this.eszJ2B0a);
    }

    public static int q1ORKN(int i10) {
        return i10;
    }
}
