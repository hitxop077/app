package androidx.compose.material3.internal;

import androidx.compose.animation.BgOcqi;
import androidx.compose.animation.core.CPitRVD;
import androidx.compose.animation.core.EY5bX;
import androidx.compose.animation.core.ROakya;
import androidx.compose.foundation.layout.Q5YIo;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.HUwff;
import androidx.compose.material3.Kuh1mAB7;
import androidx.compose.material3.RNKsLmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.IDClkQ0;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.Mxizm49z;
import androidx.compose.ui.graphics.OKFkKs;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.text.ZQB7k;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.input.B7egvu;
import androidx.compose.ui.text.input.ZnYtB8l;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco {
    public static final float aXYSYCVY;
    public static final float dUI84;
    public static final float oZ7qYn;
    public static final androidx.compose.ui.JQAVH rjljd6i;
    public static final long eszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(0, 0, 0, 0);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(12);
    public static final float zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(4);
    public static final float ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(2);
    public static final float osx7Pl0E = fxz8mb.GU39Hcg.qLLw0g(24);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $container;
        final /* synthetic */ Q5YIo $contentPadding;
        final /* synthetic */ FjjWA4N $labelSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(FjjWA4N fjjWA4N, Q5YIo q5YIo, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$labelSize = fjjWA4N;
            this.$contentPadding = q5YIo;
            this.$container = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(157291737, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
            }
            androidx.compose.ui.JQAVH jqavhQ1ORKN = Kuh1mAB7.q1ORKN(androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, "Container"), new MutablePropertyReference0Impl(this.$labelSize) { // from class: androidx.compose.material3.internal.XR9Xco.AAnYcst.MY3jR
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((FjjWA4N) this.receiver).getValue();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((FjjWA4N) this.receiver).setValue(obj);
                }
            }, this.$contentPadding);
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$container;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), true);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQ1ORKN);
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
            function2.invoke(sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function0 {
        final /* synthetic */ QwG7ExJ $prefixSuffixAlpha;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(QwG7ExJ qwG7ExJ) {
            super(0);
            this.$prefixSuffixAlpha = qwG7ExJ;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((Number) this.$prefixSuffixAlpha.getValue()).floatValue() > 0.0f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function2 {
        final /* synthetic */ ZTkvew3 $bodyLarge;
        final /* synthetic */ QwG7ExJ $prefixSuffixAlpha;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $suffix;
        final /* synthetic */ long $suffixColor;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ QwG7ExJ $prefixSuffixAlpha;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QwG7ExJ qwG7ExJ) {
                super(1);
                this.$prefixSuffixAlpha = qwG7ExJ;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JmDWKvbs) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(JmDWKvbs jmDWKvbs) {
                jmDWKvbs.eLbhX59K(((Number) this.$prefixSuffixAlpha.getValue()).floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GU39Hcg(QwG7ExJ qwG7ExJ, long j10, ZTkvew3 zTkvew3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$prefixSuffixAlpha = qwG7ExJ;
            this.$suffixColor = j10;
            this.$bodyLarge = zTkvew3;
            this.$suffix = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1526229403, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:192)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean zMTWLV = sFMiYa.mTWLV(this.$prefixSuffixAlpha);
            QwG7ExJ qwG7ExJ = this.$prefixSuffixAlpha;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(qwG7ExJ);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR, (Function1) objSgXstV);
            long j10 = this.$suffixColor;
            ZTkvew3 zTkvew3 = this.$bodyLarge;
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$suffix;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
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
            XR9Xco.zDWsfFRp(j10, zTkvew3, function2, sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function1 {
        final /* synthetic */ String $defaultErrorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(String str) {
            super(1);
            this.$defaultErrorMessage = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.uYRSwDm(xR9Xco, this.$defaultErrorMessage);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function2 {
        final /* synthetic */ ZTkvew3 $bodySmall;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $it;
        final /* synthetic */ long $supportingTextColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HicDZW(long j10, ZTkvew3 zTkvew3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$supportingTextColor = j10;
            this.$bodySmall = zTkvew3;
            this.$it = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1263707005, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
            }
            XR9Xco.zDWsfFRp(this.$supportingTextColor, this.$bodySmall, this.$it, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $it;
        final /* synthetic */ long $trailingIconColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(long j10, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$trailingIconColor = j10;
            this.$it = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(2079816678, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
            }
            XR9Xco.ivfTYNl(this.$trailingIconColor, this.$it, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ ZTkvew3 $bodyLarge;
        final /* synthetic */ ZTkvew3 $bodySmall;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $it;
        final /* synthetic */ QwG7ExJ $labelContentColor;
        final /* synthetic */ float $labelProgressValue;
        final /* synthetic */ QwG7ExJ $labelTextStyleColor;
        final /* synthetic */ boolean $overrideLabelTextStyleColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(ZTkvew3 zTkvew3, ZTkvew3 zTkvew4, float f10, QwG7ExJ qwG7ExJ, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, boolean z10, QwG7ExJ qwG7ExJ2) {
            super(2);
            this.$bodyLarge = zTkvew3;
            this.$bodySmall = zTkvew4;
            this.$labelProgressValue = f10;
            this.$labelContentColor = qwG7ExJ;
            this.$it = function2;
            this.$overrideLabelTextStyleColor = z10;
            this.$labelTextStyleColor = qwG7ExJ2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1236585568, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
            }
            ZTkvew3 zTkvew3ELbhX59K = ZQB7k.eLbhX59K(this.$bodyLarge, this.$bodySmall, this.$labelProgressValue);
            boolean z10 = this.$overrideLabelTextStyleColor;
            QwG7ExJ qwG7ExJ = this.$labelTextStyleColor;
            if (z10) {
                zTkvew3ELbhX59K = ZTkvew3.ivfTYNl(zTkvew3ELbhX59K, ((ANa7XE) qwG7ExJ.getValue()).sMxPLer(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            }
            XR9Xco.zDWsfFRp(((ANa7XE) this.$labelContentColor.getValue()).sMxPLer(), zTkvew3ELbhX59K, this.$it, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function0 {
        final /* synthetic */ QwG7ExJ $placeholderAlpha;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(QwG7ExJ qwG7ExJ) {
            super(0);
            this.$placeholderAlpha = qwG7ExJ;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((Number) this.$placeholderAlpha.getValue()).floatValue() > 0.0f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ float $labelProgressValue;
        final /* synthetic */ FjjWA4N $labelSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, FjjWA4N fjjWA4N) {
            super(1);
            this.$labelProgressValue = f10;
            this.$labelSize = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m172invokeuvyYCjk(((fu36n3.VVpVRy) obj).uTIfLNK0());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-uvyYCjk, reason: not valid java name */
        public final void m172invokeuvyYCjk(long j10) {
            float fRjljd6i = fu36n3.VVpVRy.rjljd6i(j10) * this.$labelProgressValue;
            float fDUI84 = fu36n3.VVpVRy.dUI84(j10) * this.$labelProgressValue;
            if (fu36n3.VVpVRy.rjljd6i(((fu36n3.VVpVRy) this.$labelSize.getValue()).uTIfLNK0()) == fRjljd6i && fu36n3.VVpVRy.dUI84(((fu36n3.VVpVRy) this.$labelSize.getValue()).uTIfLNK0()) == fDUI84) {
                return;
            }
            this.$labelSize.setValue(fu36n3.VVpVRy.eLbhX59K(fu36n3.SFMiYa.eszJ2B0a(fRjljd6i, fDUI84)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $it;
        final /* synthetic */ long $leadingIconColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(long j10, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$leadingIconColor = j10;
            this.$it = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-130107406, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
            }
            XR9Xco.ivfTYNl(this.$leadingIconColor, this.$it, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function1 {
        final /* synthetic */ IDClkQ0 $color;
        final /* synthetic */ H2DWl $shape;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ IDClkQ0 $color;
            final /* synthetic */ OKFkKs $outline;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(OKFkKs oKFkKs, IDClkQ0 iDClkQ0) {
                super(1);
                this.$outline = oKFkKs;
                this.$color = iDClkQ0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
                Mxizm49z.zDWsfFRp(xbU7b, this.$outline, this.$color.mo143invoke0d7_KjU(), 0.0f, null, null, 0, 60, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(H2DWl h2DWl, IDClkQ0 iDClkQ0) {
            super(1);
            this.$shape = h2DWl;
            this.$color = iDClkQ0;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.ui.draw.Bv3FS invoke(androidx.compose.ui.draw.W7Cnq5 w7Cnq5) {
            return w7Cnq5.yxejkub(new MY3jR(this.$shape.eszJ2B0a(w7Cnq5.eszJ2B0a(), w7Cnq5.getLayoutDirection(), w7Cnq5), this.$color));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $container;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$container = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1750327932, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.layout.H8UuVVi.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, "Container");
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$container;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), true);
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
            function2.invoke(sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;
        final /* synthetic */ ZTkvew3 $textStyle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SFMiYa(long j10, ZTkvew3 zTkvew3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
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
            XR9Xco.zDWsfFRp(this.$contentColor, this.$textStyle, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public U080F(long j10, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$contentColor = j10;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            XR9Xco.ivfTYNl(this.$contentColor, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class VI3TfJlk {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AliKj1I.values().length];
            try {
                iArr[AliKj1I.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AliKj1I.Outlined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[androidx.compose.material3.internal.VVpVRy.values().length];
            try {
                iArr2[androidx.compose.material3.internal.VVpVRy.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[androidx.compose.material3.internal.VVpVRy.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[androidx.compose.material3.internal.VVpVRy.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$default;
        final /* synthetic */ HUwff $colors;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $container;
        final /* synthetic */ Q5YIo $contentPadding;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $innerTextField;
        final /* synthetic */ androidx.compose.foundation.interaction.Lx1jI $interactionSource;
        final /* synthetic */ boolean $isError;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $label;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $leadingIcon;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $placeholder;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $prefix;
        final /* synthetic */ boolean $singleLine;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $suffix;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $supportingText;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $trailingIcon;
        final /* synthetic */ AliKj1I $type;
        final /* synthetic */ String $value;
        final /* synthetic */ B7egvu $visualTransformation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VVpVRy(AliKj1I aliKj1I, String str, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, B7egvu b7egvu, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function5, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function6, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function7, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function8, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function9, boolean z10, boolean z11, boolean z12, androidx.compose.foundation.interaction.Lx1jI lx1jI, Q5YIo q5YIo, HUwff hUwff, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function10, int i10, int i11, int i12) {
            super(2);
            this.$type = aliKj1I;
            this.$value = str;
            this.$innerTextField = function2;
            this.$visualTransformation = b7egvu;
            this.$label = function3;
            this.$placeholder = function4;
            this.$leadingIcon = function5;
            this.$trailingIcon = function6;
            this.$prefix = function7;
            this.$suffix = function8;
            this.$supportingText = function9;
            this.$singleLine = z10;
            this.$enabled = z11;
            this.$isError = z12;
            this.$interactionSource = lx1jI;
            this.$contentPadding = q5YIo;
            this.$colors = hUwff;
            this.$container = function10;
            this.$$changed = i10;
            this.$$changed1 = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            XR9Xco.eszJ2B0a(this.$type, this.$value, this.$innerTextField, this.$visualTransformation, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$singleLine, this.$enabled, this.$isError, this.$interactionSource, this.$contentPadding, this.$colors, this.$container, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), FOuNY.eszJ2B0a(this.$$changed1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function2 {
        final /* synthetic */ ZTkvew3 $bodyLarge;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $prefix;
        final /* synthetic */ long $prefixColor;
        final /* synthetic */ QwG7ExJ $prefixSuffixAlpha;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ QwG7ExJ $prefixSuffixAlpha;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QwG7ExJ qwG7ExJ) {
                super(1);
                this.$prefixSuffixAlpha = qwG7ExJ;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JmDWKvbs) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(JmDWKvbs jmDWKvbs) {
                jmDWKvbs.eLbhX59K(((Number) this.$prefixSuffixAlpha.getValue()).floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(QwG7ExJ qwG7ExJ, long j10, ZTkvew3 zTkvew3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(2);
            this.$prefixSuffixAlpha = qwG7ExJ;
            this.$prefixColor = j10;
            this.$bodyLarge = zTkvew3;
            this.$prefix = function2;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(274398694, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:178)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean zMTWLV = sFMiYa.mTWLV(this.$prefixSuffixAlpha);
            QwG7ExJ qwG7ExJ = this.$prefixSuffixAlpha;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(qwG7ExJ);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR, (Function1) objSgXstV);
            long j10 = this.$prefixColor;
            ZTkvew3 zTkvew3 = this.$bodyLarge;
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$prefix;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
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
            XR9Xco.zDWsfFRp(j10, zTkvew3, function2, sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function3 {
        final /* synthetic */ ZTkvew3 $bodyLarge;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $placeholder;
        final /* synthetic */ QwG7ExJ $placeholderAlpha;
        final /* synthetic */ long $placeholderColor;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ QwG7ExJ $placeholderAlpha;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QwG7ExJ qwG7ExJ) {
                super(1);
                this.$placeholderAlpha = qwG7ExJ;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JmDWKvbs) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(JmDWKvbs jmDWKvbs) {
                jmDWKvbs.eLbhX59K(((Number) this.$placeholderAlpha.getValue()).floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(QwG7ExJ qwG7ExJ, long j10, ZTkvew3 zTkvew3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
            super(3);
            this.$placeholderAlpha = qwG7ExJ;
            this.$placeholderColor = j10;
            this.$bodyLarge = zTkvew3;
            this.$placeholder = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= sFMiYa.mTWLV(jqavh) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-660524084, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:161)");
            }
            boolean zMTWLV = sFMiYa.mTWLV(this.$placeholderAlpha);
            QwG7ExJ qwG7ExJ = this.$placeholderAlpha;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(qwG7ExJ);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavh, (Function1) objSgXstV);
            long j10 = this.$placeholderColor;
            ZTkvew3 zTkvew3 = this.$bodyLarge;
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$placeholder;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhEszJ2B0a);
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
            XR9Xco.zDWsfFRp(j10, zTkvew3, function2, sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    static {
        float f10 = 16;
        aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(f10);
        dUI84 = fxz8mb.GU39Hcg.qLLw0g(f10);
        oZ7qYn = fxz8mb.GU39Hcg.qLLw0g(f10);
        float f11 = 48;
        rjljd6i = Wg91SLQ.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11));
    }

    public static final boolean aXYSYCVY(QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final int bsO5Vo(CuakH3s9 cuakH3s9) {
        if (cuakH3s9 != null) {
            return cuakH3s9.yeAakhkZ();
        }
        return 0;
    }

    public static final boolean eLbhX59K(QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0149  */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0157  */
    /* JADX WARN: Code duplicated, block: B:106:0x015a  */
    /* JADX WARN: Code duplicated, block: B:108:0x015f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0168  */
    /* JADX WARN: Code duplicated, block: B:112:0x016d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0173  */
    /* JADX WARN: Code duplicated, block: B:117:0x017a  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0185  */
    /* JADX WARN: Code duplicated, block: B:124:0x018c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0190  */
    /* JADX WARN: Code duplicated, block: B:128:0x019a  */
    /* JADX WARN: Code duplicated, block: B:130:0x019f  */
    /* JADX WARN: Code duplicated, block: B:133:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:150:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:159:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:163:0x0205  */
    /* JADX WARN: Code duplicated, block: B:164:0x0208  */
    /* JADX WARN: Code duplicated, block: B:168:0x0212  */
    /* JADX WARN: Code duplicated, block: B:169:0x0215  */
    /* JADX WARN: Code duplicated, block: B:171:0x0219  */
    /* JADX WARN: Code duplicated, block: B:173:0x021f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0222  */
    /* JADX WARN: Code duplicated, block: B:178:0x0229  */
    /* JADX WARN: Code duplicated, block: B:179:0x022c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0230  */
    /* JADX WARN: Code duplicated, block: B:183:0x0236  */
    /* JADX WARN: Code duplicated, block: B:184:0x0239  */
    /* JADX WARN: Code duplicated, block: B:188:0x0240  */
    /* JADX WARN: Code duplicated, block: B:189:0x0243  */
    /* JADX WARN: Code duplicated, block: B:191:0x0247  */
    /* JADX WARN: Code duplicated, block: B:193:0x024d  */
    /* JADX WARN: Code duplicated, block: B:194:0x0250  */
    /* JADX WARN: Code duplicated, block: B:204:0x0284 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x0286  */
    /* JADX WARN: Code duplicated, block: B:206:0x0288  */
    /* JADX WARN: Code duplicated, block: B:208:0x028c  */
    /* JADX WARN: Code duplicated, block: B:209:0x028e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0292  */
    /* JADX WARN: Code duplicated, block: B:212:0x0294  */
    /* JADX WARN: Code duplicated, block: B:214:0x0298  */
    /* JADX WARN: Code duplicated, block: B:215:0x029b  */
    /* JADX WARN: Code duplicated, block: B:217:0x029f  */
    /* JADX WARN: Code duplicated, block: B:218:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:220:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:222:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:224:0x02af  */
    /* JADX WARN: Code duplicated, block: B:225:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:227:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:228:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:230:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:231:0x02be  */
    /* JADX WARN: Code duplicated, block: B:234:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:237:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:238:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:241:0x02df  */
    /* JADX WARN: Code duplicated, block: B:242:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:245:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:247:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:250:0x032f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0336  */
    /* JADX WARN: Code duplicated, block: B:254:0x033c  */
    /* JADX WARN: Code duplicated, block: B:255:0x033f  */
    /* JADX WARN: Code duplicated, block: B:258:0x0370  */
    /* JADX WARN: Code duplicated, block: B:260:0x037e  */
    /* JADX WARN: Code duplicated, block: B:268:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:274:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:279:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:281:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:284:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:285:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:288:0x0411  */
    /* JADX WARN: Code duplicated, block: B:290:0x0415 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x0417  */
    /* JADX WARN: Code duplicated, block: B:292:0x041a  */
    /* JADX WARN: Code duplicated, block: B:294:0x0420  */
    /* JADX WARN: Code duplicated, block: B:297:0x0427  */
    /* JADX WARN: Code duplicated, block: B:300:0x0445  */
    /* JADX WARN: Code duplicated, block: B:301:0x0451  */
    /* JADX WARN: Code duplicated, block: B:304:0x045e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0461  */
    /* JADX WARN: Code duplicated, block: B:308:0x0464  */
    /* JADX WARN: Code duplicated, block: B:309:0x0467  */
    /* JADX WARN: Code duplicated, block: B:311:0x046d  */
    /* JADX WARN: Code duplicated, block: B:314:0x0474  */
    /* JADX WARN: Code duplicated, block: B:317:0x04be  */
    /* JADX WARN: Code duplicated, block: B:318:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:321:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:323:0x04da  */
    /* JADX WARN: Code duplicated, block: B:326:0x04df  */
    /* JADX WARN: Code duplicated, block: B:328:0x04e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:330:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:333:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:336:0x050c  */
    /* JADX WARN: Code duplicated, block: B:337:0x0518  */
    /* JADX WARN: Code duplicated, block: B:340:0x0525  */
    /* JADX WARN: Code duplicated, block: B:342:0x0528  */
    /* JADX WARN: Code duplicated, block: B:345:0x052d  */
    /* JADX WARN: Code duplicated, block: B:347:0x0533 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:349:0x0536  */
    /* JADX WARN: Code duplicated, block: B:352:0x053e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0586  */
    /* JADX WARN: Code duplicated, block: B:356:0x0592  */
    /* JADX WARN: Code duplicated, block: B:359:0x059f  */
    /* JADX WARN: Code duplicated, block: B:361:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:363:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:364:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:366:0x05ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:367:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:370:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:373:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:374:0x05df  */
    /* JADX WARN: Code duplicated, block: B:377:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:379:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:382:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:384:0x05f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:385:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:388:0x0603  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:391:0x0649  */
    /* JADX WARN: Code duplicated, block: B:394:0x0657  */
    /* JADX WARN: Code duplicated, block: B:395:0x065a  */
    /* JADX WARN: Code duplicated, block: B:398:0x0662  */
    /* JADX WARN: Code duplicated, block: B:401:0x0676  */
    /* JADX WARN: Code duplicated, block: B:403:0x067e  */
    /* JADX WARN: Code duplicated, block: B:406:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:409:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:410:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:413:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:416:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:419:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:420:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:423:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:426:0x073a  */
    /* JADX WARN: Code duplicated, block: B:427:0x0742  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:430:0x074a  */
    /* JADX WARN: Code duplicated, block: B:433:0x075e  */
    /* JADX WARN: Code duplicated, block: B:435:0x0766  */
    /* JADX WARN: Code duplicated, block: B:438:0x078a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:441:0x0795  */
    /* JADX WARN: Code duplicated, block: B:444:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:445:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:448:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:451:0x0804  */
    /* JADX WARN: Code duplicated, block: B:452:0x0809  */
    /* JADX WARN: Code duplicated, block: B:455:0x083d  */
    /* JADX WARN: Code duplicated, block: B:458:0x0857  */
    /* JADX WARN: Code duplicated, block: B:463:0x0881  */
    /* JADX WARN: Code duplicated, block: B:466:0x0896  */
    /* JADX WARN: Code duplicated, block: B:469:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:472:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:475:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:478:0x0916  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:481:0x0928  */
    /* JADX WARN: Code duplicated, block: B:482:0x092d  */
    /* JADX WARN: Code duplicated, block: B:485:0x094f  */
    /* JADX WARN: Code duplicated, block: B:486:0x0954  */
    /* JADX WARN: Code duplicated, block: B:489:0x0975  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:490:0x0979  */
    /* JADX WARN: Code duplicated, block: B:493:0x0996  */
    /* JADX WARN: Code duplicated, block: B:495:0x0999  */
    /* JADX WARN: Code duplicated, block: B:496:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:498:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:501:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:503:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:505:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:508:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:512:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:514:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    /* JADX WARN: Code duplicated, block: B:80:0x0108  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0114  */
    /* JADX WARN: Code duplicated, block: B:85:0x0117  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:90:0x0127  */
    /* JADX WARN: Code duplicated, block: B:92:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0133  */
    /* JADX WARN: Code duplicated, block: B:95:0x0136  */
    /* JADX WARN: Code duplicated, block: B:99:0x0140  */
    public static final void eszJ2B0a(AliKj1I aliKj1I, String str, Function2 function2, B7egvu b7egvu, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, boolean z10, boolean z11, boolean z12, androidx.compose.foundation.interaction.Lx1jI lx1jI, Q5YIo q5YIo, HUwff hUwff, Function2 function10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        Function2 function11;
        Function2 function12;
        Function2 function13;
        Function2 function14;
        Function2 function15;
        Function2 function16;
        Function2 function17;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Object objSgXstV;
        String strQLLw0g;
        boolean zBooleanValue;
        androidx.compose.material3.internal.VVpVRy vVpVRy;
        long jOsx7Pl0E;
        int i41;
        ZTkvew3 zTkvew3EszJ2B0a;
        ZTkvew3 zTkvew3ELbhX59K;
        ANa7XE.MY3jR mY3jR;
        Function2 function18;
        Function2 function19;
        boolean z19;
        long jZPJpxWz;
        long jZPJpxWz2;
        boolean z20;
        boolean z21;
        boolean z22;
        long j10;
        int[] iArr;
        int i42;
        float f10;
        float f11;
        int i43;
        float f12;
        int i44;
        float f13;
        int i45;
        float f14;
        QwG7ExJ qwG7ExJELbhX59K;
        int i46;
        float f15;
        int i47;
        QwG7ExJ qwG7ExJELbhX59K2;
        androidx.compose.material3.internal.VVpVRy vVpVRy2;
        long j11;
        androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8JAM6dcNA;
        boolean zMTWLV;
        Object objSgXstV2;
        androidx.compose.material3.internal.VVpVRy vVpVRy3;
        long j12;
        androidx.compose.material3.internal.VVpVRy vVpVRy4;
        long j13;
        QwG7ExJ qwG7ExJELbhX59K3;
        androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8JAM6dcNA2;
        boolean zMTWLV2;
        Object objSgXstV3;
        int i48;
        QwG7ExJ qwG7ExJELbhX59K4;
        float fFloatValue;
        ZTkvew3 zTkvew3;
        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl;
        Object objSgXstV4;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2;
        Function2 function20;
        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl2;
        Object objSgXstV5;
        QwG7ExJ qwG7ExJ;
        Function2 function21;
        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl3;
        Function2 function22;
        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl4;
        long jDUI84;
        char c10;
        boolean z23;
        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl5;
        androidx.compose.runtime.internal.MY3jR mY3jR3;
        long jUYRSwDm;
        Function2 function23;
        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl6;
        long jQLLw0g;
        Function2 function24;
        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl7;
        int i49;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        boolean z24;
        Function2 function25;
        Function2 function26;
        Function2 function27;
        Function2 function28;
        boolean z25;
        Function2 function29;
        boolean z26;
        boolean z27;
        Function2 function30;
        Object objSgXstV6;
        FjjWA4N fjjWA4N;
        boolean zOyaOvpOs;
        Object objSgXstV7;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1514469103);
        if ((i12 & 1) != 0) {
            i14 = i10 | 6;
            i13 = 2;
        } else if ((i10 & 6) == 0) {
            i13 = 2;
            i14 = i10 | (sFMiYaMK94T.mTWLV(aliKj1I) ? 4 : 2);
        } else {
            i13 = 2;
            i14 = i10;
        }
        if ((i12 & 2) != 0) {
            i14 |= 48;
        } else if ((i10 & 48) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        int i50 = i14;
        if ((i12 & 4) == 0) {
            if ((i10 & 384) == 0) {
                i50 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
            }
            if ((i12 & 8) != 0) {
                i50 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.mTWLV(b7egvu)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i50 |= i15;
            }
            if ((i12 & 16) != 0) {
                i50 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i50 |= i16;
            }
            i17 = i12 & 32;
            if (i17 != 0) {
                i50 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i50 |= i18;
            }
            i19 = i12 & 64;
            if (i19 != 0) {
                i50 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function5)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i50 |= i20;
            }
            i21 = i12 & 128;
            if (i21 != 0) {
                i50 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function6)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i50 |= i22;
            }
            i23 = i12 & 256;
            if (i23 != 0) {
                i50 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(function7)) {
                    i24 = 67108864;
                } else {
                    i24 = 33554432;
                }
                i50 |= i24;
            }
            i25 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i25 != 0) {
                i50 |= 805306368;
            } else if ((i10 & 805306368) != 0) {
                if (sFMiYaMK94T.aNB31q(function8)) {
                    i26 = 536870912;
                } else {
                    i26 = 268435456;
                }
                i50 |= i26;
            }
            i27 = i12 & RedirectTrail.MAX_SERIALIZED_LEN;
            if (i27 != 0) {
                i28 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                i28 = i11 | (sFMiYaMK94T.aNB31q(function9) ? 4 : i13);
            } else {
                i28 = i11;
            }
            i29 = i12 & EmiUtil.EMI_PLAN_REQUEST_CODE;
            if (i29 != 0) {
                i28 |= 48;
            } else if ((i11 & 48) != 0) {
                i28 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
            }
            i30 = i28;
            i31 = i12 & 4096;
            if (i31 != 0) {
                i33 = i30 | 384;
            } else {
                i32 = i30;
                if ((i11 & 384) != 0) {
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i34 = 256;
                    } else {
                        i34 = 128;
                    }
                    i32 |= i34;
                }
                i33 = i32;
            }
            i35 = i12 & 8192;
            if (i35 != 0) {
                i33 |= 3072;
            } else if ((i11 & 3072) != 0) {
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i36 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i36 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i33 |= i36;
            }
            if ((i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0) {
                i33 |= 24576;
            } else if ((i11 & 24576) == 0) {
                if (sFMiYaMK94T.mTWLV(lx1jI)) {
                    i37 = 16384;
                } else {
                    i37 = 8192;
                }
                i33 |= i37;
            }
            if ((32768 & i12) != 0) {
                i33 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(q5YIo)) {
                    i38 = 131072;
                } else {
                    i38 = 65536;
                }
                i33 |= i38;
            }
            if ((i12 & 65536) != 0) {
                i33 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(hUwff)) {
                    i39 = 1048576;
                } else {
                    i39 = 524288;
                }
                i33 |= i39;
            }
            if ((i12 & 131072) != 0) {
                i33 |= 12582912;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function10)) {
                    i40 = 8388608;
                } else {
                    i40 = 4194304;
                }
                i33 |= i40;
            }
            if ((306783379 & i50) != 306783378 && (4793491 & i33) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                function25 = function4;
                function27 = function5;
                function29 = function6;
                function26 = function7;
                function30 = function8;
                function28 = function9;
                z27 = z11;
                z26 = z12;
                sFMiYa2 = sFMiYaMK94T;
                z25 = z10;
            } else {
                if (i17 != 0) {
                    function11 = null;
                } else {
                    function11 = function4;
                }
                if (i19 != 0) {
                    function12 = null;
                } else {
                    function12 = function5;
                }
                if (i21 != 0) {
                    function13 = null;
                } else {
                    function13 = function6;
                }
                if (i23 != 0) {
                    function14 = null;
                } else {
                    function14 = function7;
                }
                if (i25 != 0) {
                    function15 = null;
                } else {
                    function15 = function8;
                }
                if (i27 != 0) {
                    function16 = null;
                } else {
                    function16 = function9;
                }
                function17 = function11;
                if (i29 != 0) {
                    z13 = false;
                } else {
                    z13 = z10;
                }
                if (i31 != 0) {
                    z14 = true;
                } else {
                    z14 = z11;
                }
                if (i35 != 0) {
                    z15 = false;
                } else {
                    z15 = z12;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1514469103, i50, i33, "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:96)");
                }
                if ((i50 & 112) == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z28 = z16;
                if ((i50 & 7168) == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = z28 | z17;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z18 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = b7egvu.eszJ2B0a(new androidx.compose.ui.text.LNd998w(str, null, null, 6, null));
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                strQLLw0g = ((ZnYtB8l) objSgXstV).aXYSYCVY().qLLw0g();
                zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.W7Cnq5.eszJ2B0a(lx1jI, sFMiYaMK94T, (i33 >> 12) & 14).getValue()).booleanValue();
                if (zBooleanValue) {
                    vVpVRy = androidx.compose.material3.internal.VVpVRy.Focused;
                } else if (strQLLw0g.length() == 0) {
                    vVpVRy = androidx.compose.material3.internal.VVpVRy.UnfocusedEmpty;
                } else {
                    vVpVRy = androidx.compose.material3.internal.VVpVRy.UnfocusedNotEmpty;
                }
                androidx.compose.material3.internal.VVpVRy vVpVRy5 = vVpVRy;
                jOsx7Pl0E = hUwff.osx7Pl0E(z14, z15, zBooleanValue);
                i41 = i33;
                androidx.compose.material3.FOuNY fOuNYELbhX59K = RNKsLmd.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                zTkvew3EszJ2B0a = fOuNYELbhX59K.eszJ2B0a();
                zTkvew3ELbhX59K = fOuNYELbhX59K.eLbhX59K();
                long jZPJpxWz3 = zTkvew3EszJ2B0a.zPJpxWz();
                mY3jR = ANa7XE.aXYSYCVY;
                function18 = function13;
                function19 = function16;
                z19 = !(ANa7XE.yxejkub(jZPJpxWz3, mY3jR.osx7Pl0E()) || ANa7XE.yxejkub(zTkvew3ELbhX59K.zPJpxWz(), mY3jR.osx7Pl0E())) || (!ANa7XE.yxejkub(zTkvew3EszJ2B0a.zPJpxWz(), mY3jR.osx7Pl0E()) && ANa7XE.yxejkub(zTkvew3ELbhX59K.zPJpxWz(), mY3jR.osx7Pl0E()));
                jZPJpxWz = zTkvew3ELbhX59K.zPJpxWz();
                if (z19 && jZPJpxWz == 16) {
                    jZPJpxWz = jOsx7Pl0E;
                }
                jZPJpxWz2 = zTkvew3EszJ2B0a.zPJpxWz();
                if (z19 && jZPJpxWz2 == 16) {
                    jZPJpxWz2 = jOsx7Pl0E;
                }
                if (function3 != null) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z19;
                z22 = z20;
                j10 = jZPJpxWz;
                ROakya rOakyaOsx7Pl0E = CPitRVD.osx7Pl0E(vVpVRy5, "TextFieldInputState", sFMiYaMK94T, 48, 0);
                LksRT6 lksRT6 = LksRT6.INSTANCE;
                FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
                androidx.compose.animation.core.Wg91SLQ wg91SLQRjljd6i = androidx.compose.animation.core.FjjWA4N.rjljd6i(floatCompanionObject);
                androidx.compose.material3.internal.VVpVRy vVpVRy6 = (androidx.compose.material3.internal.VVpVRy) rOakyaOsx7Pl0E.oZ7qYn();
                sFMiYaMK94T.rJCQt16(-2036730335);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2036730335, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)");
                }
                iArr = VI3TfJlk.aXYSYCVY;
                i42 = iArr[vVpVRy6.ordinal()];
                f10 = 1.0f;
                if (i42 == 1) {
                    f11 = 1.0f;
                } else if (i42 != i13) {
                    if (i42 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f11 = 1.0f;
                } else {
                    f11 = 0.0f;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T.uYRSwDm();
                Float fValueOf = Float.valueOf(f11);
                androidx.compose.material3.internal.VVpVRy vVpVRy7 = (androidx.compose.material3.internal.VVpVRy) rOakyaOsx7Pl0E.mTWLV();
                sFMiYaMK94T.rJCQt16(-2036730335);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2036730335, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)");
                }
                i43 = iArr[vVpVRy7.ordinal()];
                if (i43 == 1) {
                    f12 = 1.0f;
                } else if (i43 != 2) {
                    if (i43 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f12 = 1.0f;
                } else {
                    f12 = 0.0f;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T.uYRSwDm();
                QwG7ExJ qwG7ExJELbhX59K5 = CPitRVD.eLbhX59K(rOakyaOsx7Pl0E, fValueOf, Float.valueOf(f12), (EY5bX) lksRT6.invoke(rOakyaOsx7Pl0E.uYRSwDm(), sFMiYaMK94T, 0), wg91SLQRjljd6i, "LabelProgress", sFMiYaMK94T, 196608);
                IMpOqqn iMpOqqn = IMpOqqn.INSTANCE;
                androidx.compose.animation.core.Wg91SLQ wg91SLQRjljd6i2 = androidx.compose.animation.core.FjjWA4N.rjljd6i(floatCompanionObject);
                androidx.compose.material3.internal.VVpVRy vVpVRy8 = (androidx.compose.material3.internal.VVpVRy) rOakyaOsx7Pl0E.oZ7qYn();
                sFMiYaMK94T.rJCQt16(1435837472);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1435837472, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)");
                }
                i44 = iArr[vVpVRy8.ordinal()];
                if (i44 == 1) {
                    f13 = 1.0f;
                } else {
                    if (i44 != 2) {
                        if (i44 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else if (!z22) {
                        f13 = 1.0f;
                    }
                    f13 = 0.0f;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T.uYRSwDm();
                Float fValueOf2 = Float.valueOf(f13);
                androidx.compose.material3.internal.VVpVRy vVpVRy9 = (androidx.compose.material3.internal.VVpVRy) 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x04fe: CHECK_CAST (r4v16 'vVpVRy9' androidx.compose.material3.internal.VVpVRy) = (androidx.compose.material3.internal.VVpVRy) (wrap java.lang.Object:0x04fa: INVOKE (r4v12 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: androidx.compose.animation.core.ROakya.mTWLV():java.lang.Object A[MD:():java.lang.Object (m), WRAPPED] (LINE:43)) in method: androidx.compose.material3.internal.XR9Xco.eszJ2B0a(androidx.compose.material3.internal.AliKj1I, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.ui.text.input.B7egvu, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, boolean, boolean, androidx.compose.foundation.interaction.Lx1jI, androidx.compose.foundation.layout.Q5YIo, androidx.compose.material3.HUwff, kotlin.jvm.functions.Function2, androidx.compose.runtime.SFMiYa, int, int, int):void, file: classes7.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v12 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2769
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.XR9Xco.eszJ2B0a(androidx.compose.material3.internal.AliKj1I, java.lang.String, kotlin.jvm.functions.Function2, androidx.compose.ui.text.input.B7egvu, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, boolean, boolean, androidx.compose.foundation.interaction.Lx1jI, androidx.compose.foundation.layout.Q5YIo, androidx.compose.material3.HUwff, kotlin.jvm.functions.Function2, androidx.compose.runtime.SFMiYa, int, int, int):void");
            }

            public static final void ivfTYNl(long j10, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                int i11;
                androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(660142980);
                if ((i10 & 6) == 0) {
                    i11 = (sFMiYaMK94T.bsO5Vo(j10) ? 4 : 2) | i10;
                } else {
                    i11 = i10;
                }
                if ((i10 & 48) == 0) {
                    i11 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
                }
                if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.qLLw0g();
                } else {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(660142980, i11, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:303)");
                    }
                    androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.material3.LksRT6.eszJ2B0a().zDWsfFRp(ANa7XE.rjljd6i(j10)), function2, sFMiYaMK94T, (i11 & 112) | HTDmd.rjljd6i);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new U080F(j10, function2, i10));
                }
            }

            public static final float jAM6dcNA() {
                return aXYSYCVY;
            }

            public static final float mTWLV() {
                return ivfTYNl;
            }

            public static final androidx.compose.ui.JQAVH n84TFkA9(androidx.compose.ui.JQAVH jqavh, IDClkQ0 iDClkQ0, H2DWl h2DWl) {
                return androidx.compose.ui.draw.Lx1jI.eLbhX59K(jqavh, new NUIvmoc(h2DWl, iDClkQ0));
            }

            public static final QwG7ExJ oZ7qYn(boolean z10, boolean z11, boolean z12, HUwff hUwff, float f10, float f11, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                QwG7ExJ qwG7ExJJAM6dcNA;
                QwG7ExJ qwG7ExJJAM6dcNA2;
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2047013045, i10, -1, "androidx.compose.material3.internal.animateBorderStrokeAsState (TextFieldImpl.kt:441)");
                }
                long jIvfTYNl = hUwff.ivfTYNl(z10, z11, z12);
                if (z10) {
                    sFMiYa2.rJCQt16(1023053998);
                    qwG7ExJJAM6dcNA = BgOcqi.eszJ2B0a(jIvfTYNl, androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, null, 6, null), null, null, sFMiYa, 48, 12);
                    sFMiYa2 = sFMiYa;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(1023165505);
                    qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(ANa7XE.rjljd6i(jIvfTYNl), sFMiYa2, 0);
                    sFMiYa2.uYRSwDm();
                }
                QwG7ExJ qwG7ExJ = qwG7ExJJAM6dcNA;
                if (z10) {
                    sFMiYa2.rJCQt16(1023269417);
                    qwG7ExJJAM6dcNA2 = androidx.compose.animation.core.RFQ3AA8.eLbhX59K(z12 ? f10 : f11, androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, null, 6, null), null, null, sFMiYa2, 48, 12);
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(1023478388);
                    qwG7ExJJAM6dcNA2 = SvaBAkIt.jAM6dcNA(fxz8mb.GU39Hcg.oZ7qYn(f11), sFMiYa2, (i10 >> 15) & 14);
                    sFMiYa2.uYRSwDm();
                }
                QwG7ExJ qwG7ExJJAM6dcNA3 = SvaBAkIt.jAM6dcNA(androidx.compose.foundation.Lx1jI.eszJ2B0a(((fxz8mb.GU39Hcg) qwG7ExJJAM6dcNA2.getValue()).rJCQt16(), ((ANa7XE) qwG7ExJ.getValue()).sMxPLer()), sFMiYa2, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                return qwG7ExJJAM6dcNA3;
            }

            public static final int oyaOvpOs(CuakH3s9 cuakH3s9) {
                if (cuakH3s9 != null) {
                    return cuakH3s9.sxIF4R1();
                }
                return 0;
            }

            public static final Object q1ORKN(androidx.compose.ui.layout.Gyx10a gyx10a) {
                Object objOsx7Pl0E = gyx10a.osx7Pl0E();
                androidx.compose.ui.layout.RkdvoZ rkdvoZ = objOsx7Pl0E instanceof androidx.compose.ui.layout.RkdvoZ ? (androidx.compose.ui.layout.RkdvoZ) objOsx7Pl0E : null;
                if (rkdvoZ != null) {
                    return rkdvoZ.leZeY();
                }
                return null;
            }

            public static final androidx.compose.ui.JQAVH qLLw0g() {
                return rjljd6i;
            }

            public static final float rJCQt16() {
                return zDWsfFRp;
            }

            public static final androidx.compose.ui.JQAVH rjljd6i(androidx.compose.ui.JQAVH jqavh, boolean z10, String str) {
                return z10 ? androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh, false, new Gyx10a(str), 1, null) : jqavh;
            }

            public static final long rtsRj() {
                return eszJ2B0a;
            }

            public static final float uTIfLNK0() {
                return dUI84;
            }

            public static final float uYRSwDm() {
                return oZ7qYn;
            }

            public static final float yxejkub() {
                return osx7Pl0E;
            }

            public static final void zDWsfFRp(long j10, ZTkvew3 zTkvew3, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                int i11;
                long j11;
                ZTkvew3 zTkvew4;
                Function2 function3;
                androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1208685580);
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
                    function3 = function2;
                    zTkvew4 = zTkvew3;
                    j11 = j10;
                } else {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1208685580, i11, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:298)");
                    }
                    O5Z56VT6.eszJ2B0a(j10, zTkvew3, function2, sFMiYaMK94T, i11 & 1022);
                    j11 = j10;
                    zTkvew4 = zTkvew3;
                    function3 = function2;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new SFMiYa(j11, zTkvew4, function3, i10));
                }
            }

            public static final float zPJpxWz() {
                return eLbhX59K;
            }
        }
