package androidx.compose.foundation.selection;

import androidx.compose.foundation.CWlPQz9u;
import androidx.compose.foundation.Kuh1mAB7;
import androidx.compose.foundation.QLaNltKD;
import androidx.compose.foundation.interaction.Bv3FS;
import androidx.compose.foundation.interaction.VVpVRy;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.GU39Hcg;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import androidx.compose.ui.semantics.W7Cnq5;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ QLaNltKD $indication;
        final /* synthetic */ Function1 $onValueChange$inlined;
        final /* synthetic */ W7Cnq5 $role$inlined;
        final /* synthetic */ boolean $value$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(QLaNltKD qLaNltKD, boolean z10, boolean z11, W7Cnq5 w7Cnq5, Function1 function1) {
            super(3);
            this.$indication = qLaNltKD;
            this.$value$inlined = z10;
            this.$enabled$inlined = z11;
            this.$role$inlined = w7Cnq5;
            this.$onValueChange$inlined = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((JQAVH) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final JQAVH invoke(JQAVH jqavh, SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-1525724089);
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = Bv3FS.eszJ2B0a();
                sFMiYa.z3luKc(objSgXstV);
            }
            VVpVRy vVpVRy = (VVpVRy) objSgXstV;
            JQAVH jqavhIvfTYNl = CWlPQz9u.aXYSYCVY(JQAVH.eszJ2B0a, vVpVRy, this.$indication).ivfTYNl(new ToggleableElement(this.$value$inlined, vVpVRy, null, this.$enabled$inlined, this.$role$inlined, this.$onValueChange$inlined, null));
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.selection.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0379LNd998w extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ QLaNltKD $indication;
        final /* synthetic */ Function0 $onClick$inlined;
        final /* synthetic */ W7Cnq5 $role$inlined;
        final /* synthetic */ joef5.MY3jR $state$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0379LNd998w(QLaNltKD qLaNltKD, joef5.MY3jR mY3jR, boolean z10, W7Cnq5 w7Cnq5, Function0 function0) {
            super(3);
            this.$indication = qLaNltKD;
            this.$state$inlined = mY3jR;
            this.$enabled$inlined = z10;
            this.$role$inlined = w7Cnq5;
            this.$onClick$inlined = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((JQAVH) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final JQAVH invoke(JQAVH jqavh, SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-1525724089);
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = Bv3FS.eszJ2B0a();
                sFMiYa.z3luKc(objSgXstV);
            }
            VVpVRy vVpVRy = (VVpVRy) objSgXstV;
            JQAVH jqavhIvfTYNl = CWlPQz9u.aXYSYCVY(JQAVH.eszJ2B0a, vVpVRy, this.$indication).ivfTYNl(new TriStateToggleableElement(this.$state$inlined, vVpVRy, null, this.$enabled$inlined, this.$role$inlined, this.$onClick$inlined, null));
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function1<Boolean, Unit> $onValueChange;
        final /* synthetic */ W7Cnq5 $role;
        final /* synthetic */ boolean $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(boolean z10, boolean z11, W7Cnq5 w7Cnq5, Function1<? super Boolean, Unit> function1) {
            super(3);
            this.$value = z10;
            this.$enabled = z11;
            this.$role = w7Cnq5;
            this.$onValueChange = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((JQAVH) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final JQAVH invoke(JQAVH jqavh, SFMiYa sFMiYa, int i10) {
            VVpVRy vVpVRy;
            sFMiYa.rJCQt16(290332169);
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(290332169, i10, -1, "androidx.compose.foundation.selection.toggleable.<anonymous> (Toggleable.kt:74)");
            }
            QLaNltKD qLaNltKD = (QLaNltKD) sFMiYa.gA0EO(CWlPQz9u.eszJ2B0a());
            if (qLaNltKD instanceof Kuh1mAB7) {
                sFMiYa.rJCQt16(-2130154122);
                sFMiYa.uYRSwDm();
                vVpVRy = null;
            } else {
                sFMiYa.rJCQt16(-2130046149);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = Bv3FS.eszJ2B0a();
                    sFMiYa.z3luKc(objSgXstV);
                }
                vVpVRy = (VVpVRy) objSgXstV;
                sFMiYa.uYRSwDm();
            }
            JQAVH jqavhEszJ2B0a = LNd998w.eszJ2B0a(JQAVH.eszJ2B0a, this.$value, vVpVRy, qLaNltKD, this.$enabled, this.$role, this.$onValueChange);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhEszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ Function1 $onValueChange$inlined;
        final /* synthetic */ W7Cnq5 $role$inlined;
        final /* synthetic */ boolean $value$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(boolean z10, boolean z11, W7Cnq5 w7Cnq5, Function1 function1) {
            super(1);
            this.$value$inlined = z10;
            this.$enabled$inlined = z11;
            this.$role$inlined = w7Cnq5;
            this.$onValueChange$inlined = function1;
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

    public static final JQAVH aXYSYCVY(JQAVH jqavh, boolean z10, boolean z11, W7Cnq5 w7Cnq5, Function1 function1) {
        return GU39Hcg.aXYSYCVY(jqavh, Ctz0A.aXYSYCVY() ? new RFQ3AA8(z10, z11, w7Cnq5, function1) : Ctz0A.eszJ2B0a(), new MY3jR(z10, z11, w7Cnq5, function1));
    }

    public static /* synthetic */ JQAVH eLbhX59K(JQAVH jqavh, boolean z10, boolean z11, W7Cnq5 w7Cnq5, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            w7Cnq5 = null;
        }
        return aXYSYCVY(jqavh, z10, z11, w7Cnq5, function1);
    }

    public static final JQAVH eszJ2B0a(JQAVH jqavh, boolean z10, VVpVRy vVpVRy, QLaNltKD qLaNltKD, boolean z11, W7Cnq5 w7Cnq5, Function1 function1) {
        JQAVH jqavhIvfTYNl;
        if (qLaNltKD instanceof Kuh1mAB7) {
            jqavhIvfTYNl = new ToggleableElement(z10, vVpVRy, (Kuh1mAB7) qLaNltKD, z11, w7Cnq5, function1, null);
        } else if (qLaNltKD == null) {
            jqavhIvfTYNl = new ToggleableElement(z10, vVpVRy, null, z11, w7Cnq5, function1, null);
        } else {
            jqavhIvfTYNl = vVpVRy != null ? CWlPQz9u.aXYSYCVY(JQAVH.eszJ2B0a, vVpVRy, qLaNltKD).ivfTYNl(new ToggleableElement(z10, vVpVRy, null, z11, w7Cnq5, function1, null)) : GU39Hcg.eLbhX59K(JQAVH.eszJ2B0a, null, new AAnYcst(qLaNltKD, z10, z11, w7Cnq5, function1), 1, null);
        }
        return jqavh.ivfTYNl(jqavhIvfTYNl);
    }

    public static final JQAVH zDWsfFRp(JQAVH jqavh, joef5.MY3jR mY3jR, VVpVRy vVpVRy, QLaNltKD qLaNltKD, boolean z10, W7Cnq5 w7Cnq5, Function0 function0) {
        JQAVH jqavhIvfTYNl;
        if (qLaNltKD instanceof Kuh1mAB7) {
            jqavhIvfTYNl = new TriStateToggleableElement(mY3jR, vVpVRy, (Kuh1mAB7) qLaNltKD, z10, w7Cnq5, function0, null);
        } else if (qLaNltKD == null) {
            jqavhIvfTYNl = new TriStateToggleableElement(mY3jR, vVpVRy, null, z10, w7Cnq5, function0, null);
        } else {
            jqavhIvfTYNl = vVpVRy != null ? CWlPQz9u.aXYSYCVY(JQAVH.eszJ2B0a, vVpVRy, qLaNltKD).ivfTYNl(new TriStateToggleableElement(mY3jR, vVpVRy, null, z10, w7Cnq5, function0, null)) : GU39Hcg.eLbhX59K(JQAVH.eszJ2B0a, null, new C0379LNd998w(qLaNltKD, mY3jR, z10, w7Cnq5, function0), 1, null);
        }
        return jqavh.ivfTYNl(jqavhIvfTYNl);
    }
}
