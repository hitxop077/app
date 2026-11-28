package net.one97.storefront.client.internal;

import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class EventFLuxHelper {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface EventFluxCallbackListener {
        boolean onCollect(com.paytm.eventflux.sdk.MY3jR mY3jR);

        boolean onFilter(com.paytm.eventflux.sdk.MY3jR mY3jR);
    }

    public static IDClkQ0 subscribe(com.paytm.eventflux.sdk.Lx1jI lx1jI, List<EventType> list, final EventFluxCallbackListener eventFluxCallbackListener) {
        com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
        Objects.requireNonNull(eventFluxCallbackListener);
        return n1vNRFSd.rJCQt16(lx1jI, list, new Function1() { // from class: net.one97.storefront.client.internal.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(eventFluxCallbackListener.onFilter((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: net.one97.storefront.client.internal.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(eventFluxCallbackListener.onCollect((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        });
    }
}
