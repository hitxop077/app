package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BgOcqi {
    public static final BgOcqi eszJ2B0a = new BgOcqi();

    public final int aXYSYCVY(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) list.get(i13);
            float fIvfTYNl = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a));
            int iAx4dV = gyx10a.ax4dV(i10);
            if (fIvfTYNl == 0.0f) {
                i12 += iAx4dV;
            } else if (fIvfTYNl > 0.0f) {
                f10 += fIvfTYNl;
                iMax = Math.max(iMax, Math.round(iAx4dV / fIvfTYNl));
            }
        }
        return Math.round(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    public final int dUI84(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) list.get(i13);
            float fIvfTYNl = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a));
            int iOFBLnx7 = gyx10a.oFBLnx7(i10);
            if (fIvfTYNl == 0.0f) {
                i12 += iOFBLnx7;
            } else if (fIvfTYNl > 0.0f) {
                f10 += fIvfTYNl;
                iMax = Math.max(iMax, Math.round(iOFBLnx7 / fIvfTYNl));
            }
        }
        return Math.round(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    public final int eLbhX59K(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) list.get(i12);
            float fIvfTYNl = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a));
            if (fIvfTYNl == 0.0f) {
                int iMin2 = Math.min(gyx10a.ax4dV(IntCompanionObject.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, gyx10a.oFBLnx7(iMin2));
            } else if (fIvfTYNl > 0.0f) {
                f10 += fIvfTYNl;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.Gyx10a gyx10a2 = (androidx.compose.ui.layout.Gyx10a) list.get(i13);
            float fIvfTYNl2 = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a2));
            if (fIvfTYNl2 > 0.0f) {
                iMax = Math.max(iMax, gyx10a2.oFBLnx7(iRound != Integer.MAX_VALUE ? Math.round(iRound * fIvfTYNl2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int eszJ2B0a(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) list.get(i12);
            float fIvfTYNl = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a));
            if (fIvfTYNl == 0.0f) {
                int iMin2 = Math.min(gyx10a.ax4dV(IntCompanionObject.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, gyx10a.gOqrBax(iMin2));
            } else if (fIvfTYNl > 0.0f) {
                f10 += fIvfTYNl;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.Gyx10a gyx10a2 = (androidx.compose.ui.layout.Gyx10a) list.get(i13);
            float fIvfTYNl2 = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a2));
            if (fIvfTYNl2 > 0.0f) {
                iMax = Math.max(iMax, gyx10a2.gOqrBax(iRound != Integer.MAX_VALUE ? Math.round(iRound * fIvfTYNl2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int ivfTYNl(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) list.get(i13);
            float fIvfTYNl = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a));
            int iGOqrBax = gyx10a.gOqrBax(i10);
            if (fIvfTYNl == 0.0f) {
                i12 += iGOqrBax;
            } else if (fIvfTYNl > 0.0f) {
                f10 += fIvfTYNl;
                iMax = Math.max(iMax, Math.round(iGOqrBax / fIvfTYNl));
            }
        }
        return Math.round(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    public final int oZ7qYn(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) list.get(i12);
            float fIvfTYNl = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a));
            if (fIvfTYNl == 0.0f) {
                int iMin2 = Math.min(gyx10a.gOqrBax(IntCompanionObject.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, gyx10a.zgyCN88q(iMin2));
            } else if (fIvfTYNl > 0.0f) {
                f10 += fIvfTYNl;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.Gyx10a gyx10a2 = (androidx.compose.ui.layout.Gyx10a) list.get(i13);
            float fIvfTYNl2 = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a2));
            if (fIvfTYNl2 > 0.0f) {
                iMax = Math.max(iMax, gyx10a2.zgyCN88q(iRound != Integer.MAX_VALUE ? Math.round(iRound * fIvfTYNl2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int osx7Pl0E(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) list.get(i12);
            float fIvfTYNl = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a));
            if (fIvfTYNl == 0.0f) {
                int iMin2 = Math.min(gyx10a.gOqrBax(IntCompanionObject.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, gyx10a.ax4dV(iMin2));
            } else if (fIvfTYNl > 0.0f) {
                f10 += fIvfTYNl;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.Gyx10a gyx10a2 = (androidx.compose.ui.layout.Gyx10a) list.get(i13);
            float fIvfTYNl2 = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a2));
            if (fIvfTYNl2 > 0.0f) {
                iMax = Math.max(iMax, gyx10a2.ax4dV(iRound != Integer.MAX_VALUE ? Math.round(iRound * fIvfTYNl2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int zDWsfFRp(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) list.get(i13);
            float fIvfTYNl = D4KLUvX.ivfTYNl(D4KLUvX.eLbhX59K(gyx10a));
            int iZgyCN88q = gyx10a.zgyCN88q(i10);
            if (fIvfTYNl == 0.0f) {
                i12 += iZgyCN88q;
            } else if (fIvfTYNl > 0.0f) {
                f10 += fIvfTYNl;
                iMax = Math.max(iMax, Math.round(iZgyCN88q / fIvfTYNl));
            }
        }
        return Math.round(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }
}
