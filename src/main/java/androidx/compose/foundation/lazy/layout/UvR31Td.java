package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.OTtpwH;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class UvR31Td {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function3<androidx.compose.runtime.saveable.LNd998w, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function3<? super androidx.compose.runtime.saveable.LNd998w, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, int i10) {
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
            UvR31Td.eszJ2B0a(this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ Function3<androidx.compose.runtime.saveable.LNd998w, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ QChIE25g $holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(QChIE25g qChIE25g, Function3<? super androidx.compose.runtime.saveable.LNd998w, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3) {
            super(2);
            this.$holder = qChIE25g;
            this.$content = function3;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1863926504, i10, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider.<anonymous> (LazySaveableStateHolder.kt:49)");
            }
            this.$holder.rjljd6i(androidx.compose.runtime.saveable.XbU7b.eszJ2B0a(sFMiYa, 0));
            this.$content.invoke(this.$holder, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ androidx.compose.runtime.saveable.W7Cnq5 $currentRegistry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5) {
            super(0);
            this.$currentRegistry = w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final QChIE25g invoke() {
            return new QChIE25g(this.$currentRegistry, MapsKt.emptyMap());
        }
    }

    public static final void eszJ2B0a(Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(674185128);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(function3) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(674185128, i11, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider (LazySaveableStateHolder.kt:41)");
            }
            androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5 = (androidx.compose.runtime.saveable.W7Cnq5) sFMiYaMK94T.gA0EO(androidx.compose.runtime.saveable.HicDZW.zDWsfFRp());
            Object[] objArr = {w7Cnq5};
            androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = QChIE25g.zDWsfFRp.eszJ2B0a(w7Cnq5);
            boolean zANB31q = sFMiYaMK94T.aNB31q(w7Cnq5);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new RFQ3AA8(w7Cnq5);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            QChIE25g qChIE25g = (QChIE25g) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV, sFMiYaMK94T, 0, 4);
            androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.runtime.saveable.HicDZW.zDWsfFRp().zDWsfFRp(qChIE25g), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1863926504, true, new MY3jR(qChIE25g, function3), sFMiYaMK94T, 54), sFMiYaMK94T, HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, i10));
        }
    }
}
