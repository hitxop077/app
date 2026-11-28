package X1;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final C0229MY3jR aXYSYCVY = new C0229MY3jR(null);
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: X1.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0229MY3jR {
        public /* synthetic */ C0229MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0229MY3jR() {
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final void aXYSYCVY(List urls, String adId, Map map) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(map, "map");
        int i10 = 0;
        for (Object obj : urls) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilderEszJ2B0a = eszJ2B0a(str);
            if (cJRCommonNetworkCallBuilderEszJ2B0a == null) {
                return;
            }
            if (map.isEmpty()) {
                new AAnYcst(cJRCommonNetworkCallBuilderEszJ2B0a, adId, str, new HashMap()).eszJ2B0a();
            } else {
                HashMap map2 = new HashMap(map);
                if (map2.containsValue("impression_pixel_fired") || map2.containsValue("click_pixel_fired")) {
                    map2.put("event_label", AdsSignalEventLogger.PIXEL_ + i11);
                }
                new AAnYcst(cJRCommonNetworkCallBuilderEszJ2B0a, adId, str, map2).eszJ2B0a();
            }
            i10 = i11;
        }
    }

    public final CJRCommonNetworkCallBuilder eszJ2B0a(String str) {
        if (str.length() == 0) {
            return null;
        }
        CJRCommonNetworkCallBuilder type = new CJRCommonNetworkCallBuilder().setRetryCount(3).setContext(this.eszJ2B0a).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setUrl(str).setScreenName(Reflection.getOrCreateKotlinClass(MY3jR.class).getSimpleName()).appendSimSubscriptionId(false).setShouldAddSiteIdInUrl(false).setVerticalName(AdsSignalEventLogger.AD_SDK).setModel(new Y1.MY3jR()).setDefaultParamsNeeded(false).setmEnableHeaderCaching(true).setNoNetworkCache(Boolean.TRUE).setShouldSkipCache(true).setType(CJRCommonNetworkCall.MethodType.GET);
        Intrinsics.checkNotNullExpressionValue(type, "setType(...)");
        return type;
    }
}
