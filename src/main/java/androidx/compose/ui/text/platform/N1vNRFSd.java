package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.AliKj1I;
import androidx.compose.ui.text.GMtmhHQ;
import androidx.compose.ui.text.ZTkvew3;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final boolean eLbhX59K(ZTkvew3 zTkvew3) {
        AliKj1I aliKj1IEszJ2B0a;
        GMtmhHQ gMtmhHQEImdmIyv = zTkvew3.eImdmIyv();
        androidx.compose.ui.text.JQAVH jqavhZDWsfFRp = (gMtmhHQEImdmIyv == null || (aliKj1IEszJ2B0a = gMtmhHQEImdmIyv.eszJ2B0a()) == null) ? null : androidx.compose.ui.text.JQAVH.zDWsfFRp(aliKj1IEszJ2B0a.aXYSYCVY());
        return !(jqavhZDWsfFRp == null ? false : androidx.compose.ui.text.JQAVH.dUI84(jqavhZDWsfFRp.zPJpxWz(), androidx.compose.ui.text.JQAVH.aXYSYCVY.eLbhX59K()));
    }

    public static final androidx.compose.ui.text.Jg4Z0Io9 eszJ2B0a(String str, ZTkvew3 zTkvew3, List list, List list2, fxz8mb.LNd998w lNd998w, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst) {
        return new LNd998w(str, zTkvew3, list, list2, aAnYcst, lNd998w);
    }

    public static final int zDWsfFRp(int i10, yerx2.N1vNRFSd n1vNRFSd) {
        Locale localeAXYSYCVY;
        androidx.compose.ui.text.style.Bv3FS.MY3jR mY3jR = androidx.compose.ui.text.style.Bv3FS.aXYSYCVY;
        if (androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i10, mY3jR.aXYSYCVY())) {
            return 2;
        }
        if (androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i10, mY3jR.eLbhX59K())) {
            return 3;
        }
        if (androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i10, mY3jR.zDWsfFRp())) {
            return 0;
        }
        if (androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i10, mY3jR.ivfTYNl())) {
            return 1;
        }
        if (!(androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i10, mY3jR.eszJ2B0a()) ? true : androidx.compose.ui.text.style.Bv3FS.zPJpxWz(i10, mY3jR.osx7Pl0E()))) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (n1vNRFSd == null || (localeAXYSYCVY = n1vNRFSd.dUI84(0).aXYSYCVY()) == null) {
            localeAXYSYCVY = Locale.getDefault();
        }
        int iEszJ2B0a = wavr5b6k.VI3TfJlk.eszJ2B0a(localeAXYSYCVY);
        return (iEszJ2B0a == 0 || iEszJ2B0a != 1) ? 2 : 3;
    }
}
