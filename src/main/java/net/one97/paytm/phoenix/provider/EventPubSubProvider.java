package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import kotlin.Metadata;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J&\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&J5\u0010\u000e\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/phoenix/provider/EventPubSubProvider;", "", "subscribeH5ForEvents", "", GAUtil.EVENT, "Lnet/one97/paytm/phoenix/api/H5Event;", "activity", "Landroid/app/Activity;", "removeSubscription", "publishLandingPageLoadedEvent", "aid", "", "landingUrl", "loadedUrl", "publishErrorScreenShownEvent", "failingUrl", "errorCode", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EventPubSubProvider {
    void publishErrorScreenShownEvent(String aid, String landingUrl, String failingUrl, Integer errorCode);

    void publishLandingPageLoadedEvent(String aid, String landingUrl, String loadedUrl);

    void removeSubscription();

    void subscribeH5ForEvents(H5Event event, Activity activity);
}
