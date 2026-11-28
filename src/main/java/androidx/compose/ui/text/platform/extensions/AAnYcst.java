package androidx.compose.ui.text.platform.extensions;

import android.text.Spannable;
import androidx.compose.ui.text.IMpOqqn;
import androidx.compose.ui.text.PGzD6265;
import fxz8mb.H8UuVVi;
import fxz8mb.Jg4Z0Io9;
import java.util.List;
import qgkgfg9t.JQAVH;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final void eLbhX59K(Spannable spannable, IMpOqqn iMpOqqn, int i10, int i11, fxz8mb.LNd998w lNd998w) {
        for (Object obj : spannable.getSpans(i10, i11, jprnsn9.N1vNRFSd.class)) {
            spannable.removeSpan((jprnsn9.N1vNRFSd) obj);
        }
        RFQ3AA8.n84TFkA9(spannable, new JQAVH(Jg4Z0Io9.oZ7qYn(iMpOqqn.eLbhX59K()), eszJ2B0a(iMpOqqn.eLbhX59K()), Jg4Z0Io9.oZ7qYn(iMpOqqn.eszJ2B0a()), eszJ2B0a(iMpOqqn.eszJ2B0a()), lNd998w.hdY4U1I() * lNd998w.getDensity(), aXYSYCVY(iMpOqqn.aXYSYCVY())), i10, i11);
    }

    public static final int eszJ2B0a(long j10) {
        long jDUI84 = Jg4Z0Io9.dUI84(j10);
        H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
        if (H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY())) {
            return 0;
        }
        return H8UuVVi.dUI84(jDUI84, mY3jR.eszJ2B0a()) ? 1 : 2;
    }

    public static final void zDWsfFRp(Spannable spannable, List list, fxz8mb.LNd998w lNd998w) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(i10);
            eLbhX59K(spannable, (IMpOqqn) rfq3aa8.eszJ2B0a(), rfq3aa8.aXYSYCVY(), rfq3aa8.eLbhX59K(), lNd998w);
        }
    }

    public static final int aXYSYCVY(int i10) {
        PGzD6265.MY3jR mY3jR = PGzD6265.eszJ2B0a;
        if (PGzD6265.rjljd6i(i10, mY3jR.eszJ2B0a())) {
            return 0;
        }
        if (PGzD6265.rjljd6i(i10, mY3jR.dUI84())) {
            return 1;
        }
        if (PGzD6265.rjljd6i(i10, mY3jR.aXYSYCVY())) {
            return 2;
        }
        if (PGzD6265.rjljd6i(i10, mY3jR.eLbhX59K())) {
            return 3;
        }
        if (PGzD6265.rjljd6i(i10, mY3jR.osx7Pl0E())) {
            return 4;
        }
        if (PGzD6265.rjljd6i(i10, mY3jR.zDWsfFRp())) {
            return 5;
        }
        if (PGzD6265.rjljd6i(i10, mY3jR.ivfTYNl())) {
            return 6;
        }
        throw new IllegalStateException(qYkcJkCHDCbfS.wpupvSPkbGZb);
    }
}
