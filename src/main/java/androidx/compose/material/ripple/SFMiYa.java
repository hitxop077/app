package androidx.compose.material.ripple;

import androidx.compose.animation.core.AjKBk;
import androidx.compose.animation.core.ZKBAd;
import androidx.compose.foundation.QLaNltKD;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IDClkQ0;
import easypay.manager.Constants;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SFMiYa {
    public static final AjKBk eszJ2B0a = new AjKBk(15, 0, ZKBAd.ivfTYNl(), 2, null);

    public static final androidx.compose.ui.node.JQAVH eLbhX59K(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, IDClkQ0 iDClkQ0, Function0 function0) {
        return NUIvmoc.zDWsfFRp(lx1jI, z10, f10, iDClkQ0, function0);
    }

    public static final androidx.compose.animation.core.HicDZW ivfTYNl(androidx.compose.foundation.interaction.JQAVH jqavh) {
        if (jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg) {
            return eszJ2B0a;
        }
        if (jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
            return eszJ2B0a;
        }
        return jqavh instanceof androidx.compose.foundation.interaction.AAnYcst ? new AjKBk(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, ZKBAd.ivfTYNl(), 2, null) : eszJ2B0a;
    }

    public static final QLaNltKD osx7Pl0E(boolean z10, float f10, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        boolean z11 = true;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            f10 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        if ((i11 & 4) != 0) {
            j10 = ANa7XE.aXYSYCVY.osx7Pl0E();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1635163520, i10, -1, "androidx.compose.material.ripple.rememberRipple (Ripple.kt:146)");
        }
        QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(ANa7XE.rjljd6i(j10), sFMiYa, (i10 >> 6) & 14);
        boolean z12 = (((i10 & 14) ^ 6) > 4 && sFMiYa.rtsRj(z10)) || (i10 & 6) == 4;
        if ((((i10 & 112) ^ 48) <= 32 || !sFMiYa.oyaOvpOs(f10)) && (i10 & 48) != 32) {
            z11 = false;
        }
        boolean z13 = z12 | z11;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z13 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new N1vNRFSd(z10, f10, qwG7ExJJAM6dcNA, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return n1vNRFSd;
    }

    public static final androidx.compose.animation.core.HicDZW zDWsfFRp(androidx.compose.foundation.interaction.JQAVH jqavh) {
        if (jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg) {
            return eszJ2B0a;
        }
        if (jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
            return new AjKBk(45, 0, ZKBAd.ivfTYNl(), 2, null);
        }
        return jqavh instanceof androidx.compose.foundation.interaction.AAnYcst ? new AjKBk(45, 0, ZKBAd.ivfTYNl(), 2, null) : eszJ2B0a;
    }
}
