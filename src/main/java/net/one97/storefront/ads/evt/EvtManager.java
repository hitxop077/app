package net.one97.storefront.ads.evt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.modal.SfMetadata;
import net.one97.storefront.ads.utils.AdsNetworkRequest;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J2\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J2\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000fH\u0002J8\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u001e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"J \u0010#\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H\u0002R4\u0010\u0004\u001a&\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0012\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006%"}, d2 = {"Lnet/one97/storefront/ads/evt/EvtManager;", "", "<init>", "()V", "adItemMap", "", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Set;", "submitItemForAdImpressionPixel", "", "adsEntity", "Lnet/one97/storefront/ads/modal/AdsEntity;", "pos", "", "isVideoWidget", "", "submitItemForAdClickPixel", "processClickPixel", "fireClickPixel", "url", "urlIndex", "flag", "processImpressionPixel", "fireImpressionPixel", "getUrlIndex", "index", "createNetworkRequest", "pixelUrl", "adId", "submitItemForQuartileForVideoPlayer", "adEntity", "videoWidgetQuartile", "Lnet/one97/storefront/ads/utils/AdsSignalEventLogger$Companion$VideoWidgetQuartile;", "processQuartileInVideoPlayer", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvtManager {
    public static final int RETRY_COUNT = 3;
    private final Set<String> adItemMap = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/storefront/ads/evt/EvtManager$Companion;", "", "<init>", "()V", "RETRY_COUNT", "", "logMsg", "", "msg", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void logMsg(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Thread.currentThread().getName();
        }

        private Companion() {
        }
    }

    private final void createNetworkRequest(String pixelUrl, String adId, AdsEntity adsEntity, int pos, String urlIndex, int flag) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("vertical_name", AdsSignalEventLogger.SF_ADS);
        linkedHashMap.put("view_pos", String.valueOf(adsEntity.getListPosition()));
        linkedHashMap.put("screenName", adsEntity.getScreenName());
        linkedHashMap.put("bannerId", adsEntity.getId());
        linkedHashMap.put("view_id", adsEntity.getViewId());
        linkedHashMap.put("ads_selection_id", adsEntity.getAdsSelectionId());
        linkedHashMap.put("event_label3", adsEntity.getAdsSelectionId());
        linkedHashMap.put("event_category", "sf_ads_sdk");
        linkedHashMap.put("event_label", urlIndex);
        new AdsNetworkRequest(adId, pixelUrl, linkedHashMap, flag).createNetworkRequest();
    }

    private final void fireClickPixel(String url, AdsEntity adsEntity, int pos, String urlIndex, int flag) {
        if (url == null || url.length() == 0) {
            return;
        }
        INSTANCE.logMsg("onAdClick() View with adId: " + adsEntity.getAdId() + " clicked for url: " + url);
        String adId = adsEntity.getAdId();
        if (adId != null) {
            createNetworkRequest(url, adId, adsEntity, pos, urlIndex, flag);
        }
    }

    private final void fireImpressionPixel(String url, AdsEntity adsEntity, int pos, String urlIndex, int flag) {
        String adId;
        if (url == null || url.length() == 0 || (adId = adsEntity.getAdId()) == null) {
            return;
        }
        createNetworkRequest(url, adId, adsEntity, pos, urlIndex, flag);
    }

    private final String getUrlIndex(int index) {
        return AdsSignalEventLogger.PIXEL_ + (index + 1);
    }

    private final void processClickPixel(AdsEntity adsEntity, int pos) {
        SfMetadata metadata = adsEntity.getDisplayMetadata().getMetadata();
        ArrayList<String> clickPixel = metadata != null ? metadata.getClickPixel() : null;
        if (clickPixel == null || clickPixel.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (Object obj : clickPixel) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            fireClickPixel((String) obj, adsEntity, pos, getUrlIndex(i10), 2);
            i10 = i11;
        }
    }

    private final void processImpressionPixel(AdsEntity adsEntity, int pos) {
        SfMetadata metadata = adsEntity.getDisplayMetadata().getMetadata();
        ArrayList<String> impressionPixel = metadata != null ? metadata.getImpressionPixel() : null;
        if (impressionPixel == null || impressionPixel.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (Object obj : impressionPixel) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            fireImpressionPixel((String) obj, adsEntity, pos, getUrlIndex(i10), 1);
            i10 = i11;
        }
    }

    private final void processQuartileInVideoPlayer(AdsEntity adEntity, int pos, AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile) {
        SfMetadata metadata = adEntity.getDisplayMetadata().getMetadata();
        HashMap<String, String> quartilePixelUrls = metadata != null ? metadata.getQuartilePixelUrls() : null;
        if (quartilePixelUrls == null || quartilePixelUrls.isEmpty()) {
            return;
        }
        String str = quartilePixelUrls.get(videoWidgetQuartile.getValue());
        if (str == null) {
            str = "";
        }
        String str2 = str;
        INSTANCE.logMsg("Creating quartile impression for quartile: " + videoWidgetQuartile.getValue() + " & url: " + str2);
        fireImpressionPixel(str2, adEntity, pos, videoWidgetQuartile.getValue(), 3);
    }

    public static /* synthetic */ void submitItemForAdImpressionPixel$default(EvtManager evtManager, AdsEntity adsEntity, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        evtManager.submitItemForAdImpressionPixel(adsEntity, i10, z10);
    }

    public final void submitItemForAdClickPixel(AdsEntity adsEntity, int pos) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        processClickPixel(adsEntity, pos);
    }

    public final void submitItemForAdImpressionPixel(AdsEntity adsEntity, int pos, boolean isVideoWidget) {
        Intrinsics.checkNotNullParameter(adsEntity, "adsEntity");
        String adId = adsEntity.getAdId();
        Set<String> adItemMap = this.adItemMap;
        Intrinsics.checkNotNullExpressionValue(adItemMap, "adItemMap");
        synchronized (adItemMap) {
            try {
                if (!this.adItemMap.contains(adId)) {
                    this.adItemMap.add(adId);
                    processImpressionPixel(adsEntity, pos);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void submitItemForQuartileForVideoPlayer(AdsEntity adEntity, int pos, AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile) {
        Intrinsics.checkNotNullParameter(adEntity, "adEntity");
        Intrinsics.checkNotNullParameter(videoWidgetQuartile, "videoWidgetQuartile");
        String str = adEntity.getAdId() + "_" + videoWidgetQuartile.getValue();
        INSTANCE.logMsg("submitItemForQuartileForVideoPlayer : || value -> " + videoWidgetQuartile.getValue() + " || itemADid -> " + str);
        Set<String> adItemMap = this.adItemMap;
        Intrinsics.checkNotNullExpressionValue(adItemMap, "adItemMap");
        synchronized (adItemMap) {
            try {
                if (!this.adItemMap.contains(str)) {
                    this.adItemMap.add(str);
                    processQuartileInVideoPlayer(adEntity, pos, videoWidgetQuartile);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
