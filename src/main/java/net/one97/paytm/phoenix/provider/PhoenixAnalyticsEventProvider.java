package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JJ\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J0\u0010\u000e\u001a\u00020\u00032\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0007H&J4\u0010\u0015\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\"\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0017j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\u0018H&¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;", "", "sendAnalyticsTracking", "", "context", "Landroid/content/Context;", "screenName", "", "eventName", p497q7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY, "", "appUniqueId", "isSubApp", "", "sendMiniAppsAnalytics", GAUtil.EVENT, "eventType", "paytmCrashlyticsLogException", "throwable", "", "getDeviceIdSessionId", "sendAppsFlyerEvent", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixAnalyticsEventProvider {
    String getDeviceIdSessionId();

    void paytmCrashlyticsLogException(Throwable throwable);

    void sendAnalyticsTracking(Context context, String screenName, String eventName, Map<String, ? extends Object> extraData, String appUniqueId, boolean isSubApp);

    void sendAppsFlyerEvent(String eventName, HashMap<String, String> map);

    void sendMiniAppsAnalytics(Map<String, ? extends Object> extraData, String event, String eventType);
}
