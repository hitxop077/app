package p354lg;

import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Lx1jI implements com.paytm.eventflux.sdk.Lx1jI {
    public static IDClkQ0 vo5p9AUA;
    public static final Lx1jI njNibPNp = new Lx1jI();
    public static final int gmzPK = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ivfTYNl(Function1 function1, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.eLbhX59K() != EventType.EVENT_PHOENIX) {
            return true;
        }
        p626ug.MY3jR mY3jR = p626ug.MY3jR.eszJ2B0a;
        if (!mY3jR.aXYSYCVY(event.eszJ2B0a())) {
            return true;
        }
        function1.invoke(mY3jR.eszJ2B0a(event.eszJ2B0a()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zDWsfFRp(MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public final IDClkQ0 eLbhX59K(final Function1 onReferralReturn) {
        Intrinsics.checkNotNullParameter(onReferralReturn, "onReferralReturn");
        osx7Pl0E();
        IDClkQ0 iDClkQ0RJCQt16 = N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.mutableListOf(EventType.EVENT_PHOENIX), new Function1() { // from class: lg.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Lx1jI.zDWsfFRp((MY3jR) obj));
            }
        }, new Function1() { // from class: lg.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Lx1jI.ivfTYNl(onReferralReturn, (MY3jR) obj));
            }
        });
        vo5p9AUA = iDClkQ0RJCQt16;
        return iDClkQ0RJCQt16;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.AUTH + "_NATIVE_LOGIN_REFERRAL";
    }

    public final void osx7Pl0E() {
        IDClkQ0 iDClkQ0 = vo5p9AUA;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        vo5p9AUA = null;
    }
}
