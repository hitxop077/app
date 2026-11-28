package androidx.compose.material3;

import androidx.compose.runtime.OTtpwH;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $color;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ float $thickness;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.ui.JQAVH jqavh, float f10, long j10, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$thickness = f10;
            this.$color = j10;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            PGzD6265.eszJ2B0a(this.$modifier, this.$thickness, this.$color, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ long $color;
        final /* synthetic */ float $thickness;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, long j10) {
            super(1);
            this.$thickness = f10;
            this.$color = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            float f10 = 2;
            androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(xbU7b, this.$color, fu36n3.GU39Hcg.eszJ2B0a(0.0f, xbU7b.wsnPLH(this.$thickness) / f10), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()), xbU7b.wsnPLH(this.$thickness) / f10), xbU7b.wsnPLH(this.$thickness), 0, null, 0.0f, null, 0, 496, null);
        }
    }

    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, float f10, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(75144485);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= ((i11 & 4) == 0 && sFMiYaMK94T.bsO5Vo(j10)) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if (i13 != 0) {
                    jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    f10 = IMpOqqn.eszJ2B0a.aXYSYCVY();
                }
                if ((i11 & 4) != 0) {
                    j10 = IMpOqqn.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    i12 &= -897;
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(75144485, i12, -1, "androidx.compose.material3.HorizontalDivider (Divider.kt:54)");
            }
            boolean z10 = true;
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh, 0.0f, 1, null), f10);
            boolean z11 = (i12 & 112) == 32;
            if ((((i12 & 896) ^ 384) <= 256 || !sFMiYaMK94T.bsO5Vo(j10)) && (i12 & 384) != 256) {
                z10 = false;
            }
            boolean z12 = z11 | z10;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(f10, j10);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhRjljd6i, (Function1) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.ui.JQAVH jqavh2 = jqavh;
        float f11 = f10;
        long j11 = j10;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh2, f11, j11, i10, i11));
        }
    }
}
