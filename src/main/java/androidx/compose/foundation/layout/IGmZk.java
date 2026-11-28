package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IGmZk {
    public static final int aXYSYCVY;
    public static final int dUI84;
    public static final int eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final int ivfTYNl;
    public static final int oZ7qYn;
    public static final int osx7Pl0E;
    public static final int q1ORKN;
    public static final int qLLw0g;
    public static final int rjljd6i;
    public static final int uTIfLNK0;
    public static final int zDWsfFRp;
    public static final int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return IGmZk.zDWsfFRp;
        }

        public final int eLbhX59K() {
            return IGmZk.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return IGmZk.aXYSYCVY;
        }

        public final int ivfTYNl() {
            return IGmZk.rjljd6i;
        }

        public final int osx7Pl0E() {
            return IGmZk.oZ7qYn;
        }

        public final int zDWsfFRp() {
            return IGmZk.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    static {
        int iDUI84 = dUI84(8);
        aXYSYCVY = iDUI84;
        int iDUI85 = dUI84(4);
        eLbhX59K = iDUI85;
        int iDUI86 = dUI84(2);
        zDWsfFRp = iDUI86;
        int iDUI87 = dUI84(1);
        ivfTYNl = iDUI87;
        osx7Pl0E = qLLw0g(iDUI84, iDUI87);
        dUI84 = qLLw0g(iDUI85, iDUI86);
        int iDUI88 = dUI84(16);
        oZ7qYn = iDUI88;
        int iDUI89 = dUI84(32);
        rjljd6i = iDUI89;
        int iQLLw0g = qLLw0g(iDUI84, iDUI86);
        zPJpxWz = iQLLw0g;
        int iQLLw0g2 = qLLw0g(iDUI85, iDUI87);
        qLLw0g = iQLLw0g2;
        q1ORKN = qLLw0g(iQLLw0g, iQLLw0g2);
        uTIfLNK0 = qLLw0g(iDUI88, iDUI89);
    }

    public static final boolean oZ7qYn(int i10, int i11) {
        return i10 == i11;
    }

    public static String q1ORKN(int i10) {
        return "WindowInsetsSides(" + uTIfLNK0(i10) + ')';
    }

    public static final int qLLw0g(int i10, int i11) {
        return dUI84(i10 | i11);
    }

    public static final boolean rjljd6i(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public static final String uTIfLNK0(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = osx7Pl0E;
        if ((i10 & i11) == i11) {
            uYRSwDm(sb2, "Start");
        }
        int i12 = zPJpxWz;
        if ((i10 & i12) == i12) {
            uYRSwDm(sb2, "Left");
        }
        int i13 = oZ7qYn;
        if ((i10 & i13) == i13) {
            uYRSwDm(sb2, "Top");
        }
        int i14 = dUI84;
        if ((i10 & i14) == i14) {
            uYRSwDm(sb2, "End");
        }
        int i15 = qLLw0g;
        if ((i10 & i15) == i15) {
            uYRSwDm(sb2, "Right");
        }
        int i16 = rjljd6i;
        if ((i10 & i16) == i16) {
            uYRSwDm(sb2, "Bottom");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static final void uYRSwDm(StringBuilder sb2, String str) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }

    public static int zPJpxWz(int i10) {
        return Integer.hashCode(i10);
    }

    public static int dUI84(int i10) {
        return i10;
    }
}
