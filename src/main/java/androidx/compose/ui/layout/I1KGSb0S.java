package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S implements RNKsLmd {
    public Function0 njNibPNp;

    public I1KGSb0S(Function0 function0) {
        this.njNibPNp = function0;
    }

    public final void eszJ2B0a(Function0 function0) {
        this.njNibPNp = function0;
    }

    @Override // androidx.compose.ui.layout.RNKsLmd
    public Jg4Z0Io9 yxejkub(Jg4Z0Io9 jg4Z0Io9) {
        Qq2TyU2J qq2TyU2JNTsRtF9;
        Qq2TyU2J qq2TyU2J = jg4Z0Io9 instanceof Qq2TyU2J ? (Qq2TyU2J) jg4Z0Io9 : null;
        if (qq2TyU2J != null) {
            return qq2TyU2J;
        }
        Intrinsics.checkNotNull(jg4Z0Io9, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        androidx.compose.ui.node.DrXCNOo9 drXCNOo9 = (androidx.compose.ui.node.DrXCNOo9) jg4Z0Io9;
        androidx.compose.ui.node.YcaGN ycaGNLfkSI = drXCNOo9.lfkSI();
        return (ycaGNLfkSI == null || (qq2TyU2JNTsRtF9 = ycaGNLfkSI.nTsRtF9()) == null) ? drXCNOo9 : qq2TyU2JNTsRtF9;
    }

    public /* synthetic */ I1KGSb0S(Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function0);
    }
}
