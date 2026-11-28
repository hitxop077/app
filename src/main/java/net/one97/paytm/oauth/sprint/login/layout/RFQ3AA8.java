package net.one97.paytm.oauth.sprint.login.layout;

import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static Function3 aXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1812492173, false, MY3jR.njNibPNp);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public static final MY3jR njNibPNp = new MY3jR();

        public final void eszJ2B0a(CustomNodeParams params, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(params, "params");
            if ((i10 & 6) == 0) {
                i10 |= (i10 & 8) == 0 ? sFMiYa.mTWLV(params) : sFMiYa.aNB31q(params) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1812492173, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.ComposableSingletons$LoginSprintConsentRichTextNodeKt.lambda-1.<anonymous> (LoginSprintConsentRichTextNode.kt:64)");
            }
            YcaGN.eszJ2B0a.rjljd6i(params, sFMiYa, (i10 & 14) | CustomNodeParams.$stable);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((CustomNodeParams) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3 eszJ2B0a() {
        return aXYSYCVY;
    }
}
