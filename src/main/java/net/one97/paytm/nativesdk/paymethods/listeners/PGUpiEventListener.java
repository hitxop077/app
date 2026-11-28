package net.one97.paytm.nativesdk.paymethods.listeners;

import com.paytm.eventflux.sdk.GU39Hcg;
import kotlin.Metadata;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5BroadcastPlugin;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/listeners/PGUpiEventListener;", "", "Lcom/paytm/eventflux/sdk/GU39Hcg;", H5BroadcastPlugin.KEY_EVENT_DATA, "", "onStatusReceived", "(Lcom/paytm/eventflux/sdk/GU39Hcg;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PGUpiEventListener {
    void onStatusReceived(GU39Hcg eventData);
}
