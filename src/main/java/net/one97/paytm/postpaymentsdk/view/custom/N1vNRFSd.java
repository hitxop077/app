package net.one97.paytm.postpaymentsdk.view.custom;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static Function3 aXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(205971712, false, MY3jR.njNibPNp);
    public static Function2 eLbhX59K = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(887907937, false, AAnYcst.njNibPNp);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public static final AAnYcst njNibPNp = new AAnYcst();

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(887907937, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.ComposableSingletons$MinimalisticComposeViewV2Kt.lambda-2.<anonymous> (MinimalisticComposeViewV2.kt:346)");
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public static final MY3jR njNibPNp = new MY3jR();

        public final void eszJ2B0a(List it2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(205971712, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.ComposableSingletons$MinimalisticComposeViewV2Kt.lambda-1.<anonymous> (MinimalisticComposeViewV2.kt:345)");
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((List) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function2 aXYSYCVY() {
        return eLbhX59K;
    }

    public final Function3 eszJ2B0a() {
        return aXYSYCVY;
    }
}
