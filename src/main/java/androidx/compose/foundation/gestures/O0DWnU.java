package androidx.compose.foundation.gestures;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O0DWnU {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ QwG7ExJ $lambdaState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(QwG7ExJ qwG7ExJ) {
            super(1);
            this.$lambdaState = qwG7ExJ;
        }

        public final Float invoke(float f10) {
            return (Float) ((Function1) this.$lambdaState.getValue()).invoke(Float.valueOf(f10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    }

    public static final UvR31Td aXYSYCVY(Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-180460798, i10, -1, "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:161)");
        }
        QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYa, i10 & 14);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = eszJ2B0a(new MY3jR(qwG7ExJJAM6dcNA));
            sFMiYa.z3luKc(objSgXstV);
        }
        UvR31Td uvR31Td = (UvR31Td) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return uvR31Td;
    }

    public static final UvR31Td eszJ2B0a(Function1 function1) {
        return new SFMiYa(function1);
    }
}
