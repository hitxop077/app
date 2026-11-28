package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.text.Qq2TyU2J;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy {
    public static final SFMiYa aXYSYCVY(SFMiYa sFMiYa, SFMiYa sFMiYa2, float f10) {
        boolean z10 = sFMiYa instanceof RFQ3AA8;
        if (z10 || (sFMiYa2 instanceof RFQ3AA8)) {
            return (z10 && (sFMiYa2 instanceof RFQ3AA8)) ? SFMiYa.eszJ2B0a.eszJ2B0a((BcXKTU) Qq2TyU2J.zDWsfFRp(((RFQ3AA8) sFMiYa).ivfTYNl(), ((RFQ3AA8) sFMiYa2).ivfTYNl(), f10), bz1me5.AAnYcst.aXYSYCVY(sFMiYa.eszJ2B0a(), sFMiYa2.eszJ2B0a(), f10)) : (SFMiYa) Qq2TyU2J.zDWsfFRp(sFMiYa, sFMiYa2, f10);
        }
        return SFMiYa.eszJ2B0a.aXYSYCVY(IvVqPzQ.rjljd6i(sFMiYa.zDWsfFRp(), sFMiYa2.zDWsfFRp(), f10));
    }

    public static final long eLbhX59K(long j10, float f10) {
        return (Float.isNaN(f10) || f10 >= 1.0f) ? j10 : ANa7XE.uTIfLNK0(j10, ANa7XE.mTWLV(j10) * f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public static final float zDWsfFRp(float f10, Function0 function0) {
        return Float.isNaN(f10) ? ((Number) function0.invoke()).floatValue() : f10;
    }
}
