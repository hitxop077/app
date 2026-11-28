package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public static final AAnYcst eLbhX59K;
    public static final GU39Hcg zDWsfFRp;
    public final int aXYSYCVY;
    public final float eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg eszJ2B0a() {
            return GU39Hcg.zDWsfFRp;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final C0546MY3jR eszJ2B0a = new C0546MY3jR(null);
        public static final float aXYSYCVY = zDWsfFRp(0.0f);
        public static final float eLbhX59K = zDWsfFRp(0.5f);
        public static final float zDWsfFRp = zDWsfFRp(-1.0f);
        public static final float ivfTYNl = zDWsfFRp(1.0f);

        /* JADX INFO: renamed from: androidx.compose.ui.text.style.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0546MY3jR {
            public /* synthetic */ C0546MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final float aXYSYCVY() {
                return MY3jR.zDWsfFRp;
            }

            public final float eLbhX59K() {
                return MY3jR.aXYSYCVY;
            }

            public final float eszJ2B0a() {
                return MY3jR.eLbhX59K;
            }

            public C0546MY3jR() {
            }
        }

        public static String dUI84(float f10) {
            if (f10 == aXYSYCVY) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f10 == eLbhX59K) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f10 == zDWsfFRp) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f10 == ivfTYNl) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }

        public static final boolean ivfTYNl(float f10, float f11) {
            return Float.compare(f10, f11) == 0;
        }

        public static int osx7Pl0E(float f10) {
            return Float.hashCode(f10);
        }

        public static float zDWsfFRp(float f10) {
            if ((0.0f > f10 || f10 > 1.0f) && f10 != -1.0f) {
                throw new IllegalStateException("topRatio should be in [0..1] range or -1");
            }
            return f10;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        eLbhX59K = new AAnYcst(defaultConstructorMarker);
        zDWsfFRp = new GU39Hcg(MY3jR.eszJ2B0a.aXYSYCVY(), RFQ3AA8.eszJ2B0a.eszJ2B0a(), defaultConstructorMarker);
    }

    public /* synthetic */ GU39Hcg(float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, i10);
    }

    public final float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return MY3jR.ivfTYNl(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && RFQ3AA8.zDWsfFRp(this.aXYSYCVY, gU39Hcg.aXYSYCVY);
    }

    public int hashCode() {
        return (MY3jR.osx7Pl0E(this.eszJ2B0a) * 31) + RFQ3AA8.ivfTYNl(this.aXYSYCVY);
    }

    public String toString() {
        return "LineHeightStyle(alignment=" + ((Object) MY3jR.dUI84(this.eszJ2B0a)) + ", trim=" + ((Object) RFQ3AA8.oZ7qYn(this.aXYSYCVY)) + ')';
    }

    public GU39Hcg(float f10, int i10) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = i10;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final int aXYSYCVY = eLbhX59K(1);
        public static final int eLbhX59K = eLbhX59K(16);
        public static final int zDWsfFRp = eLbhX59K(17);
        public static final int ivfTYNl = eLbhX59K(0);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int aXYSYCVY() {
                return RFQ3AA8.ivfTYNl;
            }

            public final int eszJ2B0a() {
                return RFQ3AA8.zDWsfFRp;
            }

            public MY3jR() {
            }
        }

        public static final boolean dUI84(int i10) {
            return (i10 & 16) > 0;
        }

        public static int ivfTYNl(int i10) {
            return Integer.hashCode(i10);
        }

        public static String oZ7qYn(int i10) {
            if (i10 == aXYSYCVY) {
                return "LineHeightStyle.Trim.FirstLineTop";
            }
            if (i10 == eLbhX59K) {
                return "LineHeightStyle.Trim.LastLineBottom";
            }
            if (i10 == zDWsfFRp) {
                return "LineHeightStyle.Trim.Both";
            }
            return i10 == ivfTYNl ? "LineHeightStyle.Trim.None" : "Invalid";
        }

        public static final boolean osx7Pl0E(int i10) {
            return (i10 & 1) > 0;
        }

        public static final boolean zDWsfFRp(int i10, int i11) {
            return i10 == i11;
        }

        public static int eLbhX59K(int i10) {
            return i10;
        }
    }
}
