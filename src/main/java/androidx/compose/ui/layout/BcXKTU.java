package androidx.compose.ui.layout;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BcXKTU {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function2<Wg91SLQ, fxz8mb.AAnYcst, O0DWnU> $measurePolicy;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(androidx.compose.ui.JQAVH jqavh, Function2<? super Wg91SLQ, ? super fxz8mb.AAnYcst, ? extends O0DWnU> function2, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$measurePolicy = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            BcXKTU.eszJ2B0a(this.$modifier, this.$measurePolicy, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function2<Wg91SLQ, fxz8mb.AAnYcst, O0DWnU> $measurePolicy;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ AjKBk $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(AjKBk ajKBk, androidx.compose.ui.JQAVH jqavh, Function2<? super Wg91SLQ, ? super fxz8mb.AAnYcst, ? extends O0DWnU> function2, int i10, int i11) {
            super(2);
            this.$state = ajKBk;
            this.$modifier = jqavh;
            this.$measurePolicy = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            BcXKTU.aXYSYCVY(this.$state, this.$modifier, this.$measurePolicy, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String toString() {
            return "ReusedSlotId";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ AjKBk $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AjKBk ajKBk) {
            super(0);
            this.$state = ajKBk;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m205invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m205invoke() {
            this.$state.zDWsfFRp();
        }
    }

    public static final void aXYSYCVY(AjKBk ajKBk, androidx.compose.ui.JQAVH jqavh, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-511989831);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(ajKBk) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-511989831, i12, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:112)");
            }
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.O5Z56VT6 o5z56vt6ZDWsfFRp = androidx.compose.runtime.Lx1jI.zDWsfFRp(sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            Function0 function0EszJ2B0a = androidx.compose.ui.node.EY5bX.xDFeab8G.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, ajKBk, ajKBk.dUI84());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, o5z56vt6ZDWsfFRp, ajKBk.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, function2, ajKBk.osx7Pl0E());
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            sFMiYaMK94T.dUI84();
            if (sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.rJCQt16(-26502501);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-26580342);
                boolean zANB31q = sFMiYaMK94T.aNB31q(ajKBk);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new RFQ3AA8(ajKBk);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.ui.JQAVH jqavh2 = jqavh;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(ajKBk, jqavh2, function2, i10, i11));
        }
    }

    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        Function2 function3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1298353104);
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
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function3 = function2;
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.ui.JQAVH jqavh2 = jqavh;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1298353104, i12, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:78)");
            }
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new AjKBk();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            function3 = function2;
            aXYSYCVY((AjKBk) objSgXstV, jqavh2, function3, sFMiYaMK94T, (i12 << 3) & 1008, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh = jqavh2;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(jqavh, function3, i10, i11));
        }
    }
}
