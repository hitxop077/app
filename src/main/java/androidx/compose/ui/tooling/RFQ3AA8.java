package androidx.compose.ui.tooling;

import androidx.compose.material.HTDmd;
import androidx.compose.runtime.Gyx10a;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static Function2 aXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-426398407, false, MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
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
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-426398407, i10, -1, "androidx.compose.ui.tooling.ComposableSingletons$PreviewActivity_androidKt.lambda-1.<anonymous> (PreviewActivity.android.kt:124)");
            }
            HTDmd.zDWsfFRp("Next", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, sFMiYa, 6, 0, 65534);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    public final Function2 eszJ2B0a() {
        return aXYSYCVY;
    }
}
