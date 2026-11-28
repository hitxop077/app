package p354lg;

import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GU39Hcg implements Lx1jI {
    public static IDClkQ0 vo5p9AUA;
    public static final GU39Hcg njNibPNp = new GU39Hcg();
    public static final int gmzPK = 8;

    public static final boolean ivfTYNl(Function0 function0, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        HicDZW hicDZWELbhX59K = event.eLbhX59K();
        if (hicDZWELbhX59K != EventType.PHOENIX_LANDING_PAGE_LOADED && hicDZWELbhX59K != EventType.PHOENIX_ERROR_SCREEN_SHOWN) {
            return true;
        }
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zDWsfFRp(MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public final IDClkQ0 eLbhX59K(final Function0 onPhoenixContainerReady) {
        Intrinsics.checkNotNullParameter(onPhoenixContainerReady, "onPhoenixContainerReady");
        osx7Pl0E();
        IDClkQ0 iDClkQ0RJCQt16 = N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.mutableListOf(EventType.PHOENIX_ERROR_SCREEN_SHOWN), new Function1() { // from class: lg.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GU39Hcg.zDWsfFRp((MY3jR) obj));
            }
        }, new Function1() { // from class: lg.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GU39Hcg.ivfTYNl(onPhoenixContainerReady, (MY3jR) obj));
            }
        });
        vo5p9AUA = iDClkQ0RJCQt16;
        return iDClkQ0RJCQt16;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.AUTH.toString();
    }

    public final void osx7Pl0E() {
        IDClkQ0 iDClkQ0 = vo5p9AUA;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        vo5p9AUA = null;
    }
}
