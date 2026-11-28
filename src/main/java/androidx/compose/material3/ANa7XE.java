package androidx.compose.material3;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ANa7XE {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(8);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ float $animationProgress;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $container;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $label;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $leading;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ androidx.compose.foundation.layout.Q5YIo $paddingValues;
        final /* synthetic */ Function3<androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit> $placeholder;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $prefix;
        final /* synthetic */ boolean $singleLine;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $suffix;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $supporting;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $textField;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $trailing;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(androidx.compose.ui.JQAVH jqavh, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, Function3<? super androidx.compose.ui.JQAVH, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function5, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function6, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function7, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function8, boolean z10, float f10, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function9, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function10, androidx.compose.foundation.layout.Q5YIo q5YIo, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$textField = function2;
            this.$label = function3;
            this.$placeholder = function4;
            this.$leading = function5;
            this.$trailing = function6;
            this.$prefix = function7;
            this.$suffix = function8;
            this.$singleLine = z10;
            this.$animationProgress = f10;
            this.$container = function9;
            this.$supporting = function10;
            this.$paddingValues = q5YIo;
            this.$$changed = i10;
            this.$$changed1 = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ANa7XE.eszJ2B0a(this.$modifier, this.$textField, this.$label, this.$placeholder, this.$leading, this.$trailing, this.$prefix, this.$suffix, this.$singleLine, this.$animationProgress, this.$container, this.$supporting, this.$paddingValues, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed1));
        }
    }

    public static final int dUI84(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f10, long j10, float f11, androidx.compose.foundation.layout.Q5YIo q5YIo) {
        boolean z10 = i11 > 0;
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(q5YIo.zDWsfFRp() + q5YIo.aXYSYCVY()) * f11;
        if (z10) {
            fQLLw0g = bz1me5.AAnYcst.aXYSYCVY(fxz8mb.GU39Hcg.qLLw0g(androidx.compose.material3.internal.XR9Xco.jAM6dcNA() * 2) * f11, fQLLw0g, f10);
        }
        return Math.max(fxz8mb.AAnYcst.uTIfLNK0(j10), Math.max(i12, Math.max(i13, MathKt.roundToInt(fQLLw0g + bz1me5.AAnYcst.eLbhX59K(0, i11, f10) + ComparisonsKt.maxOf(i10, i16, i14, i15, bz1me5.AAnYcst.eLbhX59K(i11, 0, f10))))) + i17);
    }

    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function2 function2, Function2 function3, Function3 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, boolean z10, float f10, Function2 function9, Function2 function10, androidx.compose.foundation.layout.Q5YIo q5YIo, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        int i13;
        androidx.compose.foundation.layout.Q5YIo q5YIo2;
        int i14;
        float f11;
        Function2 function11;
        Function2 function12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1830307184);
        if ((i10 & 6) == 0) {
            i12 = i10 | (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function4) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function5) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function6) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function7) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function8) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f10) ? 536870912 : 268435456;
        }
        int i15 = i12;
        if ((i11 & 6) == 0) {
            i13 = i11 | (sFMiYaMK94T.aNB31q(function9) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            q5YIo2 = q5YIo;
            i13 |= sFMiYaMK94T.mTWLV(q5YIo2) ? 256 : 128;
        } else {
            q5YIo2 = q5YIo;
        }
        int i16 = i13;
        if ((i15 & 306783379) == 306783378 && (i16 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function11 = function2;
            function12 = function10;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1830307184, i15, i16, "androidx.compose.material3.TextFieldLayout (TextField.kt:453)");
            }
            boolean z11 = ((1879048192 & i15) == 536870912) | ((234881024 & i15) == 67108864) | ((i16 & 896) == 256);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new CpUzy(z10, f10, q5YIo2);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            CpUzy cpUzy = (CpUzy) objSgXstV;
            fxz8mb.AXWzg4r aXWzg4r = (fxz8mb.AXWzg4r) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN());
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, cpUzy, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            function9.invoke(sFMiYaMK94T, Integer.valueOf(i16 & 14));
            sFMiYaMK94T.rJCQt16(1341517187);
            if (function5 != null) {
                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, "Leading").ivfTYNl(androidx.compose.material3.internal.XR9Xco.qLLw0g());
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
                Function0 function0EszJ2B0a2 = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                function5.invoke(sFMiYaMK94T, Integer.valueOf((i15 >> 12) & 14));
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1341526310);
            if (function6 != null) {
                androidx.compose.ui.JQAVH jqavhIvfTYNl2 = androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, "Trailing").ivfTYNl(androidx.compose.material3.internal.XR9Xco.qLLw0g());
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl2);
                Function0 function0EszJ2B0a3 = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR.dUI84());
                Function2 function2AXYSYCVY3 = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                function6.invoke(sFMiYaMK94T, Integer.valueOf((i15 >> 15) & 14));
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            float fOZ7qYn = androidx.compose.foundation.layout.Db8eU7XV.oZ7qYn(q5YIo2, aXWzg4r);
            float fDUI84 = androidx.compose.foundation.layout.Db8eU7XV.dUI84(q5YIo2, aXWzg4r);
            if (function5 != null) {
                i14 = 0;
                fOZ7qYn = fxz8mb.GU39Hcg.qLLw0g(RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.qLLw0g(fOZ7qYn - androidx.compose.material3.internal.XR9Xco.zPJpxWz()), fxz8mb.GU39Hcg.qLLw0g(0)));
            } else {
                i14 = 0;
            }
            float fQLLw0g = fOZ7qYn;
            if (function6 != null) {
                fDUI84 = fxz8mb.GU39Hcg.qLLw0g(RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.qLLw0g(fDUI84 - androidx.compose.material3.internal.XR9Xco.zPJpxWz()), fxz8mb.GU39Hcg.qLLw0g(i14)));
            }
            sFMiYaMK94T.rJCQt16(1341556924);
            if (function7 != null) {
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, "Prefix"), androidx.compose.material3.internal.XR9Xco.yxejkub(), 0.0f, 2, null), null, false, 3, null), fQLLw0g, 0.0f, androidx.compose.material3.internal.XR9Xco.mTWLV(), 0.0f, 10, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
                Function0 function0EszJ2B0a4 = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn3, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR.dUI84());
                Function2 function2AXYSYCVY4 = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                function7.invoke(sFMiYaMK94T, Integer.valueOf((i15 >> 18) & 14));
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1341568890);
            if (function8 != null) {
                float f12 = fDUI84;
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, "Suffix"), androidx.compose.material3.internal.XR9Xco.yxejkub(), 0.0f, 2, null), null, false, 3, null), androidx.compose.material3.internal.XR9Xco.mTWLV(), 0.0f, f12, 0.0f, 10, null);
                f11 = f12;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
                Function0 function0EszJ2B0a5 = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn4, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR.dUI84());
                Function2 function2AXYSYCVY5 = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                function8.invoke(sFMiYaMK94T, Integer.valueOf((i15 >> 21) & 14));
                sFMiYaMK94T.dUI84();
            } else {
                f11 = fDUI84;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1341581092);
            if (function3 != null) {
                androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, "Label"), fxz8mb.HicDZW.eLbhX59K(androidx.compose.material3.internal.XR9Xco.yxejkub(), androidx.compose.material3.internal.XR9Xco.uTIfLNK0(), f10), 0.0f, 2, null), null, false, 3, null), fQLLw0g, 0.0f, f11, 0.0f, 10, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm3);
                Function0 function0EszJ2B0a6 = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a6);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdOZ7qYn5, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR.dUI84());
                Function2 function2AXYSYCVY6 = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                    sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                    sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                function3.invoke(sFMiYaMK94T, Integer.valueOf((i15 >> 6) & 14));
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(mY3jR2, androidx.compose.material3.internal.XR9Xco.yxejkub(), 0.0f, 2, null), null, false, 3, null);
            if (function7 != null) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm4 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhETQUrp, fQLLw0g, 0.0f, function8 == null ? f11 : fxz8mb.GU39Hcg.qLLw0g(0), 0.0f, 10, null);
            sFMiYaMK94T.rJCQt16(1341611627);
            if (function4 != null) {
                function4.invoke(androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(mY3jR2, "Hint").ivfTYNl(jqavhUYRSwDm4), sFMiYaMK94T, Integer.valueOf((i15 >> 6) & 112));
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl3 = androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(mY3jR2, "TextField").ivfTYNl(jqavhUYRSwDm4);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), true);
            int iEszJ2B0a7 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl3);
            Function0 function0EszJ2B0a7 = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a7);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a7 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, uvR31TdOZ7qYn6, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, rkdvoZZDWsfFRp7, mY3jR.dUI84());
            Function2 function2AXYSYCVY7 = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a7.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a7.sgXstV(), Integer.valueOf(iEszJ2B0a7))) {
                sFMiYaEszJ2B0a7.z3luKc(Integer.valueOf(iEszJ2B0a7));
                sFMiYaEszJ2B0a7.eLbhX59K(Integer.valueOf(iEszJ2B0a7), function2AXYSYCVY7);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, jqavhOsx7Pl0E7, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            function11 = function2;
            function11.invoke(sFMiYaMK94T, Integer.valueOf((i15 >> 3) & 14));
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1341622624);
            if (function10 != null) {
                androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Db8eU7XV.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(mY3jR2, "Supporting"), androidx.compose.material3.internal.XR9Xco.uYRSwDm(), 0.0f, 2, null), null, false, 3, null), LzHtV.aXYSYCVY(LzHtV.eszJ2B0a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                int iEszJ2B0a8 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i);
                Function0 function0EszJ2B0a8 = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a8);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a8 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, uvR31TdOZ7qYn7, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, rkdvoZZDWsfFRp8, mY3jR.dUI84());
                Function2 function2AXYSYCVY8 = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a8.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a8.sgXstV(), Integer.valueOf(iEszJ2B0a8))) {
                    sFMiYaEszJ2B0a8.z3luKc(Integer.valueOf(iEszJ2B0a8));
                    sFMiYaEszJ2B0a8.eLbhX59K(Integer.valueOf(iEszJ2B0a8), function2AXYSYCVY8);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, jqavhOsx7Pl0E8, mY3jR.osx7Pl0E());
                function12 = function10;
                function12.invoke(sFMiYaMK94T, Integer.valueOf((i16 >> 3) & 14));
                sFMiYaMK94T.dUI84();
            } else {
                function12 = function10;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(jqavh, function11, function3, function4, function5, function6, function7, function8, z10, f10, function9, function12, q5YIo2, i10, i11));
        }
    }

    public static final int oZ7qYn(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10) {
        int i17 = i12 + i13;
        return Math.max(i10 + Math.max(i14 + i17, Math.max(i16 + i17, i15)) + i11, fxz8mb.AAnYcst.uYRSwDm(j10));
    }

    public static final int q1ORKN(int i10, int i11) {
        return i10 == Integer.MAX_VALUE ? i10 : i10 - i11;
    }

    public static final int qLLw0g(boolean z10, int i10, int i11, androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
        return z10 ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i().eszJ2B0a(cuakH3s9.sxIF4R1(), i10) : i11;
    }

    public static final void rjljd6i(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR, int i10, int i11, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.CuakH3s9 cuakH3s10, androidx.compose.ui.layout.CuakH3s9 cuakH3s11, androidx.compose.ui.layout.CuakH3s9 cuakH3s12, androidx.compose.ui.layout.CuakH3s9 cuakH3s13, androidx.compose.ui.layout.CuakH3s9 cuakH3s14, androidx.compose.ui.layout.CuakH3s9 cuakH3s15, androidx.compose.ui.layout.CuakH3s9 cuakH3s16, androidx.compose.ui.layout.CuakH3s9 cuakH3s17, boolean z10, int i12, int i13, float f10, float f11) {
        androidx.compose.ui.layout.CuakH3s9.MY3jR.qLLw0g(mY3jR, cuakH3s16, fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a(), 0.0f, 2, null);
        int iOyaOvpOs = i11 - androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s17);
        if (cuakH3s12 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s12, 0, androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i().eszJ2B0a(cuakH3s12.sxIF4R1(), iOyaOvpOs), 0.0f, 4, null);
        }
        if (cuakH3s10 != null) {
            int iEszJ2B0a = z10 ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i().eszJ2B0a(cuakH3s10.sxIF4R1(), iOyaOvpOs) : MathKt.roundToInt(androidx.compose.material3.internal.XR9Xco.jAM6dcNA() * f11);
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s10, androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s12), iEszJ2B0a - MathKt.roundToInt((iEszJ2B0a - i12) * f10), 0.0f, 4, null);
        }
        if (cuakH3s14 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s14, androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s12), i13, 0.0f, 4, null);
        }
        int iBsO5Vo = androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s12) + androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s14);
        androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s9, iBsO5Vo, i13, 0.0f, 4, null);
        if (cuakH3s11 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s11, iBsO5Vo, i13, 0.0f, 4, null);
        }
        if (cuakH3s15 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s15, (i10 - androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s13)) - cuakH3s15.yeAakhkZ(), i13, 0.0f, 4, null);
        }
        if (cuakH3s13 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s13, i10 - cuakH3s13.yeAakhkZ(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i().eszJ2B0a(cuakH3s13.sxIF4R1(), iOyaOvpOs), 0.0f, 4, null);
        }
        if (cuakH3s17 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s17, 0, iOyaOvpOs, 0.0f, 4, null);
        }
    }

    public static final void zPJpxWz(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR, int i10, int i11, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.CuakH3s9 cuakH3s10, androidx.compose.ui.layout.CuakH3s9 cuakH3s11, androidx.compose.ui.layout.CuakH3s9 cuakH3s12, androidx.compose.ui.layout.CuakH3s9 cuakH3s13, androidx.compose.ui.layout.CuakH3s9 cuakH3s14, androidx.compose.ui.layout.CuakH3s9 cuakH3s15, androidx.compose.ui.layout.CuakH3s9 cuakH3s16, boolean z10, float f10, androidx.compose.foundation.layout.Q5YIo q5YIo) {
        androidx.compose.ui.layout.CuakH3s9.MY3jR.qLLw0g(mY3jR, cuakH3s15, fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a(), 0.0f, 2, null);
        int iOyaOvpOs = i11 - androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s16);
        int iRoundToInt = MathKt.roundToInt(q5YIo.zDWsfFRp() * f10);
        if (cuakH3s11 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s11, 0, androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i().eszJ2B0a(cuakH3s11.sxIF4R1(), iOyaOvpOs), 0.0f, 4, null);
        }
        if (cuakH3s13 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s13, androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s11), qLLw0g(z10, iOyaOvpOs, iRoundToInt, cuakH3s13), 0.0f, 4, null);
        }
        int iBsO5Vo = androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s13) + androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s11);
        androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s9, iBsO5Vo, qLLw0g(z10, iOyaOvpOs, iRoundToInt, cuakH3s9), 0.0f, 4, null);
        if (cuakH3s10 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s10, iBsO5Vo, qLLw0g(z10, iOyaOvpOs, iRoundToInt, cuakH3s10), 0.0f, 4, null);
        }
        if (cuakH3s14 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s14, (i10 - androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s12)) - cuakH3s14.yeAakhkZ(), qLLw0g(z10, iOyaOvpOs, iRoundToInt, cuakH3s14), 0.0f, 4, null);
        }
        if (cuakH3s12 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s12, i10 - cuakH3s12.yeAakhkZ(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i().eszJ2B0a(cuakH3s12.sxIF4R1(), iOyaOvpOs), 0.0f, 4, null);
        }
        if (cuakH3s16 != null) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s16, 0, iOyaOvpOs, 0.0f, 4, null);
        }
    }
}
