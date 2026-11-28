package androidx.compose.material3.internal;

import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.text.ZTkvew3;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;
        final /* synthetic */ ZTkvew3 $textStyle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(long j10, ZTkvew3 zTkvew3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$contentColor = j10;
            this.$textStyle = zTkvew3;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            O5Z56VT6.eszJ2B0a(this.$contentColor, this.$textStyle, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public static final void eszJ2B0a(long j10, ZTkvew3 zTkvew3, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-716124955);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.bsO5Vo(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(zTkvew3) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-716124955, i11, -1, "androidx.compose.material3.internal.ProvideContentColorTextStyle (ProvideContentColorTextStyle.kt:38)");
            }
            androidx.compose.runtime.LksRT6.aXYSYCVY(new HTDmd[]{androidx.compose.material3.LksRT6.eszJ2B0a().zDWsfFRp(ANa7XE.rjljd6i(j10)), IvVqPzQ.zDWsfFRp().zDWsfFRp(((ZTkvew3) sFMiYaMK94T.gA0EO(IvVqPzQ.zDWsfFRp())).myMyVU(zTkvew3))}, function2, sFMiYaMK94T, ((i11 >> 3) & 112) | HTDmd.rjljd6i);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(j10, zTkvew3, function2, i10));
        }
    }
}
