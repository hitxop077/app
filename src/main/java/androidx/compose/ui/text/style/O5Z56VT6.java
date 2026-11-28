package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 {
    public static final MY3jR eLbhX59K;
    public static final O5Z56VT6 ivfTYNl;
    public static final O5Z56VT6 zDWsfFRp;
    public final boolean aXYSYCVY;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 eszJ2B0a() {
            return O5Z56VT6.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        eLbhX59K = new MY3jR(defaultConstructorMarker);
        AAnYcst.MY3jR mY3jR = AAnYcst.eszJ2B0a;
        zDWsfFRp = new O5Z56VT6(mY3jR.eszJ2B0a(), false, defaultConstructorMarker);
        ivfTYNl = new O5Z56VT6(mY3jR.aXYSYCVY(), true, defaultConstructorMarker);
    }

    public /* synthetic */ O5Z56VT6(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10);
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return AAnYcst.ivfTYNl(this.eszJ2B0a, o5z56vt6.eszJ2B0a) && this.aXYSYCVY == o5z56vt6.aXYSYCVY;
    }

    public int hashCode() {
        return (AAnYcst.osx7Pl0E(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        if (Intrinsics.areEqual(this, zDWsfFRp)) {
            return "TextMotion.Static";
        }
        return Intrinsics.areEqual(this, ivfTYNl) ? "TextMotion.Animated" : "Invalid";
    }

    public O5Z56VT6(int i10, boolean z10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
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
                return AAnYcst.aXYSYCVY;
            }

            public final int eLbhX59K() {
                return AAnYcst.zDWsfFRp;
            }

            public final int eszJ2B0a() {
                return AAnYcst.eLbhX59K;
            }

            public MY3jR() {
            }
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
}
