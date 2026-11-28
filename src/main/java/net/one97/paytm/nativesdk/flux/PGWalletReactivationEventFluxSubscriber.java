package net.one97.paytm.nativesdk.flux;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.KYCDataUpdateModel;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.flux.PGWalletReactivationEventFluxSubscriber;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/flux/PGWalletReactivationEventFluxSubscriber;", "Lcom/paytm/eventflux/sdk/Lx1jI;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationListener;", "listener", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationListener;)V", "", "getSubscriberName", "()Ljava/lang/String;", "Lkotlinx/coroutines/IDClkQ0;", SFMiYa.AUTOMATIC_SUBSCRIBE, "()Lkotlinx/coroutines/IDClkQ0;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationListener;", "getListener", "()Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationListener;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGWalletReactivationEventFluxSubscriber implements Lx1jI {
    public static final int $stable = 8;
    private final OnWalletReactivationListener listener;

    public PGWalletReactivationEventFluxSubscriber(OnWalletReactivationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean subscribe$lambda$0(PGWalletReactivationEventFluxSubscriber pGWalletReactivationEventFluxSubscriber, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        if (gU39HcgEszJ2B0a instanceof KYCDataUpdateModel) {
            KYCDataUpdateModel kYCDataUpdateModel = (KYCDataUpdateModel) gU39HcgEszJ2B0a;
            DirectPaymentBL.getInstance().setReactivationFlowFailed(!kYCDataUpdateModel.getStatus());
            pGWalletReactivationEventFluxSubscriber.listener.onStatusReceived(kYCDataUpdateModel);
        }
        return true;
    }

    public final OnWalletReactivationListener getListener() {
        return this.listener;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.NATIVE_SDK.toString();
    }

    public final IDClkQ0 subscribe() {
        return N1vNRFSd.rtsRj(N1vNRFSd.eszJ2B0a, this, CollectionsKt.listOf(EventType.KYC_DATA_UPDATE), null, new Function1() { // from class: Yf.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PGWalletReactivationEventFluxSubscriber.subscribe$lambda$0(this.njNibPNp, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, 4, null);
    }
}
