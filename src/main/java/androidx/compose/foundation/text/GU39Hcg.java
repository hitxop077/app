package androidx.compose.foundation.text;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(androidx.compose.foundation.text.selection.ZKBAd zKBAd, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$manager = zKBAd;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            GU39Hcg.eszJ2B0a(this.$manager, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ androidx.compose.foundation.contextmenu.HicDZW $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.foundation.contextmenu.HicDZW hicDZW) {
            super(0);
            this.$state = hicDZW;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m104invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m104invoke() {
            androidx.compose.foundation.contextmenu.JQAVH.eszJ2B0a(this.$state);
        }
    }

    public static final void eszJ2B0a(androidx.compose.foundation.text.selection.ZKBAd zKBAd, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        Function2 function3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1985516685);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(zKBAd) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function3 = function2;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1985516685, i11, -1, "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:35)");
            }
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.compose.foundation.contextmenu.HicDZW(null, 1, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.contextmenu.HicDZW hicDZW = (androidx.compose.foundation.contextmenu.HicDZW) objSgXstV;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(hicDZW);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            function3 = function2;
            androidx.compose.foundation.contextmenu.MY3jR.aXYSYCVY(hicDZW, (Function0) objSgXstV2, androidx.compose.foundation.text.selection.Qq2TyU2J.eszJ2B0a(zKBAd, hicDZW), null, zKBAd.gA0EO(), function3, sFMiYaMK94T, ((i11 << 12) & 458752) | 54, 8);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(zKBAd, function3, i10));
        }
    }
}
