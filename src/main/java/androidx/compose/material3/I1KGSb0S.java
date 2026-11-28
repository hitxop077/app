package androidx.compose.material3;

import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class I1KGSb0S {
    public static final androidx.compose.runtime.HUx1xD eszJ2B0a = androidx.compose.runtime.LksRT6.osx7Pl0E(MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ FOuNY $typography;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(FOuNY fOuNY, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$typography = fOuNY;
            this.$content = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1066563262, i10, -1, "androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:68)");
            }
            IvVqPzQ.eszJ2B0a(this.$typography.eszJ2B0a(), this.$content, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ NUIvmoc $colorScheme;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ KpPYc30 $shapes;
        final /* synthetic */ FOuNY $typography;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(NUIvmoc nUIvmoc, KpPYc30 kpPYc30, FOuNY fOuNY, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.$colorScheme = nUIvmoc;
            this.$shapes = kpPYc30;
            this.$typography = fOuNY;
            this.$content = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            I1KGSb0S.eszJ2B0a(this.$colorScheme, this.$shapes, this.$typography, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    public static final androidx.compose.foundation.text.selection.RNKsLmd aXYSYCVY(NUIvmoc nUIvmoc, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1866455512, i10, -1, "androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:159)");
        }
        long jWtGiK9b = nUIvmoc.wtGiK9b();
        boolean zBsO5Vo = sFMiYa.bsO5Vo(jWtGiK9b);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zBsO5Vo || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd = new androidx.compose.foundation.text.selection.RNKsLmd(jWtGiK9b, androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jWtGiK9b, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
            sFMiYa.z3luKc(rNKsLmd);
            objSgXstV = rNKsLmd;
        }
        androidx.compose.foundation.text.selection.RNKsLmd rNKsLmd2 = (androidx.compose.foundation.text.selection.RNKsLmd) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rNKsLmd2;
    }

    public static final void eszJ2B0a(NUIvmoc nUIvmoc, KpPYc30 kpPYc30, FOuNY fOuNY, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        NUIvmoc nUIvmocEszJ2B0a;
        int i12;
        KpPYc30 kpPYc30AXYSYCVY;
        FOuNY fOuNYELbhX59K;
        FOuNY fOuNY2;
        KpPYc30 kpPYc31;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2127166334);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                nUIvmocEszJ2B0a = nUIvmoc;
                int i13 = sFMiYaMK94T.mTWLV(nUIvmocEszJ2B0a) ? 4 : 2;
                i12 = i13 | i10;
            } else {
                nUIvmocEszJ2B0a = nUIvmoc;
            }
            i12 = i13 | i10;
        } else {
            nUIvmocEszJ2B0a = nUIvmoc;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                kpPYc30AXYSYCVY = kpPYc30;
                int i14 = sFMiYaMK94T.mTWLV(kpPYc30AXYSYCVY) ? 32 : 16;
                i12 |= i14;
            } else {
                kpPYc30AXYSYCVY = kpPYc30;
            }
            i12 |= i14;
        } else {
            kpPYc30AXYSYCVY = kpPYc30;
        }
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                fOuNYELbhX59K = fOuNY;
                int i15 = sFMiYaMK94T.mTWLV(fOuNYELbhX59K) ? 256 : 128;
                i12 |= i15;
            } else {
                fOuNYELbhX59K = fOuNY;
            }
            i12 |= i15;
        } else {
            fOuNYELbhX59K = fOuNY;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            kpPYc31 = kpPYc30AXYSYCVY;
            fOuNY2 = fOuNYELbhX59K;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if ((i11 & 1) != 0) {
                    nUIvmocEszJ2B0a = RNKsLmd.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    kpPYc30AXYSYCVY = RNKsLmd.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    fOuNYELbhX59K = RNKsLmd.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                    i12 &= -897;
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            }
            int i16 = i12;
            FOuNY fOuNY3 = fOuNYELbhX59K;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2127166334, i16, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:55)");
            }
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{O5Z56VT6.dUI84().zDWsfFRp(nUIvmocEszJ2B0a), androidx.compose.foundation.CWlPQz9u.eszJ2B0a().zDWsfFRp(Db8eU7XV.zDWsfFRp(false, 0.0f, 0L, sFMiYaMK94T, 0, 7)), androidx.compose.material.ripple.Gyx10a.zDWsfFRp().zDWsfFRp(AXWzg4r.aXYSYCVY), FtRxP0tp.eLbhX59K().zDWsfFRp(kpPYc30AXYSYCVY), androidx.compose.foundation.text.selection.I1KGSb0S.aXYSYCVY().zDWsfFRp(aXYSYCVY(nUIvmocEszJ2B0a, sFMiYaMK94T, i16 & 14)), C7hy1o.aXYSYCVY().zDWsfFRp(fOuNY3)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1066563262, true, new AAnYcst(fOuNY3, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            KpPYc30 kpPYc32 = kpPYc30AXYSYCVY;
            fOuNY2 = fOuNY3;
            kpPYc31 = kpPYc32;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(nUIvmocEszJ2B0a, kpPYc31, fOuNY2, function2, i10, i11));
        }
    }
}
