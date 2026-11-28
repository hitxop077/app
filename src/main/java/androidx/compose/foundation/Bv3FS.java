package androidx.compose.foundation;

import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function1<androidx.compose.ui.graphics.drawscope.XbU7b, Unit> $onDraw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(androidx.compose.ui.JQAVH jqavh, Function1<? super androidx.compose.ui.graphics.drawscope.XbU7b, Unit> function1, int i10) {
            super(2);
            this.$modifier = jqavh;
            this.$onDraw = function1;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Bv3FS.eszJ2B0a(this.$modifier, this.$onDraw, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-932836462);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-932836462, i11, -1, "androidx.compose.foundation.Canvas (Canvas.kt:42)");
            }
            FjjWA4N.eszJ2B0a(androidx.compose.ui.draw.Lx1jI.aXYSYCVY(jqavh, function1), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(jqavh, function1, i10));
        }
    }
}
