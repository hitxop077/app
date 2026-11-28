package p441oc;

import android.content.Context;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements Lx1jI {
    public static final AAnYcst njNibPNp = new AAnYcst();

    public static final boolean eLbhX59K(Context context, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        if (!(gU39HcgEszJ2B0a instanceof H5MapperUpiEventModel)) {
            return true;
        }
        Objects.toString(event.eLbhX59K());
        Objects.toString(gU39HcgEszJ2B0a);
        ChatDeepLinkHandler.akPTh9t(context);
        return true;
    }

    public final IDClkQ0 aXYSYCVY(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return N1vNRFSd.rtsRj(N1vNRFSd.eszJ2B0a, this, CollectionsKt.listOf(EventType.H5_TO_ONBOARDING_FOR_MAPPER), null, new Function1() { // from class: oc.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AAnYcst.eLbhX59K(context, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, 4, null);
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.CHAT.toString();
    }
}
