package androidx.compose.foundation.text;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Wg91SLQ {
    public static final androidx.compose.ui.text.input.AfGFIA eszJ2B0a = new AjKBk(androidx.compose.ui.text.input.AfGFIA.eszJ2B0a.eszJ2B0a(), 0, 0);

    public static final void dUI84(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > i11) {
            throw new IllegalStateException(("OffsetMapping.originalToTransformed returned invalid mapping: " + i12 + " -> " + i10 + " is not in range of transformed text [0, " + i11 + ']').toString());
        }
    }

    public static final androidx.compose.ui.text.input.ZnYtB8l eLbhX59K(androidx.compose.ui.text.input.B7egvu b7egvu, androidx.compose.ui.text.LNd998w lNd998w) {
        androidx.compose.ui.text.input.ZnYtB8l znYtB8lEszJ2B0a = b7egvu.eszJ2B0a(lNd998w);
        osx7Pl0E(znYtB8lEszJ2B0a, lNd998w.length(), 0, 2, null);
        return new androidx.compose.ui.text.input.ZnYtB8l(znYtB8lEszJ2B0a.aXYSYCVY(), new AjKBk(znYtB8lEszJ2B0a.eszJ2B0a(), lNd998w.length(), znYtB8lEszJ2B0a.aXYSYCVY().length()));
    }

    public static final void ivfTYNl(androidx.compose.ui.text.input.ZnYtB8l znYtB8l, int i10, int i11) {
        int length = znYtB8l.aXYSYCVY().length();
        int iMin = Math.min(i10, i11);
        for (int i12 = 0; i12 < iMin; i12++) {
            dUI84(znYtB8l.eszJ2B0a().aXYSYCVY(i12), length, i12);
        }
        dUI84(znYtB8l.eszJ2B0a().aXYSYCVY(i10), length, i10);
        int iMin2 = Math.min(length, i11);
        for (int i13 = 0; i13 < iMin2; i13++) {
            oZ7qYn(znYtB8l.eszJ2B0a().eszJ2B0a(i13), i10, i13);
        }
        oZ7qYn(znYtB8l.eszJ2B0a().eszJ2B0a(length), i10, length);
    }

    public static final void oZ7qYn(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > i11) {
            throw new IllegalStateException(("OffsetMapping.transformedToOriginal returned invalid mapping: " + i12 + " -> " + i10 + " is not in range of original text [0, " + i11 + ']').toString());
        }
    }

    public static /* synthetic */ void osx7Pl0E(androidx.compose.ui.text.input.ZnYtB8l znYtB8l, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 100;
        }
        ivfTYNl(znYtB8l, i10, i11);
    }

    public static final androidx.compose.ui.text.input.AfGFIA zDWsfFRp() {
        return eszJ2B0a;
    }
}
