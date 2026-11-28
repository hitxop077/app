package net.one97.paytm.nativesdk.flux;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.PhoenixEventModel;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.nativesdk.flux.PGUpiEventFluxSubscriberImpl;
import net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/flux/PGUpiEventFluxSubscriberImpl;", "Lcom/paytm/eventflux/sdk/Lx1jI;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/PGUpiEventListener;", "listener", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/PGUpiEventListener;)V", "", "unSubscribe", "()V", "", "getSubscriberName", "()Ljava/lang/String;", "Lkotlinx/coroutines/IDClkQ0;", SFMiYa.AUTOMATIC_SUBSCRIBE, "()Lkotlinx/coroutines/IDClkQ0;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/PGUpiEventListener;", "getListener", "()Lnet/one97/paytm/nativesdk/paymethods/listeners/PGUpiEventListener;", "job", "Lkotlinx/coroutines/IDClkQ0;", "getJob", "setJob", "(Lkotlinx/coroutines/IDClkQ0;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGUpiEventFluxSubscriberImpl implements Lx1jI {
    public static final int $stable = 8;
    public IDClkQ0 job;
    private final PGUpiEventListener listener;

    public PGUpiEventFluxSubscriberImpl(PGUpiEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean subscribe$lambda$0(PGUpiEventFluxSubscriberImpl pGUpiEventFluxSubscriberImpl, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        if (gU39HcgEszJ2B0a instanceof PhoenixEventModel) {
            HicDZW hicDZWELbhX59K = event.eLbhX59K();
            Objects.toString(gU39HcgEszJ2B0a);
            Objects.toString(hicDZWELbhX59K);
            pGUpiEventFluxSubscriberImpl.listener.onStatusReceived(null);
            pGUpiEventFluxSubscriberImpl.unSubscribe();
            return true;
        }
        if (!(gU39HcgEszJ2B0a instanceof UpiProfileEventFluxModel)) {
            return true;
        }
        HicDZW hicDZWELbhX59K2 = event.eLbhX59K();
        Objects.toString(gU39HcgEszJ2B0a);
        Objects.toString(hicDZWELbhX59K2);
        pGUpiEventFluxSubscriberImpl.listener.onStatusReceived(gU39HcgEszJ2B0a);
        pGUpiEventFluxSubscriberImpl.unSubscribe();
        return true;
    }

    private final void unSubscribe() {
        IDClkQ0.MY3jR.eszJ2B0a(getJob(), null, 1, null);
    }

    public final IDClkQ0 getJob() {
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            return iDClkQ0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    public final PGUpiEventListener getListener() {
        return this.listener;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.NATIVE_SDK.toString();
    }

    public final void setJob(IDClkQ0 iDClkQ0) {
        Intrinsics.checkNotNullParameter(iDClkQ0, "<set-?>");
        this.job = iDClkQ0;
    }

    public final IDClkQ0 subscribe() {
        setJob(N1vNRFSd.rtsRj(N1vNRFSd.eszJ2B0a, this, CollectionsKt.listOf((Object[]) new EventType[]{EventType.MANDATE_INTENT_EVENT, EventType.UPI_PROFILE_CHANGE_EVENT}), null, new Function1() { // from class: Yf.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PGUpiEventFluxSubscriberImpl.subscribe$lambda$0(this.njNibPNp, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, 4, null));
        return getJob();
    }
}
