package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.utils.ChatMessageState;
import easypay.manager.Constants;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LksRT6 {
    public static final LksRT6 eszJ2B0a = new LksRT6();
    public static Function3 aXYSYCVY = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-663472117, false, AAnYcst.njNibPNp);
    public static Function2 eLbhX59K = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-524768907, false, MY3jR.njNibPNp);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public static final AAnYcst njNibPNp = new AAnYcst();

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-663472117, i10, -1, "com.paytm.android.chat.ui.components.message.ComposableSingletons$GenericMessageKt.lambda$-663472117.<anonymous> (GenericMessage.kt:188)");
            }
            VX4rr.ivfTYNl(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(265), fxz8mb.GU39Hcg.qLLw0g(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN)), sFMiYa, 6, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public static final MY3jR njNibPNp = new MY3jR();

        public static final Unit eLbhX59K(String str, ECK8f eCK8f) {
            Intrinsics.checkNotNullParameter(str, "<unused var>");
            Intrinsics.checkNotNullParameter(eCK8f, "<unused var>");
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-524768907, i10, -1, "com.paytm.android.chat.ui.components.message.ComposableSingletons$GenericMessageKt.lambda$-524768907.<anonymous> (GenericMessage.kt:472)");
            }
            ZnYtB8l znYtB8l = new ZnYtB8l("Sender", "Your order is ready", "How are you today!http://www.google.com How are $100.34 you today! How are you today! How are you today! How are you today!", null, CollectionsKt.listOf((Object[]) new com.paytm.android.chat.data.models.messages.H8UuVVi[]{new com.paytm.android.chat.data.models.messages.H8UuVVi("hello", null, null, 6, null), new com.paytm.android.chat.data.models.messages.H8UuVVi("hey new button text please check if its fine check again hello hello hellooo", null, null, 6, null)}), "");
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            C2.RFQ3AA8 rfq3aa8 = new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("Hello", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()));
            long jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
            long jEszJ2B0a2 = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd = new com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd("100", rfq3aa8, false, "!23", jEszJ2B0a, jEszJ2B0a2, "GENERIC_NOTIF", false, string, "", "", 0L, "", "", null, false, ChatMessageState.SENT, znYtB8l, "12:36 PM", null, null, false, 0, 0, true, true, null, false, 216055808, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function2() { // from class: com.paytm.android.chat.ui.components.message.H8UuVVi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LksRT6.MY3jR.eLbhX59K((String) obj, (ECK8f) obj2);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            VX4rr.eLbhX59K(mY3jR, n1vNRFSd, true, (Function2) objSgXstV, sFMiYa, 3462, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3 eszJ2B0a() {
        return aXYSYCVY;
    }
}
