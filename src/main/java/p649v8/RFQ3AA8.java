package p649v8;

import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 implements Lx1jI {
    public static final RFQ3AA8 njNibPNp = new RFQ3AA8();
    public static IDClkQ0 vo5p9AUA;

    public static final boolean aXYSYCVY(MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final boolean eLbhX59K(Function1 function1, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Objects.toString(event.eLbhX59K());
        if (event.eLbhX59K() == EventType.APP_IN_BACKGROUND) {
            function1.invoke(Boolean.TRUE);
            return true;
        }
        function1.invoke(Boolean.FALSE);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public final IDClkQ0 eszJ2B0a(final Function1 onAppBackgroundStateChanged) {
        Intrinsics.checkNotNullParameter(onAppBackgroundStateChanged, "onAppBackgroundStateChanged");
        IDClkQ0 iDClkQ0 = vo5p9AUA;
        if (iDClkQ0 == null) {
            vo5p9AUA = N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.mutableListOf(EventType.APP_IN_FOREGROUND, EventType.APP_IN_BACKGROUND), new Function1() { // from class: v8.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RFQ3AA8.aXYSYCVY((com.paytm.eventflux.sdk.MY3jR) obj));
                }
            }, new Function1() { // from class: v8.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(RFQ3AA8.eLbhX59K(onAppBackgroundStateChanged, (MY3jR) obj));
                }
            });
        } else {
            Boolean boolValueOf = iDClkQ0 != null ? Boolean.valueOf(iDClkQ0.isCancelled()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                vo5p9AUA = N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.mutableListOf(EventType.APP_IN_FOREGROUND, EventType.APP_IN_BACKGROUND), new Function1() { // from class: v8.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(RFQ3AA8.aXYSYCVY((com.paytm.eventflux.sdk.MY3jR) obj));
                    }
                }, new Function1() { // from class: v8.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(RFQ3AA8.eLbhX59K(onAppBackgroundStateChanged, (MY3jR) obj));
                    }
                });
            }
        }
        return vo5p9AUA;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return PBCommonNetworkCall.VerticalId.PB_OAUTH.toString();
    }
}
