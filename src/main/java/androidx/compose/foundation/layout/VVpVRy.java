package androidx.compose.foundation.layout;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function3<SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $contentAlignment;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ boolean $propagateMinConstraints;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.RFQ3AA8 rfq3aa8, boolean z10, Function3<? super SFMiYa, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$contentAlignment = rfq3aa8;
            this.$propagateMinConstraints = z10;
            this.$content = function3;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            VVpVRy.eszJ2B0a(this.$modifier, this.$contentAlignment, this.$propagateMinConstraints, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ Function3<SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.ui.layout.UvR31Td $measurePolicy;

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0356MY3jR extends Lambda implements Function2 {
            final /* synthetic */ Function3<SFMiYa, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
            final /* synthetic */ U080F $scope;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0356MY3jR(Function3<? super SFMiYa, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, U080F u080f) {
                super(2);
                this.$content = function3;
                this.$scope = u080f;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1945019079, i10, -1, "androidx.compose.foundation.layout.BoxWithConstraints.<anonymous>.<anonymous>.<anonymous> (BoxWithConstraints.kt:68)");
                }
                this.$content.invoke(this.$scope, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(androidx.compose.ui.layout.UvR31Td uvR31Td, Function3<? super SFMiYa, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3) {
            super(2);
            this.$measurePolicy = uvR31Td;
            this.$content = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m84invoke0kLqBqw((androidx.compose.ui.layout.Wg91SLQ) obj, ((fxz8mb.AAnYcst) obj2).jAM6dcNA());
        }

        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final androidx.compose.ui.layout.O0DWnU m84invoke0kLqBqw(androidx.compose.ui.layout.Wg91SLQ wg91SLQ, long j10) {
            return this.$measurePolicy.mo12measure3p2s80s(wg91SLQ, wg91SLQ.tV9jQB5(Unit.INSTANCE, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1945019079, true, new C0356MY3jR(this.$content, new U080F(wg91SLQ, j10, null)))), j10);
        }
    }

    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.RFQ3AA8 rfq3aa8, boolean z10, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1781813501);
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
            i12 |= sFMiYaMK94T.mTWLV(rfq3aa8) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i14 != 0) {
                rfq3aa8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub();
            }
            if (i15 != 0) {
                z10 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1781813501, i12, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:64)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(rfq3aa8, z10);
            boolean zMTWLV = ((i12 & 7168) == 2048) | sFMiYaMK94T.mTWLV(uvR31TdOZ7qYn);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(uvR31TdOZ7qYn, function3);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.layout.BcXKTU.eszJ2B0a(jqavh, (Function2) objSgXstV, sFMiYaMK94T, i12 & 14, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.ui.JQAVH jqavh2 = jqavh;
        androidx.compose.ui.RFQ3AA8 rfq3aa9 = rfq3aa8;
        boolean z11 = z10;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh2, rfq3aa9, z11, function3, i10, i11));
        }
    }
}
