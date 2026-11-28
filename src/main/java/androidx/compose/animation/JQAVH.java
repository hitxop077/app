package androidx.compose.animation;

import androidx.compose.animation.core.ROakya;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function3 {
        final /* synthetic */ H8UuVVi $enter;
        final /* synthetic */ RkdvoZ $exit;
        final /* synthetic */ String $label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(H8UuVVi h8UuVVi, RkdvoZ rkdvoZ, String str) {
            super(3);
            this.$enter = h8UuVVi;
            this.$exit = rkdvoZ;
            this.$label = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(1840112047);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1840112047, i10, -1, "androidx.compose.animation.AnimatedVisibilityScope.animateEnterExit.<anonymous> (AnimatedVisibility.kt:668)");
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh.ivfTYNl(Jg4Z0Io9.dUI84(JQAVH.this.eszJ2B0a(), this.$enter, this.$exit, null, this.$label, sFMiYa, 0, 4));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ H8UuVVi $enter$inlined;
        final /* synthetic */ RkdvoZ $exit$inlined;
        final /* synthetic */ String $label$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(H8UuVVi h8UuVVi, RkdvoZ rkdvoZ, String str) {
            super(1);
            this.$enter$inlined = h8UuVVi;
            this.$exit$inlined = rkdvoZ;
            this.$label$inlined = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(JQAVH jqavh, androidx.compose.ui.JQAVH jqavh2, H8UuVVi h8UuVVi, RkdvoZ rkdvoZ, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateEnterExit");
        }
        if ((i10 & 1) != 0) {
            h8UuVVi = Jg4Z0Io9.yxejkub(null, 0.0f, 3, null);
        }
        if ((i10 & 2) != 0) {
            rkdvoZ = Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null);
        }
        if ((i10 & 4) != 0) {
            str = "animateEnterExit";
        }
        return jqavh.eLbhX59K(jqavh2, h8UuVVi, rkdvoZ, str);
    }

    default androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, H8UuVVi h8UuVVi, RkdvoZ rkdvoZ, String str) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, Ctz0A.aXYSYCVY() ? new MY3jR(h8UuVVi, rkdvoZ, str) : Ctz0A.eszJ2B0a(), new AAnYcst(h8UuVVi, rkdvoZ, str));
    }

    ROakya eszJ2B0a();
}
