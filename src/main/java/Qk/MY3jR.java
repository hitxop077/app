package Qk;

import androidx.compose.foundation.layout.Lx1jI;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static Function3 aXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1979462222, false, C0170MY3jR.njNibPNp);

    /* JADX INFO: renamed from: Qk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0170MY3jR implements Function3 {
        public static final C0170MY3jR njNibPNp = new C0170MY3jR();

        public final void eszJ2B0a(Lx1jI Default, SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Default, "$this$Default");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1979462222, i10, -1, "net.one97.paytm.pods.ComposableSingletons$PodsDataProviderImplKt.lambda-1.<anonymous> (PodsDataProviderImpl.kt:66)");
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((Lx1jI) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3 eszJ2B0a() {
        return aXYSYCVY;
    }
}
