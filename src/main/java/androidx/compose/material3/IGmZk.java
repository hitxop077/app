package androidx.compose.material3;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.WEiZIW;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IGmZk {
    public static final float aXYSYCVY;
    public static final androidx.compose.foundation.layout.Q5YIo dUI84;
    public static final float eszJ2B0a;
    public static final float ivfTYNl;
    public static final float oZ7qYn;
    public static final float osx7Pl0E;
    public static final float q1ORKN;
    public static final float qLLw0g;
    public static final float rjljd6i;
    public static final float uTIfLNK0;
    public static final float uYRSwDm;
    public static final float zPJpxWz;
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(40);
    public static final float zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(200);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ boolean $enableUserInput;
        final /* synthetic */ boolean $focusable;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ androidx.compose.ui.window.Gyx10a $positionProvider;
        final /* synthetic */ HTDmd $state;
        final /* synthetic */ Function3<FtzTzIH2, androidx.compose.runtime.SFMiYa, Integer, Unit> $tooltip;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(androidx.compose.ui.window.Gyx10a gyx10a, Function3<? super FtzTzIH2, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, HTDmd hTDmd, androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.$positionProvider = gyx10a;
            this.$tooltip = function3;
            this.$state = hTDmd;
            this.$modifier = jqavh;
            this.$focusable = z10;
            this.$enableUserInput = z11;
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
            IGmZk.eszJ2B0a(this.$positionProvider, this.$tooltip, this.$state, this.$modifier, this.$focusable, this.$enableUserInput, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $anchorBounds;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $anchorBounds;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                super(1);
                this.$anchorBounds = fjjWA4N;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.Jg4Z0Io9) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
                this.$anchorBounds.setValue(jg4Z0Io9);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(androidx.compose.runtime.FjjWA4N fjjWA4N, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$anchorBounds = fjjWA4N;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.$anchorBounds;
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(fjjWA4N);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.layout.AL02fFI.eszJ2B0a(mY3jR, (Function1) objSgXstV);
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$content;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            function2.invoke(sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ HUx1xD $scope;
        final /* synthetic */ Function3<FtzTzIH2, androidx.compose.runtime.SFMiYa, Integer, Unit> $tooltip;
        final /* synthetic */ androidx.compose.animation.core.ROakya $transition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(androidx.compose.animation.core.ROakya rOakya, Function3<? super FtzTzIH2, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, HUx1xD hUx1xD) {
            super(2);
            this.$transition = rOakya;
            this.$tooltip = function3;
            this.$scope = hUx1xD;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = IGmZk.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, this.$transition);
            Function3<FtzTzIH2, androidx.compose.runtime.SFMiYa, Integer, Unit> function3 = this.$tooltip;
            HUx1xD hUx1xD = this.$scope;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            function3.invoke(hUx1xD, sFMiYa, 6);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.animation.core.ROakya $transition$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.compose.animation.core.ROakya rOakya) {
            super(1);
            this.$transition$inlined = rOakya;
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
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $anchorBounds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            super(0);
            this.$anchorBounds = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.layout.Jg4Z0Io9 invoke() {
            return (androidx.compose.ui.layout.Jg4Z0Io9) this.$anchorBounds.getValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function3 {
        final /* synthetic */ androidx.compose.animation.core.ROakya $transition;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function3 {
            public static final AAnYcst INSTANCE = new AAnYcst();

            public AAnYcst() {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.animation.core.ROakya.AAnYcst) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.animation.core.EY5bX invoke(androidx.compose.animation.core.ROakya.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                sFMiYa.rJCQt16(386845748);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(386845748, i10, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:587)");
                }
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = aAnYcst.eszJ2B0a(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null) : androidx.compose.animation.core.JQAVH.uYRSwDm(75, 0, androidx.compose.animation.core.ZKBAd.osx7Pl0E(), 2, null);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYa.uYRSwDm();
                return ajKBkUYRSwDm;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function3 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.animation.core.ROakya.AAnYcst) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.animation.core.EY5bX invoke(androidx.compose.animation.core.ROakya.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                sFMiYa.rJCQt16(-281714272);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-281714272, i10, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:609)");
                }
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = aAnYcst.eszJ2B0a(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null) : androidx.compose.animation.core.JQAVH.uYRSwDm(75, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYa.uYRSwDm();
                return ajKBkUYRSwDm;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(androidx.compose.animation.core.ROakya rOakya) {
            super(3);
            this.$transition = rOakya;
        }

        private static final float invoke$lambda$1(QwG7ExJ qwG7ExJ) {
            return ((Number) qwG7ExJ.getValue()).floatValue();
        }

        private static final float invoke$lambda$3(QwG7ExJ qwG7ExJ) {
            return ((Number) qwG7ExJ.getValue()).floatValue();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-1498516085);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1498516085, i10, -1, "androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:584)");
            }
            androidx.compose.animation.core.ROakya rOakya = this.$transition;
            AAnYcst aAnYcst = AAnYcst.INSTANCE;
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            androidx.compose.animation.core.Wg91SLQ wg91SLQRjljd6i = androidx.compose.animation.core.FjjWA4N.rjljd6i(floatCompanionObject);
            boolean zBooleanValue = ((Boolean) rOakya.oZ7qYn()).booleanValue();
            sFMiYa.rJCQt16(-1553362193);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:603)");
            }
            float f10 = zBooleanValue ? 1.0f : 0.8f;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            Float fValueOf = Float.valueOf(f10);
            boolean zBooleanValue2 = ((Boolean) rOakya.mTWLV()).booleanValue();
            sFMiYa.rJCQt16(-1553362193);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:603)");
            }
            float f11 = zBooleanValue2 ? 1.0f : 0.8f;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            QwG7ExJ qwG7ExJELbhX59K = androidx.compose.animation.core.CPitRVD.eLbhX59K(rOakya, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.EY5bX) aAnYcst.invoke(rOakya.uYRSwDm(), sFMiYa, 0), wg91SLQRjljd6i, "tooltip transition: scaling", sFMiYa, 196608);
            androidx.compose.animation.core.ROakya rOakya2 = this.$transition;
            MY3jR mY3jR = MY3jR.INSTANCE;
            androidx.compose.animation.core.Wg91SLQ wg91SLQRjljd6i2 = androidx.compose.animation.core.FjjWA4N.rjljd6i(floatCompanionObject);
            boolean zBooleanValue3 = ((Boolean) rOakya2.oZ7qYn()).booleanValue();
            sFMiYa.rJCQt16(2073045083);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:619)");
            }
            float f12 = zBooleanValue3 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            Float fValueOf2 = Float.valueOf(f12);
            boolean zBooleanValue4 = ((Boolean) rOakya2.mTWLV()).booleanValue();
            sFMiYa.rJCQt16(2073045083);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:619)");
            }
            float f13 = zBooleanValue4 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.graphics.WEiZIW.eLbhX59K(jqavh, invoke$lambda$1(qwG7ExJELbhX59K), invoke$lambda$1(qwG7ExJELbhX59K), invoke$lambda$3(androidx.compose.animation.core.CPitRVD.eLbhX59K(rOakya2, fValueOf2, Float.valueOf(f13), (androidx.compose.animation.core.EY5bX) mY3jR.invoke(rOakya2.uYRSwDm(), sFMiYa, 0), wg91SLQRjljd6i2, "tooltip transition: alpha", sFMiYa, 196608)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhELbhX59K;
        }
    }

    static {
        float f10 = 4;
        eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(f10);
        float f11 = 24;
        aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(f11);
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
        ivfTYNl = fQLLw0g;
        float f12 = 8;
        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f12);
        osx7Pl0E = fQLLw0g2;
        dUI84 = androidx.compose.foundation.layout.Db8eU7XV.aXYSYCVY(fQLLw0g2, fQLLw0g);
        oZ7qYn = fxz8mb.GU39Hcg.qLLw0g(320);
        float f13 = 16;
        rjljd6i = fxz8mb.GU39Hcg.qLLw0g(f13);
        zPJpxWz = fxz8mb.GU39Hcg.qLLw0g(28);
        qLLw0g = fxz8mb.GU39Hcg.qLLw0g(f11);
        q1ORKN = fxz8mb.GU39Hcg.qLLw0g(f13);
        uTIfLNK0 = fxz8mb.GU39Hcg.qLLw0g(36);
        uYRSwDm = fxz8mb.GU39Hcg.qLLw0g(f12);
    }

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.animation.core.ROakya rOakya) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new N1vNRFSd(rOakya) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a(), new XbU7b(rOakya));
    }

    public static final float dUI84() {
        return oZ7qYn;
    }

    public static final float eLbhX59K() {
        return uYRSwDm;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0131  */
    /* JADX WARN: Code duplicated, block: B:104:0x017f  */
    /* JADX WARN: Code duplicated, block: B:108:0x018b  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:98:0x011c  */
    public static final void eszJ2B0a(androidx.compose.ui.window.Gyx10a gyx10a, Function3 function3, HTDmd hTDmd, androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        androidx.compose.ui.window.Gyx10a gyx10a2;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        boolean z12;
        int i14;
        int i15;
        boolean z13;
        int i16;
        int i17;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        androidx.compose.ui.JQAVH jqavh4;
        boolean z14;
        boolean z15;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1836749106);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            gyx10a2 = gyx10a;
        } else if ((i10 & 6) == 0) {
            gyx10a2 = gyx10a;
            i12 = (sFMiYaMK94T.mTWLV(gyx10a2) ? 4 : 2) | i10;
        } else {
            gyx10a2 = gyx10a;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(hTDmd) : sFMiYaMK94T.aNB31q(hTDmd) ? 256 : 128;
        }
        int i18 = i11 & 8;
        if (i18 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    z12 = z10;
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i14 = 8192;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        z13 = z11;
                        if (sFMiYaMK94T.rtsRj(z13)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i12 |= i17;
                    }
                    if ((599187 & i12) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if (i15 != 0) {
                            z13 = true;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                        }
                        androidx.compose.animation.core.ROakya rOakyaIvfTYNl = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        int i19 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                        boolean z16 = z12;
                        boolean z17 = z13;
                        androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z16, z17, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i19, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        z14 = z16;
                        z15 = z17;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        jqavh4 = jqavh2;
                        z14 = z12;
                        z15 = z13;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(gyx10a, function3, hTDmd, jqavh4, z14, z15, function2, i10, i11));
                    }
                }
                i12 |= 196608;
                z13 = z11;
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((599187 & i12) == 599186) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        z13 = true;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    androidx.compose.animation.core.ROakya rOakyaIvfTYNl2 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    int i110 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                    boolean z18 = z12;
                    boolean z19 = z13;
                    androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl2, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z18, z19, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i110, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    z14 = z18;
                    z15 = z19;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        z13 = true;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    androidx.compose.animation.core.ROakya rOakyaIvfTYNl3 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    int i111 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                    boolean z110 = z12;
                    boolean z111 = z13;
                    androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl3, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z110, z111, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i111, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    z14 = z110;
                    z15 = z111;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(gyx10a, function3, hTDmd, jqavh4, z14, z15, function2, i10, i11));
                }
            }
            i12 |= 24576;
            z12 = z10;
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    z13 = z11;
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((599187 & i12) == 599186) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        z13 = true;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    androidx.compose.animation.core.ROakya rOakyaIvfTYNl4 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    int i112 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                    boolean z112 = z12;
                    boolean z113 = z13;
                    androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl4, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z112, z113, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i112, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    z14 = z112;
                    z15 = z113;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        z13 = true;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    androidx.compose.animation.core.ROakya rOakyaIvfTYNl5 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    int i113 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                    boolean z114 = z12;
                    boolean z115 = z13;
                    androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl5, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z114, z115, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i113, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    z14 = z114;
                    z15 = z115;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(gyx10a, function3, hTDmd, jqavh4, z14, z15, function2, i10, i11));
                }
            }
            i12 |= 196608;
            z13 = z11;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((599187 & i12) == 599186) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                androidx.compose.animation.core.ROakya rOakyaIvfTYNl6 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                int i114 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                boolean z116 = z12;
                boolean z117 = z13;
                androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl6, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z116, z117, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i114, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                z14 = z116;
                z15 = z117;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                androidx.compose.animation.core.ROakya rOakyaIvfTYNl7 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                int i115 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                boolean z118 = z12;
                boolean z119 = z13;
                androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl7, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z118, z119, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i115, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                z14 = z118;
                z15 = z119;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(gyx10a, function3, hTDmd, jqavh4, z14, z15, function2, i10, i11));
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                z12 = z10;
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    z13 = z11;
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((599187 & i12) == 599186) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        z13 = true;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    androidx.compose.animation.core.ROakya rOakyaIvfTYNl8 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    int i116 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                    boolean z1110 = z12;
                    boolean z1111 = z13;
                    androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl8, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z1110, z1111, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i116, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    z14 = z1110;
                    z15 = z1111;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if (i15 != 0) {
                        z13 = true;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    androidx.compose.animation.core.ROakya rOakyaIvfTYNl9 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    int i117 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                    boolean z1112 = z12;
                    boolean z1113 = z13;
                    androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl9, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z1112, z1113, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i117, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    z14 = z1112;
                    z15 = z1113;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(gyx10a, function3, hTDmd, jqavh4, z14, z15, function2, i10, i11));
                }
            }
            i12 |= 196608;
            z13 = z11;
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((599187 & i12) == 599186) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                androidx.compose.animation.core.ROakya rOakyaIvfTYNl10 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                int i118 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                boolean z1114 = z12;
                boolean z1115 = z13;
                androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl10, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z1114, z1115, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i118, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                z14 = z1114;
                z15 = z1115;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                androidx.compose.animation.core.ROakya rOakyaIvfTYNl11 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                int i119 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                boolean z1116 = z12;
                boolean z1117 = z13;
                androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl11, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z1116, z1117, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i119, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                z14 = z1116;
                z15 = z1117;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(gyx10a, function3, hTDmd, jqavh4, z14, z15, function2, i10, i11));
            }
        }
        i12 |= 24576;
        z12 = z10;
        i15 = i11 & 32;
        if (i15 != 0) {
            if ((196608 & i10) == 0) {
                z13 = z11;
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((599187 & i12) == 599186) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                androidx.compose.animation.core.ROakya rOakyaIvfTYNl12 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                int i1110 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                boolean z1118 = z12;
                boolean z1119 = z13;
                androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl12, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z1118, z1119, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i1110, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                z14 = z1118;
                z15 = z1119;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                androidx.compose.animation.core.ROakya rOakyaIvfTYNl13 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                int i1111 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
                boolean z11110 = z12;
                boolean z11111 = z13;
                androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl13, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z11110, z11111, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i1111, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                z14 = z11110;
                z15 = z11111;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(gyx10a, function3, hTDmd, jqavh4, z14, z15, function2, i10, i11));
            }
        }
        i12 |= 196608;
        z13 = z11;
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(function2)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i12 |= i17;
        }
        if ((599187 & i12) == 599186) {
            if (i18 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                z12 = true;
            }
            if (i15 != 0) {
                z13 = true;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
            }
            androidx.compose.animation.core.ROakya rOakyaIvfTYNl14 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            int i1112 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
            boolean z11112 = z12;
            boolean z11113 = z13;
            androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl14, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z11112, z11113, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i1112, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            z14 = z11112;
            z15 = z11113;
        } else {
            if (i18 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                z12 = true;
            }
            if (i15 != 0) {
                z13 = true;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1836749106, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
            }
            androidx.compose.animation.core.ROakya rOakyaIvfTYNl15 = androidx.compose.animation.core.CPitRVD.ivfTYNl(hTDmd.eszJ2B0a(), "tooltip transition", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new HUx1xD(new RFQ3AA8(fjjWA4N));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            int i1113 = (i12 & 14) | 1572912 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752);
            boolean z11114 = z12;
            boolean z11115 = z13;
            androidx.compose.material3.internal.XbU7b.eszJ2B0a(gyx10a2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-149611544, true, new MY3jR(rOakyaIvfTYNl15, function3, (HUx1xD) objSgXstV2), sFMiYaMK94T, 54), hTDmd, jqavh3, z11114, z11115, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1130808188, true, new LNd998w(fjjWA4N, function2), sFMiYaMK94T, 54), sFMiYaMK94T, i1113, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            z14 = z11114;
            z15 = z11115;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(gyx10a, function3, hTDmd, jqavh4, z14, z15, function2, i10, i11));
        }
    }

    public static final float ivfTYNl() {
        return zPJpxWz;
    }

    public static final float oZ7qYn() {
        return eszJ2B0a;
    }

    public static final float osx7Pl0E() {
        return rjljd6i;
    }

    public static final androidx.compose.ui.JQAVH q1ORKN(androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11) {
        return (z10 || z11) ? androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.MY3jR.oZ7qYn(jqavh, qLLw0g, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, q1ORKN, 7, null) : androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh, 0.0f, ivfTYNl, 1, null);
    }

    public static final HTDmd qLLw0g(boolean z10, boolean z11, androidx.compose.foundation.VX4rr vX4rr, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            vX4rr = androidx.compose.material3.internal.N1vNRFSd.eszJ2B0a.eszJ2B0a();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1413230530, i10, -1, "androidx.compose.material3.rememberTooltipState (Tooltip.kt:436)");
        }
        boolean z12 = ((((i10 & 112) ^ 48) > 32 && sFMiYa.rtsRj(z11)) || (i10 & 48) == 32) | ((((i10 & 896) ^ 384) > 256 && sFMiYa.mTWLV(vX4rr)) || (i10 & 384) == 256);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new GJpNs6(z10, z11, vX4rr);
            sFMiYa.z3luKc(objSgXstV);
        }
        GJpNs6 gJpNs6 = (GJpNs6) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return gJpNs6;
    }

    public static final float rjljd6i() {
        return aXYSYCVY;
    }

    public static final float zDWsfFRp() {
        return uTIfLNK0;
    }

    public static final float zPJpxWz() {
        return eLbhX59K;
    }
}
