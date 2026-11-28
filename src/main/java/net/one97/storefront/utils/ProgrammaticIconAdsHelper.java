package net.one97.storefront.utils;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.sfcommon.InlineAdDetails;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001QB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J2\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020%H\u0007J\u0018\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\fH\u0007J\u001c\u0010)\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\fH\u0007J(\u0010*\u001a\u00020\u00172\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010,2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010,H\u0007J\"\u0010.\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0007J(\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00104\u001a\u00020\"H\u0007J\u0010\u00105\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0007J,\u00106\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u0001082\b\b\u0002\u00104\u001a\u00020\"H\u0007J\u0010\u00109\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0018\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\f2\u0006\u0010<\u001a\u00020\fH\u0002J\u0018\u0010=\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\f2\u0006\u0010<\u001a\u00020\fH\u0002J\u0010\u0010>\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0007J*\u0010?\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u00052\b\b\u0002\u00104\u001a\u00020\"H\u0007JR\u0010A\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010Bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`C2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010D\u001a\u00020\u00052\b\u0010E\u001a\u0004\u0018\u00010\u00052\b\u0010F\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010G\u001a\u00020\"H\u0002J#\u0010H\u001a\u0004\u0018\u00010\"2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010I\u001a\u00020\"H\u0001¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010N\u001a\u00020\u000e2\b\u0010O\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010P\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lnet/one97/storefront/utils/ProgrammaticIconAdsHelper;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "POST_BRIDGE_BIND_PREPARED", "BRIDGE_IMAGE_URL_EMPTY", "PLACEHOLDER_RENDERED_AT_BRIDGE_EMPTY", "PRE_BRIDGE_RENDERED_ICON_URL", "itemDiag", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "isProgrammaticConfigResolved", "", "isAwaitingProgrammaticConfigResolution", "isProgrammaticImageAd", "shouldDeferStandardImpression", "shouldDeferImageLoadImpression", "hasEmptyImageUrl", "resolveIconImageUrl", "resolveAdvertiserDisplayName", "prepareItemForPostBridgeBind", "", "snapshotRenderedIconUrlBeforeBridgeMerge", "canFireImpressionForResolvedProgrammaticImage", "onImageBridgeMergeComplete", "isSameCreativeAsPreBridgeMerge", "onImageBridgeMergeEmpty", "shouldAllowImpressionForRenderedPlaceholder", "handleProgrammaticIconImageLoadResult", "context", "Landroid/content/Context;", "position", "", "isSuccessful", "impressionHandler", "Lnet/one97/storefront/utils/ProgrammaticIconAdsHelper$ProgrammaticIconImpressionHandler;", "isSameImageCreative", "oldItem", "newItem", "carryImageDownloadStateIfSameCreative", "carryImageDownloadStateForLists", "oldItems", "", "newItems", "fireDeferredImpressionIfImageAlreadyLoaded", "wireScrollIconCellForProgrammaticAds", "parentVh", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "imageView", "Landroid/widget/ImageView;", "itemPosition", "shouldApplyProgrammaticImageBinding", "applyProgrammaticImageAdBinding", "titleView", "Landroid/widget/TextView;", "resolveItemForImpression", "applyProgrammaticImagePromotionFields", "sourceItem", "copyItem", "copyPromotionGaDataFromSource", "resolveItemForPromotion", "fireRenderingFailedEvent", "failureReason", "buildProgrammaticAdsCustomEventMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "eventAction", "eventLabel2", "eventLabel4", "itemPositionFallback", "resolveItemPositionForGa", "adapterPosition", "resolveItemPositionForGa$storefront_release", "(Lnet/one97/storefront/modal/sfcommon/Item;I)Ljava/lang/Integer;", "parseInlineAdDetails", "Lnet/one97/storefront/modal/sfcommon/InlineAdDetails;", "isImageAdType", "adType", "deepCopyItem", "ProgrammaticIconImpressionHandler", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProgrammaticIconAdsHelper {
    public static final int $stable = 0;
    private static final String BRIDGE_IMAGE_URL_EMPTY = "programmatic_bridge_image_url_empty";
    public static final ProgrammaticIconAdsHelper INSTANCE = new ProgrammaticIconAdsHelper();
    private static final String PLACEHOLDER_RENDERED_AT_BRIDGE_EMPTY = "programmatic_placeholder_rendered_at_bridge_empty";
    private static final String POST_BRIDGE_BIND_PREPARED = "programmatic_post_bridge_bind_prepared";
    private static final String PRE_BRIDGE_RENDERED_ICON_URL = "programmatic_pre_bridge_rendered_icon_url";
    private static final String TAG = "ProgrammaticIconAdsHelper";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lnet/one97/storefront/utils/ProgrammaticIconAdsHelper$ProgrammaticIconImpressionHandler;", "", "fireImpression", "", "resolvedItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ProgrammaticIconImpressionHandler {
        void fireImpression(Item resolvedItem, int position);
    }

    private ProgrammaticIconAdsHelper() {
    }

    @JvmStatic
    public static final void applyProgrammaticImageAdBinding(Context context, Item item, TextView textView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        applyProgrammaticImageAdBinding$default(context, item, textView, 0, 8, null);
    }

    public static /* synthetic */ void applyProgrammaticImageAdBinding$default(Context context, Item item, TextView textView, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        applyProgrammaticImageAdBinding(context, item, textView, i10);
    }

    private final void applyProgrammaticImagePromotionFields(Item sourceItem, Item copyItem) {
        if (isImageAdType(sourceItem.getAdType())) {
            String strResolveAdvertiserDisplayName = resolveAdvertiserDisplayName(sourceItem);
            if (strResolveAdvertiserDisplayName != null) {
                copyItem.setmName(strResolveAdvertiserDisplayName);
            }
            copyItem.setmGaCategory(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    private final HashMap<String, Object> buildProgrammaticAdsCustomEventMap(Item item, String eventAction, String eventLabel2, String eventLabel4, int itemPositionFallback) {
        String adsSource;
        String str;
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", eventAction);
        map.put("view_id", item.getParentId());
        map.put("item_id", item.getmId());
        map.put("event_category", "sf_ads_sdk");
        map.put("view_pos", Integer.valueOf(item.getParentBindPosition() + 1));
        map.put("event_label5", item.getFetchProgrammatic() ? "api" : "prefetch");
        if (eventLabel2 != null) {
            map.put("event_label2", eventLabel2);
        }
        Object obj = item.getStateMap().get(SFConstants.PROGRAMMATIC_ADS_DATA);
        Item item2 = obj instanceof Item ? (Item) obj : null;
        if (item2 == null || (str = item2.getmSource()) == null) {
            adsSource = item.getAdsSource();
        } else {
            adsSource = str.length() > 0 ? str : null;
            if (adsSource == null) {
                adsSource = item.getAdsSource();
            }
        }
        if (adsSource != null && adsSource.length() != 0) {
            if (StringsKt.equals(adsSource, SFConstants.MAGNITE, true)) {
                adsSource = GAUtil.PROGRAMMATIC_SOURCE_MAGNITE;
            } else if (StringsKt.equals(adsSource, SFConstants.CRITEO, true)) {
                adsSource = GAUtil.PROGRAMMATIC_SOURCE_CRITEO;
            }
            map.put("event_label3", adsSource);
        }
        if (eventLabel4 != null) {
            map.put("event_label4", eventLabel4);
        }
        if (item.getBannerId() != null) {
            map.put("bannerId", item.getBannerId());
        }
        if (item.getVerticalName() != null) {
            map.put("vertical_name", item.getVerticalName());
        }
        if (item.getScreenName() != null) {
            map.put("screenName", item.getScreenName());
        }
        if (item.getAdsSelectionId() != null) {
            map.put("event_label", item.getAdsSelectionId());
            map.put("ads_selection_id", item.getAdsSelectionId());
        }
        String itemType = item.getItemType();
        if (itemType != null && itemType.length() != 0) {
            map.put("item_type", item.getItemType());
        }
        if (item.getSlotPosition() != 0) {
            map.put("position", Integer.valueOf(item.getSlotPosition()));
        }
        Integer numResolveItemPositionForGa$storefront_release = resolveItemPositionForGa$storefront_release(item, itemPositionFallback);
        if (numResolveItemPositionForGa$storefront_release != null) {
            map.put("item_pos", Integer.valueOf(numResolveItemPositionForGa$storefront_release.intValue()));
        }
        return map;
    }

    public static /* synthetic */ HashMap buildProgrammaticAdsCustomEventMap$default(ProgrammaticIconAdsHelper programmaticIconAdsHelper, Item item, String str, String str2, String str3, int i10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            i10 = -1;
        }
        return programmaticIconAdsHelper.buildProgrammaticAdsCustomEventMap(item, str, str2, str3, i10);
    }

    @JvmStatic
    public static final boolean canFireImpressionForResolvedProgrammaticImage(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getFetchProgrammatic() && isProgrammaticConfigResolved(item) && INSTANCE.isImageAdType(item.getAdType())) {
            return item.getImageDownloadedState() == 1003 || shouldAllowImpressionForRenderedPlaceholder(item);
        }
        return false;
    }

    @JvmStatic
    public static final void carryImageDownloadStateForLists(List<? extends Item> oldItems, List<? extends Item> newItems) {
        List<? extends Item> list;
        List<? extends Item> list2 = oldItems;
        if (list2 == null || list2.isEmpty() || (list = newItems) == null || list.isEmpty()) {
            return;
        }
        HashMap map = new HashMap(oldItems.size());
        for (Item item : oldItems) {
            String str = item.getmId();
            if (str != null) {
                map.put(str, item);
            }
        }
        for (Item item2 : newItems) {
            String str2 = item2.getmId();
            if (str2 != null) {
                carryImageDownloadStateIfSameCreative((Item) map.get(str2), item2);
            }
        }
    }

    @JvmStatic
    public static final boolean carryImageDownloadStateIfSameCreative(Item oldItem, Item newItem) {
        if (oldItem == null || newItem == null || !isProgrammaticImageAd(newItem) || !isSameImageCreative(oldItem, newItem)) {
            return false;
        }
        return SFUtils.INSTANCE.isImageDownloaded(oldItem, newItem);
    }

    private final void copyPromotionGaDataFromSource(Item sourceItem, Item copyItem) {
        Map<String, Object> gaData = sourceItem.getGaData();
        if (gaData == null) {
            return;
        }
        Object obj = gaData.get(SFConstants.WIDGET_BIND_POSITION);
        Object obj2 = gaData.get(GAUtil.KEY_PREV_WIDGET_POSITION);
        if (obj == null && obj2 == null) {
            return;
        }
        Map<String, Object> gaData2 = copyItem.getGaData();
        if (gaData2 == null) {
            gaData2 = new HashMap<>();
            copyItem.setGaData(gaData2);
        }
        if (obj != null) {
            gaData2.put(SFConstants.WIDGET_BIND_POSITION, obj);
        }
        if (obj2 != null) {
            gaData2.put(GAUtil.KEY_PREV_WIDGET_POSITION, obj2);
        }
    }

    private final Item deepCopyItem(Item item) {
        try {
            return (Item) SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, item.getItemJson(), Item.class, false, 4, null);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    @JvmStatic
    public static final boolean fireDeferredImpressionIfImageAlreadyLoaded(Item item, int position, ProgrammaticIconImpressionHandler impressionHandler) {
        boolean zCanFireImpressionForResolvedProgrammaticImage;
        Intrinsics.checkNotNullParameter(impressionHandler, "impressionHandler");
        if (item == null || !isProgrammaticImageAd(item) || item.isCacheResponse() || Intrinsics.areEqual(item.getAddedtoGA(), Boolean.TRUE) || isAwaitingProgrammaticConfigResolution(item) || position == -1) {
            return false;
        }
        if (shouldAllowImpressionForRenderedPlaceholder(item)) {
            zCanFireImpressionForResolvedProgrammaticImage = true;
        } else if (item.getFetchProgrammatic()) {
            zCanFireImpressionForResolvedProgrammaticImage = canFireImpressionForResolvedProgrammaticImage(item);
        } else if (isProgrammaticImageAd(item) && item.getImageDownloadedState() == 1003) {
            zCanFireImpressionForResolvedProgrammaticImage = true;
        } else {
            zCanFireImpressionForResolvedProgrammaticImage = false;
        }
        if (!zCanFireImpressionForResolvedProgrammaticImage) {
            INSTANCE.itemDiag(item);
            return false;
        }
        INSTANCE.itemDiag(item);
        impressionHandler.fireImpression(resolveItemForImpression(item), position);
        return true;
    }

    @JvmStatic
    public static final void fireRenderingFailedEvent(Context context, Item item, String failureReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        fireRenderingFailedEvent$default(context, item, failureReason, 0, 8, null);
    }

    public static /* synthetic */ void fireRenderingFailedEvent$default(Context context, Item item, String str, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        fireRenderingFailedEvent(context, item, str, i10);
    }

    @JvmStatic
    public static final boolean handleProgrammaticIconImageLoadResult(Context context, Item item, int position, boolean isSuccessful, ProgrammaticIconImpressionHandler impressionHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(impressionHandler, "impressionHandler");
        if (item == null || !isProgrammaticImageAd(item)) {
            return false;
        }
        if (shouldDeferImageLoadImpression(item)) {
            INSTANCE.itemDiag(item);
            return true;
        }
        if (!isSuccessful) {
            INSTANCE.itemDiag(item);
            fireRenderingFailedEvent(context, item, GAUtil.IMAGE_FAIL, position);
            return true;
        }
        if (position == -1) {
            INSTANCE.itemDiag(item);
            return true;
        }
        if (item.isCacheResponse()) {
            INSTANCE.itemDiag(item);
            return true;
        }
        if (Intrinsics.areEqual(item.getAddedtoGA(), Boolean.TRUE)) {
            INSTANCE.itemDiag(item);
            return true;
        }
        INSTANCE.itemDiag(item);
        impressionHandler.fireImpression(resolveItemForImpression(item), position);
        return true;
    }

    @JvmStatic
    public static final boolean hasEmptyImageUrl(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String strResolveIconImageUrl = resolveIconImageUrl(item);
        return strResolveIconImageUrl == null || StringsKt.isBlank(strResolveIconImageUrl);
    }

    @JvmStatic
    public static final boolean isAwaitingProgrammaticConfigResolution(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getFetchProgrammatic() && Intrinsics.areEqual(item.getStateMap().get(SFConstants.IS_CONFIG_PRESENT), Boolean.TRUE)) {
            return !isProgrammaticConfigResolved(item);
        }
        return false;
    }

    private final boolean isImageAdType(String adType) {
        return StringsKt.equals(adType, "image", true);
    }

    @JvmStatic
    public static final boolean isProgrammaticConfigResolved(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual("success", item.getStateMap().get(SFConstants.CONFIG_STATUS));
    }

    @JvmStatic
    public static final boolean isProgrammaticImageAd(Item item) {
        String adType;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.getFetchProgrammatic()) {
            return INSTANCE.isImageAdType(item.getAdType());
        }
        if (isAwaitingProgrammaticConfigResolution(item) || (adType = item.getAdType()) == null) {
            return true;
        }
        return INSTANCE.isImageAdType(adType);
    }

    private final boolean isSameCreativeAsPreBridgeMerge(Item item) {
        Object obj = item.getStateMap().get(PRE_BRIDGE_RENDERED_ICON_URL);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return Intrinsics.areEqual(str, resolveIconImageUrl(item));
    }

    @JvmStatic
    public static final boolean isSameImageCreative(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(resolveIconImageUrl(oldItem), resolveIconImageUrl(newItem));
    }

    private final String itemDiag(Item item) {
        String str = item.getmId();
        int slotPosition = item.getSlotPosition();
        boolean fetchProgrammatic = item.getFetchProgrammatic();
        String adType = item.getAdType();
        String str2 = item.getmImageUrl();
        return "itemId=" + str + " slotPos=" + slotPosition + " fetchProgrammatic=" + fetchProgrammatic + " adType=" + adType + " imageUrlEmpty=" + (str2 == null || StringsKt.isBlank(str2)) + " configPresent=" + item.getStateMap().get(SFConstants.IS_CONFIG_PRESENT) + " configStatus=" + item.getStateMap().get(SFConstants.CONFIG_STATUS) + " addedToGa=" + item.getAddedtoGA();
    }

    @JvmStatic
    public static final void onImageBridgeMergeComplete(Item item) {
        String mUrl;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getFetchProgrammatic() && isProgrammaticConfigResolved(item)) {
            ProgrammaticIconAdsHelper programmaticIconAdsHelper = INSTANCE;
            if (programmaticIconAdsHelper.isImageAdType(item.getAdType())) {
                if (programmaticIconAdsHelper.isSameCreativeAsPreBridgeMerge(item)) {
                    programmaticIconAdsHelper.itemDiag(item);
                } else {
                    item.getStateMap().remove(SFConstants.IMAGE_STATE);
                    programmaticIconAdsHelper.itemDiag(item);
                }
                item.getStateMap().remove(PRE_BRIDGE_RENDERED_ICON_URL);
                Object obj = item.getStateMap().get(SFConstants.PROGRAMMATIC_ADS_DATA);
                Item item2 = obj instanceof Item ? (Item) obj : null;
                if (item2 != null && (mUrl = item2.getMUrl()) != null) {
                    String str = StringsKt.isBlank(mUrl) ? null : mUrl;
                    if (str != null) {
                        item.setUrl(str);
                    }
                }
                prepareItemForPostBridgeBind(item);
                programmaticIconAdsHelper.itemDiag(item);
            }
        }
    }

    @JvmStatic
    public static final void onImageBridgeMergeEmpty(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getFetchProgrammatic() && isProgrammaticConfigResolved(item)) {
            ProgrammaticIconAdsHelper programmaticIconAdsHelper = INSTANCE;
            if (programmaticIconAdsHelper.isImageAdType(item.getAdType())) {
                boolean z10 = item.getImageDownloadedState() == 1003;
                HashMap<Object, Object> stateMap = item.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                Boolean bool = Boolean.TRUE;
                stateMap.put(BRIDGE_IMAGE_URL_EMPTY, bool);
                if (z10) {
                    HashMap<Object, Object> stateMap2 = item.getStateMap();
                    Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
                    stateMap2.put(PLACEHOLDER_RENDERED_AT_BRIDGE_EMPTY, bool);
                }
                prepareItemForPostBridgeBind(item);
                programmaticIconAdsHelper.itemDiag(item);
            }
        }
    }

    private final InlineAdDetails parseInlineAdDetails(Item item) {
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

    @JvmStatic
    public static final void prepareItemForPostBridgeBind(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getFetchProgrammatic() && isProgrammaticConfigResolved(item)) {
            Object obj = item.getStateMap().get(POST_BRIDGE_BIND_PREPARED);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj, bool)) {
                return;
            }
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(POST_BRIDGE_BIND_PREPARED, bool);
            item.setAddedtoGA(Boolean.FALSE);
            item.getStateMap().remove(SFConstants.IS_RENDDRING_ERROR_FIRED);
            INSTANCE.itemDiag(item);
        }
    }

    @JvmStatic
    public static final String resolveAdvertiserDisplayName(Item item) {
        String string;
        String advertiserName;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(item, "item");
        if (isAwaitingProgrammaticConfigResolution(item)) {
            INSTANCE.itemDiag(item);
            return null;
        }
        if (item.getFetchProgrammatic() && isProgrammaticConfigResolved(item)) {
            String str = item.getmName();
            if (str != null && (string3 = StringsKt.trim((CharSequence) str).toString()) != null) {
                if (string3.length() <= 0) {
                    string3 = null;
                }
                if (string3 != null) {
                    INSTANCE.itemDiag(item);
                    return string3;
                }
            }
            return null;
        }
        ProgrammaticIconAdsHelper programmaticIconAdsHelper = INSTANCE;
        InlineAdDetails inlineAdDetails = programmaticIconAdsHelper.parseInlineAdDetails(item);
        if (inlineAdDetails != null && (advertiserName = inlineAdDetails.getAdvertiserName()) != null && (string2 = StringsKt.trim((CharSequence) advertiserName).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                programmaticIconAdsHelper.itemDiag(item);
                return string2;
            }
        }
        String str2 = item.getmName();
        if (str2 != null && (string = StringsKt.trim((CharSequence) str2).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                programmaticIconAdsHelper.itemDiag(item);
                return string;
            }
        }
        return null;
    }

    @JvmStatic
    public static final String resolveIconImageUrl(Item item) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        if (isProgrammaticImageAd(item) && !isAwaitingProgrammaticConfigResolution(item) && (str = item.getmImageUrl()) != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                String str2 = item.get4xnIconUrl();
                if (str2 != null && !Intrinsics.areEqual(str2, string)) {
                    INSTANCE.itemDiag(item);
                }
                return string;
            }
        }
        return item.get4xnIconUrl();
    }

    @JvmStatic
    public static final Item resolveItemForImpression(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Object obj = item.getStateMap().get(SFConstants.PROGRAMMATIC_ADS_DATA);
        Item item2 = obj instanceof Item ? (Item) obj : null;
        if (item2 == null) {
            INSTANCE.itemDiag(item);
            return item;
        }
        ProgrammaticIconAdsHelper programmaticIconAdsHelper = INSTANCE;
        Item itemDeepCopyItem = programmaticIconAdsHelper.deepCopyItem(item);
        if (itemDeepCopyItem == null) {
            programmaticIconAdsHelper.itemDiag(item);
            return item;
        }
        programmaticIconAdsHelper.copyPromotionGaDataFromSource(item, itemDeepCopyItem);
        item2.getmId();
        item2.getmSource();
        programmaticIconAdsHelper.itemDiag(item);
        itemDeepCopyItem.setmId(item2.getmId());
        itemDeepCopyItem.setAdsSelectionId(item2.getAdsSelectionId());
        itemDeepCopyItem.setCost(item2.getCost());
        itemDeepCopyItem.setmSource(item2.getmSource());
        itemDeepCopyItem.setBannerId(item2.getmId());
        itemDeepCopyItem.setUrl(item2.getMUrl());
        itemDeepCopyItem.setSeourl(item2.getmSeourl());
        itemDeepCopyItem.setEventLabel5GA(item2.getEventLabel5GA());
        String urlType = item2.getUrlType();
        if (urlType != null && urlType.length() != 0) {
            itemDeepCopyItem.setUrlType(item2.getUrlType());
        }
        if (item.getFetchProgrammatic()) {
            SFUtils.INSTANCE.mergeDisplayMetadata(itemDeepCopyItem, item2);
            programmaticIconAdsHelper.applyProgrammaticImagePromotionFields(item, itemDeepCopyItem);
        }
        return itemDeepCopyItem;
    }

    @JvmStatic
    public static final Item resolveItemForPromotion(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return resolveItemForImpression(item);
    }

    @JvmStatic
    public static final Integer resolveItemPositionForGa$storefront_release(Item item, int adapterPosition) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getPosition() > 0) {
            return Integer.valueOf(item.getPosition());
        }
        if (adapterPosition == -1 || adapterPosition < 0) {
            return null;
        }
        return Integer.valueOf(adapterPosition + 1);
    }

    public static /* synthetic */ Integer resolveItemPositionForGa$storefront_release$default(Item item, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        return resolveItemPositionForGa$storefront_release(item, i10);
    }

    @JvmStatic
    public static final boolean shouldAllowImpressionForRenderedPlaceholder(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.getFetchProgrammatic() || !isProgrammaticConfigResolved(item) || !INSTANCE.isImageAdType(item.getAdType())) {
            return false;
        }
        Object obj = item.getStateMap().get(BRIDGE_IMAGE_URL_EMPTY);
        Boolean bool = Boolean.TRUE;
        return Intrinsics.areEqual(obj, bool) && Intrinsics.areEqual(item.getStateMap().get(PLACEHOLDER_RENDERED_AT_BRIDGE_EMPTY), bool);
    }

    @JvmStatic
    public static final boolean shouldApplyProgrammaticImageBinding(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!isProgrammaticImageAd(item)) {
            return false;
        }
        if (isAwaitingProgrammaticConfigResolution(item)) {
            INSTANCE.itemDiag(item);
            return false;
        }
        prepareItemForPostBridgeBind(item);
        return true;
    }

    @JvmStatic
    public static final boolean shouldDeferImageLoadImpression(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!isAwaitingProgrammaticConfigResolution(item)) {
            return false;
        }
        INSTANCE.itemDiag(item);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    @JvmStatic
    public static final boolean shouldDeferStandardImpression(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z10 = true;
        if (isAwaitingProgrammaticConfigResolution(item)) {
            INSTANCE.itemDiag(item);
        } else if (isProgrammaticImageAd(item)) {
            if (shouldAllowImpressionForRenderedPlaceholder(item)) {
                INSTANCE.itemDiag(item);
                z10 = false;
            } else if (canFireImpressionForResolvedProgrammaticImage(item)) {
                INSTANCE.itemDiag(item);
            } else {
                INSTANCE.itemDiag(item);
            }
        } else if (item.getAdType() != null) {
            ProgrammaticIconAdsHelper programmaticIconAdsHelper = INSTANCE;
            if (programmaticIconAdsHelper.isImageAdType(item.getAdType())) {
                z10 = false;
            } else {
                programmaticIconAdsHelper.itemDiag(item);
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            INSTANCE.itemDiag(item);
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0029 A[PHI: r0
  0x0029: PHI (r0v8 java.lang.String) = (r0v5 java.lang.String), (r0v11 java.lang.String) binds: [B:21:0x003f, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    @JvmStatic
    public static final String snapshotRenderedIconUrlBeforeBridgeMerge(Item item) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        String str2 = null;
        if (!item.getFetchProgrammatic()) {
            return null;
        }
        String str3 = item.get4xnIconUrl();
        if (str3 == null || (string = StringsKt.trim((CharSequence) str3).toString()) == null) {
            str = item.getmImageUrl();
            if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null && string.length() > 0) {
                str2 = string;
            }
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                str = item.getmImageUrl();
                if (str != null) {
                    str2 = string;
                }
            } else {
                str2 = string;
            }
        }
        if (str2 != null) {
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(PRE_BRIDGE_RENDERED_ICON_URL, str2);
            INSTANCE.itemDiag(item);
        }
        return str2;
    }

    @JvmStatic
    public static final void wireScrollIconCellForProgrammaticAds(SFBaseViewHolder parentVh, ImageView imageView, Item item, int itemPosition) {
        Intrinsics.checkNotNullParameter(parentVh, "parentVh");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(item, "item");
        if (imageView instanceof SFImageView) {
            ((SFImageView) imageView).setParentVH(parentVh);
        }
        item.setViewPortPosition(itemPosition);
    }

    @JvmStatic
    public static final void applyProgrammaticImageAdBinding(Context context, Item item, TextView titleView, int itemPosition) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        if (shouldApplyProgrammaticImageBinding(item)) {
            item.getmId();
            item.getFetchProgrammatic();
            item.getAdType();
            item.getmImageUrl();
            String strResolveAdvertiserDisplayName = resolveAdvertiserDisplayName(item);
            if (strResolveAdvertiserDisplayName != null) {
                item.getmId();
                if (titleView != null) {
                    titleView.setText(strResolveAdvertiserDisplayName);
                }
            } else {
                item.getmId();
            }
            if (hasEmptyImageUrl(item)) {
                item.getmId();
                fireRenderingFailedEvent(context, item, GAUtil.IMAGE_EMPTY, itemPosition);
            }
        }
    }

    @JvmStatic
    public static final void fireRenderingFailedEvent(Context context, Item item, String failureReason, int itemPosition) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        if (item.getStateMap().containsKey(SFConstants.IS_RENDDRING_ERROR_FIRED)) {
            INSTANCE.itemDiag(item);
            return;
        }
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.IS_RENDDRING_ERROR_FIRED, Boolean.TRUE);
        HashMap<String, Object> mapBuildProgrammaticAdsCustomEventMap = INSTANCE.buildProgrammaticAdsCustomEventMap(item, GAUtil.PROGRAMMATIC_ADS_RENDERING, GAUtil.PROGRAMMATIC_ADS_RENDERING_FAILED, failureReason, itemPosition);
        Objects.toString(mapBuildProgrammaticAdsCustomEventMap);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", mapBuildProgrammaticAdsCustomEventMap, context);
    }
}
