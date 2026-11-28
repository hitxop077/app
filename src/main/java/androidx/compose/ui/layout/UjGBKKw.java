package androidx.compose.ui.layout;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class UjGBKKw {
    public static final Function2 eszJ2B0a = N1vNRFSd.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.node.EY5bX) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.node.EY5bX eY5bX) {
            eY5bX.vY04b(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function3<RNKsLmd, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function3<? super RNKsLmd, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, int i10) {
            super(2);
            this.$content = function3;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            UjGBKKw.eszJ2B0a(this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.node.EY5bX invoke() {
            return new androidx.compose.ui.node.EY5bX(true, 0, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Boolean invoke(CuakH3s9.MY3jR mY3jR, Jg4Z0Io9 jg4Z0Io9) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.ui.node.EY5bX $this_set;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.ui.node.EY5bX eY5bX) {
                super(0);
                this.$this_set = eY5bX;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Jg4Z0Io9 invoke() {
                androidx.compose.ui.node.EY5bX eY5bXRCZ0V = this.$this_set.rCZ0V();
                Intrinsics.checkNotNull(eY5bXRCZ0V);
                return eY5bXRCZ0V.m7KrVcu().iH2Sq1o7();
            }
        }

        public RFQ3AA8() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.ui.node.EY5bX) obj, (I1KGSb0S) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.node.EY5bX eY5bX, I1KGSb0S i1KGSb0S) {
            i1KGSb0S.eszJ2B0a(new MY3jR(eY5bX));
        }
    }

    public static final void eszJ2B0a(Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1078066484);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(function3) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1078066484, i11, -1, "androidx.compose.ui.layout.LookaheadScope (LookaheadScope.kt:50)");
            }
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new I1KGSb0S(null, 1, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            I1KGSb0S i1KGSb0S = (I1KGSb0S) objSgXstV;
            MY3jR mY3jR = MY3jR.INSTANCE;
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(mY3jR);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.aXYSYCVY(sFMiYaEszJ2B0a, AAnYcst.INSTANCE);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, i1KGSb0S, RFQ3AA8.INSTANCE);
            function3.invoke(i1KGSb0S, sFMiYaMK94T, Integer.valueOf((i11 << 3) & 112));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(function3, i10));
        }
    }
}
