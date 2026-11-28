package p564sf;

import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import ku.XbU7b;
import p138ef.LNd998w;
import p199gf.NUIvmoc;
import p199gf.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public final RFQ3AA8 aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final W7Cnq5 eszJ2B0a;
    public final XbU7b zDWsfFRp;

    public N1vNRFSd(W7Cnq5 numpadPlusCase, RFQ3AA8 numpadDecimalCase, AAnYcst numpadBackPressCase, XbU7b numpadNumberCase) {
        Intrinsics.checkNotNullParameter(numpadPlusCase, "numpadPlusCase");
        Intrinsics.checkNotNullParameter(numpadDecimalCase, "numpadDecimalCase");
        Intrinsics.checkNotNullParameter(numpadBackPressCase, "numpadBackPressCase");
        Intrinsics.checkNotNullParameter(numpadNumberCase, "numpadNumberCase");
        this.eszJ2B0a = numpadPlusCase;
        this.aXYSYCVY = numpadDecimalCase;
        this.eLbhX59K = numpadBackPressCase;
        this.zDWsfFRp = numpadNumberCase;
    }

    public final SFMiYa eszJ2B0a(String input, String currentNumpadInput, String displayAmount, boolean z10, long j10, List numpadCalculationsList, NUIvmoc analyticsState, LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(currentNumpadInput, "currentNumpadInput");
        Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
        Intrinsics.checkNotNullParameter(numpadCalculationsList, "numpadCalculationsList");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        int iHashCode = input.hashCode();
        if (iHashCode != 43) {
            if (iHashCode != 46) {
                if (iHashCode == 1353507967 && input.equals("backspace")) {
                    Triple tripleEszJ2B0a = this.eLbhX59K.eszJ2B0a(z10, currentNumpadInput, displayAmount, j10, numpadCalculationsList);
                    if (tripleEszJ2B0a == null) {
                        return new SFMiYa.N1vNRFSd("backspace");
                    }
                    if (z10 && !((Boolean) tripleEszJ2B0a.getThird()).booleanValue() && lNd998w != null) {
                        lNd998w.gGesuy64();
                    }
                    return new SFMiYa.MY3jR((String) tripleEszJ2B0a.getFirst(), ((Number) tripleEszJ2B0a.getSecond()).intValue(), ((Boolean) tripleEszJ2B0a.getThird()).booleanValue());
                }
            } else if (input.equals(".")) {
                Pair pairEszJ2B0a = this.aXYSYCVY.eszJ2B0a(z10, currentNumpadInput, displayAmount, j10);
                return pairEszJ2B0a != null ? new SFMiYa.AAnYcst((String) pairEszJ2B0a.getFirst(), ((Number) pairEszJ2B0a.getSecond()).intValue()) : new SFMiYa.N1vNRFSd(".");
            }
        } else if (input.equals(XbU7b.ANY_NON_NULL_MARKER)) {
            Double dEszJ2B0a = this.eszJ2B0a.eszJ2B0a(currentNumpadInput, displayAmount, z10);
            boolean z11 = (z10 || dEszJ2B0a == null) ? false : true;
            if (z11 && !analyticsState.eImdmIyv()) {
                analyticsState.z3luKc(true);
                if (lNd998w != null) {
                    lNd998w.fIz14cTt();
                }
            }
            if (dEszJ2B0a != null) {
                return new SFMiYa.LNd998w(dEszJ2B0a.doubleValue(), z11);
            }
            if (z10 && !analyticsState.c1pvtY()) {
                analyticsState.fk0tr(true);
                if (lNd998w != null) {
                    lNd998w.cNOKsX();
                }
            }
            return new SFMiYa.N1vNRFSd(XbU7b.ANY_NON_NULL_MARKER);
        }
        Pair pairEszJ2B0a2 = this.zDWsfFRp.eszJ2B0a(input, z10, currentNumpadInput, displayAmount, j10);
        return pairEszJ2B0a2 != null ? new SFMiYa.RFQ3AA8((String) pairEszJ2B0a2.getFirst(), ((Number) pairEszJ2B0a2.getSecond()).intValue()) : new SFMiYa.N1vNRFSd(input);
    }
}
