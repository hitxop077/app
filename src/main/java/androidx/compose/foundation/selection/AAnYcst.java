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
import androidx.compose.ui.semantics.W7Cnq5;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ QLaNltKD $indication;
        final /* synthetic */ Function0 $onClick$inlined;
        final /* synthetic */ W7Cnq5 $role$inlined;
        final /* synthetic */ boolean $selected$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(QLaNltKD qLaNltKD, boolean z10, boolean z11, W7Cnq5 w7Cnq5, Function0 function0) {
            super(3);
            this.$indication = qLaNltKD;
            this.$selected$inlined = z10;
            this.$enabled$inlined = z11;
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
            JQAVH jqavhIvfTYNl = CWlPQz9u.aXYSYCVY(JQAVH.eszJ2B0a, vVpVRy, this.$indication).ivfTYNl(new SelectableElement(this.$selected$inlined, vVpVRy, null, this.$enabled$inlined, this.$role$inlined, this.$onClick$inlined, null));
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl;
        }
    }

    public static final JQAVH eszJ2B0a(JQAVH jqavh, boolean z10, VVpVRy vVpVRy, QLaNltKD qLaNltKD, boolean z11, W7Cnq5 w7Cnq5, Function0 function0) {
        JQAVH jqavhIvfTYNl;
        if (qLaNltKD instanceof Kuh1mAB7) {
            jqavhIvfTYNl = new SelectableElement(z10, vVpVRy, (Kuh1mAB7) qLaNltKD, z11, w7Cnq5, function0, null);
        } else if (qLaNltKD == null) {
            jqavhIvfTYNl = new SelectableElement(z10, vVpVRy, null, z11, w7Cnq5, function0, null);
        } else {
            jqavhIvfTYNl = vVpVRy != null ? CWlPQz9u.aXYSYCVY(JQAVH.eszJ2B0a, vVpVRy, qLaNltKD).ivfTYNl(new SelectableElement(z10, vVpVRy, null, z11, w7Cnq5, function0, null)) : GU39Hcg.eLbhX59K(JQAVH.eszJ2B0a, null, new MY3jR(qLaNltKD, z10, z11, w7Cnq5, function0), 1, null);
        }
        return jqavh.ivfTYNl(jqavhIvfTYNl);
    }
}
