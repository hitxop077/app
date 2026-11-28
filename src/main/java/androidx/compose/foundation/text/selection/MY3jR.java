package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.EmRtIy;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.TYys0Y;
import androidx.compose.ui.graphics.ZwLPSrZ;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.platform.TEyEX;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ boolean $isLeft;
        final /* synthetic */ long $minTouchTargetSize;
        final /* synthetic */ HicDZW $offsetProvider;
        final /* synthetic */ androidx.compose.ui.JQAVH $semanticsModifier;
        final /* synthetic */ TEyEX $viewConfiguration;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0421MY3jR extends Lambda implements Function2 {
            final /* synthetic */ boolean $isLeft;
            final /* synthetic */ long $minTouchTargetSize;
            final /* synthetic */ HicDZW $offsetProvider;
            final /* synthetic */ androidx.compose.ui.JQAVH $semanticsModifier;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.MY3jR$AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0422AAnYcst extends Lambda implements Function0 {
                final /* synthetic */ HicDZW $offsetProvider;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0422AAnYcst(HicDZW hicDZW) {
                    super(0);
                    this.$offsetProvider = hicDZW;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(fu36n3.GU39Hcg.eLbhX59K(this.$offsetProvider.eszJ2B0a()));
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0423MY3jR extends Lambda implements Function0 {
                final /* synthetic */ HicDZW $offsetProvider;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0423MY3jR(HicDZW hicDZW) {
                    super(0);
                    this.$offsetProvider = hicDZW;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(fu36n3.GU39Hcg.eLbhX59K(this.$offsetProvider.eszJ2B0a()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0421MY3jR(long j10, boolean z10, androidx.compose.ui.JQAVH jqavh, HicDZW hicDZW) {
                super(2);
                this.$minTouchTargetSize = j10;
                this.$isLeft = z10;
                this.$semanticsModifier = jqavh;
                this.$offsetProvider = hicDZW;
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1426434671, i10, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:83)");
                }
                if (this.$minTouchTargetSize != 9205357640488583168L) {
                    sFMiYa.rJCQt16(-837727128);
                    androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdAXYSYCVY = this.$isLeft ? androidx.compose.foundation.layout.N1vNRFSd.MY3jR.eszJ2B0a.aXYSYCVY() : androidx.compose.foundation.layout.N1vNRFSd.MY3jR.eszJ2B0a.eszJ2B0a();
                    androidx.compose.ui.JQAVH jqavhRJCQt16 = Wg91SLQ.rJCQt16(this.$semanticsModifier, fxz8mb.Lx1jI.oZ7qYn(this.$minTouchTargetSize), fxz8mb.Lx1jI.dUI84(this.$minTouchTargetSize), 0.0f, 0.0f, 12, null);
                    HicDZW hicDZW = this.$offsetProvider;
                    boolean z10 = this.$isLeft;
                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdAXYSYCVY, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYa, 0);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhRJCQt16);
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    boolean zANB31q = sFMiYa.aNB31q(hicDZW);
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new C0423MY3jR(hicDZW);
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    MY3jR.eLbhX59K(mY3jR2, (Function0) objSgXstV, z10, sFMiYa, 6);
                    sFMiYa.dUI84();
                    sFMiYa.uYRSwDm();
                } else {
                    sFMiYa.rJCQt16(-836867312);
                    androidx.compose.ui.JQAVH jqavh = this.$semanticsModifier;
                    boolean zANB31q2 = sFMiYa.aNB31q(this.$offsetProvider);
                    HicDZW hicDZW2 = this.$offsetProvider;
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new C0422AAnYcst(hicDZW2);
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    MY3jR.eLbhX59K(jqavh, (Function0) objSgXstV2, this.$isLeft, sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(TEyEX tEyEX, long j10, boolean z10, androidx.compose.ui.JQAVH jqavh, HicDZW hicDZW) {
            super(2);
            this.$viewConfiguration = tEyEX;
            this.$minTouchTargetSize = j10;
            this.$isLeft = z10;
            this.$semanticsModifier = jqavh;
            this.$offsetProvider = hicDZW;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(280174801, i10, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:82)");
            }
            androidx.compose.runtime.LksRT6.eszJ2B0a(CuakH3s9.rtsRj().zDWsfFRp(this.$viewConfiguration), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1426434671, true, new C0421MY3jR(this.$minTouchTargetSize, this.$isLeft, this.$semanticsModifier, this.$offsetProvider), sFMiYa, 54), sFMiYa, HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ boolean $isLeft;
        final /* synthetic */ boolean $isStartHandle;
        final /* synthetic */ HicDZW $offsetProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(HicDZW hicDZW, boolean z10, boolean z11) {
            super(1);
            this.$offsetProvider = hicDZW;
            this.$isStartHandle = z10;
            this.$isLeft = z11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            long jEszJ2B0a = this.$offsetProvider.eszJ2B0a();
            xR9Xco.eLbhX59K(Jg4Z0Io9.zDWsfFRp(), new JmXmcSi(this.$isStartHandle ? androidx.compose.foundation.text.VVpVRy.SelectionStart : androidx.compose.foundation.text.VVpVRy.SelectionEnd, jEszJ2B0a, this.$isLeft ? AXWzg4r.Left : AXWzg4r.Right, fu36n3.GU39Hcg.eLbhX59K(jEszJ2B0a), null));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0424MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $handleReferencePoint;
        final /* synthetic */ HicDZW $positionProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0424MY3jR(HicDZW hicDZW, androidx.compose.ui.RFQ3AA8 rfq3aa8, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$positionProvider = hicDZW;
            this.$handleReferencePoint = rfq3aa8;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            MY3jR.eszJ2B0a(this.$positionProvider, this.$handleReferencePoint, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function0<Boolean> $iconVisible;
        final /* synthetic */ boolean $isLeft;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.compose.ui.JQAVH jqavh, Function0<Boolean> function0, boolean z10, int i10) {
            super(2);
            this.$modifier = jqavh;
            this.$iconVisible = function0;
            this.$isLeft = z10;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            MY3jR.eLbhX59K(this.$modifier, this.$iconVisible, this.$isLeft, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.ui.text.style.HicDZW $direction;
        final /* synthetic */ boolean $handlesCrossed;
        final /* synthetic */ boolean $isStartHandle;
        final /* synthetic */ long $minTouchTargetSize;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ HicDZW $offsetProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(HicDZW hicDZW, boolean z10, androidx.compose.ui.text.style.HicDZW hicDZW2, boolean z11, long j10, androidx.compose.ui.JQAVH jqavh, int i10, int i11) {
            super(2);
            this.$offsetProvider = hicDZW;
            this.$isStartHandle = z10;
            this.$direction = hicDZW2;
            this.$handlesCrossed = z11;
            this.$minTouchTargetSize = j10;
            this.$modifier = jqavh;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            MY3jR.aXYSYCVY(this.$offsetProvider, this.$isStartHandle, this.$direction, this.$handlesCrossed, this.$minTouchTargetSize, this.$modifier, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function3 {
        final /* synthetic */ Function0<Boolean> $iconVisible;
        final /* synthetic */ boolean $isLeft;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.MY3jR$XbU7b$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0425MY3jR extends Lambda implements Function1 {
            final /* synthetic */ long $handleColor;
            final /* synthetic */ Function0<Boolean> $iconVisible;
            final /* synthetic */ boolean $isLeft;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.MY3jR$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0426MY3jR extends Lambda implements Function1 {
                final /* synthetic */ CpUzy $colorFilter;
                final /* synthetic */ ZwLPSrZ $handleImage;
                final /* synthetic */ Function0<Boolean> $iconVisible;
                final /* synthetic */ boolean $isLeft;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0426MY3jR(Function0<Boolean> function0, boolean z10, ZwLPSrZ zwLPSrZ, CpUzy cpUzy) {
                    super(1);
                    this.$iconVisible = function0;
                    this.$isLeft = z10;
                    this.$handleImage = zwLPSrZ;
                    this.$colorFilter = cpUzy;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
                    rfq3aa8.rD35B();
                    if (this.$iconVisible.invoke().booleanValue()) {
                        if (!this.$isLeft) {
                            androidx.compose.ui.graphics.drawscope.XbU7b.supclA(rfq3aa8, this.$handleImage, 0L, 0.0f, null, this.$colorFilter, 0, 46, null);
                            return;
                        }
                        ZwLPSrZ zwLPSrZ = this.$handleImage;
                        CpUzy cpUzy = this.$colorFilter;
                        long jGGesuy64 = rfq3aa8.gGesuy64();
                        androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = rfq3aa8.oG3PNj();
                        long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
                        lNd998wOG3PNj.zDWsfFRp().c1pvtY();
                        try {
                            lNd998wOG3PNj.dUI84().osx7Pl0E(-1.0f, 1.0f, jGGesuy64);
                            androidx.compose.ui.graphics.drawscope.XbU7b.supclA(rfq3aa8, zwLPSrZ, 0L, 0.0f, null, cpUzy, 0, 46, null);
                        } finally {
                            lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                            lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0425MY3jR(long j10, Function0<Boolean> function0, boolean z10) {
                super(1);
                this.$handleColor = j10;
                this.$iconVisible = function0;
                this.$isLeft = z10;
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.draw.Bv3FS invoke(androidx.compose.ui.draw.W7Cnq5 w7Cnq5) {
                return w7Cnq5.jAM6dcNA(new C0426MY3jR(this.$iconVisible, this.$isLeft, MY3jR.zDWsfFRp(w7Cnq5, fu36n3.VVpVRy.rjljd6i(w7Cnq5.eszJ2B0a()) / 2.0f), CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, this.$handleColor, 0, 2, null)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function0<Boolean> function0, boolean z10) {
            super(3);
            this.$iconVisible = function0;
            this.$isLeft = z10;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-196777734);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-196777734, i10, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:134)");
            }
            long jAXYSYCVY = ((RNKsLmd) sFMiYa.gA0EO(I1KGSb0S.aXYSYCVY())).aXYSYCVY();
            boolean zBsO5Vo = sFMiYa.bsO5Vo(jAXYSYCVY) | sFMiYa.mTWLV(this.$iconVisible) | sFMiYa.rtsRj(this.$isLeft);
            Function0<Boolean> function0 = this.$iconVisible;
            boolean z10 = this.$isLeft;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zBsO5Vo || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new C0425MY3jR(jAXYSYCVY, function0, z10);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.draw.Lx1jI.eLbhX59K(jqavh, (Function1) objSgXstV);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhELbhX59K;
        }
    }

    public static final void aXYSYCVY(HicDZW hicDZW, boolean z10, androidx.compose.ui.text.style.HicDZW hicDZW2, boolean z11, long j10, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.ui.text.style.HicDZW hicDZW3;
        boolean z12;
        long jEszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-843755800);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(hicDZW) : sFMiYaMK94T.aNB31q(hicDZW) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
            hicDZW3 = hicDZW2;
        } else {
            hicDZW3 = hicDZW2;
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(hicDZW3) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            z12 = z11;
        } else {
            z12 = z11;
            if ((i10 & 3072) == 0) {
                i12 |= sFMiYaMK94T.rtsRj(z12) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
        }
        if ((i10 & 24576) == 0) {
            jEszJ2B0a = j10;
            i12 |= ((i11 & 16) == 0 && sFMiYaMK94T.bsO5Vo(jEszJ2B0a)) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            jEszJ2B0a = j10;
        }
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 131072 : 65536;
        }
        if ((74899 & i12) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0 && !sFMiYaMK94T.q1ORKN()) {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                }
            } else if ((i11 & 16) != 0) {
                jEszJ2B0a = fxz8mb.Lx1jI.aXYSYCVY.eszJ2B0a();
                i12 &= -57345;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-843755800, i12, -1, "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:64)");
            }
            boolean zOsx7Pl0E = Jg4Z0Io9.osx7Pl0E(z10, hicDZW2, z11);
            androidx.compose.ui.MY3jR mY3jR = androidx.compose.ui.MY3jR.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8 rfq3aa8AXYSYCVY = zOsx7Pl0E ? mY3jR.aXYSYCVY() : mY3jR.eszJ2B0a();
            int i13 = i12 & 14;
            boolean zRtsRj = ((i12 & 112) == 32) | (i13 == 4 || ((i12 & 8) != 0 && sFMiYaMK94T.aNB31q(hicDZW))) | sFMiYaMK94T.rtsRj(zOsx7Pl0E);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zRtsRj || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new LNd998w(hicDZW, z10, zOsx7Pl0E);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            long j11 = jEszJ2B0a;
            eszJ2B0a(hicDZW, rfq3aa8AXYSYCVY, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(280174801, true, new AAnYcst((TEyEX) sFMiYaMK94T.gA0EO(CuakH3s9.rtsRj()), j11, zOsx7Pl0E, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh, false, (Function1) objSgXstV, 1, null), hicDZW), sFMiYaMK94T, 54), sFMiYaMK94T, i13 | 384);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jEszJ2B0a = j11;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(hicDZW, z10, hicDZW3, z12, jEszJ2B0a, jqavh, i10, i11));
        }
    }

    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, Function0 function0, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2111672474);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2111672474, i11, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:122)");
            }
            FjjWA4N.eszJ2B0a(ivfTYNl(Wg91SLQ.oyaOvpOs(jqavh, Jg4Z0Io9.eLbhX59K(), Jg4Z0Io9.aXYSYCVY()), function0, z10), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(jqavh, function0, z10, i10));
        }
    }

    public static final void eszJ2B0a(HicDZW hicDZW, androidx.compose.ui.RFQ3AA8 rfq3aa8, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(476043083);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(hicDZW) : sFMiYaMK94T.aNB31q(hicDZW) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(rfq3aa8) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(476043083, i11, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:247)");
            }
            boolean z10 = false;
            boolean z11 = (i11 & 112) == 32;
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && sFMiYaMK94T.mTWLV(hicDZW))) {
                z10 = true;
            }
            boolean z12 = z11 | z10;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new W7Cnq5(rfq3aa8, hicDZW);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.window.RFQ3AA8.eszJ2B0a((W7Cnq5) objSgXstV, null, new androidx.compose.ui.window.NUIvmoc(false, false, false, null, true, false, 15, null), function2, sFMiYaMK94T, ((i11 << 3) & 7168) | 384, 2);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new C0424MY3jR(hicDZW, rfq3aa8, function2, i10));
        }
    }

    public static final androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, Function0 function0, boolean z10) {
        return androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new XbU7b(function0, z10), 1, null);
    }

    public static final ZwLPSrZ zDWsfFRp(androidx.compose.ui.draw.W7Cnq5 w7Cnq5, float f10) {
        int iCeil = ((int) Math.ceil(f10)) * 2;
        androidx.compose.foundation.text.selection.XbU7b xbU7b = androidx.compose.foundation.text.selection.XbU7b.eszJ2B0a;
        ZwLPSrZ zwLPSrZELbhX59K = xbU7b.eLbhX59K();
        androidx.compose.ui.graphics.Wg91SLQ wg91SLQEszJ2B0a = xbU7b.eszJ2B0a();
        androidx.compose.ui.graphics.drawscope.MY3jR mY3jRAXYSYCVY = xbU7b.aXYSYCVY();
        if (zwLPSrZELbhX59K == null || wg91SLQEszJ2B0a == null || iCeil > zwLPSrZELbhX59K.getWidth() || iCeil > zwLPSrZELbhX59K.getHeight()) {
            zwLPSrZELbhX59K = EmRtIy.aXYSYCVY(iCeil, iCeil, TYys0Y.aXYSYCVY.eszJ2B0a(), false, null, 24, null);
            xbU7b.osx7Pl0E(zwLPSrZELbhX59K);
            wg91SLQEszJ2B0a = androidx.compose.ui.graphics.FjjWA4N.eszJ2B0a(zwLPSrZELbhX59K);
            xbU7b.zDWsfFRp(wg91SLQEszJ2B0a);
        }
        ZwLPSrZ zwLPSrZ = zwLPSrZELbhX59K;
        androidx.compose.ui.graphics.Wg91SLQ wg91SLQ = wg91SLQEszJ2B0a;
        if (mY3jRAXYSYCVY == null) {
            mY3jRAXYSYCVY = new androidx.compose.ui.graphics.drawscope.MY3jR();
            xbU7b.ivfTYNl(mY3jRAXYSYCVY);
        }
        androidx.compose.ui.graphics.drawscope.MY3jR mY3jR = mY3jRAXYSYCVY;
        fxz8mb.AXWzg4r layoutDirection = w7Cnq5.getLayoutDirection();
        long jEszJ2B0a = fu36n3.SFMiYa.eszJ2B0a(zwLPSrZ.getWidth(), zwLPSrZ.getHeight());
        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr = mY3jR.fk0tr();
        fxz8mb.LNd998w lNd998wEszJ2B0a = c0508MY3jRFk0tr.eszJ2B0a();
        fxz8mb.AXWzg4r aXWzg4rAXYSYCVY = c0508MY3jRFk0tr.aXYSYCVY();
        androidx.compose.ui.graphics.Wg91SLQ wg91SLQELbhX59K = c0508MY3jRFk0tr.eLbhX59K();
        long jZDWsfFRp = c0508MY3jRFk0tr.zDWsfFRp();
        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr2 = mY3jR.fk0tr();
        c0508MY3jRFk0tr2.zPJpxWz(w7Cnq5);
        c0508MY3jRFk0tr2.qLLw0g(layoutDirection);
        c0508MY3jRFk0tr2.rjljd6i(wg91SLQ);
        c0508MY3jRFk0tr2.q1ORKN(jEszJ2B0a);
        wg91SLQ.c1pvtY();
        androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(mY3jR, ANa7XE.aXYSYCVY.eszJ2B0a(), 0L, mY3jR.eszJ2B0a(), 0.0f, null, null, androidx.compose.ui.graphics.CuakH3s9.eszJ2B0a.eszJ2B0a(), 58, null);
        androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(mY3jR, IvVqPzQ.zDWsfFRp(4278190080L), fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K(), fu36n3.SFMiYa.eszJ2B0a(f10, f10), 0.0f, null, null, 0, 120, null);
        androidx.compose.ui.graphics.drawscope.XbU7b.oZuW0(mY3jR, IvVqPzQ.zDWsfFRp(4278190080L), f10, fu36n3.GU39Hcg.eszJ2B0a(f10, f10), 0.0f, null, null, 0, 120, null);
        wg91SLQ.rJCQt16();
        androidx.compose.ui.graphics.drawscope.MY3jR.C0508MY3jR c0508MY3jRFk0tr3 = mY3jR.fk0tr();
        c0508MY3jRFk0tr3.zPJpxWz(lNd998wEszJ2B0a);
        c0508MY3jRFk0tr3.qLLw0g(aXWzg4rAXYSYCVY);
        c0508MY3jRFk0tr3.rjljd6i(wg91SLQELbhX59K);
        c0508MY3jRFk0tr3.q1ORKN(jZDWsfFRp);
        return zwLPSrZ;
    }
}
