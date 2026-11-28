package coil.compose;

import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.ZwLPSrZ;
import androidx.compose.ui.layout.Lx1jI;
import androidx.compose.ui.platform.OhhnIqrf;
import fu36n3.VVpVRy;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements t9uusaj.RFQ3AA8 {
    }

    public static /* synthetic */ Void dUI84(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "If you wish to display this " + str + ", use androidx.compose.foundation.Image.";
        }
        return osx7Pl0E(str, str2);
    }

    public static final boolean eLbhX59K(long j10) {
        return ((double) VVpVRy.rjljd6i(j10)) >= 0.5d && ((double) VVpVRy.dUI84(j10)) >= 0.5d;
    }

    public static final l2hxr7s.GU39Hcg ivfTYNl(long j10) {
        if (j10 == VVpVRy.aXYSYCVY.eszJ2B0a()) {
            return l2hxr7s.GU39Hcg.zDWsfFRp;
        }
        if (!eLbhX59K(j10)) {
            return null;
        }
        float fRjljd6i = VVpVRy.rjljd6i(j10);
        l2hxr7s.RFQ3AA8 rfq3aa8EszJ2B0a = (Float.isInfinite(fRjljd6i) || Float.isNaN(fRjljd6i)) ? l2hxr7s.RFQ3AA8.AAnYcst.eszJ2B0a : l2hxr7s.MY3jR.eszJ2B0a(MathKt.roundToInt(VVpVRy.rjljd6i(j10)));
        float fDUI84 = VVpVRy.dUI84(j10);
        return new l2hxr7s.GU39Hcg(rfq3aa8EszJ2B0a, (Float.isInfinite(fDUI84) || Float.isNaN(fDUI84)) ? l2hxr7s.RFQ3AA8.AAnYcst.eszJ2B0a : l2hxr7s.MY3jR.eszJ2B0a(MathKt.roundToInt(VVpVRy.dUI84(j10))));
    }

    public static final void oZ7qYn(azd8af.W7Cnq5 w7Cnq5) {
        Object objUTIfLNK0 = w7Cnq5.uTIfLNK0();
        if (objUTIfLNK0 instanceof azd8af.W7Cnq5.MY3jR) {
            osx7Pl0E("ImageRequest.Builder", "Did you forget to call ImageRequest.Builder.build()?");
            throw new KotlinNothingValueException();
        }
        if (objUTIfLNK0 instanceof ZwLPSrZ) {
            dUI84("ImageBitmap", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (objUTIfLNK0 instanceof androidx.compose.ui.graphics.vector.LNd998w) {
            dUI84("ImageVector", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (objUTIfLNK0 instanceof androidx.compose.ui.graphics.painter.LNd998w) {
            dUI84("Painter", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (w7Cnq5.sgXstV() != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
    }

    public static final Void osx7Pl0E(String str, String str2) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + str2);
    }

    public static final AAnYcst zDWsfFRp(Object obj, coil.N1vNRFSd n1vNRFSd, Function1 function1, Function1 function2, Lx1jI lx1jI, int i10, SFMiYa sFMiYa, int i11, int i12) {
        sFMiYa.myMyVU(-2020614074);
        if ((i12 & 4) != 0) {
            function1 = AAnYcst.gzG2nSGx.eszJ2B0a();
        }
        if ((i12 & 8) != 0) {
            function2 = null;
        }
        if ((i12 & 16) != 0) {
            lx1jI = Lx1jI.eszJ2B0a.ivfTYNl();
        }
        if ((i12 & 32) != 0) {
            i10 = androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.aXYSYCVY();
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-2020614074, i11, -1, "coil.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:128)");
        }
        azd8af.W7Cnq5 w7Cnq5ZDWsfFRp = JQAVH.zDWsfFRp(obj, sFMiYa, 8);
        oZ7qYn(w7Cnq5ZDWsfFRp);
        sFMiYa.myMyVU(-492369756);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new AAnYcst(w7Cnq5ZDWsfFRp, n1vNRFSd);
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.bzHsCEa();
        AAnYcst aAnYcst = (AAnYcst) objSgXstV;
        aAnYcst.egsKh(function1);
        aAnYcst.wtGiK9b(function2);
        aAnYcst.mK94T(lx1jI);
        aAnYcst.eTQUrp(i10);
        aAnYcst.gA0EO(((Boolean) sFMiYa.gA0EO(OhhnIqrf.eszJ2B0a())).booleanValue());
        aAnYcst.nyeBEo(n1vNRFSd);
        aAnYcst.fk0tr(w7Cnq5ZDWsfFRp);
        aAnYcst.onRemembered();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.bzHsCEa();
        return aAnYcst;
    }
}
