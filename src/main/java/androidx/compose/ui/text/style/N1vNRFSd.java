package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public final int eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = ivfTYNl(1);
    public static final int zDWsfFRp = ivfTYNl(2);
    public static final int ivfTYNl = ivfTYNl(Integer.MIN_VALUE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return N1vNRFSd.eLbhX59K;
        }

        public final int eLbhX59K() {
            return N1vNRFSd.ivfTYNl;
        }

        public final int eszJ2B0a() {
            return N1vNRFSd.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ N1vNRFSd(int i10) {
        this.eszJ2B0a = i10;
    }

    public static final boolean dUI84(int i10, int i11) {
        return i10 == i11;
    }

    public static int oZ7qYn(int i10) {
        return Integer.hashCode(i10);
    }

    public static boolean osx7Pl0E(int i10, Object obj) {
        return (obj instanceof N1vNRFSd) && i10 == ((N1vNRFSd) obj).zPJpxWz();
    }

    public static String rjljd6i(int i10) {
        if (dUI84(i10, eLbhX59K)) {
            return "Hyphens.None";
        }
        if (dUI84(i10, zDWsfFRp)) {
            return "Hyphens.Auto";
        }
        return dUI84(i10, ivfTYNl) ? "Hyphens.Unspecified" : "Invalid";
    }

    public static final /* synthetic */ N1vNRFSd zDWsfFRp(int i10) {
        return new N1vNRFSd(i10);
    }

    public boolean equals(Object obj) {
        return osx7Pl0E(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return oZ7qYn(this.eszJ2B0a);
    }

    public String toString() {
        return rjljd6i(this.eszJ2B0a);
    }

    public final /* synthetic */ int zPJpxWz() {
        return this.eszJ2B0a;
    }

    public static int ivfTYNl(int i10) {
        return i10;
    }
}
