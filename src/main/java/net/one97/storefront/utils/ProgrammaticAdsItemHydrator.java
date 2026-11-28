package net.one97.storefront.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.InlineAdContent;
import net.one97.storefront.modal.sfcommon.InlineAdDetails;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/utils/ProgrammaticAdsItemHydrator;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "hydrateIfNeeded", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "hydrateInlineImageProgrammaticAds", "hydrateInlineProgrammaticAds", "hydrateHockeyCurveEventLabel5", "getAdDetails", "Lnet/one97/storefront/modal/sfcommon/InlineAdDetails;", "buildDummyItem", "adDetails", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProgrammaticAdsItemHydrator {
    public static final int $stable = 0;
    public static final ProgrammaticAdsItemHydrator INSTANCE = new ProgrammaticAdsItemHydrator();
    private static final String TAG = "ProgrammaticAdsItemHydrator";

    private ProgrammaticAdsItemHydrator() {
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    private final Item buildDummyItem(Item item, InlineAdDetails adDetails) {
        String string;
        String mUrl;
        String cost;
        Item item2 = new Item();
        Integer id2 = adDetails.getId();
        if (id2 == null || (string = id2.toString()) == null) {
            string = item.getmId();
            if (string == null) {
                string = "";
            }
        } else {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                string = item.getmId();
                if (string == null) {
                    string = "";
                }
            }
        }
        InlineAdContent adContent = adDetails.getAdContent();
        if ((adContent == null || (mUrl = adContent.getRedirectionUrl()) == null) && (mUrl = item.getMUrl()) == null) {
            mUrl = "";
        }
        item2.setmId(string);
        String adsSelectionId = adDetails.getAdsSelectionId();
        if (adsSelectionId == null) {
            adsSelectionId = item.getAdsSelectionId();
            if (adsSelectionId == null) {
                adsSelectionId = "";
            }
        } else {
            if (StringsKt.isBlank(adsSelectionId)) {
                adsSelectionId = null;
            }
            if (adsSelectionId == null) {
                adsSelectionId = item.getAdsSelectionId();
                if (adsSelectionId == null) {
                    adsSelectionId = "";
                }
            }
        }
        item2.setAdsSelectionId(adsSelectionId);
        Double cost2 = adDetails.getCost();
        if ((cost2 == null || (cost = cost2.toString()) == null) && (cost = item.getCost()) == null) {
            cost = "0";
        }
        item2.setCost(cost);
        String urlType = adDetails.getUrlType();
        if (urlType == null) {
            urlType = item.getUrlType();
        }
        item2.setUrlType(urlType);
        String adPartner = adDetails.getAdPartner();
        if (adPartner == null || StringsKt.isBlank(adPartner)) {
            adPartner = null;
        }
        item2.setmSource(adPartner != null ? adPartner : "");
        item2.setBannerId(string);
        item2.setUrl(mUrl);
        item2.setSeourl(mUrl);
        item2.setEventLabel5GA(adDetails.getDspData());
        SFJsonObject sFJsonObject = new SFJsonObject();
        item2.setMdisplaymetadata(sFJsonObject);
        SFJsonObject sFJsonObject2 = new SFJsonObject();
        sFJsonObject.put("metadata", sFJsonObject2);
        List<String> impressionTrackers = adDetails.getImpressionTrackers();
        if (impressionTrackers != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : impressionTrackers) {
                String str = (String) obj;
                if (!(str == null || StringsKt.isBlank(str))) {
                    arrayList.add(obj);
                }
            }
            List listTake = CollectionsKt.take(arrayList, 7);
            if (listTake != null) {
                if (listTake.isEmpty()) {
                    listTake = null;
                }
                if (listTake != null) {
                    sFJsonObject2.put(SFConstants.IMPRESSION_TRACKERS, new ArrayList(listTake));
                }
            }
        }
        List<String> clickTrackers = adDetails.getClickTrackers();
        if (clickTrackers != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : clickTrackers) {
                String str2 = (String) obj2;
                if (!(str2 == null || StringsKt.isBlank(str2))) {
                    arrayList2.add(obj2);
                }
            }
            List listTake2 = CollectionsKt.take(arrayList2, 7);
            if (listTake2 != null) {
                List list = listTake2.isEmpty() ? null : listTake2;
                if (list != null) {
                    sFJsonObject2.put(SFConstants.CLICK_TRACKERS, new ArrayList(list));
                }
            }
        }
        return item2;
    }

    private final InlineAdDetails getAdDetails(Item item) {
        Object obj;
        SFJsonObject mdisplaymetadata = item.getMdisplaymetadata();
        if (mdisplaymetadata == null || (obj = mdisplaymetadata.get(SFConstants.AD_DETAILS)) == null) {
            return null;
        }
        try {
            SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
            return (InlineAdDetails) sFGsonUtils.getMGson().fromJson(sFGsonUtils.getMGson().toJson(obj), InlineAdDetails.class);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private final void hydrateHockeyCurveEventLabel5(Item item) {
        InlineAdDetails adDetails = getAdDetails(item);
        if (adDetails == null) {
            item.getmId();
            return;
        }
        item.setEventLabel5GA(adDetails.getDspData());
        item.getmId();
        item.getEventLabel5GA();
    }

    private final void hydrateInlineImageProgrammaticAds(Item item) {
        String string;
        InlineAdDetails adDetails = getAdDetails(item);
        if (adDetails == null) {
            item.getmId();
            return;
        }
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.NO_INTERCEPT_URLS, adDetails.getNoInterceptUrls());
        HashMap<Object, Object> stateMap2 = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
        stateMap2.put(SFConstants.CONFIG_STATUS, "success");
        String advertiserName = adDetails.getAdvertiserName();
        if (advertiserName != null && (string = StringsKt.trim((CharSequence) advertiserName).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                item.setmName(string);
                item.getmId();
            }
        }
        Item itemBuildDummyItem = buildDummyItem(item, adDetails);
        HashMap<Object, Object> stateMap3 = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap3, "getStateMap(...)");
        stateMap3.put(SFConstants.PROGRAMMATIC_ADS_DATA, itemBuildDummyItem);
        item.getmId();
        item.getSlotPosition();
        item.getmImageUrl();
        itemBuildDummyItem.getEventLabel5GA();
    }

    private final void hydrateInlineProgrammaticAds(Item item) {
        String adType = item.getAdType();
        if (adType != null) {
            String upperCase = adType.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase == null) {
                return;
            }
            InlineAdDetails adDetails = getAdDetails(item);
            if (adDetails == null) {
                item.getmId();
                return;
            }
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.NO_INTERCEPT_URLS, adDetails.getNoInterceptUrls());
            HashMap<Object, Object> stateMap2 = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
            stateMap2.put(SFConstants.CONFIG_STATUS, "success");
            Item itemBuildDummyItem = buildDummyItem(item, adDetails);
            HashMap<Object, Object> stateMap3 = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap3, "getStateMap(...)");
            stateMap3.put(SFConstants.PROGRAMMATIC_ADS_DATA, itemBuildDummyItem);
            item.getmId();
            itemBuildDummyItem.getEventLabel5GA();
        }
    }

    public final void hydrateIfNeeded(Item item) {
        String upperCase;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getFetchProgrammatic()) {
            return;
        }
        String adType = item.getAdType();
        if (adType != null) {
            upperCase = adType.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        String upperCase2 = "image".toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        if (Intrinsics.areEqual(upperCase, upperCase2)) {
            hydrateInlineImageProgrammaticAds(item);
            return;
        }
        if (Intrinsics.areEqual(upperCase, "HTML") || Intrinsics.areEqual(upperCase, "JS")) {
            hydrateInlineProgrammaticAds(item);
        } else if (Intrinsics.areEqual(upperCase, "IFRAME")) {
            hydrateHockeyCurveEventLabel5(item);
        }
    }
}
