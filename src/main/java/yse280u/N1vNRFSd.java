package yse280u;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.ZwLPSrZ;
import androidx.compose.ui.graphics.vector.NUIvmoc;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final androidx.compose.ui.graphics.vector.LNd998w aXYSYCVY(Resources.Theme theme, Resources resources, int i10, int i11, SFMiYa sFMiYa, int i12) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(21855625, i12, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:91)");
        }
        LNd998w lNd998w = (LNd998w) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.oZ7qYn());
        LNd998w.AAnYcst aAnYcst = new LNd998w.AAnYcst(theme, i10);
        LNd998w.MY3jR mY3jRAXYSYCVY = lNd998w.aXYSYCVY(aAnYcst);
        if (mY3jRAXYSYCVY == null) {
            XmlResourceParser xml = resources.getXml(i10);
            if (!Intrinsics.areEqual(ot87kr17.RFQ3AA8.zPJpxWz(xml).getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            mY3jRAXYSYCVY = Lx1jI.eszJ2B0a(theme, resources, xml, i11);
            lNd998w.zDWsfFRp(aAnYcst, mY3jRAXYSYCVY);
        }
        androidx.compose.ui.graphics.vector.LNd998w lNd998wAXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return lNd998wAXYSYCVY;
    }

    public static final androidx.compose.ui.graphics.painter.LNd998w eLbhX59K(int i10, SFMiYa sFMiYa, int i11) {
        androidx.compose.ui.graphics.painter.LNd998w lNd998wDUI84;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(473971343, i11, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:57)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E());
        Resources resources = context.getResources();
        TypedValue typedValueAXYSYCVY = ((W7Cnq5) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.rjljd6i())).aXYSYCVY(resources, i10);
        CharSequence charSequence = typedValueAXYSYCVY.string;
        boolean z10 = true;
        if (charSequence == null || !StringsKt.endsWith$default(charSequence, (CharSequence) ".xml", false, 2, (Object) null)) {
            sFMiYa.rJCQt16(-802884675);
            Object theme = context.getTheme();
            boolean zMTWLV = sFMiYa.mTWLV(charSequence);
            if ((((i11 & 14) ^ 6) <= 4 || !sFMiYa.n84TFkA9(i10)) && (i11 & 6) != 4) {
                z10 = false;
            }
            boolean zMTWLV2 = sFMiYa.mTWLV(theme) | zMTWLV | z10;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = eszJ2B0a(charSequence, resources, i10);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.graphics.painter.MY3jR mY3jR = new androidx.compose.ui.graphics.painter.MY3jR((ZwLPSrZ) objSgXstV, 0L, 0L, 6, null);
            sFMiYa.uYRSwDm();
            lNd998wDUI84 = mY3jR;
        } else {
            sFMiYa.rJCQt16(-803040357);
            lNd998wDUI84 = NUIvmoc.dUI84(aXYSYCVY(context.getTheme(), resources, i10, typedValueAXYSYCVY.changingConfigurations, sFMiYa, (i11 << 6) & 896), sFMiYa, 0);
            sFMiYa.uYRSwDm();
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return lNd998wDUI84;
    }

    public static final ZwLPSrZ eszJ2B0a(CharSequence charSequence, Resources resources, int i10) {
        try {
            return RFQ3AA8.eszJ2B0a(ZwLPSrZ.eszJ2B0a, resources, i10);
        } catch (Exception e10) {
            throw new GU39Hcg("Error attempting to load resource: " + ((Object) charSequence), e10);
        }
    }
}
