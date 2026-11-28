package androidx.compose.foundation;

import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VaiTyLF {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.gestures.H8UuVVi $flingBehavior$inlined;
        final /* synthetic */ boolean $isScrollable$inlined;
        final /* synthetic */ boolean $isVertical$inlined;
        final /* synthetic */ boolean $reverseScrolling$inlined;
        final /* synthetic */ CPitRVD $state$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CPitRVD cPitRVD, boolean z10, androidx.compose.foundation.gestures.H8UuVVi h8UuVVi, boolean z11, boolean z12) {
            super(1);
            this.$state$inlined = cPitRVD;
            this.$reverseScrolling$inlined = z10;
            this.$flingBehavior$inlined = h8UuVVi;
            this.$isScrollable$inlined = z11;
            this.$isVertical$inlined = z12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ int $initial;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10) {
            super(0);
            this.$initial = i10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CPitRVD invoke() {
            return new CPitRVD(this.$initial);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function3 {
        final /* synthetic */ androidx.compose.foundation.gestures.H8UuVVi $flingBehavior;
        final /* synthetic */ boolean $isScrollable;
        final /* synthetic */ boolean $isVertical;
        final /* synthetic */ boolean $reverseScrolling;
        final /* synthetic */ CPitRVD $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(CPitRVD cPitRVD, boolean z10, androidx.compose.foundation.gestures.H8UuVVi h8UuVVi, boolean z11, boolean z12) {
            super(3);
            this.$state = cPitRVD;
            this.$reverseScrolling = z10;
            this.$flingBehavior = h8UuVVi;
            this.$isScrollable = z11;
            this.$isVertical = z12;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(1478351300);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1478351300, i10, -1, "androidx.compose.foundation.scroll.<anonymous> (Scroll.kt:276)");
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.ui.JQAVH.eszJ2B0a.ivfTYNl(new ScrollSemanticsElement(this.$state, this.$reverseScrolling, this.$flingBehavior, this.$isScrollable, this.$isVertical));
            CPitRVD cPitRVD = this.$state;
            androidx.compose.ui.JQAVH jqavhIvfTYNl2 = BcXKTU.eszJ2B0a(jqavhIvfTYNl, cPitRVD, this.$isVertical ? androidx.compose.foundation.gestures.AliKj1I.Vertical : androidx.compose.foundation.gestures.AliKj1I.Horizontal, this.$isScrollable, this.$reverseScrolling, this.$flingBehavior, cPitRVD.uTIfLNK0(), null, sFMiYa, 0, 64).ivfTYNl(new ScrollingLayoutElement(this.$state, this.$reverseScrolling, this.$isVertical));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl2;
        }
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, CPitRVD cPitRVD, boolean z10, androidx.compose.foundation.gestures.H8UuVVi h8UuVVi, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            h8UuVVi = null;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return eszJ2B0a(jqavh, cPitRVD, z10, h8UuVVi, z11);
    }

    public static final CPitRVD eLbhX59K(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        boolean z10 = true;
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1464256199, i11, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:69)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = CPitRVD.rjljd6i.eszJ2B0a();
        if ((((i11 & 14) ^ 6) <= 4 || !sFMiYa.n84TFkA9(i10)) && (i11 & 6) != 4) {
            z10 = false;
        }
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new MY3jR(i10);
            sFMiYa.z3luKc(objSgXstV);
        }
        CPitRVD cPitRVD = (CPitRVD) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV, sFMiYa, 0, 4);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return cPitRVD;
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, CPitRVD cPitRVD, boolean z10, androidx.compose.foundation.gestures.H8UuVVi h8UuVVi, boolean z11) {
        return zDWsfFRp(jqavh, cPitRVD, z11, h8UuVVi, z10, false);
    }

    public static final androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, CPitRVD cPitRVD, boolean z10, androidx.compose.foundation.gestures.H8UuVVi h8UuVVi, boolean z11) {
        return zDWsfFRp(jqavh, cPitRVD, z11, h8UuVVi, z10, true);
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, CPitRVD cPitRVD, boolean z10, androidx.compose.foundation.gestures.H8UuVVi h8UuVVi, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            h8UuVVi = null;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return ivfTYNl(jqavh, cPitRVD, z10, h8UuVVi, z11);
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, CPitRVD cPitRVD, boolean z10, androidx.compose.foundation.gestures.H8UuVVi h8UuVVi, boolean z11, boolean z12) {
        CPitRVD cPitRVD2;
        boolean z13;
        androidx.compose.foundation.gestures.H8UuVVi h8UuVVi2;
        boolean z14;
        boolean z15;
        Function1 function1EszJ2B0a;
        if (Ctz0A.aXYSYCVY()) {
            cPitRVD2 = cPitRVD;
            z13 = z10;
            h8UuVVi2 = h8UuVVi;
            z14 = z11;
            z15 = z12;
            function1EszJ2B0a = new AAnYcst(cPitRVD2, z13, h8UuVVi2, z14, z15);
        } else {
            cPitRVD2 = cPitRVD;
            z13 = z10;
            h8UuVVi2 = h8UuVVi;
            z14 = z11;
            z15 = z12;
            function1EszJ2B0a = Ctz0A.eszJ2B0a();
        }
        boolean z16 = z15;
        boolean z17 = z14;
        androidx.compose.foundation.gestures.H8UuVVi h8UuVVi3 = h8UuVVi2;
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, function1EszJ2B0a, new RFQ3AA8(cPitRVD2, z13, h8UuVVi3, z17, z16));
    }
}
