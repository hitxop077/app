package androidx.compose.material3;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.DVb0tc;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(20);
    public static final float eLbhX59K;
    public static final float eszJ2B0a;
    public static final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ boolean $checked;
        final /* synthetic */ U080F $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function1<Boolean, Unit> $onCheckedChange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(boolean z10, Function1<? super Boolean, Unit> function1, androidx.compose.ui.JQAVH jqavh, boolean z11, U080F u080f, androidx.compose.foundation.interaction.VVpVRy vVpVRy, int i10, int i11) {
            super(2);
            this.$checked = z10;
            this.$onCheckedChange = function1;
            this.$modifier = jqavh;
            this.$enabled = z11;
            this.$colors = u080f;
            this.$interactionSource = vVpVRy;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Gyx10a.eszJ2B0a(this.$checked, this.$onCheckedChange, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class GU39Hcg {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[joef5.MY3jR.values().length];
            try {
                iArr[joef5.MY3jR.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[joef5.MY3jR.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[joef5.MY3jR.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ U080F $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ joef5.MY3jR $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(boolean z10, joef5.MY3jR mY3jR, androidx.compose.ui.JQAVH jqavh, U080F u080f, int i10) {
            super(2);
            this.$enabled = z10;
            this.$value = mY3jR;
            this.$modifier = jqavh;
            this.$colors = u080f;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Gyx10a.aXYSYCVY(this.$enabled, this.$value, this.$modifier, this.$colors, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ boolean $checked;
        final /* synthetic */ Function1<Boolean, Unit> $onCheckedChange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super Boolean, Unit> function1, boolean z10) {
            super(0);
            this.$onCheckedChange = function1;
            this.$checked = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m161invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m161invoke() {
            this.$onCheckedChange.invoke(Boolean.valueOf(!this.$checked));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function3 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.animation.core.ROakya.AAnYcst) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.animation.core.EY5bX invoke(androidx.compose.animation.core.ROakya.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.compose.animation.core.EY5bX eY5bXRjljd6i;
            sFMiYa.rJCQt16(-1324481169);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1324481169, i10, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:293)");
            }
            Object objZDWsfFRp = aAnYcst.zDWsfFRp();
            joef5.MY3jR mY3jR = joef5.MY3jR.Off;
            if (objZDWsfFRp == mY3jR) {
                eY5bXRjljd6i = androidx.compose.animation.core.JQAVH.zPJpxWz(0, 1, null);
            } else {
                eY5bXRjljd6i = aAnYcst.aXYSYCVY() == mY3jR ? androidx.compose.animation.core.JQAVH.rjljd6i(100) : androidx.compose.animation.core.JQAVH.uYRSwDm(100, 0, null, 6, null);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return eY5bXRjljd6i;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ QwG7ExJ $borderColor;
        final /* synthetic */ QwG7ExJ $boxColor;
        final /* synthetic */ SFMiYa $checkCache;
        final /* synthetic */ QwG7ExJ $checkCenterGravitationShiftFraction;
        final /* synthetic */ QwG7ExJ $checkColor;
        final /* synthetic */ QwG7ExJ $checkDrawFraction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, QwG7ExJ qwG7ExJ3, QwG7ExJ qwG7ExJ4, QwG7ExJ qwG7ExJ5, SFMiYa sFMiYa) {
            super(1);
            this.$boxColor = qwG7ExJ;
            this.$borderColor = qwG7ExJ2;
            this.$checkColor = qwG7ExJ3;
            this.$checkDrawFraction = qwG7ExJ4;
            this.$checkCenterGravitationShiftFraction = qwG7ExJ5;
            this.$checkCache = sFMiYa;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            float fFloor = (float) Math.floor(xbU7b.wsnPLH(Gyx10a.eLbhX59K));
            Gyx10a.rjljd6i(xbU7b, ((androidx.compose.ui.graphics.ANa7XE) this.$boxColor.getValue()).sMxPLer(), ((androidx.compose.ui.graphics.ANa7XE) this.$borderColor.getValue()).sMxPLer(), xbU7b.wsnPLH(Gyx10a.zDWsfFRp), fFloor);
            Gyx10a.zPJpxWz(xbU7b, ((androidx.compose.ui.graphics.ANa7XE) this.$checkColor.getValue()).sMxPLer(), ((Number) this.$checkDrawFraction.getValue()).floatValue(), ((Number) this.$checkCenterGravitationShiftFraction.getValue()).floatValue(), fFloor, this.$checkCache);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ U080F $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onClick;
        final /* synthetic */ joef5.MY3jR $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(joef5.MY3jR mY3jR, Function0<Unit> function0, androidx.compose.ui.JQAVH jqavh, boolean z10, U080F u080f, androidx.compose.foundation.interaction.VVpVRy vVpVRy, int i10, int i11) {
            super(2);
            this.$state = mY3jR;
            this.$onClick = function0;
            this.$modifier = jqavh;
            this.$enabled = z10;
            this.$colors = u080f;
            this.$interactionSource = vVpVRy;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Gyx10a.eLbhX59K(this.$state, this.$onClick, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function3 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.animation.core.ROakya.AAnYcst) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.animation.core.EY5bX invoke(androidx.compose.animation.core.ROakya.AAnYcst aAnYcst, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.compose.animation.core.EY5bX eY5bXRjljd6i;
            sFMiYa.rJCQt16(1373301606);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1373301606, i10, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:276)");
            }
            Object objZDWsfFRp = aAnYcst.zDWsfFRp();
            joef5.MY3jR mY3jR = joef5.MY3jR.Off;
            if (objZDWsfFRp == mY3jR) {
                eY5bXRjljd6i = androidx.compose.animation.core.JQAVH.uYRSwDm(100, 0, null, 6, null);
            } else {
                eY5bXRjljd6i = aAnYcst.aXYSYCVY() == mY3jR ? androidx.compose.animation.core.JQAVH.rjljd6i(100) : androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return eY5bXRjljd6i;
        }
    }

    static {
        float f10 = 2;
        eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(f10);
        eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(f10);
        zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(f10);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:109:0x0245  */
    /* JADX WARN: Code duplicated, block: B:112:0x0264  */
    /* JADX WARN: Code duplicated, block: B:71:0x010c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0153  */
    /* JADX WARN: Code duplicated, block: B:84:0x016e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0177  */
    /* JADX WARN: Code duplicated, block: B:90:0x0190  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a4  */
    public static final void aXYSYCVY(boolean z10, joef5.MY3jR mY3jR, androidx.compose.ui.JQAVH jqavh, U080F u080f, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        float f10;
        char c10;
        float f11;
        QwG7ExJ qwG7ExJELbhX59K;
        int i12;
        int i13;
        float f12;
        int i14;
        QwG7ExJ qwG7ExJELbhX59K2;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2;
        SFMiYa sFMiYa2;
        QwG7ExJ qwG7ExJELbhX59K3;
        QwG7ExJ qwG7ExJAXYSYCVY;
        QwG7ExJ qwG7ExJEszJ2B0a;
        boolean zMTWLV;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2007131616);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(mY3jR) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(jqavh) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(u080f) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i15 = i11;
        if ((i15 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2007131616, i15, -1, "androidx.compose.material3.CheckboxImpl (Checkbox.kt:271)");
            }
            int i16 = i15 >> 3;
            int i17 = i16 & 14;
            androidx.compose.animation.core.ROakya rOakyaOsx7Pl0E = androidx.compose.animation.core.CPitRVD.osx7Pl0E(mY3jR, null, sFMiYaMK94T, i17, 2);
            XbU7b xbU7b = XbU7b.INSTANCE;
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            androidx.compose.animation.core.Wg91SLQ wg91SLQRjljd6i = androidx.compose.animation.core.FjjWA4N.rjljd6i(floatCompanionObject);
            joef5.MY3jR mY3jR3 = (joef5.MY3jR) rOakyaOsx7Pl0E.oZ7qYn();
            sFMiYaMK94T.rJCQt16(1800065638);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1800065638, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:283)");
            }
            int[] iArr = GU39Hcg.eszJ2B0a;
            int i18 = iArr[mY3jR3.ordinal()];
            float f13 = 0.0f;
            if (i18 == 1) {
                f10 = 1.0f;
            } else if (i18 != 2) {
                if (i18 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYaMK94T.uYRSwDm();
            Float fValueOf = Float.valueOf(f10);
            joef5.MY3jR mY3jR4 = (joef5.MY3jR) rOakyaOsx7Pl0E.mTWLV();
            sFMiYaMK94T.rJCQt16(1800065638);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1800065638, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:283)");
            }
            int i19 = iArr[mY3jR4.ordinal()];
            if (i19 != 1) {
                if (i19 != 2) {
                    c10 = 3;
                    if (i19 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    c10 = 3;
                    f11 = 0.0f;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJELbhX59K = androidx.compose.animation.core.CPitRVD.eLbhX59K(rOakyaOsx7Pl0E, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.EY5bX) xbU7b.invoke(rOakyaOsx7Pl0E.uYRSwDm(), sFMiYaMK94T, 0), wg91SLQRjljd6i, "FloatAnimation", sFMiYaMK94T, 0);
                N1vNRFSd n1vNRFSd = N1vNRFSd.INSTANCE;
                androidx.compose.animation.core.Wg91SLQ wg91SLQRjljd6i2 = androidx.compose.animation.core.FjjWA4N.rjljd6i(floatCompanionObject);
                joef5.MY3jR mY3jR5 = (joef5.MY3jR) rOakyaOsx7Pl0E.oZ7qYn();
                sFMiYaMK94T.rJCQt16(-1426969489);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1426969489, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)");
                }
                i12 = iArr[mY3jR5.ordinal()];
                if (i12 != 1 || i12 == 2) {
                    i13 = 3;
                    f12 = 0.0f;
                } else {
                    i13 = 3;
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f12 = 1.0f;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T.uYRSwDm();
                Float fValueOf2 = Float.valueOf(f12);
                joef5.MY3jR mY3jR6 = (joef5.MY3jR) rOakyaOsx7Pl0E.mTWLV();
                sFMiYaMK94T.rJCQt16(-1426969489);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1426969489, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)");
                }
                i14 = iArr[mY3jR6.ordinal()];
                if (i14 != 1 && i14 != 2) {
                    if (i14 == i13) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f13 = 1.0f;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJELbhX59K2 = androidx.compose.animation.core.CPitRVD.eLbhX59K(rOakyaOsx7Pl0E, fValueOf2, Float.valueOf(f13), (androidx.compose.animation.core.EY5bX) n1vNRFSd.invoke(rOakyaOsx7Pl0E.uYRSwDm(), sFMiYaMK94T, 0), wg91SLQRjljd6i2, "FloatAnimation", sFMiYaMK94T, 0);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR2.eszJ2B0a()) {
                    objSgXstV = new SFMiYa(null, null, null, 7, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYa2 = (SFMiYa) objSgXstV;
                qwG7ExJELbhX59K3 = u080f.eLbhX59K(mY3jR, sFMiYaMK94T, i17 | ((i15 >> 6) & 112));
                int i20 = (i16 & 896) | (i15 & 126);
                qwG7ExJAXYSYCVY = u080f.aXYSYCVY(z10, mY3jR, sFMiYaMK94T, i20);
                qwG7ExJEszJ2B0a = u080f.eszJ2B0a(z10, mY3jR, sFMiYaMK94T, i20);
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Wg91SLQ.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavh, androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, 2, null), aXYSYCVY);
                zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K3) | sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K) | sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                    objSgXstV2 = new RFQ3AA8(qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a, qwG7ExJELbhX59K3, qwG7ExJELbhX59K, qwG7ExJELbhX59K2, sFMiYa2);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhUYRSwDm, (Function1) objSgXstV2, sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                c10 = 3;
            }
            f11 = 1.0f;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJELbhX59K = androidx.compose.animation.core.CPitRVD.eLbhX59K(rOakyaOsx7Pl0E, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.EY5bX) xbU7b.invoke(rOakyaOsx7Pl0E.uYRSwDm(), sFMiYaMK94T, 0), wg91SLQRjljd6i, "FloatAnimation", sFMiYaMK94T, 0);
            N1vNRFSd n1vNRFSd2 = N1vNRFSd.INSTANCE;
            androidx.compose.animation.core.Wg91SLQ wg91SLQRjljd6i3 = androidx.compose.animation.core.FjjWA4N.rjljd6i(floatCompanionObject);
            joef5.MY3jR mY3jR7 = (joef5.MY3jR) rOakyaOsx7Pl0E.oZ7qYn();
            sFMiYaMK94T.rJCQt16(-1426969489);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1426969489, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)");
            }
            i12 = iArr[mY3jR7.ordinal()];
            if (i12 != 1) {
                i13 = 3;
                f12 = 0.0f;
            } else {
                i13 = 3;
                f12 = 0.0f;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYaMK94T.uYRSwDm();
            Float fValueOf3 = Float.valueOf(f12);
            joef5.MY3jR mY3jR8 = (joef5.MY3jR) rOakyaOsx7Pl0E.mTWLV();
            sFMiYaMK94T.rJCQt16(-1426969489);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1426969489, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)");
            }
            i14 = iArr[mY3jR8.ordinal()];
            if (i14 != 1) {
                if (i14 == i13) {
                    throw new NoWhenBranchMatchedException();
                }
                f13 = 1.0f;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJELbhX59K2 = androidx.compose.animation.core.CPitRVD.eLbhX59K(rOakyaOsx7Pl0E, fValueOf3, Float.valueOf(f13), (androidx.compose.animation.core.EY5bX) n1vNRFSd2.invoke(rOakyaOsx7Pl0E.uYRSwDm(), sFMiYaMK94T, 0), wg91SLQRjljd6i3, "FloatAnimation", sFMiYaMK94T, 0);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = new SFMiYa(null, null, null, 7, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYa2 = (SFMiYa) objSgXstV;
            qwG7ExJELbhX59K3 = u080f.eLbhX59K(mY3jR, sFMiYaMK94T, i17 | ((i15 >> 6) & 112));
            int i21 = (i16 & 896) | (i15 & 126);
            qwG7ExJAXYSYCVY = u080f.aXYSYCVY(z10, mY3jR, sFMiYaMK94T, i21);
            qwG7ExJEszJ2B0a = u080f.eszJ2B0a(z10, mY3jR, sFMiYaMK94T, i21);
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Wg91SLQ.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavh, androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false, 2, null), aXYSYCVY);
            zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K3) | sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K) | sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new RFQ3AA8(qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a, qwG7ExJELbhX59K3, qwG7ExJELbhX59K, qwG7ExJELbhX59K2, sFMiYa2);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new RFQ3AA8(qwG7ExJAXYSYCVY, qwG7ExJEszJ2B0a, qwG7ExJELbhX59K3, qwG7ExJELbhX59K, qwG7ExJELbhX59K2, sFMiYa2);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhUYRSwDm2, (Function1) objSgXstV2, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(z10, mY3jR, jqavh, u080f, i10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0125  */
    /* JADX WARN: Code duplicated, block: B:101:0x0152  */
    /* JADX WARN: Code duplicated, block: B:104:0x015c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0163  */
    /* JADX WARN: Code duplicated, block: B:108:0x0190  */
    /* JADX WARN: Code duplicated, block: B:112:0x019e  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:97:0x0117  */
    public static final void eLbhX59K(joef5.MY3jR mY3jR, Function0 function0, androidx.compose.ui.JQAVH jqavh, boolean z10, U080F u080f, androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        joef5.MY3jR mY3jR2;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        boolean z11;
        int i14;
        U080F u080fEszJ2B0a;
        int i15;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        int i17;
        boolean z12;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp;
        androidx.compose.ui.JQAVH jqavhAXYSYCVY;
        U080F u080f2;
        androidx.compose.ui.JQAVH jqavh4;
        boolean z13;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy3;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1608358065);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            mY3jR2 = mY3jR;
        } else if ((i10 & 6) == 0) {
            mY3jR2 = mY3jR;
            i12 = (sFMiYaMK94T.mTWLV(mY3jR2) ? 4 : 2) | i10;
        } else {
            mY3jR2 = mY3jR;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        u080fEszJ2B0a = u080f;
                        int i19 = sFMiYaMK94T.mTWLV(u080fEszJ2B0a) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                        i12 |= i19;
                    } else {
                        u080fEszJ2B0a = u080f;
                    }
                    i12 |= i19;
                } else {
                    u080fEszJ2B0a = u080f;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        vVpVRy2 = vVpVRy;
                        if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((74899 & i12) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if (i18 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            }
                            if (i15 != 0) {
                                vVpVRy2 = null;
                            } else {
                                vVpVRy2 = vVpVRy2;
                            }
                            i17 = i12;
                            z12 = z11;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            i17 = i12;
                            jqavh3 = jqavh2;
                            z12 = z11;
                            u080fEszJ2B0a = u080fEszJ2B0a;
                            vVpVRy2 = vVpVRy2;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                        }
                        sFMiYaMK94T.rJCQt16(-97239746);
                        if (function0 != null) {
                            jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                        } else {
                            jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (function0 != null) {
                            jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                        } else {
                            jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        U080F u080f3 = u080fEszJ2B0a;
                        aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f3, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        u080f2 = u080f3;
                        jqavh4 = jqavh3;
                        z13 = z12;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        jqavh4 = jqavh2;
                        z13 = z11;
                        u080f2 = u080fEszJ2B0a;
                    }
                    vVpVRy3 = vVpVRy2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(mY3jR, function0, jqavh4, z13, u080f2, vVpVRy3, i10, i11));
                    }
                }
                i12 |= 196608;
                vVpVRy2 = vVpVRy;
                if ((74899 & i12) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    } else {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    sFMiYaMK94T.rJCQt16(-97239746);
                    if (function0 != null) {
                        jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                    } else {
                        jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (function0 != null) {
                        jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                    } else {
                        jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    U080F u080f4 = u080fEszJ2B0a;
                    aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f4, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    u080f2 = u080f4;
                    jqavh4 = jqavh3;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    } else {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    sFMiYaMK94T.rJCQt16(-97239746);
                    if (function0 != null) {
                        jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                    } else {
                        jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (function0 != null) {
                        jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                    } else {
                        jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    U080F u080f5 = u080fEszJ2B0a;
                    aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f5, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    u080f2 = u080f5;
                    jqavh4 = jqavh3;
                    z13 = z12;
                }
                vVpVRy3 = vVpVRy2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(mY3jR, function0, jqavh4, z13, u080f2, vVpVRy3, i10, i11));
                }
            }
            i12 |= 3072;
            z11 = z10;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    u080fEszJ2B0a = u080f;
                    if (sFMiYaMK94T.mTWLV(u080fEszJ2B0a)) {
                    }
                    i12 |= i19;
                } else {
                    u080fEszJ2B0a = u080f;
                }
                i12 |= i19;
            } else {
                u080fEszJ2B0a = u080f;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    vVpVRy2 = vVpVRy;
                    if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    } else {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    sFMiYaMK94T.rJCQt16(-97239746);
                    if (function0 != null) {
                        jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                    } else {
                        jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (function0 != null) {
                        jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                    } else {
                        jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    U080F u080f6 = u080fEszJ2B0a;
                    aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f6, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    u080f2 = u080f6;
                    jqavh4 = jqavh3;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    } else {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    sFMiYaMK94T.rJCQt16(-97239746);
                    if (function0 != null) {
                        jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                    } else {
                        jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (function0 != null) {
                        jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                    } else {
                        jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    U080F u080f7 = u080fEszJ2B0a;
                    aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f7, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    u080f2 = u080f7;
                    jqavh4 = jqavh3;
                    z13 = z12;
                }
                vVpVRy3 = vVpVRy2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(mY3jR, function0, jqavh4, z13, u080f2, vVpVRy3, i10, i11));
                }
            }
            i12 |= 196608;
            vVpVRy2 = vVpVRy;
            if ((74899 & i12) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                sFMiYaMK94T.rJCQt16(-97239746);
                if (function0 != null) {
                    jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                } else {
                    jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                if (function0 != null) {
                    jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                } else {
                    jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                U080F u080f8 = u080fEszJ2B0a;
                aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f8, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                u080f2 = u080f8;
                jqavh4 = jqavh3;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                sFMiYaMK94T.rJCQt16(-97239746);
                if (function0 != null) {
                    jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                } else {
                    jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                if (function0 != null) {
                    jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                } else {
                    jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                U080F u080f9 = u080fEszJ2B0a;
                aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f9, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                u080f2 = u080f9;
                jqavh4 = jqavh3;
                z13 = z12;
            }
            vVpVRy3 = vVpVRy2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(mY3jR, function0, jqavh4, z13, u080f2, vVpVRy3, i10, i11));
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    u080fEszJ2B0a = u080f;
                    if (sFMiYaMK94T.mTWLV(u080fEszJ2B0a)) {
                    }
                    i12 |= i19;
                } else {
                    u080fEszJ2B0a = u080f;
                }
                i12 |= i19;
            } else {
                u080fEszJ2B0a = u080f;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    vVpVRy2 = vVpVRy;
                    if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    } else {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    sFMiYaMK94T.rJCQt16(-97239746);
                    if (function0 != null) {
                        jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                    } else {
                        jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (function0 != null) {
                        jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                    } else {
                        jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    U080F u080f10 = u080fEszJ2B0a;
                    aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f10, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    u080f2 = u080f10;
                    jqavh4 = jqavh3;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    } else {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            vVpVRy2 = null;
                        } else {
                            vVpVRy2 = vVpVRy2;
                        }
                        i17 = i12;
                        z12 = z11;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    sFMiYaMK94T.rJCQt16(-97239746);
                    if (function0 != null) {
                        jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                    } else {
                        jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (function0 != null) {
                        jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                    } else {
                        jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    U080F u080f11 = u080fEszJ2B0a;
                    aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f11, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    u080f2 = u080f11;
                    jqavh4 = jqavh3;
                    z13 = z12;
                }
                vVpVRy3 = vVpVRy2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(mY3jR, function0, jqavh4, z13, u080f2, vVpVRy3, i10, i11));
                }
            }
            i12 |= 196608;
            vVpVRy2 = vVpVRy;
            if ((74899 & i12) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                sFMiYaMK94T.rJCQt16(-97239746);
                if (function0 != null) {
                    jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                } else {
                    jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                if (function0 != null) {
                    jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                } else {
                    jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                U080F u080f12 = u080fEszJ2B0a;
                aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f12, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                u080f2 = u080f12;
                jqavh4 = jqavh3;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                sFMiYaMK94T.rJCQt16(-97239746);
                if (function0 != null) {
                    jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                } else {
                    jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                if (function0 != null) {
                    jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                } else {
                    jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                U080F u080f13 = u080fEszJ2B0a;
                aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f13, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                u080f2 = u080f13;
                jqavh4 = jqavh3;
                z13 = z12;
            }
            vVpVRy3 = vVpVRy2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(mY3jR, function0, jqavh4, z13, u080f2, vVpVRy3, i10, i11));
            }
        }
        i12 |= 3072;
        z11 = z10;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                u080fEszJ2B0a = u080f;
                if (sFMiYaMK94T.mTWLV(u080fEszJ2B0a)) {
                }
                i12 |= i19;
            } else {
                u080fEszJ2B0a = u080f;
            }
            i12 |= i19;
        } else {
            u080fEszJ2B0a = u080f;
        }
        i15 = i11 & 32;
        if (i15 != 0) {
            if ((196608 & i10) == 0) {
                vVpVRy2 = vVpVRy;
                if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
            if ((74899 & i12) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                sFMiYaMK94T.rJCQt16(-97239746);
                if (function0 != null) {
                    jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                } else {
                    jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                if (function0 != null) {
                    jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                } else {
                    jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                U080F u080f14 = u080fEszJ2B0a;
                aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f14, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                u080f2 = u080f14;
                jqavh4 = jqavh3;
                z13 = z12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        vVpVRy2 = null;
                    } else {
                        vVpVRy2 = vVpVRy2;
                    }
                    i17 = i12;
                    z12 = z11;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                sFMiYaMK94T.rJCQt16(-97239746);
                if (function0 != null) {
                    jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
                } else {
                    jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                if (function0 != null) {
                    jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
                } else {
                    jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                U080F u080f15 = u080fEszJ2B0a;
                aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f15, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                u080f2 = u080f15;
                jqavh4 = jqavh3;
                z13 = z12;
            }
            vVpVRy3 = vVpVRy2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(mY3jR, function0, jqavh4, z13, u080f2, vVpVRy3, i10, i11));
            }
        }
        i12 |= 196608;
        vVpVRy2 = vVpVRy;
        if ((74899 & i12) == 74898) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                }
                if (i15 != 0) {
                    vVpVRy2 = null;
                } else {
                    vVpVRy2 = vVpVRy2;
                }
                i17 = i12;
                z12 = z11;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                }
                if (i15 != 0) {
                    vVpVRy2 = null;
                } else {
                    vVpVRy2 = vVpVRy2;
                }
                i17 = i12;
                z12 = z11;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
            }
            sFMiYaMK94T.rJCQt16(-97239746);
            if (function0 != null) {
                jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
            } else {
                jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            if (function0 != null) {
                jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
            } else {
                jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            U080F u080f16 = u080fEszJ2B0a;
            aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f16, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            u080f2 = u080f16;
            jqavh4 = jqavh3;
            z13 = z12;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                }
                if (i15 != 0) {
                    vVpVRy2 = null;
                } else {
                    vVpVRy2 = vVpVRy2;
                }
                i17 = i12;
                z12 = z11;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                }
                if (i15 != 0) {
                    vVpVRy2 = null;
                } else {
                    vVpVRy2 = vVpVRy2;
                }
                i17 = i12;
                z12 = z11;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1608358065, i17, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
            }
            sFMiYaMK94T.rJCQt16(-97239746);
            if (function0 != null) {
                jqavhZDWsfFRp = androidx.compose.foundation.selection.LNd998w.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR2, vVpVRy2, Db8eU7XV.zDWsfFRp(false, fxz8mb.GU39Hcg.qLLw0g(hxbkw.MY3jR.eszJ2B0a.zDWsfFRp() / 2), 0L, sFMiYaMK94T, 54, 4), z12, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.aXYSYCVY()), function0);
            } else {
                jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            if (function0 != null) {
                jqavhAXYSYCVY = AfGFIA.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a);
            } else {
                jqavhAXYSYCVY = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            U080F u080f17 = u080fEszJ2B0a;
            aXYSYCVY(z12, mY3jR, androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh3.ivfTYNl(jqavhAXYSYCVY).ivfTYNl(jqavhZDWsfFRp), eszJ2B0a), u080f17, sFMiYaMK94T, ((i17 >> 9) & 14) | ((i17 << 3) & 112) | ((i17 >> 3) & 7168));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            u080f2 = u080f17;
            jqavh4 = jqavh3;
            z13 = z12;
        }
        vVpVRy3 = vVpVRy2;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(mY3jR, function0, jqavh4, z13, u080f2, vVpVRy3, i10, i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:101:0x0123  */
    /* JADX WARN: Code duplicated, block: B:105:0x012a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x013c  */
    /* JADX WARN: Code duplicated, block: B:114:0x015b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0169  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0 A[PHI: r3 r8 r10 r11
  0x00e0: PHI (r3v23 int) = (r3v19 int), (r3v18 int), (r3v24 int) binds: [B:91:0x00fb, B:80:0x00dc, B:81:0x00de] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r8v7 androidx.compose.ui.JQAVH) = (r8v3 androidx.compose.ui.JQAVH), (r8v2 androidx.compose.ui.JQAVH), (r8v2 androidx.compose.ui.JQAVH) binds: [B:91:0x00fb, B:80:0x00dc, B:81:0x00de] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r10v7 boolean) = (r10v3 boolean), (r10v2 boolean), (r10v2 boolean) binds: [B:91:0x00fb, B:80:0x00dc, B:81:0x00de] A[DONT_GENERATE, DONT_INLINE]
  0x00e0: PHI (r11v10 androidx.compose.material3.U080F) = 
  (r11v7 androidx.compose.material3.U080F)
  (r11v6 androidx.compose.material3.U080F)
  (r11v6 androidx.compose.material3.U080F)
 binds: [B:91:0x00fb, B:80:0x00dc, B:81:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x00c3, please report this as an issue */
    public static final void eszJ2B0a(boolean z10, Function1 function1, androidx.compose.ui.JQAVH jqavh, boolean z11, U080F u080f, androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        boolean z12;
        int i14;
        U080F u080fEszJ2B0a;
        int i15;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2;
        int i16;
        Function0 function0;
        U080F u080f2;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z13;
        U080F u080f3;
        boolean z14;
        boolean z15;
        Object objSgXstV;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy3;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1406741137);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        u080fEszJ2B0a = u080f;
                        int i18 = sFMiYaMK94T.mTWLV(u080fEszJ2B0a) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                        i12 |= i18;
                    } else {
                        u080fEszJ2B0a = u080f;
                    }
                    i12 |= i18;
                } else {
                    u080fEszJ2B0a = u080f;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        vVpVRy2 = vVpVRy;
                        if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((74899 & i12) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.fIz14cTt();
                        function0 = null;
                        if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if (i17 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i13 != 0) {
                                z12 = true;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            }
                            if (i15 != 0) {
                                u080f2 = u080fEszJ2B0a;
                                vVpVRy2 = null;
                            }
                            boolean z16 = z12;
                            androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                            }
                            joef5.MY3jR mY3jREszJ2B0a = joef5.AAnYcst.eszJ2B0a(z10);
                            sFMiYaMK94T.rJCQt16(1046936362);
                            if (function1 != null) {
                                if ((i12 & 112) == 32) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                z15 = z14 | ((i12 & 14) == 4);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                if (z15 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new MY3jR(function1, z10);
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                function0 = (Function0) objSgXstV;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            eLbhX59K(mY3jREszJ2B0a, function0, jqavh4, z16, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh3 = jqavh4;
                            z13 = z16;
                            u080f3 = u080f2;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                        }
                        u080f2 = u080fEszJ2B0a;
                        boolean z17 = z12;
                        androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                        }
                        joef5.MY3jR mY3jREszJ2B0a2 = joef5.AAnYcst.eszJ2B0a(z10);
                        sFMiYaMK94T.rJCQt16(1046936362);
                        if (function1 != null) {
                            if ((i12 & 112) == 32) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z14 | ((i12 & 14) == 4);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (z15) {
                                objSgXstV = new MY3jR(function1, z10);
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            } else {
                                objSgXstV = new MY3jR(function1, z10);
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function0 = (Function0) objSgXstV;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        eLbhX59K(mY3jREszJ2B0a2, function0, jqavh5, z17, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh3 = jqavh5;
                        z13 = z17;
                        u080f3 = u080f2;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        jqavh3 = jqavh2;
                        z13 = z12;
                        u080f3 = u080fEszJ2B0a;
                    }
                    vVpVRy3 = vVpVRy2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(z10, function1, jqavh3, z13, u080f3, vVpVRy3, i10, i11));
                    }
                }
                i12 |= 196608;
                vVpVRy2 = vVpVRy;
                if ((74899 & i12) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    function0 = null;
                    if ((i10 & 1) != 0) {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    }
                    boolean z18 = z12;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    joef5.MY3jR mY3jREszJ2B0a3 = joef5.AAnYcst.eszJ2B0a(z10);
                    sFMiYaMK94T.rJCQt16(1046936362);
                    if (function1 != null) {
                        if ((i12 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | ((i12 & 14) == 4);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z15) {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function0 = (Function0) objSgXstV;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    eLbhX59K(mY3jREszJ2B0a3, function0, jqavh6, z18, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh6;
                    z13 = z18;
                    u080f3 = u080f2;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    function0 = null;
                    if ((i10 & 1) != 0) {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    }
                    boolean z19 = z12;
                    androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    joef5.MY3jR mY3jREszJ2B0a4 = joef5.AAnYcst.eszJ2B0a(z10);
                    sFMiYaMK94T.rJCQt16(1046936362);
                    if (function1 != null) {
                        if ((i12 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | ((i12 & 14) == 4);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z15) {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function0 = (Function0) objSgXstV;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    eLbhX59K(mY3jREszJ2B0a4, function0, jqavh7, z19, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh7;
                    z13 = z19;
                    u080f3 = u080f2;
                }
                vVpVRy3 = vVpVRy2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(z10, function1, jqavh3, z13, u080f3, vVpVRy3, i10, i11));
                }
            }
            i12 |= 3072;
            z12 = z11;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    u080fEszJ2B0a = u080f;
                    if (sFMiYaMK94T.mTWLV(u080fEszJ2B0a)) {
                    }
                    i12 |= i18;
                } else {
                    u080fEszJ2B0a = u080f;
                }
                i12 |= i18;
            } else {
                u080fEszJ2B0a = u080f;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    vVpVRy2 = vVpVRy;
                    if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    function0 = null;
                    if ((i10 & 1) != 0) {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    }
                    boolean z110 = z12;
                    androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    joef5.MY3jR mY3jREszJ2B0a5 = joef5.AAnYcst.eszJ2B0a(z10);
                    sFMiYaMK94T.rJCQt16(1046936362);
                    if (function1 != null) {
                        if ((i12 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | ((i12 & 14) == 4);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z15) {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function0 = (Function0) objSgXstV;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    eLbhX59K(mY3jREszJ2B0a5, function0, jqavh8, z110, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh8;
                    z13 = z110;
                    u080f3 = u080f2;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    function0 = null;
                    if ((i10 & 1) != 0) {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    }
                    boolean z111 = z12;
                    androidx.compose.ui.JQAVH jqavh9 = jqavh2;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    joef5.MY3jR mY3jREszJ2B0a6 = joef5.AAnYcst.eszJ2B0a(z10);
                    sFMiYaMK94T.rJCQt16(1046936362);
                    if (function1 != null) {
                        if ((i12 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | ((i12 & 14) == 4);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z15) {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function0 = (Function0) objSgXstV;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    eLbhX59K(mY3jREszJ2B0a6, function0, jqavh9, z111, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh9;
                    z13 = z111;
                    u080f3 = u080f2;
                }
                vVpVRy3 = vVpVRy2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(z10, function1, jqavh3, z13, u080f3, vVpVRy3, i10, i11));
                }
            }
            i12 |= 196608;
            vVpVRy2 = vVpVRy;
            if ((74899 & i12) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                function0 = null;
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                }
                boolean z112 = z12;
                androidx.compose.ui.JQAVH jqavh10 = jqavh2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                joef5.MY3jR mY3jREszJ2B0a7 = joef5.AAnYcst.eszJ2B0a(z10);
                sFMiYaMK94T.rJCQt16(1046936362);
                if (function1 != null) {
                    if ((i12 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | ((i12 & 14) == 4);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z15) {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function0 = (Function0) objSgXstV;
                }
                sFMiYaMK94T.uYRSwDm();
                eLbhX59K(mY3jREszJ2B0a7, function0, jqavh10, z112, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh10;
                z13 = z112;
                u080f3 = u080f2;
            } else {
                sFMiYaMK94T.fIz14cTt();
                function0 = null;
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                }
                boolean z113 = z12;
                androidx.compose.ui.JQAVH jqavh11 = jqavh2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                joef5.MY3jR mY3jREszJ2B0a8 = joef5.AAnYcst.eszJ2B0a(z10);
                sFMiYaMK94T.rJCQt16(1046936362);
                if (function1 != null) {
                    if ((i12 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | ((i12 & 14) == 4);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z15) {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function0 = (Function0) objSgXstV;
                }
                sFMiYaMK94T.uYRSwDm();
                eLbhX59K(mY3jREszJ2B0a8, function0, jqavh11, z113, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh11;
                z13 = z113;
                u080f3 = u080f2;
            }
            vVpVRy3 = vVpVRy2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(z10, function1, jqavh3, z13, u080f3, vVpVRy3, i10, i11));
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                z12 = z11;
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    u080fEszJ2B0a = u080f;
                    if (sFMiYaMK94T.mTWLV(u080fEszJ2B0a)) {
                    }
                    i12 |= i18;
                } else {
                    u080fEszJ2B0a = u080f;
                }
                i12 |= i18;
            } else {
                u080fEszJ2B0a = u080f;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    vVpVRy2 = vVpVRy;
                    if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) == 74898) {
                    sFMiYaMK94T.fIz14cTt();
                    function0 = null;
                    if ((i10 & 1) != 0) {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    }
                    boolean z114 = z12;
                    androidx.compose.ui.JQAVH jqavh12 = jqavh2;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    joef5.MY3jR mY3jREszJ2B0a9 = joef5.AAnYcst.eszJ2B0a(z10);
                    sFMiYaMK94T.rJCQt16(1046936362);
                    if (function1 != null) {
                        if ((i12 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | ((i12 & 14) == 4);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z15) {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function0 = (Function0) objSgXstV;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    eLbhX59K(mY3jREszJ2B0a9, function0, jqavh12, z114, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh12;
                    z13 = z114;
                    u080f3 = u080f2;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    function0 = null;
                    if ((i10 & 1) != 0) {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z12 = true;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        }
                        if (i15 != 0) {
                            u080f2 = u080fEszJ2B0a;
                            vVpVRy2 = null;
                        } else {
                            u080f2 = u080fEszJ2B0a;
                        }
                    }
                    boolean z115 = z12;
                    androidx.compose.ui.JQAVH jqavh13 = jqavh2;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    joef5.MY3jR mY3jREszJ2B0a10 = joef5.AAnYcst.eszJ2B0a(z10);
                    sFMiYaMK94T.rJCQt16(1046936362);
                    if (function1 != null) {
                        if ((i12 & 112) == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | ((i12 & 14) == 4);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z15) {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new MY3jR(function1, z10);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function0 = (Function0) objSgXstV;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    eLbhX59K(mY3jREszJ2B0a10, function0, jqavh13, z115, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh13;
                    z13 = z115;
                    u080f3 = u080f2;
                }
                vVpVRy3 = vVpVRy2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(z10, function1, jqavh3, z13, u080f3, vVpVRy3, i10, i11));
                }
            }
            i12 |= 196608;
            vVpVRy2 = vVpVRy;
            if ((74899 & i12) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                function0 = null;
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                }
                boolean z116 = z12;
                androidx.compose.ui.JQAVH jqavh14 = jqavh2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                joef5.MY3jR mY3jREszJ2B0a11 = joef5.AAnYcst.eszJ2B0a(z10);
                sFMiYaMK94T.rJCQt16(1046936362);
                if (function1 != null) {
                    if ((i12 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | ((i12 & 14) == 4);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z15) {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function0 = (Function0) objSgXstV;
                }
                sFMiYaMK94T.uYRSwDm();
                eLbhX59K(mY3jREszJ2B0a11, function0, jqavh14, z116, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh14;
                z13 = z116;
                u080f3 = u080f2;
            } else {
                sFMiYaMK94T.fIz14cTt();
                function0 = null;
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                }
                boolean z117 = z12;
                androidx.compose.ui.JQAVH jqavh15 = jqavh2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                joef5.MY3jR mY3jREszJ2B0a12 = joef5.AAnYcst.eszJ2B0a(z10);
                sFMiYaMK94T.rJCQt16(1046936362);
                if (function1 != null) {
                    if ((i12 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | ((i12 & 14) == 4);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z15) {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function0 = (Function0) objSgXstV;
                }
                sFMiYaMK94T.uYRSwDm();
                eLbhX59K(mY3jREszJ2B0a12, function0, jqavh15, z117, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh15;
                z13 = z117;
                u080f3 = u080f2;
            }
            vVpVRy3 = vVpVRy2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(z10, function1, jqavh3, z13, u080f3, vVpVRy3, i10, i11));
            }
        }
        i12 |= 3072;
        z12 = z11;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                u080fEszJ2B0a = u080f;
                if (sFMiYaMK94T.mTWLV(u080fEszJ2B0a)) {
                }
                i12 |= i18;
            } else {
                u080fEszJ2B0a = u080f;
            }
            i12 |= i18;
        } else {
            u080fEszJ2B0a = u080f;
        }
        i15 = i11 & 32;
        if (i15 != 0) {
            if ((196608 & i10) == 0) {
                vVpVRy2 = vVpVRy;
                if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
            if ((74899 & i12) == 74898) {
                sFMiYaMK94T.fIz14cTt();
                function0 = null;
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                }
                boolean z118 = z12;
                androidx.compose.ui.JQAVH jqavh16 = jqavh2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                joef5.MY3jR mY3jREszJ2B0a13 = joef5.AAnYcst.eszJ2B0a(z10);
                sFMiYaMK94T.rJCQt16(1046936362);
                if (function1 != null) {
                    if ((i12 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | ((i12 & 14) == 4);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z15) {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function0 = (Function0) objSgXstV;
                }
                sFMiYaMK94T.uYRSwDm();
                eLbhX59K(mY3jREszJ2B0a13, function0, jqavh16, z118, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh16;
                z13 = z118;
                u080f3 = u080f2;
            } else {
                sFMiYaMK94T.fIz14cTt();
                function0 = null;
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    }
                    if (i15 != 0) {
                        u080f2 = u080fEszJ2B0a;
                        vVpVRy2 = null;
                    } else {
                        u080f2 = u080fEszJ2B0a;
                    }
                }
                boolean z119 = z12;
                androidx.compose.ui.JQAVH jqavh17 = jqavh2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                joef5.MY3jR mY3jREszJ2B0a14 = joef5.AAnYcst.eszJ2B0a(z10);
                sFMiYaMK94T.rJCQt16(1046936362);
                if (function1 != null) {
                    if ((i12 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | ((i12 & 14) == 4);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z15) {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new MY3jR(function1, z10);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function0 = (Function0) objSgXstV;
                }
                sFMiYaMK94T.uYRSwDm();
                eLbhX59K(mY3jREszJ2B0a14, function0, jqavh17, z119, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh17;
                z13 = z119;
                u080f3 = u080f2;
            }
            vVpVRy3 = vVpVRy2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(z10, function1, jqavh3, z13, u080f3, vVpVRy3, i10, i11));
            }
        }
        i12 |= 196608;
        vVpVRy2 = vVpVRy;
        if ((74899 & i12) == 74898) {
            sFMiYaMK94T.fIz14cTt();
            function0 = null;
            if ((i10 & 1) != 0) {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                }
                if (i15 != 0) {
                    u080f2 = u080fEszJ2B0a;
                    vVpVRy2 = null;
                } else {
                    u080f2 = u080fEszJ2B0a;
                }
            } else {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                }
                if (i15 != 0) {
                    u080f2 = u080fEszJ2B0a;
                    vVpVRy2 = null;
                } else {
                    u080f2 = u080fEszJ2B0a;
                }
            }
            boolean z1110 = z12;
            androidx.compose.ui.JQAVH jqavh18 = jqavh2;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
            }
            joef5.MY3jR mY3jREszJ2B0a15 = joef5.AAnYcst.eszJ2B0a(z10);
            sFMiYaMK94T.rJCQt16(1046936362);
            if (function1 != null) {
                if ((i12 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | ((i12 & 14) == 4);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV = new MY3jR(function1, z10);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(function1, z10);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function0 = (Function0) objSgXstV;
            }
            sFMiYaMK94T.uYRSwDm();
            eLbhX59K(mY3jREszJ2B0a15, function0, jqavh18, z1110, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh18;
            z13 = z1110;
            u080f3 = u080f2;
        } else {
            sFMiYaMK94T.fIz14cTt();
            function0 = null;
            if ((i10 & 1) != 0) {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                }
                if (i15 != 0) {
                    u080f2 = u080fEszJ2B0a;
                    vVpVRy2 = null;
                } else {
                    u080f2 = u080fEszJ2B0a;
                }
            } else {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z12 = true;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    u080fEszJ2B0a = VI3TfJlk.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                }
                if (i15 != 0) {
                    u080f2 = u080fEszJ2B0a;
                    vVpVRy2 = null;
                } else {
                    u080f2 = u080fEszJ2B0a;
                }
            }
            boolean z1111 = z12;
            androidx.compose.ui.JQAVH jqavh19 = jqavh2;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1406741137, i12, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
            }
            joef5.MY3jR mY3jREszJ2B0a16 = joef5.AAnYcst.eszJ2B0a(z10);
            sFMiYaMK94T.rJCQt16(1046936362);
            if (function1 != null) {
                if ((i12 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | ((i12 & 14) == 4);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV = new MY3jR(function1, z10);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(function1, z10);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function0 = (Function0) objSgXstV;
            }
            sFMiYaMK94T.uYRSwDm();
            eLbhX59K(mY3jREszJ2B0a16, function0, jqavh19, z1111, u080f2, vVpVRy2, sFMiYaMK94T, i12 & 524160, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh19;
            z13 = z1111;
            u080f3 = u080f2;
        }
        vVpVRy3 = vVpVRy2;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(z10, function1, jqavh3, z13, u080f3, vVpVRy3, i10, i11));
        }
    }

    public static final void rjljd6i(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, long j10, long j11, float f10, float f11) {
        float f12 = f11 / 2.0f;
        androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(f11, 0.0f, 0, 0, null, 30, null);
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a());
        if (androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, j11)) {
            androidx.compose.ui.graphics.drawscope.XbU7b.bbHLTg0(xbU7b, j10, 0L, fu36n3.SFMiYa.eszJ2B0a(fRjljd6i, fRjljd6i), fu36n3.AAnYcst.aXYSYCVY(f10, 0.0f, 2, null), androidx.compose.ui.graphics.drawscope.JQAVH.eszJ2B0a, 0.0f, null, 0, 226, null);
            return;
        }
        float f13 = fRjljd6i - (2 * f11);
        androidx.compose.ui.graphics.drawscope.XbU7b.bbHLTg0(xbU7b, j10, fu36n3.GU39Hcg.eszJ2B0a(f11, f11), fu36n3.SFMiYa.eszJ2B0a(f13, f13), fu36n3.AAnYcst.aXYSYCVY(Math.max(0.0f, f10 - f11), 0.0f, 2, null), androidx.compose.ui.graphics.drawscope.JQAVH.eszJ2B0a, 0.0f, null, 0, 224, null);
        float f14 = fRjljd6i - f11;
        androidx.compose.ui.graphics.drawscope.XbU7b.bbHLTg0(xbU7b, j11, fu36n3.GU39Hcg.eszJ2B0a(f12, f12), fu36n3.SFMiYa.eszJ2B0a(f14, f14), fu36n3.AAnYcst.aXYSYCVY(f10 - f12, 0.0f, 2, null), lx1jI, 0.0f, null, 0, 224, null);
    }

    public static final void zPJpxWz(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, long j10, float f10, float f11, float f12, SFMiYa sFMiYa) {
        androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(f12, 0.0f, DVb0tc.eszJ2B0a.eLbhX59K(), 0, null, 26, null);
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a());
        float fAXYSYCVY = bz1me5.AAnYcst.aXYSYCVY(0.4f, 0.5f, f11);
        float fAXYSYCVY2 = bz1me5.AAnYcst.aXYSYCVY(0.7f, 0.5f, f11);
        float fAXYSYCVY3 = bz1me5.AAnYcst.aXYSYCVY(0.5f, 0.5f, f11);
        float fAXYSYCVY4 = bz1me5.AAnYcst.aXYSYCVY(0.3f, 0.5f, f11);
        sFMiYa.eszJ2B0a().reset();
        sFMiYa.eszJ2B0a().eszJ2B0a(0.2f * fRjljd6i, fAXYSYCVY3 * fRjljd6i);
        sFMiYa.eszJ2B0a().aXYSYCVY(fAXYSYCVY * fRjljd6i, fAXYSYCVY2 * fRjljd6i);
        sFMiYa.eszJ2B0a().aXYSYCVY(0.8f * fRjljd6i, fRjljd6i * fAXYSYCVY4);
        sFMiYa.aXYSYCVY().eLbhX59K(sFMiYa.eszJ2B0a(), false);
        sFMiYa.eLbhX59K().reset();
        sFMiYa.aXYSYCVY().eszJ2B0a(0.0f, sFMiYa.aXYSYCVY().getLength() * f10, sFMiYa.eLbhX59K(), true);
        androidx.compose.ui.graphics.drawscope.XbU7b.kOOHmYh(xbU7b, sFMiYa.eLbhX59K(), j10, 0.0f, lx1jI, null, 0, 52, null);
    }
}
