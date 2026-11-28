package androidx.compose.animation;

import androidx.compose.animation.core.CuakH3s9;
import androidx.compose.animation.core.GJpNs6;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.FjpcyPCD;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CWlPQz9u {
    public static final Function0 eszJ2B0a = AAnYcst.INSTANCE;
    public static final CuakH3s9 aXYSYCVY = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 400.0f, GJpNs6.dUI84(fu36n3.HicDZW.ivfTYNl), 1, null);
    public static final O0DWnU.MY3jR eLbhX59K = new RFQ3AA8();
    public static final Function2 zDWsfFRp = MY3jR.INSTANCE;
    public static final U080F ivfTYNl = new U080F() { // from class: androidx.compose.animation.YcaGN
        @Override // androidx.compose.animation.U080F
        public final androidx.compose.animation.core.EY5bX eszJ2B0a(fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
            return CWlPQz9u.aXYSYCVY(hicDZW, hicDZW2);
        }
    };
    public static final Lazy osx7Pl0E = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) XbU7b.INSTANCE);
    public static final androidx.collection.I1KGSb0S dUI84 = new androidx.collection.I1KGSb0S(0, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function4<O0DWnU, androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GU39Hcg(Function4<? super O0DWnU, ? super androidx.compose.ui.JQAVH, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, int i10) {
            super(2);
            this.$content = function4;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            CWlPQz9u.zDWsfFRp(this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function4 {
        final /* synthetic */ Function3<O0DWnU, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(androidx.compose.ui.JQAVH jqavh, Function3<? super O0DWnU, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3) {
            super(4);
            this.$modifier = jqavh;
            this.$content = function3;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((O0DWnU) obj, (androidx.compose.ui.JQAVH) obj2, (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(O0DWnU o0DWnU, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = (sFMiYa.mTWLV(o0DWnU) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= sFMiYa.mTWLV(jqavh) ? 32 : 16;
            }
            if ((i11 & 147) == 146 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-130587847, i11, -1, "androidx.compose.animation.SharedTransitionLayout.<anonymous> (SharedTransitionScope.kt:115)");
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl = this.$modifier.ivfTYNl(jqavh);
            Function3<O0DWnU, androidx.compose.runtime.SFMiYa, Integer, Unit> function3 = this.$content;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhIvfTYNl);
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
            function3.invoke(o0DWnU, sFMiYa, Integer.valueOf(i11 & 14));
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Void invoke(fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function3<O0DWnU, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(androidx.compose.ui.JQAVH jqavh, Function3<? super O0DWnU, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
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
            CWlPQz9u.eLbhX59K(this.$modifier, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements O0DWnU.MY3jR {
        @Override // androidx.compose.animation.O0DWnU.MY3jR
        public FjpcyPCD eszJ2B0a(O0DWnU.RFQ3AA8 rfq3aa8, fu36n3.HicDZW hicDZW, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w) {
            O0DWnU.RFQ3AA8 rfq3aa8IvfTYNl = rfq3aa8.ivfTYNl();
            if (rfq3aa8IvfTYNl != null) {
                return rfq3aa8IvfTYNl.eszJ2B0a();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function3 {
        final /* synthetic */ Function4<O0DWnU, androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ QLaNltKD $sharedScope;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(QLaNltKD qLaNltKD) {
                super(1);
                this.$sharedScope = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
                rfq3aa8.rD35B();
                this.$sharedScope.ivfTYNl(rfq3aa8);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function3 {
            final /* synthetic */ QLaNltKD $sharedScope;

            /* JADX INFO: renamed from: androidx.compose.animation.CWlPQz9u$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0306MY3jR extends Lambda implements Function1 {
                final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $p;
                final /* synthetic */ QLaNltKD $sharedScope;
                final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_layout;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0306MY3jR(androidx.compose.ui.layout.QLaNltKD qLaNltKD, QLaNltKD qLaNltKD2, androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
                    super(1);
                    this.$this_layout = qLaNltKD;
                    this.$sharedScope = qLaNltKD2;
                    this.$p = cuakH3s9;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
                    androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = mY3jR.zDWsfFRp();
                    if (jg4Z0Io9ZDWsfFRp != null) {
                        if (this.$this_layout.nCkWf()) {
                            this.$sharedScope.q1ORKN(jg4Z0Io9ZDWsfFRp);
                        } else {
                            this.$sharedScope.uTIfLNK0(jg4Z0Io9ZDWsfFRp);
                        }
                    }
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$p, 0, 0, 0.0f, 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QLaNltKD qLaNltKD) {
                super(3);
                this.$sharedScope = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m11invoke3p2s80s((androidx.compose.ui.layout.QLaNltKD) obj, (androidx.compose.ui.layout.QChIE25g) obj2, ((fxz8mb.AAnYcst) obj3).jAM6dcNA());
            }

            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
            public final androidx.compose.ui.layout.O0DWnU m11invoke3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
                return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new C0306MY3jR(qLaNltKD, this.$sharedScope, cuakH3s9PIeOLUO0), 4, null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function1 {
            final /* synthetic */ QLaNltKD $sharedScope;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
                public final /* synthetic */ QLaNltKD eszJ2B0a;

                public MY3jR(QLaNltKD qLaNltKD) {
                    this.eszJ2B0a = qLaNltKD;
                }

                @Override // androidx.compose.runtime.UvR31Td
                public void dispose() {
                    CWlPQz9u.dUI84().qLLw0g(this.eszJ2B0a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(QLaNltKD qLaNltKD) {
                super(1);
                this.$sharedScope = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
                return new MY3jR(this.$sharedScope);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(Function4<? super O0DWnU, ? super androidx.compose.ui.JQAVH, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4) {
            super(3);
            this.$content = function4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((androidx.compose.ui.layout.RNKsLmd) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.RNKsLmd rNKsLmd, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-863967934, i10, -1, "androidx.compose.animation.SharedTransitionScope.<anonymous> (SharedTransitionScope.kt:140)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
                sFMiYa.z3luKc(aliKj1I);
                objSgXstV = aliKj1I;
            }
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new QLaNltKD(rNKsLmd, qLaNltKDEszJ2B0a);
                sFMiYa.z3luKc(objSgXstV2);
            }
            QLaNltKD qLaNltKD = (QLaNltKD) objSgXstV2;
            Function4<O0DWnU, androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit> function4 = this.$content;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new MY3jR(qLaNltKD);
                sFMiYa.z3luKc(objSgXstV3);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.layout.GMtmhHQ.eszJ2B0a(mY3jR2, (Function3) objSgXstV3);
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new AAnYcst(qLaNltKD);
                sFMiYa.z3luKc(objSgXstV4);
            }
            function4.invoke(qLaNltKD, androidx.compose.ui.draw.Lx1jI.zDWsfFRp(jqavhEszJ2B0a, (Function1) objSgXstV4), sFMiYa, 6);
            Unit unit = Unit.INSTANCE;
            Object objSgXstV5 = sFMiYa.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new RFQ3AA8(qLaNltKD);
                sFMiYa.z3luKc(objSgXstV5);
            }
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(unit, (Function1) objSgXstV5, sFMiYa, 54);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        public static final XbU7b INSTANCE = new XbU7b();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Function0<Unit>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Function0<Unit> function0) {
                function0.invoke();
            }
        }

        public XbU7b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.runtime.snapshots.RkdvoZ invoke() {
            androidx.compose.runtime.snapshots.RkdvoZ rkdvoZ = new androidx.compose.runtime.snapshots.RkdvoZ(MY3jR.INSTANCE);
            rkdvoZ.rtsRj();
            return rkdvoZ;
        }
    }

    public static final androidx.compose.animation.core.EY5bX aXYSYCVY(fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
        return aXYSYCVY;
    }

    public static final androidx.compose.runtime.snapshots.RkdvoZ dUI84() {
        return (androidx.compose.runtime.snapshots.RkdvoZ) osx7Pl0E.getValue();
    }

    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2043053727);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2043053727, i12, -1, "androidx.compose.animation.SharedTransitionLayout (SharedTransitionScope.kt:111)");
            }
            zDWsfFRp(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-130587847, true, new LNd998w(jqavh, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(jqavh, function3, i10, i11));
        }
    }

    public static final void zDWsfFRp(Function4 function4, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2093217917);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(function4) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2093217917, i11, -1, "androidx.compose.animation.SharedTransitionScope (SharedTransitionScope.kt:138)");
            }
            androidx.compose.ui.layout.UjGBKKw.eszJ2B0a(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-863967934, true, new W7Cnq5(function4), sFMiYaMK94T, 54), sFMiYaMK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new GU39Hcg(function4, i10));
        }
    }
}
