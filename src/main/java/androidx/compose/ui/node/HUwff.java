package androidx.compose.ui.node;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HUwff {
    public static final boolean dUI84(int[] iArr) {
        return iArr[4] != 0;
    }

    public static final int eLbhX59K(int[] iArr) {
        return Math.min(zDWsfFRp(iArr) - oZ7qYn(iArr), ivfTYNl(iArr) - rjljd6i(iArr));
    }

    public static final void eszJ2B0a(int[] iArr, H8UuVVi h8UuVVi) {
        if (!osx7Pl0E(iArr)) {
            h8UuVVi.dUI84(oZ7qYn(iArr), rjljd6i(iArr), zDWsfFRp(iArr) - oZ7qYn(iArr));
            return;
        }
        if (dUI84(iArr)) {
            h8UuVVi.dUI84(oZ7qYn(iArr), rjljd6i(iArr), eLbhX59K(iArr));
        } else if (zPJpxWz(iArr)) {
            h8UuVVi.dUI84(oZ7qYn(iArr), rjljd6i(iArr) + 1, eLbhX59K(iArr));
        } else {
            h8UuVVi.dUI84(oZ7qYn(iArr) + 1, rjljd6i(iArr), eLbhX59K(iArr));
        }
    }

    public static final int ivfTYNl(int[] iArr) {
        return iArr[3];
    }

    public static final int oZ7qYn(int[] iArr) {
        return iArr[0];
    }

    public static final boolean osx7Pl0E(int[] iArr) {
        return ivfTYNl(iArr) - rjljd6i(iArr) != zDWsfFRp(iArr) - oZ7qYn(iArr);
    }

    public static final int rjljd6i(int[] iArr) {
        return iArr[1];
    }

    public static final int zDWsfFRp(int[] iArr) {
        return iArr[2];
    }

    public static final boolean zPJpxWz(int[] iArr) {
        return ivfTYNl(iArr) - rjljd6i(iArr) > zDWsfFRp(iArr) - oZ7qYn(iArr);
    }

    public static int[] aXYSYCVY(int[] iArr) {
        return iArr;
    }
}
