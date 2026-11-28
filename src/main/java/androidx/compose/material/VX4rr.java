package androidx.compose.material;

import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VX4rr {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ JQAVH $colors;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ ROakya $shapes;
        final /* synthetic */ EfnyevO $typography;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(JQAVH jqavh, EfnyevO efnyevO, ROakya rOakya, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.$colors = jqavh;
            this.$typography = efnyevO;
            this.$shapes = rOakya;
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
            VX4rr.eszJ2B0a(this.$colors, this.$typography, this.$shapes, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ EfnyevO $typography;

        /* JADX INFO: renamed from: androidx.compose.material.VX4rr$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0452MY3jR extends Lambda implements Function2 {
            final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0452MY3jR(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
                super(2);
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(181426554, i10, -1, "androidx.compose.material.MaterialTheme.<anonymous>.<anonymous> (MaterialTheme.kt:79)");
                }
                ZnYtB8l.eszJ2B0a(this.$content, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(EfnyevO efnyevO, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$typography = efnyevO;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1740102967, i10, -1, "androidx.compose.material.MaterialTheme.<anonymous> (MaterialTheme.kt:78)");
            }
            HTDmd.eszJ2B0a(this.$typography.eLbhX59K(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(181426554, true, new C0452MY3jR(this.$content), sFMiYa, 54), sFMiYa, 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public static final void eszJ2B0a(JQAVH jqavh, EfnyevO efnyevO, ROakya rOakya, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        JQAVH jqavhEszJ2B0a;
        int i12;
        EfnyevO efnyevOELbhX59K;
        ROakya rOakyaAXYSYCVY;
        EfnyevO efnyevO2;
        ROakya rOakya2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-891417079);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                jqavhEszJ2B0a = jqavh;
                int i13 = sFMiYaMK94T.mTWLV(jqavhEszJ2B0a) ? 4 : 2;
                i12 = i13 | i10;
            } else {
                jqavhEszJ2B0a = jqavh;
            }
            i12 = i13 | i10;
        } else {
            jqavhEszJ2B0a = jqavh;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                efnyevOELbhX59K = efnyevO;
                int i14 = sFMiYaMK94T.mTWLV(efnyevOELbhX59K) ? 32 : 16;
                i12 |= i14;
            } else {
                efnyevOELbhX59K = efnyevO;
            }
            i12 |= i14;
        } else {
            efnyevOELbhX59K = efnyevO;
        }
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                rOakyaAXYSYCVY = rOakya;
                int i15 = sFMiYaMK94T.mTWLV(rOakyaAXYSYCVY) ? 256 : 128;
                i12 |= i15;
            } else {
                rOakyaAXYSYCVY = rOakya;
            }
            i12 |= i15;
        } else {
            rOakyaAXYSYCVY = rOakya;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            efnyevO2 = efnyevOELbhX59K;
            rOakya2 = rOakyaAXYSYCVY;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if ((i11 & 1) != 0) {
                    jqavhEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    efnyevOELbhX59K = AL02fFI.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    rOakyaAXYSYCVY = AL02fFI.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, 6);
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
            JQAVH jqavh2 = jqavhEszJ2B0a;
            ROakya rOakya3 = rOakyaAXYSYCVY;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-891417079, i12, -1, "androidx.compose.material.MaterialTheme (MaterialTheme.kt:59)");
            }
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = jqavh2.eszJ2B0a((8191 & 1) != 0 ? jqavh2.zPJpxWz() : 0L, (8191 & 2) != 0 ? jqavh2.qLLw0g() : 0L, (8191 & 4) != 0 ? jqavh2.q1ORKN() : 0L, (8191 & 8) != 0 ? jqavh2.uTIfLNK0() : 0L, (8191 & 16) != 0 ? jqavh2.eLbhX59K() : 0L, (8191 & 32) != 0 ? jqavh2.uYRSwDm() : 0L, (8191 & 64) != 0 ? jqavh2.zDWsfFRp() : 0L, (8191 & 128) != 0 ? jqavh2.dUI84() : 0L, (8191 & 256) != 0 ? jqavh2.oZ7qYn() : 0L, (8191 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? jqavh2.ivfTYNl() : 0L, (8191 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? jqavh2.rjljd6i() : 0L, (8191 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? jqavh2.osx7Pl0E() : 0L, (8191 & 4096) != 0 ? jqavh2.yxejkub() : false);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            JQAVH jqavh3 = (JQAVH) objSgXstV;
            Lx1jI.osx7Pl0E(jqavh3, jqavh2);
            androidx.compose.runtime.LksRT6.aXYSYCVY(new androidx.compose.runtime.HTDmd[]{Lx1jI.eLbhX59K().zDWsfFRp(jqavh3), VI3TfJlk.eszJ2B0a().zDWsfFRp(Float.valueOf(U080F.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6))), androidx.compose.foundation.CWlPQz9u.eszJ2B0a().zDWsfFRp(D4KLUvX.dUI84(false, 0.0f, 0L, sFMiYaMK94T, 0, 7)), androidx.compose.material.ripple.Gyx10a.zDWsfFRp().zDWsfFRp(Bv3FS.aXYSYCVY), CPitRVD.eszJ2B0a().zDWsfFRp(rOakya3), androidx.compose.foundation.text.selection.I1KGSb0S.aXYSYCVY().zDWsfFRp(ZQB7k.ivfTYNl(jqavh3, sFMiYaMK94T, 0)), FOuNY.eLbhX59K().zDWsfFRp(efnyevOELbhX59K)}, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1740102967, true, new MY3jR(efnyevOELbhX59K, function2), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            efnyevO2 = efnyevOELbhX59K;
            rOakya2 = rOakya3;
            jqavhEszJ2B0a = jqavh2;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavhEszJ2B0a, efnyevO2, rOakya2, function2, i10, i11));
        }
    }
}
