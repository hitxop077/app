package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K;
    public static final int ivfTYNl;
    public static final int osx7Pl0E;
    public static final int zDWsfFRp;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return XbU7b.eLbhX59K;
        }

        public final int eLbhX59K() {
            return XbU7b.osx7Pl0E;
        }

        public final int eszJ2B0a() {
            return XbU7b.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    static {
        AAnYcst.MY3jR mY3jR = AAnYcst.eszJ2B0a;
        int iELbhX59K = mY3jR.eLbhX59K();
        RFQ3AA8.MY3jR mY3jR2 = RFQ3AA8.eszJ2B0a;
        int iELbhX59K2 = mY3jR2.eLbhX59K();
        LNd998w.MY3jR mY3jR3 = LNd998w.eszJ2B0a;
        eLbhX59K = ivfTYNl(W7Cnq5.ivfTYNl(iELbhX59K, iELbhX59K2, mY3jR3.eszJ2B0a()));
        zDWsfFRp = ivfTYNl(W7Cnq5.ivfTYNl(mY3jR.eszJ2B0a(), mY3jR2.aXYSYCVY(), mY3jR3.aXYSYCVY()));
        ivfTYNl = ivfTYNl(W7Cnq5.ivfTYNl(mY3jR.aXYSYCVY(), mY3jR2.zDWsfFRp(), mY3jR3.eszJ2B0a()));
        osx7Pl0E = ivfTYNl(0);
    }

    public /* synthetic */ XbU7b(int i10) {
        this.eszJ2B0a = i10;
    }

    public static final boolean dUI84(int i10, int i11) {
        return i10 == i11;
    }

    public static final int oZ7qYn(int i10) {
        return AAnYcst.zDWsfFRp(W7Cnq5.osx7Pl0E(i10));
    }

    public static boolean osx7Pl0E(int i10, Object obj) {
        return (obj instanceof XbU7b) && i10 == ((XbU7b) obj).uTIfLNK0();
    }

    public static String q1ORKN(int i10) {
        return "LineBreak(strategy=" + ((Object) AAnYcst.osx7Pl0E(oZ7qYn(i10))) + ", strictness=" + ((Object) RFQ3AA8.dUI84(rjljd6i(i10))) + ", wordBreak=" + ((Object) LNd998w.ivfTYNl(zPJpxWz(i10))) + ')';
    }

    public static int qLLw0g(int i10) {
        return Integer.hashCode(i10);
    }

    public static final int rjljd6i(int i10) {
        return RFQ3AA8.ivfTYNl(W7Cnq5.dUI84(i10));
    }

    public static final /* synthetic */ XbU7b zDWsfFRp(int i10) {
        return new XbU7b(i10);
    }

    public static final int zPJpxWz(int i10) {
        return LNd998w.eLbhX59K(W7Cnq5.oZ7qYn(i10));
    }

    public boolean equals(Object obj) {
        return osx7Pl0E(this.eszJ2B0a, obj);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final int aXYSYCVY = zDWsfFRp(1);
        public static final int eLbhX59K = zDWsfFRp(2);
        public static final int zDWsfFRp = zDWsfFRp(3);
        public static final int ivfTYNl = zDWsfFRp(0);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int aXYSYCVY() {
                return AAnYcst.eLbhX59K;
            }

            public final int eLbhX59K() {
                return AAnYcst.aXYSYCVY;
            }

            public final int eszJ2B0a() {
                return AAnYcst.zDWsfFRp;
            }

            public MY3jR() {
            }
        }

        public static final boolean ivfTYNl(int i10, int i11) {
            return i10 == i11;
        }

        public static String osx7Pl0E(int i10) {
            if (ivfTYNl(i10, aXYSYCVY)) {
                return "Strategy.Simple";
            }
            if (ivfTYNl(i10, eLbhX59K)) {
                return "Strategy.HighQuality";
            }
            if (ivfTYNl(i10, zDWsfFRp)) {
                return "Strategy.Balanced";
            }
            return ivfTYNl(i10, ivfTYNl) ? "Strategy.Unspecified" : "Invalid";
        }

        public static int zDWsfFRp(int i10) {
            return i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final int aXYSYCVY = eLbhX59K(1);
        public static final int eLbhX59K = eLbhX59K(2);
        public static final int zDWsfFRp = eLbhX59K(0);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int aXYSYCVY() {
                return LNd998w.eLbhX59K;
            }

            public final int eszJ2B0a() {
                return LNd998w.aXYSYCVY;
            }

            public MY3jR() {
            }
        }

        public static String ivfTYNl(int i10) {
            if (zDWsfFRp(i10, aXYSYCVY)) {
                return "WordBreak.None";
            }
            if (zDWsfFRp(i10, eLbhX59K)) {
                return "WordBreak.Phrase";
            }
            return zDWsfFRp(i10, zDWsfFRp) ? "WordBreak.Unspecified" : "Invalid";
        }

        public static final boolean zDWsfFRp(int i10, int i11) {
            return i10 == i11;
        }

        public static int eLbhX59K(int i10) {
            return i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final int aXYSYCVY = ivfTYNl(1);
        public static final int eLbhX59K = ivfTYNl(2);
        public static final int zDWsfFRp = ivfTYNl(3);
        public static final int ivfTYNl = ivfTYNl(4);
        public static final int osx7Pl0E = ivfTYNl(0);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int aXYSYCVY() {
                return RFQ3AA8.eLbhX59K;
            }

            public final int eLbhX59K() {
                return RFQ3AA8.zDWsfFRp;
            }

            public final int eszJ2B0a() {
                return RFQ3AA8.aXYSYCVY;
            }

            public final int zDWsfFRp() {
                return RFQ3AA8.ivfTYNl;
            }

            public MY3jR() {
            }
        }

        public static String dUI84(int i10) {
            if (osx7Pl0E(i10, aXYSYCVY)) {
                return "Strictness.None";
            }
            if (osx7Pl0E(i10, eLbhX59K)) {
                return "Strictness.Loose";
            }
            if (osx7Pl0E(i10, zDWsfFRp)) {
                return "Strictness.Normal";
            }
            if (osx7Pl0E(i10, ivfTYNl)) {
                return "Strictness.Strict";
            }
            return osx7Pl0E(i10, osx7Pl0E) ? "Strictness.Unspecified" : "Invalid";
        }

        public static final boolean osx7Pl0E(int i10, int i11) {
            return i10 == i11;
        }

        public static int ivfTYNl(int i10) {
            return i10;
        }
    }

    public static int ivfTYNl(int i10) {
        return i10;
    }
}
