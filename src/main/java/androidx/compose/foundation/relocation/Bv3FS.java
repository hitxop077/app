package androidx.compose.foundation.relocation;

import androidx.compose.ui.layout.Jg4Z0Io9;
import fu36n3.SFMiYa;
import fxz8mb.O5Z56VT6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Jg4Z0Io9 $layoutCoordinates;
        final /* synthetic */ fu36n3.HicDZW $rect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(fu36n3.HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9) {
            super(0);
            this.$rect = hicDZW;
            this.$layoutCoordinates = jg4Z0Io9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fu36n3.HicDZW invoke() {
            fu36n3.HicDZW hicDZW = this.$rect;
            if (hicDZW != null) {
                return hicDZW;
            }
            Jg4Z0Io9 jg4Z0Io9 = this.$layoutCoordinates;
            if (!jg4Z0Io9.oyaOvpOs()) {
                jg4Z0Io9 = null;
            }
            if (jg4Z0Io9 != null) {
                return SFMiYa.eLbhX59K(O5Z56VT6.ivfTYNl(jg4Z0Io9.aXYSYCVY()));
            }
            return null;
        }
    }

    public static /* synthetic */ Object aXYSYCVY(androidx.compose.ui.node.JQAVH jqavh, fu36n3.HicDZW hicDZW, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hicDZW = null;
        }
        return Lx1jI.eszJ2B0a(jqavh, hicDZW, continuation);
    }

    public static final Object eszJ2B0a(androidx.compose.ui.node.JQAVH jqavh, fu36n3.HicDZW hicDZW, Continuation continuation) {
        if (!jqavh.wtGiK9b().aaT6EaG()) {
            return Unit.INSTANCE;
        }
        Jg4Z0Io9 jg4Z0Io9QLLw0g = androidx.compose.ui.node.Lx1jI.qLLw0g(jqavh);
        androidx.compose.foundation.relocation.MY3jR mY3jRELbhX59K = LNd998w.eLbhX59K(jqavh);
        if (mY3jRELbhX59K == null) {
            return Unit.INSTANCE;
        }
        Object objYeAakhkZ = mY3jRELbhX59K.yeAakhkZ(jg4Z0Io9QLLw0g, new MY3jR(hicDZW, jg4Z0Io9QLLw0g), continuation);
        return objYeAakhkZ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYeAakhkZ : Unit.INSTANCE;
    }
}
