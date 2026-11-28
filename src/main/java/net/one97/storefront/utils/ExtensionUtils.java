package net.one97.storefront.utils;

import android.content.Context;
import android.graphics.Color;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.ads.modal.AdsEntity;
import net.one97.storefront.ads.modal.SfConfig;
import net.one97.storefront.ads.modal.SfDisplayMetadata;
import net.one97.storefront.ads.modal.SfMetadata;
import net.one97.storefront.ads.modal.SfVerificationResources;
import net.one97.storefront.ads.utils.AdsEntityValidationHelper;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import net.one97.storefront.ads.utils.OmFlowResolver;
import net.one97.storefront.modal.sfcommon.InlineAdDetails;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/utils/ExtensionUtils;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExtensionUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\u00020\t*\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fJ\u001e\u0010\r\u001a\u00020\u000e*\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006J$\u0010\u0013\u001a\u00020\u000e*\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005J\u0014\u0010\u0018\u001a\u00020\u000e*\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\n\u0010\u001c\u001a\u00020\u0006*\u00020\u0019J(\u0010\u001d\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\nj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\f*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002J\n\u0010 \u001a\u00020!*\u00020\u0019¨\u0006\""}, d2 = {"Lnet/one97/storefront/utils/ExtensionUtils$Companion;", "", "<init>", "()V", "toParsedColor", "", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "getComputedHash", "", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/View;", "Lkotlin/collections/ArrayList;", "setCustomFont", "", "Landroid/widget/TextView;", "context", "Landroid/content/Context;", "fontName", "setContentDesc", "Landroid/view/View;", "itemName", "rowIndex", "column", "setPromotionCLickData", "Lnet/one97/storefront/modal/sfcommon/Item;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getUniqueIdentifier", "readTrackerUrls", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "listKey", "toAdsData", "Lnet/one97/storefront/ads/modal/AdsEntity;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final ArrayList<String> readTrackerUrls(SFJsonObject sFJsonObject, String str) {
            ArrayList<String> arrayList = new ArrayList<>();
            String[] stringArray = sFJsonObject.getStringArray(str);
            if (stringArray != null) {
                Iterator it2 = SequencesKt.take(SequencesKt.filter(ArraysKt.asSequence(stringArray), new Function1() { // from class: net.one97.storefront.utils.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ExtensionUtils.Companion.readTrackerUrls$lambda$2((String) obj));
                    }
                }), 7).iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) it2.next());
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean readTrackerUrls$lambda$2(String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return !StringsKt.isBlank(it2);
        }

        public final long getComputedHash(ArrayList<View> arrayList) {
            long computedHash = 1;
            if (arrayList != null) {
                Iterator<View> it2 = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    View next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    computedHash = next.getComputedHash() + (((long) 31) * computedHash);
                }
            }
            return computedHash;
        }

        public final String getUniqueIdentifier(Item item) {
            Intrinsics.checkNotNullParameter(item, "<this>");
            return item.getAdRequestId() + "_" + item.getmId();
        }

        public final void setContentDesc(android.view.View view, String itemName, int i10, int i11) {
            Intrinsics.checkNotNullParameter(itemName, "itemName");
            String str = itemName + " button in grid, row " + i10 + ", column " + i11;
            if (view != null) {
                view.setContentDescription(str);
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void setCustomFont(TextView textView, Context context, String str) {
            Intrinsics.checkNotNullParameter(textView, "<this>");
            if (context == null || str == null) {
                return;
            }
            switch (str.hashCode()) {
                case -1604962296:
                    if (str.equals(SFConstants.INTER_BOLD)) {
                        textView.setTypeface(p016ad.AAnYcst.eszJ2B0a.eszJ2B0a(context, p016ad.MY3jR.INTER_BOLD));
                    }
                    break;
                case -830959815:
                    if (str.equals(SFConstants.INTER_REGULAR)) {
                        textView.setTypeface(p016ad.AAnYcst.eszJ2B0a.eszJ2B0a(context, p016ad.MY3jR.INTER_REGULAR));
                        break;
                    }
                    break;
                case -170051528:
                    if (str.equals(SFConstants.INTER_MEDIUM)) {
                        textView.setTypeface(p016ad.AAnYcst.eszJ2B0a.eszJ2B0a(context, p016ad.MY3jR.INTER_MEDIUM));
                        break;
                    }
                    break;
                case 1913267958:
                    if (str.equals(SFConstants.INTER_SEMIBOLD)) {
                        textView.setTypeface(p016ad.AAnYcst.eszJ2B0a.eszJ2B0a(context, p016ad.MY3jR.INTER_SEMI_BOLD));
                        break;
                    }
                    break;
            }
        }

        public final void setPromotionCLickData(Item item, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(item, "<this>");
            item.getStateMap().put(SFConstants.FLAVOUR_KEY, CustomActionHelper.INSTANCE.getFlavour(customAction));
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00c0  */
        public final AdsEntity toAdsData(Item item) {
            SfVerificationResources sfVerificationResourcesValidateOMSDKResource;
            SfConfig sfConfig;
            SfVerificationResources sfVerificationResources;
            SfConfig sfConfig2;
            String iframe;
            Object obj;
            List<String> clickTrackers;
            List<String> impressionTrackers;
            Intrinsics.checkNotNullParameter(item, "<this>");
            SFJsonObject mdisplaymetadata = item.getMdisplaymetadata();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            HashMap map = new HashMap();
            if (mdisplaymetadata != null) {
                try {
                    SFJsonObject jsonObject = mdisplaymetadata.getJsonObject("metadata");
                    if (jsonObject != null) {
                        Companion companion = ExtensionUtils.INSTANCE;
                        arrayList2.addAll(companion.readTrackerUrls(jsonObject, SFConstants.IMPRESSION_TRACKERS));
                        arrayList.addAll(companion.readTrackerUrls(jsonObject, SFConstants.CLICK_TRACKERS));
                        SFJsonObject jsonObject2 = jsonObject.getJsonObject("config");
                        sfConfig = (jsonObject2 == null || jsonObject2.getString(SFConstants.TRACKING_PIXEL) == null) ? null : new SfConfig(jsonObject2.getString(SFConstants.TRACKING_PIXEL));
                        try {
                            sfVerificationResourcesValidateOMSDKResource = AdsEntityValidationHelper.INSTANCE.validateOMSDKResource(jsonObject.getString(SFConstants.VENDOR_KEY), jsonObject.getString(SFConstants.VERIFICATION_PARAMETERS), jsonObject.getString(SFConstants.JAVASCRIPT_RESOURCE_URL));
                            try {
                                map.put(AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_25.getValue(), jsonObject.getString(SFConstants.QUARTILE_25));
                                map.put(AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_50.getValue(), jsonObject.getString(SFConstants.QUARTILE_50));
                                map.put(AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_75.getValue(), jsonObject.getString(SFConstants.QUARTILE_75));
                                map.put(AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_100.getValue(), jsonObject.getString(SFConstants.QUARTILE_100));
                            } catch (Exception e10) {
                                e = e10;
                                LogUtils.printStackTrace(e);
                            }
                        } catch (Exception e11) {
                            e = e11;
                            sfVerificationResourcesValidateOMSDKResource = null;
                        }
                        sfVerificationResources = sfVerificationResourcesValidateOMSDKResource;
                        sfConfig2 = sfConfig;
                    } else {
                        sfVerificationResources = null;
                        sfConfig2 = null;
                    }
                } catch (Exception e12) {
                    e = e12;
                    sfVerificationResourcesValidateOMSDKResource = null;
                    sfConfig = null;
                }
            } else {
                sfVerificationResources = null;
                sfConfig2 = null;
            }
            if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                if (mdisplaymetadata != null) {
                    try {
                        obj = mdisplaymetadata.get(SFConstants.AD_DETAILS);
                    } catch (Exception e13) {
                        LogUtils.printStackTrace(e13);
                    }
                } else {
                    obj = null;
                }
                if (obj != null) {
                    SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
                    InlineAdDetails inlineAdDetails = (InlineAdDetails) sFGsonUtils.getMGson().fromJson(sFGsonUtils.getMGson().toJson(obj), InlineAdDetails.class);
                    if (inlineAdDetails != null && (impressionTrackers = inlineAdDetails.getImpressionTrackers()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : impressionTrackers) {
                            String str = (String) obj2;
                            if (!(str == null || StringsKt.isBlank(str))) {
                                arrayList3.add(obj2);
                            }
                        }
                        List listTake = CollectionsKt.take(arrayList3, 7);
                        if (listTake != null) {
                            arrayList2.addAll(listTake);
                        }
                    }
                    if (inlineAdDetails != null && (clickTrackers = inlineAdDetails.getClickTrackers()) != null) {
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj3 : clickTrackers) {
                            String str2 = (String) obj3;
                            if (!(str2 == null || StringsKt.isBlank(str2))) {
                                arrayList4.add(obj3);
                            }
                        }
                        List listTake2 = CollectionsKt.take(arrayList4, 7);
                        if (listTake2 != null) {
                            arrayList.addAll(listTake2);
                        }
                    }
                }
            }
            AdsSignalEventLogger.Companion.SfImpressionType sfImpressionTypeResolveSfImpressionType = OmFlowResolver.INSTANCE.resolveSfImpressionType(item);
            AdsSignalEventLogger.Companion.SfImpressionType sfImpressionType = AdsSignalEventLogger.Companion.SfImpressionType.HTML_DISPLAY;
            String iframe2 = sfImpressionTypeResolveSfImpressionType == sfImpressionType ? item.getIframe() : null;
            boolean z10 = sfImpressionTypeResolveSfImpressionType != sfImpressionType ? item.getImageDownloadedState() == 1003 : !((iframe = item.getIframe()) == null || StringsKt.isBlank(iframe));
            String str3 = item.getmId();
            if (str3 == null) {
                str3 = "";
            }
            return new AdsEntity(str3, item.getAdRequestId(), AdsEntityValidationHelper.INSTANCE.createAdsId(item.getAdRequestId(), item.getmId()), Integer.valueOf(item.getParentBindPosition() + 1), item.getScreenName(), item.getVerticalName(), item.getParentId(), item.getAdsSelectionId(), new SfDisplayMetadata(new SfMetadata(sfVerificationResources, sfConfig2, arrayList2, arrayList, map)), z10, sfImpressionTypeResolveSfImpressionType, false, 0L, Integer.valueOf(item.getListPosition() + 1), iframe2, 6144, null);
        }

        public final Integer toParsedColor(String str) {
            if (str != null && str.length() != 0) {
                try {
                    return Integer.valueOf(Color.parseColor(str));
                } catch (Exception unused) {
                }
            }
            return null;
        }

        private Companion() {
        }
    }
}
