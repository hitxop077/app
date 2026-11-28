package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.YcaGN;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.KProperty0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ QwG7ExJ $latestContent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(QwG7ExJ qwG7ExJ) {
            super(0);
            this.$latestContent = qwG7ExJ;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Lx1jI invoke() {
            return new Lx1jI((Function1) this.$latestContent.getValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ QwG7ExJ $intervalContentState;
        final /* synthetic */ LNd998w $scope;
        final /* synthetic */ PGzD6265 $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(QwG7ExJ qwG7ExJ, PGzD6265 pGzD6265, LNd998w lNd998w) {
            super(0);
            this.$intervalContentState = qwG7ExJ;
            this.$state = pGzD6265;
            this.$scope = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SFMiYa invoke() {
            Lx1jI lx1jI = (Lx1jI) this.$intervalContentState.getValue();
            return new SFMiYa(this.$state, lx1jI, this.$scope, new YcaGN(this.$state.mK94T(), lx1jI));
        }
    }

    public static final Function0 eszJ2B0a(PGzD6265 pGzD6265, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-343736148, i10, -1, "androidx.compose.foundation.lazy.rememberLazyListItemProviderLambda (LazyListItemProvider.kt:43)");
        }
        QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYa, (i10 >> 3) & 14);
        boolean z10 = (((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(pGzD6265)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new PropertyReference0Impl(SvaBAkIt.zDWsfFRp(SvaBAkIt.rJCQt16(), new RFQ3AA8(SvaBAkIt.zDWsfFRp(SvaBAkIt.rJCQt16(), new AAnYcst(qwG7ExJJAM6dcNA)), pGzD6265, new LNd998w()))) { // from class: androidx.compose.foundation.lazy.U080F.MY3jR
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((QwG7ExJ) this.receiver).getValue();
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        KProperty0 kProperty0 = (KProperty0) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return kProperty0;
    }
}
