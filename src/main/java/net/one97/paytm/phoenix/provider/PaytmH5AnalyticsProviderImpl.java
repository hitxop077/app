package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.TPlO3;
import net.one97.paytm.utils.CWlPQz9u;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J0\u0010\u0011\u001a\u00020\u00052\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J4\u0010\u0018\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001aj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u001bH\u0016¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmH5AnalyticsProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;", "<init>", "()V", "sendAnalyticsTracking", "", "context", "Landroid/content/Context;", "screenName", "", "eventName", p497q7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY, "", "", "appUniqueId", "isSubApp", "", "sendMiniAppsAnalytics", GAUtil.EVENT, "eventType", "getDeviceIdSessionId", "paytmCrashlyticsLogException", "throwable", "", "sendAppsFlyerEvent", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmH5AnalyticsProviderImpl implements PhoenixAnalyticsEventProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider
    public String getDeviceIdSessionId() {
        String strRrOpSI = p497q7.LNd998w.rrOpSI(JarvisHelper.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(strRrOpSI, "getUniqueDeviceId(...)");
        return strRrOpSI;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider
    public void paytmCrashlyticsLogException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Ac.HicDZW.zDWsfFRp(throwable);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider
    public void sendAnalyticsTracking(Context context, String screenName, String eventName, Map<String, ? extends Object> extraData, String appUniqueId, boolean isSubApp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        net.one97.paytm.gtm.LNd998w.oZuW0(context, appUniqueId, eventName, screenName, extraData, "paytmAnalyticsTracking bridge");
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider
    public void sendAppsFlyerEvent(String eventName, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        CWlPQz9u.eszJ2B0a.uTIfLNK0(CJRJarvisApplication.INSTANCE.aXYSYCVY(), eventName, map);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider
    public void sendMiniAppsAnalytics(Map<String, ? extends Object> extraData, String event, String eventType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.PULSE_STATUS)) {
            Objects.toString(extraData);
            net.one97.paytm.gtm.LNd998w.aB0u11(extraData, event, eventType);
        }
    }
}
