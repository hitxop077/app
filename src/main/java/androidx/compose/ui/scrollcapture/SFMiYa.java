package androidx.compose.ui.scrollcapture;

import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.layout.XR9Xco;
import androidx.compose.ui.node.DrXCNOo9;
import androidx.compose.ui.semantics.Gyx10a;
import fxz8mb.VI3TfJlk;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SFMiYa {
    public static final List aXYSYCVY(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        return sFMiYa.q1ORKN(false, false, false);
    }

    public static final Function2 eLbhX59K(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        return (Function2) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), androidx.compose.ui.semantics.HicDZW.eszJ2B0a.n84TFkA9());
    }

    public static final boolean eszJ2B0a(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        Function2 function2ELbhX59K = eLbhX59K(sFMiYa);
        androidx.compose.ui.semantics.GU39Hcg gU39Hcg = (androidx.compose.ui.semantics.GU39Hcg) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), Gyx10a.eszJ2B0a.ceTXybVl());
        return (function2ELbhX59K == null || gU39Hcg == null || ((Number) gU39Hcg.eszJ2B0a().invoke()).floatValue() <= 0.0f) ? false : true;
    }

    public static final void ivfTYNl(androidx.compose.ui.semantics.SFMiYa sFMiYa, int i10, Function1 function1) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.semantics.SFMiYa[16], 0);
        List listAXYSYCVY = aXYSYCVY(sFMiYa);
        while (true) {
            aAnYcst.dUI84(aAnYcst.bsO5Vo(), listAXYSYCVY);
            while (aAnYcst.eImdmIyv()) {
                androidx.compose.ui.semantics.SFMiYa sFMiYa2 = (androidx.compose.ui.semantics.SFMiYa) aAnYcst.jdF33N(aAnYcst.bsO5Vo() - 1);
                if (zDWsfFRp(sFMiYa2) && !sFMiYa2.sMxPLer().dUI84(Gyx10a.eszJ2B0a.osx7Pl0E())) {
                    DrXCNOo9 drXCNOo9IvfTYNl = sFMiYa2.ivfTYNl();
                    if (drXCNOo9IvfTYNl == null) {
                        hery3p.MY3jR.eLbhX59K("Expected semantics node to have a coordinator.");
                        throw new KotlinNothingValueException();
                    }
                    Jg4Z0Io9 jg4Z0Io9IH2Sq1o7 = drXCNOo9IvfTYNl.iH2Sq1o7();
                    VI3TfJlk vI3TfJlkAXYSYCVY = fxz8mb.Gyx10a.aXYSYCVY(XR9Xco.eLbhX59K(jg4Z0Io9IH2Sq1o7));
                    if (vI3TfJlkAXYSYCVY.q1ORKN()) {
                        continue;
                    } else if (eszJ2B0a(sFMiYa2)) {
                        int i11 = i10 + 1;
                        function1.invoke(new VVpVRy(sFMiYa2, i11, vI3TfJlkAXYSYCVY, jg4Z0Io9IH2Sq1o7));
                        ivfTYNl(sFMiYa2, i11, function1);
                    } else {
                        listAXYSYCVY = aXYSYCVY(sFMiYa2);
                    }
                }
            }
            return;
        }
    }

    public static /* synthetic */ void osx7Pl0E(androidx.compose.ui.semantics.SFMiYa sFMiYa, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        ivfTYNl(sFMiYa, i10, function1);
    }

    public static final boolean zDWsfFRp(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        return (sFMiYa.mK94T() || sFMiYa.sMxPLer().dUI84(Gyx10a.eszJ2B0a.uYRSwDm())) ? false : true;
    }
}
