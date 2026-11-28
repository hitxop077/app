package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VX4rr {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Function1<fxz8mb.LNd998w, fxz8mb.SFMiYa> $offset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super fxz8mb.LNd998w, fxz8mb.SFMiYa> function1) {
            super(1);
            this.$offset = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, float f11) {
            super(1);
            this.$x = f10;
            this.$y = f11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, float f10, float f11) {
        return jqavh.ivfTYNl(new OffsetModifierElement(f10, f11, true, new MY3jR(f10, f11), null));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return aXYSYCVY(jqavh, f10, f11);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return jqavh.ivfTYNl(new OffsetPxModifier(function1, true, new AAnYcst(function1)));
    }
}
