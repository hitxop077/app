package androidx.compose.ui.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import f5kfo1.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final int jAM6dcNA(int i10) {
        AfGFIA.MY3jR mY3jR = AfGFIA.eszJ2B0a;
        return (!AfGFIA.zDWsfFRp(i10, mY3jR.eszJ2B0a()) && AfGFIA.zDWsfFRp(i10, mY3jR.aXYSYCVY())) ? 1 : 0;
    }

    public static final int mTWLV(int i10) {
        androidx.compose.ui.text.style.XbU7b.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.text.style.XbU7b.RFQ3AA8.eszJ2B0a;
        if (androidx.compose.ui.text.style.XbU7b.RFQ3AA8.osx7Pl0E(i10, mY3jR.eszJ2B0a())) {
            return 0;
        }
        if (androidx.compose.ui.text.style.XbU7b.RFQ3AA8.osx7Pl0E(i10, mY3jR.aXYSYCVY())) {
            return 1;
        }
        if (androidx.compose.ui.text.style.XbU7b.RFQ3AA8.osx7Pl0E(i10, mY3jR.eLbhX59K())) {
            return 2;
        }
        return androidx.compose.ui.text.style.XbU7b.RFQ3AA8.osx7Pl0E(i10, mY3jR.zDWsfFRp()) ? 3 : 0;
    }

    public static final boolean q1ORKN(ZTkvew3 zTkvew3, boolean z10) {
        if (z10 && !fxz8mb.Jg4Z0Io9.ivfTYNl(zTkvew3.rtsRj(), fxz8mb.XR9Xco.rjljd6i(0)) && !fxz8mb.Jg4Z0Io9.ivfTYNl(zTkvew3.rtsRj(), fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a())) {
            int iNyeBEo = zTkvew3.nyeBEo();
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            if (!androidx.compose.ui.text.style.JQAVH.qLLw0g(iNyeBEo, mY3jR.dUI84()) && !androidx.compose.ui.text.style.JQAVH.qLLw0g(zTkvew3.nyeBEo(), mY3jR.osx7Pl0E()) && !androidx.compose.ui.text.style.JQAVH.qLLw0g(zTkvew3.nyeBEo(), mY3jR.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    public static final int qLLw0g(FtRxP0tp ftRxP0tp, int i10) {
        int iUTIfLNK0 = ftRxP0tp.uTIfLNK0();
        for (int i11 = 0; i11 < iUTIfLNK0; i11++) {
            if (ftRxP0tp.q1ORKN(i11) > i10) {
                return i11;
            }
        }
        return ftRxP0tp.uTIfLNK0();
    }

    public static final int rJCQt16(int i10) {
        androidx.compose.ui.text.style.XbU7b.LNd998w.MY3jR mY3jR = androidx.compose.ui.text.style.XbU7b.LNd998w.eszJ2B0a;
        return (!androidx.compose.ui.text.style.XbU7b.LNd998w.zDWsfFRp(i10, mY3jR.eszJ2B0a()) && androidx.compose.ui.text.style.XbU7b.LNd998w.zDWsfFRp(i10, mY3jR.aXYSYCVY())) ? 1 : 0;
    }

    public static final int uTIfLNK0(int i10) {
        androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
        if (androidx.compose.ui.text.style.JQAVH.qLLw0g(i10, mY3jR.zDWsfFRp())) {
            return 3;
        }
        if (androidx.compose.ui.text.style.JQAVH.qLLw0g(i10, mY3jR.ivfTYNl())) {
            return 4;
        }
        if (androidx.compose.ui.text.style.JQAVH.qLLw0g(i10, mY3jR.eszJ2B0a())) {
            return 2;
        }
        return (!androidx.compose.ui.text.style.JQAVH.qLLw0g(i10, mY3jR.osx7Pl0E()) && androidx.compose.ui.text.style.JQAVH.qLLw0g(i10, mY3jR.aXYSYCVY())) ? 1 : 0;
    }

    public static final int uYRSwDm(int i10) {
        androidx.compose.ui.text.style.XbU7b.AAnYcst.MY3jR mY3jR = androidx.compose.ui.text.style.XbU7b.AAnYcst.eszJ2B0a;
        if (androidx.compose.ui.text.style.XbU7b.AAnYcst.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            return 0;
        }
        if (androidx.compose.ui.text.style.XbU7b.AAnYcst.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            return 1;
        }
        return androidx.compose.ui.text.style.XbU7b.AAnYcst.ivfTYNl(i10, mY3jR.eszJ2B0a()) ? 2 : 0;
    }

    public static final int yxejkub(int i10) {
        androidx.compose.ui.text.style.N1vNRFSd.MY3jR mY3jR = androidx.compose.ui.text.style.N1vNRFSd.aXYSYCVY;
        if (androidx.compose.ui.text.style.N1vNRFSd.dUI84(i10, mY3jR.eszJ2B0a())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        androidx.compose.ui.text.style.N1vNRFSd.dUI84(i10, mY3jR.aXYSYCVY());
        return 0;
    }

    public static final CharSequence zPJpxWz(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        androidx.compose.ui.text.platform.extensions.RFQ3AA8.n84TFkA9(spannableString, new qgkgfg9t.RFQ3AA8(), spannableString.length() - 1, spannableString.length() - 1);
        return spannableString;
    }
}
