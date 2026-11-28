package net.one97.storefront.ads;

import java.util.Map;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&J\u001c\u0010\u0007\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&¨\u0006\b"}, d2 = {"Lnet/one97/storefront/ads/SfAdsSDKSignalEventListener;", "", "onSignalEventsReceived", "", Item.CTA_URL_TYPE_MAP, "", "", "onSignalEventsReceivedForWorkManager", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SfAdsSDKSignalEventListener {
    void onSignalEventsReceived(Map<String, Object> map);

    void onSignalEventsReceivedForWorkManager(Map<String, Object> map);
}
