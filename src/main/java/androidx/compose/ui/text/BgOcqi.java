package androidx.compose.ui.text;

import androidx.compose.ui.platform.CuakH3s9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BgOcqi {
    public static final int eszJ2B0a = 8;

    public static final CWlPQz9u eszJ2B0a(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        boolean z10 = true;
        if ((i12 & 1) != 0) {
            i10 = eszJ2B0a;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1538166871, i11, -1, "androidx.compose.ui.text.rememberTextMeasurer (TextMeasurerHelper.kt:45)");
        }
        androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst = (androidx.compose.ui.text.font.VI3TfJlk.AAnYcst) sFMiYa.gA0EO(CuakH3s9.dUI84());
        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
        fxz8mb.AXWzg4r aXWzg4r = (fxz8mb.AXWzg4r) sFMiYa.gA0EO(CuakH3s9.q1ORKN());
        boolean zMTWLV = sFMiYa.mTWLV(aAnYcst) | sFMiYa.mTWLV(lNd998w) | sFMiYa.mTWLV(aXWzg4r);
        if ((((i11 & 14) ^ 6) <= 4 || !sFMiYa.n84TFkA9(i10)) && (i11 & 6) != 4) {
            z10 = false;
        }
        boolean z11 = zMTWLV | z10;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new CWlPQz9u(aAnYcst, lNd998w, aXWzg4r, i10);
            sFMiYa.z3luKc(objSgXstV);
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return cWlPQz9u;
    }
}
