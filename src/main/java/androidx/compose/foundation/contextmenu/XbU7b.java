package androidx.compose.foundation.contextmenu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final int aXYSYCVY(int i10, int i11, int i12, boolean z10) {
        if (i11 >= i12) {
            return osx7Pl0E(i11, i12, z10);
        }
        if (dUI84(i10, i11, i12, z10)) {
            return ivfTYNl(i10, i11, z10);
        }
        return oZ7qYn(i10, i11, i12, z10) ? zDWsfFRp(i10, i11, z10) : eszJ2B0a(i11, i12, z10);
    }

    public static final boolean dUI84(int i10, int i11, int i12, boolean z10) {
        return oZ7qYn(i10, i11, i12, !z10);
    }

    public static /* synthetic */ int eLbhX59K(int i10, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 8) != 0) {
            z10 = true;
        }
        return aXYSYCVY(i10, i11, i12, z10);
    }

    public static final int eszJ2B0a(int i10, int i11, boolean z10) {
        return osx7Pl0E(i10, i11, !z10);
    }

    public static final int ivfTYNl(int i10, int i11, boolean z10) {
        return z10 ? i10 : i10 - i11;
    }

    public static final boolean oZ7qYn(int i10, int i11, int i12, boolean z10) {
        if (z10) {
            return i11 <= i10;
        }
        return i12 - i11 > i10;
    }

    public static final int osx7Pl0E(int i10, int i11, boolean z10) {
        if (z10) {
            return 0;
        }
        return i11 - i10;
    }

    public static final int zDWsfFRp(int i10, int i11, boolean z10) {
        return ivfTYNl(i10, i11, !z10);
    }
}
