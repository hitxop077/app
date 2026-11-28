package androidx.compose.foundation;

import androidx.compose.runtime.HUx1xD;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CWlPQz9u {
    public static final HUx1xD eszJ2B0a = androidx.compose.runtime.LksRT6.osx7Pl0E(MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ QLaNltKD $indication$inlined;
        final /* synthetic */ androidx.compose.foundation.interaction.Lx1jI $interactionSource$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.foundation.interaction.Lx1jI lx1jI, QLaNltKD qLaNltKD) {
            super(1);
            this.$interactionSource$inlined = lx1jI;
            this.$indication$inlined = qLaNltKD;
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
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final QLaNltKD invoke() {
            return JmXmcSi.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function3 {
        final /* synthetic */ QLaNltKD $indication;
        final /* synthetic */ androidx.compose.foundation.interaction.Lx1jI $interactionSource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(QLaNltKD qLaNltKD, androidx.compose.foundation.interaction.Lx1jI lx1jI) {
            super(3);
            this.$indication = qLaNltKD;
            this.$interactionSource = lx1jI;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-353972293);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-353972293, i10, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:182)");
            }
            YcaGN ycaGNRememberUpdatedInstance = this.$indication.rememberUpdatedInstance(this.$interactionSource, sFMiYa, 0);
            boolean zMTWLV = sFMiYa.mTWLV(ycaGNRememberUpdatedInstance);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new BgOcqi(ycaGNRememberUpdatedInstance);
                sFMiYa.z3luKc(objSgXstV);
            }
            BgOcqi bgOcqi = (BgOcqi) objSgXstV;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return bgOcqi;
        }
    }

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.interaction.Lx1jI lx1jI, QLaNltKD qLaNltKD) {
        if (qLaNltKD == null) {
            return jqavh;
        }
        if (qLaNltKD instanceof Kuh1mAB7) {
            return jqavh.ivfTYNl(new IndicationModifierElement(lx1jI, (Kuh1mAB7) qLaNltKD));
        }
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, Ctz0A.aXYSYCVY() ? new AAnYcst(lx1jI, qLaNltKD) : Ctz0A.eszJ2B0a(), new RFQ3AA8(qLaNltKD, lx1jI));
    }

    public static final HUx1xD eszJ2B0a() {
        return eszJ2B0a;
    }
}
