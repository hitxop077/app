package net.one97.storefront.ads.utils;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0006\u0010\u0014\u001a\u00020\fJ0\u0010\u0015\u001a\u00020\f2&\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0018`\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J8\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\b2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0018`\u0019H\u0002J$\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lnet/one97/storefront/ads/utils/AdsNetworkRequest;", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "adId", "", "url", "eventMap", "", "flag", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;I)V", "logMsg", "", "msg", "networkCall", "Lcom/paytm/network/CJRCommonNetworkCall;", "buildNetworkRequest", "Lcom/paytm/network/CJRCommonNetworkCallBuilder;", "context", "Landroid/content/Context;", "createNetworkRequest", "logPixelFired", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "onApiSuccess", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "logCallbackEvent", "responseCode", "hashMap", "handleErrorCode", "statusCode", "customError", "Lcom/paytm/network/model/NetworkCustomError;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsNetworkRequest implements PaytmCommonApiListener {
    public static final int $stable = 8;
    private final String adId;
    private final Map<String, String> eventMap;
    private final int flag;
    private CJRCommonNetworkCall networkCall;
    private final String url;

    public AdsNetworkRequest(String adId, String url, Map<String, String> eventMap, int i10) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        this.adId = adId;
        this.url = url;
        this.eventMap = eventMap;
        this.flag = i10;
    }

    private final CJRCommonNetworkCallBuilder buildNetworkRequest(Context context, String url) {
        if (url.length() == 0) {
            return null;
        }
        CJRCommonNetworkCallBuilder type = new CJRCommonNetworkCallBuilder().setRetryCount(3).setContext(context).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setUrl(url).setScreenName(AdsSignalEventLogger.AD_SDK).appendSimSubscriptionId(false).setShouldAddSiteIdInUrl(false).setVerticalName(AdsSignalEventLogger.AD_SDK).setModel(new StringResponseModel()).setDefaultParamsNeeded(false).setmEnableHeaderCaching(true).setNoNetworkCache(Boolean.TRUE).setShouldSkipCache(true).setType(CJRCommonNetworkCall.MethodType.GET);
        Intrinsics.checkNotNullExpressionValue(type, "setType(...)");
        return type;
    }

    private final void logCallbackEvent(int responseCode, HashMap<String, Object> hashMap) {
        int i10 = this.flag;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            if (i10 == 1) {
                hashMap.put("event_action", AdsSignalEventLogger.SF_IMPRESSION_PIXEL_FIRE_STATUS);
            } else if (i10 == 2) {
                hashMap.put("event_action", AdsSignalEventLogger.SF_CLICK_PIXEL_FIRE_STATUS);
            } else if (i10 == 3) {
                hashMap.put("event_action", AdsSignalEventLogger.SF_QUARTILE_FIRE_STATUS);
            }
            hashMap.put("event_label2", String.valueOf(responseCode));
            AdsSignalEventLogger.Companion companion = AdsSignalEventLogger.INSTANCE;
            Intrinsics.checkNotNull(hashMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            companion.logEvents(TypeIntrinsics.asMutableMap(hashMap));
        }
    }

    private final void logPixelFired(HashMap<String, Object> map) {
        int i10 = this.flag;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            if (i10 == 1) {
                map.put("event_action", AdsSignalEventLogger.SF_IMPRESSION_PIXEL_FIRE);
            } else if (i10 == 2) {
                map.put("event_action", AdsSignalEventLogger.SF_CLICK_PIXEL_FIRE);
            } else if (i10 == 3) {
                map.put("event_action", AdsSignalEventLogger.SF_QUARTILE_FIRE);
            }
            AdsSignalEventLogger.Companion companion = AdsSignalEventLogger.INSTANCE;
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            companion.logEvents(TypeIntrinsics.asMutableMap(map));
        }
    }

    public final void createNetworkRequest() {
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilderBuildNetworkRequest = buildNetworkRequest(context, this.url);
        if (cJRCommonNetworkCallBuilderBuildNetworkRequest == null) {
            logMsg("network request builder was null for " + this.url);
            return;
        }
        cJRCommonNetworkCallBuilderBuildNetworkRequest.setPaytmCommonApiListener(this);
        this.networkCall = cJRCommonNetworkCallBuilderBuildNetworkRequest.build();
        logPixelFired(new HashMap<>(this.eventMap));
        CJRCommonNetworkCall cJRCommonNetworkCall = this.networkCall;
        String strPerformNetworkRequestWithId = cJRCommonNetworkCall != null ? cJRCommonNetworkCall.performNetworkRequestWithId() : null;
        logMsg("Starting network request for adId: " + this.adId + ", URL: " + this.url + ", RequestId: " + strPerformNetworkRequestWithId);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int statusCode, IJRPaytmDataModel model, NetworkCustomError customError) {
        logMsg("Got error callback for network request for adId: " + this.adId + ", URL: " + this.url + " statusCode = " + statusCode);
        logCallbackEvent(statusCode, new HashMap<>(this.eventMap));
    }

    public final void logMsg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Thread.currentThread().getName();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel model) {
        NetworkResponse networkResponse;
        NetworkResponse networkResponse2;
        logMsg("Got success callback for network request for adId: " + this.adId + ", URL: " + this.url + ", code -> " + ((model == null || (networkResponse2 = model.getNetworkResponse()) == null) ? null : Integer.valueOf(networkResponse2.statusCode)));
        logCallbackEvent((model == null || (networkResponse = model.getNetworkResponse()) == null) ? -1 : networkResponse.statusCode, new HashMap<>(this.eventMap));
    }
}
