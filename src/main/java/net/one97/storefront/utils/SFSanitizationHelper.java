package net.one97.storefront.utils;

import android.content.Context;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.client.internal.SFVerticalDataFormatter;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.PageDataModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Layout;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.User;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.threading.Task;
import net.one97.storefront.view.viewholder.ComboCarouselVHNew;
import net.one97.storefront.view.viewholder.SFSmartStatusTi;
import net.one97.storefront.view.viewholder.SmartCard2XNV3VH;
import net.one97.storefront.view.viewholder.StaticComboVH;
import net.one97.storefront.view.viewholder.StaticComboVHV2;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.view.viewmodel.UserContext;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;
import net.one97.storefront.widgets.factory.NonUIDataWidgetFactory;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;
import org.json.JSONArray;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jf\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ`\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\b\u0002\u0010$\u001a\u00020\u000f2(\b\u0002\u0010%\u001a\"\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#\u0018\u00010&j\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#\u0018\u0001`(2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJT\u0010)\u001a\u00020\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#0&j\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#`(2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJR\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\u00012&\u0010.\u001a\"\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#\u0018\u00010&j\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#\u0018\u0001`(2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u000e\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020#J\u0016\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020#J\u0016\u00104\u001a\u00020\u000f2\f\u00105\u001a\b\u0012\u0004\u0012\u00020706H\u0002J\u0010\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\rH\u0002J\u0012\u0010:\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010\u0005H\u0002J\u0015\u0010<\u001a\u00020\u000f2\u0006\u00100\u001a\u00020#H\u0000¢\u0006\u0002\b=J\u0010\u0010>\u001a\u00020\u000f2\u0006\u00100\u001a\u00020#H\u0002J\u0015\u0010?\u001a\u00020\u000f2\u0006\u00100\u001a\u00020#H\u0000¢\u0006\u0002\b@J9\u0010A\u001a\u00020 2\u0006\u0010,\u001a\u00020#2\"\u0010.\u001a\u001e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#0&j\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#`(H\u0000¢\u0006\u0002\bBJ\u001a\u0010C\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J%\u0010D\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020E2\u000e\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106H\u0000¢\u0006\u0002\bFJ(\u0010G\u001a\u00020\u000f2\u0006\u00100\u001a\u00020#2\u0006\u0010-\u001a\u00020E2\u000e\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106H\u0002JM\u0010H\u001a\u00020 2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002070\"2'\u0010J\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002070\"¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0004\u0012\u00020 0K2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020 0PH\u0002J\u001b\u0010Q\u001a\u00020 2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020#06H\u0000¢\u0006\u0002\bSJ$\u0010T\u001a\u0006\u0012\u0002\b\u0003062\u0006\u00100\u001a\u00020#2\u000e\u0010-\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030UH\u0002J\u0010\u0010V\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u0005H\u0002J\u0017\u0010X\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u00010#H\u0000¢\u0006\u0002\bYJ\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u0012062\u0006\u0010[\u001a\u00020\u0005H\u0002J\u0010\u0010\\\u001a\u00020 2\u0006\u00100\u001a\u00020#H\u0002J4\u0010]\u001a\u00020 2\u0006\u0010,\u001a\u00020#2\"\u0010.\u001a\u001e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#0&j\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#`(H\u0002J&\u0010^\u001a\u0004\u0018\u0001072\u0006\u0010_\u001a\u0002072\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u0002070UH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lnet/one97/storefront/utils/SFSanitizationHelper;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "specialWidgetSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "specialSFWidgetListV1V2", "sanitize", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "response", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "isCacheResponse", "", "verticalName", "clientType", "", "gaEnableListener", "Lnet/one97/storefront/listeners/IGAEnableListener;", "orientation", "Lnet/one97/storefront/utils/SFUtils$BannerOrientation;", "recentManager", "Lnet/one97/storefront/utils/RecentsManager;", "recoUtils", "Lnet/one97/storefront/utils/RecoUtils;", "previousResponse", "isRefresh", "vRequestModel", "Lnet/one97/storefront/client/VRequestModel;", "copyDestinationFieldImpl", "", SFAsyncDataSourceManager.DESTINATION_VIEWS, "", "Lnet/one97/storefront/modal/sfcommon/View;", "isSubView", "previousResponseSubViewMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "isValidWidgetImpl", "previousResponseMap", "setupCopyOverImpl", "newView", "config", Item.CTA_URL_TYPE_MAP, "isValidSmartStatus2xnImpl", SFConstants.VIEW, "validSubViewImpl", "parentView", "subView", "checkItemsImpl", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "getStorefrontUiTypeFrom", "data", "isSFWidgetType", "type", "isWidgetSupportedForUiType", "isWidgetSupportedForUiType$storefront_release", "isSFWidgetSupportedForUiType", "initialAudioMuteFromViewProperties", "initialAudioMuteFromViewProperties$storefront_release", "setUpCopyVideoStateOver", "setUpCopyVideoStateOver$storefront_release", "checkCacheAndNetworkResponseEquality", "isFullyInlineAdsMagniteView", "Lorg/json/JSONObject;", "isFullyInlineAdsMagniteView$storefront_release", "applyFullyInlineAdsConfigIfNeeded", "copyOverItems", "itemList", "setItemFunction", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "list", "sanitizeItemMethod", "Lkotlin/Function0;", "validateConfig", "viewList", "validateConfig$storefront_release", "getDestinationData", "", "canStringBeConvertedToFloat", "value", "getFilteredItemListImpl", "getFilteredItemListImpl$storefront_release", "parseColumnLayout", "columnLayout", "filterMultipleVideoItems", "setUpCopyVideoStateOverForCarousel", "findMatchingOldItem", "newItem", "oldItemsByItemId", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSanitizationHelper {
    public static final int $stable;
    private static final String TAG = "SFSanitizationHelper";
    private static final HashSet<String> specialSFWidgetListV1V2;
    public static final SFSanitizationHelper INSTANCE = new SFSanitizationHelper();
    private static final HashSet<String> specialWidgetSet = new HashSet<String>() { // from class: net.one97.storefront.utils.SFSanitizationHelper$specialWidgetSet$1
        {
            add(ViewHolderFactory.TYPE_CAROUSEL_LOCKED_CARD);
            add(ViewHolderFactory.TYPE_CAROUSEL_SCRATCH_CARD);
            add(ViewHolderFactory.TYPE_P4B_ANNOUNCEMENT);
            add(ViewHolderFactory.TYPE_P4B_HOMETABS);
            add(ViewHolderFactory.TYPE_P4B_QR);
            add(ViewHolderFactory.TYPE_P4B_BANNER);
            add("custom");
            add("smart-icon-bottom-nav");
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return contains((String) obj);
            }
            return false;
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return remove((String) obj);
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ int size() {
            return getSize();
        }

        public /* bridge */ boolean contains(String str) {
            return super.contains((Object) str);
        }

        public /* bridge */ boolean remove(String str) {
            return super.remove((Object) str);
        }
    };

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(SFWidgetFactory.TYPE_INTERSTETIAL);
        hashSet.add("floating-nav");
        hashSet.add(SFWidgetFactory.TYPE_PAGE_SCROLL_INDICATOR);
        specialSFWidgetListV1V2 = hashSet;
        $stable = 8;
    }

    private SFSanitizationHelper() {
    }

    private final boolean applyFullyInlineAdsConfigIfNeeded(View view, JSONObject config, List<? extends Item> items) {
        if (!isFullyInlineAdsMagniteView$storefront_release(config, items)) {
            return false;
        }
        view.setmExternalConfig(null);
        return true;
    }

    private final boolean canStringBeConvertedToFloat(String value) {
        try {
            int length = value.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) value.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            Float.valueOf(value.subSequence(i10, length + 1).toString()).getClass();
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private final boolean checkCacheAndNetworkResponseEquality(SanitizedResponseModel previousResponse, HomeResponse response) {
        String langId = previousResponse.getLangId();
        if (langId != null && langId.length() != 0) {
            String languageId = response != null ? response.getLanguageId() : null;
            if (languageId != null && languageId.length() != 0) {
                String langId2 = previousResponse.getLangId();
                if (langId2 == null || langId2.length() == 0) {
                    return false;
                }
                String languageId2 = response != null ? response.getLanguageId() : null;
                if (languageId2 == null || languageId2.length() == 0) {
                    return false;
                }
                return previousResponse.getLangId().equals(response != null ? response.getLanguageId() : null);
            }
        }
        return true;
    }

    private final boolean checkItemsImpl(List<? extends Item> items) {
        Iterator<? extends Item> it2 = items.iterator();
        while (it2.hasNext()) {
            if (StringsKt.equals(SFConstants.RECCO_TYPE, it2.next().getItemType(), true)) {
                return true;
            }
        }
        RecoUtils recoUtils = new RecoUtils();
        Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
        return !RecoUtils.getFilteredItemList$default(recoUtils, (ArrayList) items, false, 2, null).isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void copyDestinationFieldImpl$default(SFSanitizationHelper sFSanitizationHelper, List list, boolean z10, HashMap map, SanitizedResponseModel sanitizedResponseModel, HomeResponse homeResponse, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        sFSanitizationHelper.copyDestinationFieldImpl(list, z10, (i10 & 4) != 0 ? null : map, (i10 & 8) != 0 ? null : sanitizedResponseModel, (i10 & 16) != 0 ? null : homeResponse);
    }

    private final void copyOverItems(List<Item> itemList, Function1<? super List<Item>, Unit> setItemFunction, Function0<Unit> sanitizeItemMethod) {
        Iterator<T> it2 = itemList.iterator();
        while (it2.hasNext()) {
            ((Item) it2.next()).setGaAdded(true);
        }
        setItemFunction.invoke(itemList);
        sanitizeItemMethod.invoke();
    }

    private final void filterMultipleVideoItems(View view) {
        List<Item> items = view.getItems();
        if (items == null || items.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (Item item : items) {
            if (!StringUtils.isEmpty(item.getVideoUrl()) && !StringUtils.isEmpty(item.getmImageUrl())) {
                if (z10) {
                    item.getmName();
                    Intrinsics.checkNotNull(item);
                    arrayList.add(item);
                } else {
                    item.getmName();
                    z10 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        items.removeAll(arrayList);
        arrayList.size();
    }

    private final Item findMatchingOldItem(Item newItem, Map<Long, ? extends Item> oldItemsByItemId) {
        Item item;
        Long l10 = newItem.getmItemId();
        if (l10 == null) {
            return null;
        }
        long jLongValue = l10.longValue();
        if (jLongValue <= 0 || (item = oldItemsByItemId.get(Long.valueOf(jLongValue))) == null) {
            return null;
        }
        return item;
    }

    private final List<?> getDestinationData(View view, Map<?, ?> config) {
        Object orDefault = config.getOrDefault(SFConstants.DESTINATION_FIELD, "");
        String str = orDefault instanceof String ? (String) orDefault : null;
        if (str == null || str.length() == 0) {
            return CollectionsKt.emptyList();
        }
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1528679002) {
                if (iHashCode != 100526016) {
                    if (iHashCode == 112204398 && str.equals(SFAsyncDataSourceManager.DESTINATION_VIEWS)) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList<View> subViews = view.getSubViews();
                        if (subViews != null) {
                            Iterator<T> it2 = subViews.iterator();
                            while (it2.hasNext()) {
                                arrayList.addAll(((View) it2.next()).getItems());
                            }
                        }
                        return arrayList;
                    }
                } else if (str.equals("items")) {
                    List<Item> items = view.getItems();
                    Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                    return items;
                }
            } else if (str.equals(SFAsyncDataSourceManager.DESTINATION_VIEW_ITEMS)) {
                List<Item> list = view.getmViewItems();
                Intrinsics.checkNotNullExpressionValue(list, "getmViewItems(...)");
                return list;
            }
        }
        return CollectionsKt.emptyList();
    }

    private final String getStorefrontUiTypeFrom(HomeResponse data) {
        if (!StringsKt.equals("v1", data.getStorefrontUiType(), true) && !StringsKt.equals("v2", data.getStorefrontUiType(), true)) {
            return SFUtils.INSTANCE.getDefaultStorefrontUiType();
        }
        String storefrontUiType = data.getStorefrontUiType();
        Intrinsics.checkNotNull(storefrontUiType);
        return storefrontUiType;
    }

    private final boolean isSFWidgetSupportedForUiType(View view) {
        view.getType();
        if (specialSFWidgetListV1V2.contains(view.getType())) {
            Properties properties = view.getProperties();
            String storefrontUiType = properties != null ? properties.getStorefrontUiType() : null;
            if (storefrontUiType != null && storefrontUiType.length() != 0) {
                String storefrontUiType2 = view.getStorefrontUiType();
                Properties properties2 = view.getProperties();
                StringsKt.equals(storefrontUiType2, properties2 != null ? properties2.getStorefrontUiType() : null, true);
                String storefrontUiType3 = view.getStorefrontUiType();
                Properties properties3 = view.getProperties();
                return StringsKt.equals(storefrontUiType3, properties3 != null ? properties3.getStorefrontUiType() : null, true);
            }
        }
        return true;
    }

    private final boolean isSFWidgetType(String type) {
        if (type == null) {
            type = "";
        }
        return ViewHolderFactory.parseViewType(type) != -1;
    }

    public static /* synthetic */ boolean isValidWidgetImpl$default(SFSanitizationHelper sFSanitizationHelper, List list, HashMap map, SanitizedResponseModel sanitizedResponseModel, HomeResponse homeResponse, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return sFSanitizationHelper.isValidWidgetImpl(list, map, sanitizedResponseModel, homeResponse, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sanitize$lambda$36$lambda$34$lambda$9(View view, boolean z10) {
        String str;
        SFUtils sFUtils = SFUtils.INSTANCE;
        String type = view.getType();
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        HashMap<String, Object> customEventMapForPDSPopup$default = SFUtils.getCustomEventMapForPDSPopup$default(sFUtils, type, (Item) CollectionsKt.getOrNull(items, 0), SFConstants.INTERSTITIAL_RECEIVED, null, 8, null);
        if (customEventMapForPDSPopup$default != null) {
            customEventMapForPDSPopup$default.put("vertical_name", view.getVerticalName());
            customEventMapForPDSPopup$default.put("screenName", view.getGaKey());
            if (SFWidgetFactory.isOverrideInterstitialWidget(view)) {
                str = SFConstants.PDS_POPUP_OVERRIDE;
            } else {
                str = SFWidgetFactory.isOverruleInterstitialWidget(view) ? SFConstants.PDS_POPUP_OVERRULE : SFConstants.PDS_POPUP_NORMAL;
            }
            customEventMapForPDSPopup$default.put("event_label3", str);
            customEventMapForPDSPopup$default.put("event_label4", z10 ? "CacheResponse" : "NetworkResponse");
        }
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (communicationListener != null) {
            communicationListener.sendCustomEventWithMap("custom_event", customEventMapForPDSPopup$default, SFArtifact.getInstance().getContext());
        }
    }

    private final void setUpCopyVideoStateOverForCarousel(View newView, HashMap<Long, View> map) {
        List<Item> items;
        Long l10;
        View view = map.get(newView.getId());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (view != null && (items = view.getItems()) != null) {
            for (Item item : items) {
                if (!StringUtils.isEmpty(item.getVideoUrl()) && (l10 = item.getmItemId()) != null) {
                    long jLongValue = l10.longValue();
                    if (jLongValue > 0) {
                        linkedHashMap.put(Long.valueOf(jLongValue), item);
                    }
                }
            }
        }
        List<Item> items2 = newView.getItems();
        if (items2 != null) {
            for (Item item2 : items2) {
                if (!StringUtils.isEmpty(item2.getVideoUrl())) {
                    SFSanitizationHelper sFSanitizationHelper = INSTANCE;
                    Intrinsics.checkNotNull(item2);
                    Item itemFindMatchingOldItem = sFSanitizationHelper.findMatchingOldItem(item2, linkedHashMap);
                    if (itemFindMatchingOldItem != null) {
                        item2.getStateMap().putAll(itemFindMatchingOldItem.getStateMap());
                    } else {
                        HashMap<Object, Object> stateMap = item2.getStateMap();
                        Pair pair = TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.AUDIO_MUTE, Boolean.TRUE);
                        SFConstants.VIDEO_STATE_KEYS video_state_keys = SFConstants.VIDEO_STATE_KEYS.PAUSE;
                        Boolean bool = Boolean.FALSE;
                        stateMap.putAll(MapsKt.hashMapOf(pair, TuplesKt.to(video_state_keys, bool), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.VH_ATTACHED_TO_WINDOW, bool), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.ENDED, bool), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.PLAY_COUNT, 0), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.START_TIME, 0L), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS, 0L), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT, bool)));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupCopyOverImpl$lambda$46$lambda$45$lambda$44(View view, Ref.BooleanRef booleanRef) {
        view.setItemData(booleanRef.element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d9  */
    public final void copyDestinationFieldImpl(List<View> views, boolean isSubView, HashMap<Long, View> previousResponseSubViewMap, SanitizedResponseModel previousResponse, HomeResponse response) {
        ArrayList arrayList;
        List<Item> list;
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            INSTANCE.getFilteredItemListImpl$storefront_release(view);
            if (view.getExternalConfig() instanceof Map) {
                Object externalConfig = view.getExternalConfig();
                Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                Map map = (Map) externalConfig;
                JSONObject jSONObject = new JSONObject(map);
                String strOptString = jSONObject.optString(SFConstants.DESTINATION_FIELD, "");
                if (SFAsyncDataSourceManager.DESTINATION_VIEW_ITEMS.equals(strOptString)) {
                    view.getStateMap().putAll(MapsKt.hashMapOf(TuplesKt.to(SFConstants.ORIGINAL_DESTINATION_ITEMS, view.getmViewItems()), TuplesKt.to(SFConstants.SHOW_SHIMMER, Boolean.TRUE)));
                } else if ("items".equals(strOptString)) {
                    List<Item> items = view.getItems();
                    if (!StringsKt.equals(SFConstants.PROGRAMMATIC_ADS, jSONObject.optString("method"), true) || (list = items) == null || list.isEmpty()) {
                        if (view.getItems() != null) {
                            List<Item> items2 = view.getItems();
                            Intrinsics.checkNotNull(items2);
                            arrayList = new ArrayList(items2);
                        } else {
                            arrayList = null;
                        }
                        view.getStateMap().putAll(MapsKt.hashMapOf(TuplesKt.to(SFConstants.ORIGINAL_DESTINATION_ITEMS, arrayList), TuplesKt.to(SFConstants.SHOW_SHIMMER, Boolean.valueOf(!StringsKt.equals(SFConstants.PROGRAMMATIC_ADS, jSONObject.optString("method"), true)))));
                    } else {
                        List<Item> list2 = items;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator<T> it2 = list2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((Item) it2.next()).getFetchProgrammatic()) {
                                        if (view.getItems() != null) {
                                            List<Item> items3 = view.getItems();
                                            Intrinsics.checkNotNull(items3);
                                            arrayList = new ArrayList(items3);
                                        } else {
                                            arrayList = null;
                                        }
                                        view.getStateMap().putAll(MapsKt.hashMapOf(TuplesKt.to(SFConstants.ORIGINAL_DESTINATION_ITEMS, arrayList), TuplesKt.to(SFConstants.SHOW_SHIMMER, Boolean.valueOf(!StringsKt.equals(SFConstants.PROGRAMMATIC_ADS, jSONObject.optString("method"), true)))));
                                    }
                                }
                            }
                        }
                        view.getId();
                    }
                } else if (SFAsyncDataSourceManager.DESTINATION_VIEWS.equals(strOptString)) {
                    view.getStateMap().putAll(MapsKt.hashMapOf(TuplesKt.to(SFConstants.ORIGINAL_DESTINATION_ITEMS, view.getSubViews()), TuplesKt.to(SFConstants.SHOW_SHIMMER, Boolean.TRUE)));
                } else if (SFAsyncDataSourceManager.DESTINATION_CUSTOM_DATA.equals(strOptString)) {
                    view.getStateMap().putAll(MapsKt.hashMapOf(TuplesKt.to(SFConstants.ORIGINAL_DESTINATION_ITEMS, view), TuplesKt.to(SFConstants.SHOW_SHIMMER, Boolean.TRUE)));
                }
                if (isSubView) {
                    view.setRequireExternalItems(true);
                    Object obj = map.get("source_field");
                    if (obj != null && (obj instanceof String) && StringsKt.startsWith$default((String) obj, SFConstants.VIEW, false, 2, (Object) null)) {
                        SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
                        view.setPageMeta((SFJsonObject) SFGsonUtils.getPojo$default(sFGsonUtils, sFGsonUtils.toJson(view, true), SFJsonObject.class, false, 4, null));
                    }
                    SFSanitizationHelper sFSanitizationHelper = INSTANCE;
                    Object externalConfig2 = view.getExternalConfig();
                    Intrinsics.checkNotNullExpressionValue(externalConfig2, "getExternalConfig(...)");
                    sFSanitizationHelper.setupCopyOverImpl(view, externalConfig2, previousResponseSubViewMap, previousResponse, response);
                }
            }
        }
    }

    public final void getFilteredItemListImpl$storefront_release(View view) {
        Properties properties;
        String[] filterItems;
        if (view == null || (properties = view.getProperties()) == null || (filterItems = properties.getFilterItems()) == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        CollectionsKt.addAll(hashSet, filterItems);
        if (hashSet.isEmpty() || view.getItems() == null) {
            return;
        }
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        for (int lastIndex = CollectionsKt.getLastIndex(items); -1 < lastIndex; lastIndex--) {
            if (hashSet.contains(view.getItems().get(lastIndex).getmId())) {
                view.getItems().remove(lastIndex);
            }
        }
    }

    public final boolean initialAudioMuteFromViewProperties$storefront_release(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getPropertiesMap().getBooleanWithDefValue(SFConstants.AUDIO_MUTE, true);
    }

    public final boolean isFullyInlineAdsMagniteView$storefront_release(JSONObject config, List<? extends Item> items) {
        List<? extends Item> list;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!StringsKt.equals(SFConstants.PROGRAMMATIC_ADS, config.optString("method"), true) || (list = items) == null || list.isEmpty()) {
            return false;
        }
        List<? extends Item> list2 = items;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((Item) it2.next()).getFetchProgrammatic()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean isValidSmartStatus2xnImpl(View view) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        SFJsonObject propertiesMap = view.getPropertiesMap();
        Object obj = propertiesMap != null ? propertiesMap.get(SFConstants.COLUMN_LAYOUT) : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null && str.length() != 0) {
            try {
                List<Integer> columnLayout = parseColumnLayout(str);
                if (2 != columnLayout.size()) {
                    return false;
                }
                Iterator<Integer> it2 = columnLayout.iterator();
                while (it2.hasNext()) {
                    int iIntValue = it2.next().intValue();
                    if (iIntValue < 1 || iIntValue > 3) {
                        return false;
                    }
                }
                Map<String, Integer> viewtype_map = SmartCard2XNV3VH.INSTANCE.getVIEWTYPE_MAP();
                List<Item> items = view.getItems();
                if (items != null) {
                    listEmptyList = new ArrayList();
                    for (Object obj2 : items) {
                        if (viewtype_map.containsKey(((Item) obj2).getItemType())) {
                            listEmptyList.add(obj2);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty()) {
                    return false;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<Integer> it3 = columnLayout.iterator();
                int i10 = 0;
                while (it3.hasNext()) {
                    int iCoerceAtMost = RangesKt.coerceAtMost(it3.next().intValue() + i10, listEmptyList.size());
                    List<Item> listSubList = i10 < listEmptyList.size() ? listEmptyList.subList(i10, iCoerceAtMost) : CollectionsKt.emptyList();
                    ArrayList arrayList2 = new ArrayList();
                    int iIntValue2 = 0;
                    for (Item item : listSubList) {
                        Integer num = viewtype_map.get(item.getItemType());
                        iIntValue2 += num != null ? num.intValue() : 0;
                        if (iIntValue2 > 3) {
                            item.getItemType();
                            break;
                        }
                        Intrinsics.checkNotNull(item);
                        arrayList2.add(item);
                        item.getItemType();
                    }
                    arrayList.add(arrayList2);
                    arrayList.size();
                    arrayList2.size();
                    i10 = iCoerceAtMost;
                }
                HashMap<Object, Object> stateMap = view.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                stateMap.put(SFConstants.COLUMN_ARRAY, arrayList);
                arrayList.size();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean isValidWidgetImpl(List<View> views, HashMap<Long, View> previousResponseMap, SanitizedResponseModel previousResponse, HomeResponse response, boolean isCacheResponse) {
        List<Item> items;
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(previousResponseMap, "previousResponseMap");
        Intrinsics.checkNotNullParameter(response, "response");
        for (View view : views) {
            if (view.getType() != null && specialWidgetSet.contains(view.getType()) && view.getExternalConfig() == null) {
                return true;
            }
            if (view.getExternalConfig() instanceof Map) {
                Object externalConfig = view.getExternalConfig();
                Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                Map map = (Map) externalConfig;
                JSONObject jSONObject = new JSONObject(map);
                String strOptString = jSONObject.optString(SFConstants.DESTINATION_FIELD, "");
                if (view.getType() != null && StringsKt.equals(ViewHolderFactory.JOURNEY_WIDGET, view.getType(), true)) {
                    try {
                        Object obj = view.getStateMap().get(SFConstants.ORIGINAL_DESTINATION_ITEMS);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Collection<net.one97.storefront.modal.sfcommon.Item>");
                        if (an89d.W7Cnq5.eszJ2B0a((Collection) obj) || isCacheResponse) {
                            view.setItems(new ArrayList());
                            return false;
                        }
                        view.setItems(new ArrayList());
                        SFSanitizationHelper sFSanitizationHelper = INSTANCE;
                        Object externalConfig2 = view.getExternalConfig();
                        Intrinsics.checkNotNullExpressionValue(externalConfig2, "getExternalConfig(...)");
                        sFSanitizationHelper.setupCopyOverImpl(view, externalConfig2, previousResponseMap, previousResponse, response);
                        view.setRequireExternalItems(true);
                        return true;
                    } catch (Exception e10) {
                        LogUtils.e(TAG, "Error in setupCopyOverImpl for external items", e10);
                        return false;
                    }
                }
                if (view.getType() != null && !StringsKt.equals(SFAsyncDataSourceManager.SF_CACHE_MANAGER, (String) map.get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE), true)) {
                    SFSanitizationHelper sFSanitizationHelper2 = INSTANCE;
                    if (sFSanitizationHelper2.applyFullyInlineAdsConfigIfNeeded(view, jSONObject, view.getItems())) {
                        return false;
                    }
                    Object externalConfig3 = view.getExternalConfig();
                    Intrinsics.checkNotNullExpressionValue(externalConfig3, "getExternalConfig(...)");
                    sFSanitizationHelper2.setupCopyOverImpl(view, externalConfig3, previousResponseMap, previousResponse, response);
                }
                if (!StringsKt.equals(SFAsyncDataSourceManager.SF_CACHE_MANAGER, (String) map.get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE), true) || !Utils.checkForNonEmptyKey(map, "method") || !Intrinsics.areEqual(SFConstants.SF_REMINDER, map.get("method"))) {
                    if ((StringsKt.equals(SFAsyncDataSourceManager.DESTINATION_VIEW_ITEMS, strOptString, true) && ((items = view.getItems()) == null || items.isEmpty())) || INSTANCE.applyFullyInlineAdsConfigIfNeeded(view, jSONObject, view.getItems())) {
                        return false;
                    }
                    view.setRequireExternalItems(true);
                    return true;
                }
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                Long pageId = response.getPageId();
                if (!companion.isCacheItemAvailable(pageId != null ? pageId.toString() : null) || !Utils.isValidConfigOfSfCacheManager(map) || !RecoUtils.INSTANCE.isConfigSupported$storefront_release(view)) {
                    return false;
                }
                view.setRequireExternalItems(true);
                view.getType();
                return true;
            }
        }
        return false;
    }

    public final boolean isWidgetSupportedForUiType$storefront_release(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zEquals = true;
        if (StringsKt.equals(view.getType(), "floating-nav", true)) {
            SFJsonObject propertiesMap = view.getPropertiesMap();
            if (StringsKt.equals("v4", propertiesMap != null ? propertiesMap.getString(SFConstants.NAV_BAR_TYPE) : null, true)) {
                return true;
            }
        }
        view.getId();
        view.getType();
        view.getStorefrontUiType();
        Properties properties = view.getProperties();
        if (properties != null) {
            properties.getStorefrontUiType();
        }
        Properties properties2 = view.getProperties();
        String storefrontUiType = properties2 != null ? properties2.getStorefrontUiType() : null;
        if (storefrontUiType != null && storefrontUiType.length() != 0) {
            String storefrontUiType2 = view.getStorefrontUiType();
            Properties properties3 = view.getProperties();
            zEquals = StringsKt.equals(storefrontUiType2, properties3 != null ? properties3.getStorefrontUiType() : null, true);
        }
        view.getId();
        view.getType();
        return zEquals;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02df  */
    /* JADX WARN: Code duplicated, block: B:291:0x06e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:294:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:296:0x06fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:297:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:299:0x0707  */
    /* JADX WARN: Code duplicated, block: B:574:0x0cfd  */
    /* JADX WARN: Code duplicated, block: B:593:0x0d4a A[EDGE_INSN: B:593:0x0d4a->B:594:0x0d4b BREAK  A[LOOP:19: B:583:0x0d23->B:923:?]] */
    /* JADX WARN: Code duplicated, block: B:703:0x0f7e  */
    /* JADX WARN: Code duplicated, block: B:715:0x0fbb  */
    /* JADX WARN: Code duplicated, block: B:767:0x10cc  */
    /* JADX WARN: Code duplicated, block: B:769:0x10e0  */
    /* JADX WARN: Code duplicated, block: B:771:0x10ea  */
    /* JADX WARN: Code duplicated, block: B:777:0x1103  */
    /* JADX WARN: Code duplicated, block: B:781:0x110a  */
    /* JADX WARN: Code duplicated, block: B:799:0x1157  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final SanitizedResponseModel sanitize(HomeResponse response, boolean isCacheResponse, String verticalName, int clientType, IGAEnableListener gaEnableListener, SFUtils.BannerOrientation orientation, RecentsManager recentManager, RecoUtils recoUtils, SanitizedResponseModel previousResponse, boolean isRefresh, VRequestModel vRequestModel) {
        String storefrontUiTypeFrom;
        List<Page> list;
        String str;
        String str2;
        long j10;
        ArrayList arrayList;
        int i10;
        String str3;
        SmartArrayList smartArrayList;
        IWidgetProvider iWidgetProvider;
        int i11;
        int i12;
        int i13;
        int i14;
        ArrayList<Item> arrayList2;
        int i15;
        SFJsonObject propertiesMap;
        int i16;
        View view;
        ArrayList arrayList3;
        List<View> list2;
        final boolean z10;
        int i17;
        boolean zIsValidWidgetImpl;
        HashMap map;
        String str4;
        long j11;
        SmartArrayList smartArrayList2;
        String str5;
        View view2;
        List<View> views;
        List<View> views2;
        View view3;
        HashMap map2;
        String str6;
        long j12;
        SmartArrayList smartArrayList3;
        String str7;
        String str8;
        boolean z11;
        List<Object> renderList;
        ArrayList<View> subViews;
        Long id2;
        List<Item> list3;
        View view4;
        boolean z12;
        List<Item> list4;
        int i18;
        int i19;
        boolean z13;
        Iterator<View> it2;
        int i20;
        List<Object> renderList2;
        ArrayList<View> subViews2;
        Long id3;
        Context context;
        AppRatingUtils appRatingUtils;
        Map<String, ? extends Object> map3;
        String str9;
        boolean z14;
        boolean z15;
        Pair<ArrayList<Item>, Boolean> pair;
        List<Item> items;
        String type;
        String string;
        List<View> views3;
        View view5;
        ArrayList<View> subViews3;
        List<View> views4;
        View view6;
        List<Item> items2;
        List<View> views5;
        List<Object> renderList3;
        User user;
        final HomeResponse response2 = response;
        RecentsManager recentManager2 = recentManager;
        RecoUtils recoUtils2 = recoUtils;
        Intrinsics.checkNotNullParameter(response2, "response");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(recentManager2, "recentManager");
        Intrinsics.checkNotNullParameter(recoUtils2, "recoUtils");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("sanitization-" + response2.getPageId());
        LogUtils.d(TAG, "sanitization-" + response2.getPageId());
        SmartArrayList smartArrayList4 = new SmartArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SmartArrayList smartArrayList5 = new SmartArrayList();
        ArrayList arrayList4 = new ArrayList();
        List<Page> page = response2.getPage();
        if (vRequestModel == null || vRequestModel.getFlavourBypassAllowed() || vRequestModel == null || (storefrontUiTypeFrom = vRequestModel.getForcedStoreFrontUiType()) == null) {
            storefrontUiTypeFrom = getStorefrontUiTypeFrom(response);
        }
        LogUtils.e("flicker", "start vRequestModel?.forcedStoreFrontUiType -> " + (vRequestModel != null ? vRequestModel.getForcedStoreFrontUiType() : null) + " || getStorefrontUiType(data) -> " + getStorefrontUiTypeFrom(response));
        if (vRequestModel != null && !vRequestModel.getFlavourBypassAllowed() && previousResponse != null && previousResponse.getDataSource() != HomeUtils.INSTANCE.getDATA_SOURCE_NETWORK()) {
            storefrontUiTypeFrom = previousResponse.getDataParsingUIType();
            LogUtils.e("HomeRevamp2023", "SFUtils -> getSanitizedResponse -> previousResponse.dataSource -> " + previousResponse.getDataSource());
        }
        String str10 = storefrontUiTypeFrom;
        LogUtils.e("flicker", "final storefrontUiType -> " + ((Object) str10));
        UserContext context2 = response2.getContext();
        String userId = (context2 == null || (user = context2.getUser()) == null) ? null : user.getUserId();
        HashMap map4 = new HashMap();
        if (previousResponse == null || (renderList3 = previousResponse.getRenderList()) == null) {
            list = page;
        } else {
            for (Object obj : renderList3) {
                List<Page> list5 = page;
                if (obj instanceof View) {
                    View view7 = (View) obj;
                    if (view7.getId() != null) {
                        map4.put(view7.getId(), obj);
                    }
                }
                page = list5;
            }
            list = page;
            Unit unit = Unit.INSTANCE;
        }
        String str11 = "getItems(...)";
        if (list != null) {
            for (Page page2 : list) {
                List<View> views6 = page2 != null ? page2.getViews() : null;
                if (views6 != null) {
                    SFSanitizationHelper sFSanitizationHelper = INSTANCE;
                    sFSanitizationHelper.validateConfig$storefront_release(views6);
                    list2 = views6;
                    copyDestinationFieldImpl$default(sFSanitizationHelper, list2, false, null, null, null, 30, null);
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    list2 = views6;
                }
                if (list2 != null) {
                    z10 = isCacheResponse;
                    i17 = 0;
                    zIsValidWidgetImpl = INSTANCE.isValidWidgetImpl(list2, map4, previousResponse, response2, z10);
                } else {
                    z10 = isCacheResponse;
                    i17 = 0;
                    zIsValidWidgetImpl = false;
                }
                int size = (page2 == null || (views5 = page2.getViews()) == null) ? i17 : views5.size();
                int size2 = (page2 == null || (views4 = page2.getViews()) == null || (view6 = (View) CollectionsKt.getOrNull(views4, i17)) == null || (items2 = view6.getItems()) == null) ? -1 : items2.size();
                boolean z16 = zIsValidWidgetImpl;
                int size3 = (page2 == null || (views3 = page2.getViews()) == null || (view5 = (View) CollectionsKt.getOrNull(views3, i17)) == null || (subViews3 = view5.getSubViews()) == null) ? -1 : subViews3.size();
                if (size <= 0 || list2 == null || (!z16 && size2 <= 0 && !isRefresh && size3 <= 0)) {
                    map = map4;
                    str4 = str10;
                    j11 = jCurrentTimeMillis;
                    smartArrayList2 = smartArrayList5;
                    str5 = str11;
                    if (ViewHolderFactory.isReminderFamilyType((page2 == null || (views2 = page2.getViews()) == null || (view3 = (View) CollectionsKt.getOrNull(views2, 0)) == null) ? null : view3.getType())) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            SFInterface sFInterface = SFInterface.INSTANCE;
                            sFInterface.log("Reminder widget found for user but 0 sf items and 0 local items");
                            if (page2 == null || (views = page2.getViews()) == null) {
                                view2 = null;
                            } else {
                                try {
                                    view2 = (View) CollectionsKt.getOrNull(views, 0);
                                } catch (Throwable th2) {
                                    th = th2;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m429constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            Intrinsics.checkNotNull(view2);
                            smartArrayList4.addTagsForView(view2);
                            sFInterface.log(" refresh tag master list = " + smartArrayList4.getRefreshTags());
                            Result.m429constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } else {
                    SFDateUtils.Companion companion3 = SFDateUtils.INSTANCE;
                    response2.setSanitizeTime(companion3.localFormat(companion3.getTimeFromEddMMMyyyyHHmmsszDateFormat()));
                    List<View> views7 = page2.getViews();
                    Intrinsics.checkNotNullExpressionValue(views7, "getViews(...)");
                    for (final View view8 : views7) {
                        view8.setPageExp(response2.getPageExp());
                        view8.generateProperties();
                        if (str10 != null) {
                            view8.setStorefrontUiType(str10);
                            Unit unit3 = Unit.INSTANCE;
                        }
                        SFSanitizationHelper sFSanitizationHelper2 = INSTANCE;
                        Intrinsics.checkNotNull(view8);
                        if (sFSanitizationHelper2.isWidgetSupportedForUiType$storefront_release(view8)) {
                            view8.setPageMeta(response2.getMetaData());
                            SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
                            map2 = map4;
                            str6 = str10;
                            view8.setUserContext((SFJsonObject) sFGsonUtils.getMGson().fromJson(sFGsonUtils.getMGson().toJson(response2.getContext()), SFJsonObject.class));
                            if (view8.getExternalConfig() instanceof Map) {
                                Object externalConfig = view8.getExternalConfig();
                                Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                                Object obj2 = ((Map) externalConfig).get("source_field");
                                if (obj2 != null) {
                                    if (obj2 instanceof String) {
                                        j12 = jCurrentTimeMillis;
                                        if (StringsKt.startsWith$default((String) obj2, SFConstants.VIEW, false, 2, (Object) null)) {
                                            view8.setPageMeta((SFJsonObject) SFGsonUtils.getPojo$default(sFGsonUtils, sFGsonUtils.toJson(view8, true), SFJsonObject.class, false, 4, null));
                                        }
                                    } else {
                                        j12 = jCurrentTimeMillis;
                                    }
                                    Unit unit4 = Unit.INSTANCE;
                                } else {
                                    j12 = jCurrentTimeMillis;
                                }
                            } else {
                                j12 = jCurrentTimeMillis;
                            }
                            Long pageId = response2.getPageId();
                            String str12 = (pageId == null || (string = pageId.toString()) == null) ? "" : string;
                            UserContext context3 = response2.getContext();
                            view8.setPageParams(str12, context3 != null ? context3.getMrequestid() : null, response2.getServerTime(), response2.getSanitizeTime(), response2.getVerticalName(), response2.getFunnelSource(), vRequestModel != null ? vRequestModel.getMetaDetails() : null);
                            view8.setIsCacheResponse(z10);
                            Layout layout = response2.getLayout();
                            view8.setPageBgColor(layout != null ? layout.getPageBgColor() : null);
                            if (view8.getmMetaLayout() != null) {
                                if (vRequestModel == null) {
                                    view8.getmMetaLayout().pageBgColor = null;
                                } else if (vRequestModel.getIsVerticalUsingSFBgColor()) {
                                    MetaLayout metaLayout = view8.getmMetaLayout();
                                    Layout layout2 = response2.getLayout();
                                    metaLayout.pageBgColor = layout2 != null ? layout2.getPageBgColor() : null;
                                } else {
                                    view8.getmMetaLayout().pageBgColor = vRequestModel.getVerticalScreenDefaultBgColor();
                                }
                                Unit unit5 = Unit.INSTANCE;
                            }
                            view8.setmSegmentationSource(response2.getSegmentationSource());
                            if (!SFWidgetFactory.isSFWidget(view8)) {
                                if (!NonUIDataWidgetFactory.INSTANCE.isNonUIDataWidget(view8) || an89d.W7Cnq5.eszJ2B0a(view8.getItems()) || z10) {
                                    smartArrayList3 = smartArrayList5;
                                    if (Intrinsics.areEqual(view8.getType(), ViewHolderFactory.LAYOUT_RECENTS)) {
                                        List<Item> filteredRecents = recentManager2.getFilteredRecents(view8);
                                        if (!filteredRecents.isEmpty()) {
                                            view8.setItems(filteredRecents);
                                            view8.setItemData(z10);
                                            if (StringUtils.isEmpty(view8.getDisplayType())) {
                                                view8.setDisplayType(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID);
                                            }
                                            view8.setType(view8.getDisplayType());
                                            if (SFVerticalDataFormatter.INSTANCE.checkVisibility(view8.getPropertiesMap())) {
                                                smartArrayList4.add(view8);
                                            }
                                        }
                                    } else if (WidgetLayoutType.INSTANCE.getLayoutTypeIndexfromName(view8) == -1 || !SFVerticalDataFormatter.INSTANCE.checkVisibility(view8.getPropertiesMap())) {
                                        str7 = str11;
                                    } else {
                                        view8.setGaKey(response2.getGaKey());
                                        view8.setItemData(z10);
                                        sFSanitizationHelper2.validateConfig$storefront_release(CollectionsKt.listOf(view8));
                                        HashMap map5 = map2;
                                        boolean zIsValidWidgetImpl2 = sFSanitizationHelper2.isValidWidgetImpl(CollectionsKt.mutableListOf(view8), map5, previousResponse, response2, z10);
                                        boolean z17 = z10;
                                        if (Intrinsics.areEqual(view8.getType(), ViewHolderFactory.DYNAMIC_BANNER_WIDGET) || Intrinsics.areEqual(view8.getType(), ViewHolderFactory.ADS_DYNAMIC_BANNER_WIDGET) || Intrinsics.areEqual(view8.getType(), "banner-curtain")) {
                                            str8 = ViewHolderFactory.TYPE_COMBO_TABLE;
                                            str7 = str11;
                                            view8.setOrientation(orientation);
                                            if (Intrinsics.areEqual(view8.getType(), "banner-curtain")) {
                                                if (view8.getmMetaLayout() == null) {
                                                    view8.setMetaLayout(new MetaLayout());
                                                }
                                                if (StringUtils.isEmpty(view8.getmMetaLayout().getAspectRatio())) {
                                                    view8.getmMetaLayout().setAspectRatio("1.0");
                                                } else {
                                                    String aspectRatio = view8.getmMetaLayout().getAspectRatio();
                                                    Intrinsics.checkNotNullExpressionValue(aspectRatio, "getAspectRatio(...)");
                                                    if (sFSanitizationHelper2.canStringBeConvertedToFloat(aspectRatio)) {
                                                        String aspectRatio2 = view8.getmMetaLayout().getAspectRatio();
                                                        Intrinsics.checkNotNullExpressionValue(aspectRatio2, "getAspectRatio(...)");
                                                        if (Float.parseFloat(aspectRatio2) <= 0.0f) {
                                                            view8.getmMetaLayout().setAspectRatio("1.0");
                                                        }
                                                    } else {
                                                        view8.getmMetaLayout().setAspectRatio("1.0");
                                                    }
                                                }
                                                sFSanitizationHelper2.filterMultipleVideoItems(view8);
                                                List<Item> items3 = view8.getItems();
                                                if (items3 == null) {
                                                    z11 = false;
                                                    break;
                                                }
                                                List<Item> list6 = items3;
                                                if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                                    Iterator<T> it3 = list6.iterator();
                                                    while (true) {
                                                        if (!it3.hasNext()) {
                                                            z11 = false;
                                                            break;
                                                        }
                                                        Item item = (Item) it3.next();
                                                        if ((StringUtils.isEmpty(item.getVideoUrl()) || StringUtils.isEmpty(item.getmImageUrl())) ? false : true) {
                                                            z11 = true;
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    z11 = false;
                                                    break;
                                                }
                                                if (z11) {
                                                    INSTANCE.setUpCopyVideoStateOverForCarousel(view8, map5);
                                                }
                                            }
                                            if (view8.getmMetaLayout() != null && !StringUtils.isEmpty(view8.getmMetaLayout().getAspectRatio())) {
                                                SFSanitizationHelper sFSanitizationHelper3 = INSTANCE;
                                                String aspectRatio3 = view8.getmMetaLayout().getAspectRatio();
                                                Intrinsics.checkNotNullExpressionValue(aspectRatio3, "getAspectRatio(...)");
                                                if (sFSanitizationHelper3.canStringBeConvertedToFloat(aspectRatio3)) {
                                                    String aspectRatio4 = view8.getmMetaLayout().getAspectRatio();
                                                    Intrinsics.checkNotNullExpressionValue(aspectRatio4, "getAspectRatio(...)");
                                                    if (Float.parseFloat(aspectRatio4) > 0.0f) {
                                                        smartArrayList4.add(view8);
                                                    }
                                                }
                                            }
                                        } else if (Intrinsics.areEqual(view8.getType(), ViewHolderFactory.TYPE_URGENT_COMMS)) {
                                            ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(recoUtils2, (ArrayList) view8.getItems(), false, 2, null);
                                            if ((filteredItemList$default == null || filteredItemList$default.isEmpty()) && !isRefresh) {
                                                smartArrayList4.addTagsForView(view8);
                                            } else {
                                                smartArrayList4.add(view8);
                                            }
                                            str8 = ViewHolderFactory.TYPE_COMBO_TABLE;
                                            str7 = str11;
                                        } else if (ViewHolderFactory.isReminderFamilyType(view8.getType())) {
                                            boolean z18 = StringsKt.equals(view8.getType(), ViewHolderFactory.TYPE_SCROLL_REMINDER, true) && SFUtils.hasReccoCacheItems(RecoUtils.getFilteredItemList$default(recoUtils2, (ArrayList) view8.getItems(), false, 2, null)) && !SFViewUtils.INSTANCE.shouldIgnoreCacheResponse(view8);
                                            if (z17 && z18) {
                                                smartArrayList4.add(view8);
                                                z15 = zIsValidWidgetImpl2;
                                                str9 = str11;
                                                z14 = true;
                                            } else if (z17) {
                                                Unit unit6 = Unit.INSTANCE;
                                                str9 = str11;
                                                z14 = false;
                                                z15 = false;
                                            } else {
                                                if (view8.getExternalConfig() instanceof Map) {
                                                    Object externalConfig2 = view8.getExternalConfig();
                                                    Intrinsics.checkNotNull(externalConfig2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                                                    map3 = (Map) externalConfig2;
                                                } else {
                                                    map3 = new HashMap<>();
                                                }
                                                ArrayList filteredItemList$default2 = RecoUtils.getFilteredItemList$default(recoUtils2, (ArrayList) view8.getItems(), false, 2, null);
                                                if ((filteredItemList$default2 == null || filteredItemList$default2.isEmpty()) && !view8.isRequireExternalItems()) {
                                                    str9 = str11;
                                                    if (isRefresh) {
                                                        smartArrayList4.add(view8);
                                                    } else {
                                                        z14 = false;
                                                    }
                                                    Unit unit7 = Unit.INSTANCE;
                                                    z15 = zIsValidWidgetImpl2;
                                                } else {
                                                    Pair<ArrayList<Item>, Boolean> pair2 = new Pair<>(new ArrayList(), Boolean.FALSE);
                                                    if (view8.isRequireExternalItems() && RecoUtils.INSTANCE.isLocalReminderConfig(view8)) {
                                                        SFCacheManager sfCacheManager = SFArtifact.getInstance().getSfCacheManager();
                                                        String storefrontId = view8.getStorefrontId();
                                                        Intrinsics.checkNotNullExpressionValue(storefrontId, "getStorefrontId(...)");
                                                        Pair<ArrayList<Item>, Boolean> pairFetchItemsSync = sfCacheManager.fetchItemsSync(storefrontId);
                                                        if (pairFetchItemsSync.getSecond().booleanValue()) {
                                                            view8.setRequireExternalItems(false);
                                                            view8.setExternalState(View.ExternalProcessingState.PROCESSED);
                                                            SFCacheManager sfCacheManager2 = SFArtifact.getInstance().getSfCacheManager();
                                                            List<Item> items4 = view8.getItems();
                                                            str9 = str11;
                                                            Intrinsics.checkNotNullExpressionValue(items4, str9);
                                                            pair = pairFetchItemsSync;
                                                            items = sfCacheManager2.mergeCtAndCacheList(items4, pairFetchItemsSync.getFirst());
                                                        } else {
                                                            pair = pairFetchItemsSync;
                                                            str9 = str11;
                                                            items = view8.getItems();
                                                        }
                                                    } else {
                                                        str9 = str11;
                                                        pair = pair2;
                                                        items = view8.getItems();
                                                    }
                                                    RecoUtils.Companion companion4 = RecoUtils.INSTANCE;
                                                    Intrinsics.checkNotNull(items);
                                                    view8.setItems(companion4.filterItems$storefront_release(items, map3));
                                                    if (pair.getSecond().booleanValue()) {
                                                        view8.setItemData(z17);
                                                    }
                                                    smartArrayList4.add(view8);
                                                }
                                                z14 = true;
                                                Unit unit8 = Unit.INSTANCE;
                                                z15 = zIsValidWidgetImpl2;
                                            }
                                            if (!z14) {
                                                smartArrayList4.addTagsForView(view8);
                                            }
                                            str8 = ViewHolderFactory.TYPE_COMBO_TABLE;
                                            zIsValidWidgetImpl2 = z15;
                                            str7 = str9;
                                        } else {
                                            str7 = str11;
                                            if (Intrinsics.areEqual(view8.getType(), ViewHolderFactory.TYPE_NATIVE_VIDEO_INLINE)) {
                                                List<Item> items5 = view8.getItems();
                                                if (items5 != null && !items5.isEmpty() && !StringUtils.isEmpty(view8.getItems().get(0).getmImageUrl())) {
                                                    if (!StringUtils.isEmpty(view8.getItems().get(0).getVideoUrl())) {
                                                        sFSanitizationHelper2.setUpCopyVideoStateOver$storefront_release(view8, map5);
                                                    }
                                                    smartArrayList4.add(view8);
                                                }
                                            } else if (StringsKt.equals(ViewHolderFactory.TYPE_INLINE_RATING, view8.getType(), true)) {
                                                List<Item> mItems = view8.mItems;
                                                if (mItems != null) {
                                                    Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
                                                    if (!mItems.isEmpty()) {
                                                        context = SFArtifact.getInstance().getContext();
                                                        if (context != null) {
                                                            appRatingUtils = AppRatingUtils.INSTANCE;
                                                            if (appRatingUtils.isInlineRatingRatedCooloffOver(context)) {
                                                                smartArrayList4.add(view8);
                                                            } else {
                                                                if (!isCacheResponse) {
                                                                    appRatingUtils.fireInlineRatingWidgetSuppressedEvent(view8);
                                                                }
                                                                view8.getId();
                                                                Unit unit9 = Unit.INSTANCE;
                                                            }
                                                        } else {
                                                            smartArrayList4.add(view8);
                                                        }
                                                    } else if (isRefresh) {
                                                        context = SFArtifact.getInstance().getContext();
                                                        if (context != null) {
                                                            appRatingUtils = AppRatingUtils.INSTANCE;
                                                            if (appRatingUtils.isInlineRatingRatedCooloffOver(context)) {
                                                                if (!isCacheResponse) {
                                                                    appRatingUtils.fireInlineRatingWidgetSuppressedEvent(view8);
                                                                }
                                                                view8.getId();
                                                                Unit unit10 = Unit.INSTANCE;
                                                            } else {
                                                                smartArrayList4.add(view8);
                                                            }
                                                        } else {
                                                            smartArrayList4.add(view8);
                                                        }
                                                    }
                                                } else if (isRefresh) {
                                                    context = SFArtifact.getInstance().getContext();
                                                    if (context != null) {
                                                        appRatingUtils = AppRatingUtils.INSTANCE;
                                                        if (appRatingUtils.isInlineRatingRatedCooloffOver(context)) {
                                                            if (!isCacheResponse) {
                                                                appRatingUtils.fireInlineRatingWidgetSuppressedEvent(view8);
                                                            }
                                                            view8.getId();
                                                            Unit unit11 = Unit.INSTANCE;
                                                        } else {
                                                            smartArrayList4.add(view8);
                                                        }
                                                    } else {
                                                        smartArrayList4.add(view8);
                                                    }
                                                }
                                            } else if (StringsKt.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL, view8.getType(), true) || StringsKt.equals(ViewHolderFactory.TYPE_COMBO_TABLE, view8.getType(), true)) {
                                                str8 = ViewHolderFactory.TYPE_COMBO_TABLE;
                                                map5 = map5;
                                                view8.setItems(new ArrayList());
                                                ArrayList<View> subViews4 = view8.getSubViews();
                                                if ((subViews4 != null ? subViews4.size() : 0) > 0) {
                                                    ArrayList<View> subViews5 = view8.getSubViews();
                                                    if (subViews5 != null) {
                                                        Iterator it4 = subViews5.iterator();
                                                        int i21 = 0;
                                                        while (it4.hasNext()) {
                                                            Object next = it4.next();
                                                            int i22 = i21 + 1;
                                                            if (i21 < 0) {
                                                                CollectionsKt.throwIndexOverflow();
                                                            }
                                                            View view9 = (View) next;
                                                            List<Item> items6 = view9.getItems();
                                                            if ((items6 != null ? items6.size() : 0) > 0) {
                                                                ComboCarouselVHNew.Companion companion5 = ComboCarouselVHNew.INSTANCE;
                                                                Intrinsics.checkNotNull(view9);
                                                                companion5.modifyItemsForCombo(view9);
                                                                List<Item> items7 = view9.getItems();
                                                                Intrinsics.checkNotNullExpressionValue(items7, str7);
                                                                int i23 = 0;
                                                                for (Object obj3 : items7) {
                                                                    int i24 = i23 + 1;
                                                                    if (i23 < 0) {
                                                                        CollectionsKt.throwIndexOverflow();
                                                                    }
                                                                    Item item2 = (Item) obj3;
                                                                    item2.getStateMap().put(SFConstants.COMBO_SUBVIEW, view9);
                                                                    item2.getStateMap().put(SFConstants.COMBO_SUBVIEW_ITEM_INDEX, Integer.valueOf(i23));
                                                                    item2.getStateMap().put(SFConstants.COMBO_SUBVIEW_INDEX, Integer.valueOf(i21));
                                                                    LogUtils.d("SFUtils", item2.getStateMap().toString());
                                                                    view8.getItems().add(item2);
                                                                    i23 = i24;
                                                                    it4 = it4;
                                                                    i22 = i22;
                                                                }
                                                            }
                                                            it4 = it4;
                                                            i21 = i22;
                                                        }
                                                        Unit unit12 = Unit.INSTANCE;
                                                    }
                                                    if (view8.getItems().size() > 0) {
                                                        smartArrayList4.add(view8);
                                                    }
                                                }
                                            } else if (StringsKt.equals(ViewHolderFactory.TYPE_COMBO_VERTICAL, view8.getType(), true)) {
                                                view8.setItems(Collections.EMPTY_LIST);
                                                ArrayList<View> subViews6 = view8.getSubViews();
                                                if ((subViews6 != null ? subViews6.size() : 0) > 0) {
                                                    smartArrayList4.add(view8);
                                                }
                                                HashMap<Long, View> map6 = new HashMap<>();
                                                if (previousResponse != null && (renderList2 = previousResponse.getRenderList()) != null) {
                                                    for (Object obj4 : renderList2) {
                                                        if (obj4 instanceof View) {
                                                            View view10 = (View) obj4;
                                                            if (view10.getId() != null && (subViews2 = view10.getSubViews()) != null) {
                                                                for (View view11 : subViews2) {
                                                                    if (view11 != null && ViewHolderFactory.TYPE_BUTTON_2X.equals(view11.getType()) && (id3 = view11.getId()) != null) {
                                                                        map6.put(Long.valueOf(id3.longValue()), view11);
                                                                        Unit unit13 = Unit.INSTANCE;
                                                                    }
                                                                }
                                                                Unit unit14 = Unit.INSTANCE;
                                                            }
                                                        }
                                                    }
                                                    Unit unit15 = Unit.INSTANCE;
                                                }
                                                ArrayList<View> subViews7 = view8.getSubViews();
                                                if (subViews7 != null) {
                                                    INSTANCE.copyDestinationFieldImpl(subViews7, true, map6, previousResponse, response);
                                                    Unit unit16 = Unit.INSTANCE;
                                                }
                                                str8 = ViewHolderFactory.TYPE_COMBO_TABLE;
                                                map5 = map5;
                                            } else {
                                                str8 = ViewHolderFactory.TYPE_COMBO_TABLE;
                                                map5 = map5;
                                                if (StringsKt.equals(ViewHolderFactory.TYPE_COMBO_STATIC, view8.getType(), true)) {
                                                    boolean z19 = view8.getPropertiesMap().getBoolean(SFConstants.FALLBACK_ENABLED);
                                                    view8.setItems(Collections.EMPTY_LIST);
                                                    ArrayList<View> subViews8 = view8.getSubViews();
                                                    if ((subViews8 != null ? subViews8.size() : 0) >= 1) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        Iterator<View> it5 = view8.getSubViews().iterator();
                                                        Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                                                        int i25 = 0;
                                                        while (true) {
                                                            if (!it5.hasNext()) {
                                                                z13 = z19;
                                                                break;
                                                            }
                                                            View next2 = it5.next();
                                                            z13 = z19;
                                                            Pair<Integer, Integer> pair3 = StaticComboVH.INSTANCE.getMAP().get(next2.getType());
                                                            int iIntValue = i25 + (pair3 != null ? pair3.getSecond().intValue() : 0);
                                                            if (iIntValue > 100) {
                                                                break;
                                                            }
                                                            if (Intrinsics.areEqual(next2.getType(), ViewHolderFactory.TYPE_COMBO_REMINDER) && z13) {
                                                                List<Item> items8 = next2.getItems();
                                                                Intrinsics.checkNotNullExpressionValue(items8, str7);
                                                                ArrayList arrayList6 = new ArrayList();
                                                                Iterator it6 = items8.iterator();
                                                                while (it6.hasNext()) {
                                                                    Iterator it7 = it6;
                                                                    Object next3 = it7.next();
                                                                    Iterator<View> it8 = it5;
                                                                    int i26 = iIntValue;
                                                                    if (StringsKt.equals(SFConstants.RECCO_TYPE, ((Item) next3).getItemType(), true)) {
                                                                        arrayList6.add(next3);
                                                                    }
                                                                    it6 = it7;
                                                                    it5 = it8;
                                                                    iIntValue = i26;
                                                                }
                                                                it2 = it5;
                                                                i20 = iIntValue;
                                                                if (!arrayList6.isEmpty()) {
                                                                    arrayList5.add(next2);
                                                                }
                                                                Unit unit17 = Unit.INSTANCE;
                                                            } else {
                                                                it2 = it5;
                                                                i20 = iIntValue;
                                                                arrayList5.add(next2);
                                                            }
                                                            z19 = z13;
                                                            it5 = it2;
                                                            i25 = i20;
                                                        }
                                                        if (!arrayList5.isEmpty()) {
                                                            view8.getSubViews().clear();
                                                            view8.getSubViews().addAll(arrayList5);
                                                            if (arrayList5.size() == 1 && z13) {
                                                                View view12 = view8.getSubViews().get(0);
                                                                String string2 = view12.getPropertiesMap().getString(SFConstants.FALLBACK_TYPE);
                                                                if (StringUtils.isEmpty(string2) || !INSTANCE.isSFWidgetType(string2)) {
                                                                    smartArrayList4.add(view8);
                                                                } else {
                                                                    view12.setType(string2);
                                                                    view12.setParentId(null);
                                                                    view12.setItemData(view12.isCacheResponse());
                                                                    Intrinsics.checkNotNull(view12);
                                                                    smartArrayList4.add(view12);
                                                                }
                                                            } else {
                                                                smartArrayList4.add(view8);
                                                            }
                                                        }
                                                    }
                                                } else if (StringsKt.equals(ViewHolderFactory.TYPE_COMBO_STATIC_V2, view8.getType(), true)) {
                                                    view8.setItems(Collections.EMPTY_LIST);
                                                    ArrayList<View> subViews9 = view8.getSubViews();
                                                    if ((subViews9 != null ? subViews9.size() : 0) >= 2) {
                                                        Iterator<T> it9 = view8.getSubViews().iterator();
                                                        int iIntValue2 = 0;
                                                        int i27 = 0;
                                                        while (it9.hasNext()) {
                                                            int i28 = i27 + 1;
                                                            Pair<Integer, Integer> pair4 = StaticComboVHV2.INSTANCE.getMAP().get(((View) it9.next()).getType());
                                                            iIntValue2 += pair4 != null ? pair4.getSecond().intValue() : 0;
                                                            if (iIntValue2 == 100) {
                                                                ListIterator<View> listIterator = view8.getSubViews().listIterator();
                                                                Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
                                                                while (listIterator.hasNext()) {
                                                                    if (listIterator.nextIndex() > i27) {
                                                                        listIterator.remove();
                                                                    }
                                                                    listIterator.next();
                                                                }
                                                                smartArrayList4.add(view8);
                                                                break;
                                                            }
                                                            i27 = i28;
                                                        }
                                                    }
                                                } else if (StringsKt.equals(ViewHolderFactory.TYPE_TOGGLE_BUTTON, view8.getType(), true)) {
                                                    SFArtifact.getInstance().getCommunicationListener().isSFToggleWidgetSupported();
                                                    if (SFArtifact.getInstance().getCommunicationListener().isSFToggleWidgetSupported()) {
                                                        smartArrayList4.add(view8);
                                                    }
                                                } else if (StringsKt.equals(ViewHolderFactory.LAYOUT_SMART_CARD_4XN, view8.getType(), true) && (list4 = view8.mItems) != null && list4.size() > 0) {
                                                    ArrayList arrayList7 = new ArrayList();
                                                    SFJsonObject propertiesMap2 = view8.getPropertiesMap();
                                                    int i29 = 3;
                                                    if (propertiesMap2 != null && propertiesMap2.containsKey(SFConstants.ROW_LAYOUT)) {
                                                        try {
                                                            String string3 = view8.getPropertiesMap().getString(SFConstants.ROW_LAYOUT);
                                                            List listSplit$default = StringsKt.split$default((CharSequence) (string3 == null ? "" : string3), new String[]{","}, false, 0, 6, (Object) null);
                                                            ArrayList arrayList8 = new ArrayList();
                                                            Iterator it10 = listSplit$default.iterator();
                                                            while (it10.hasNext()) {
                                                                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it10.next()).toString());
                                                                if (intOrNull != null) {
                                                                    arrayList8.add(intOrNull);
                                                                }
                                                            }
                                                            ArrayList arrayList9 = new ArrayList();
                                                            for (Object obj5 : arrayList8) {
                                                                if (((Number) obj5).intValue() != 0) {
                                                                    arrayList9.add(obj5);
                                                                }
                                                            }
                                                            ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
                                                            Iterator it11 = arrayList9.iterator();
                                                            while (true) {
                                                                i18 = 4;
                                                                if (!it11.hasNext()) {
                                                                    break;
                                                                }
                                                                arrayList10.add(Integer.valueOf(RangesKt.coerceAtMost(((Number) it11.next()).intValue(), 4)));
                                                            }
                                                            if (!arrayList10.isEmpty()) {
                                                                arrayList10.toString();
                                                                Iterator it12 = arrayList10.iterator();
                                                                while (it12.hasNext()) {
                                                                    int iIntValue3 = ((Number) it12.next()).intValue();
                                                                    if (iIntValue3 == 1) {
                                                                        i19 = 12;
                                                                    } else if (iIntValue3 != 2) {
                                                                        i19 = iIntValue3 != i29 ? i29 : i18;
                                                                    } else {
                                                                        i19 = 6;
                                                                    }
                                                                    int i30 = 0;
                                                                    while (i30 < iIntValue3) {
                                                                        arrayList7.add(Integer.valueOf(i19));
                                                                        i30++;
                                                                        i29 = 3;
                                                                    }
                                                                    i18 = 4;
                                                                }
                                                                arrayList7.toString();
                                                            }
                                                        } catch (Exception e10) {
                                                            e10.getMessage();
                                                        }
                                                    }
                                                    List<Item> mItems2 = view8.mItems;
                                                    Intrinsics.checkNotNullExpressionValue(mItems2, "mItems");
                                                    int i31 = 0;
                                                    for (Object obj6 : mItems2) {
                                                        int i32 = i31 + 1;
                                                        if (i31 < 0) {
                                                            CollectionsKt.throwIndexOverflow();
                                                        }
                                                        Item item3 = (Item) obj6;
                                                        SFUtils sFUtils = SFUtils.INSTANCE;
                                                        Intrinsics.checkNotNull(item3);
                                                        Integer num = (Integer) CollectionsKt.getOrNull(arrayList7, i31);
                                                        sFUtils.setSpanInStateMap(item3, num != null ? num.intValue() : 3);
                                                        Objects.toString(item3);
                                                        i31 = i32;
                                                    }
                                                    smartArrayList4.add(view8);
                                                } else if (StringsKt.equals(ViewHolderFactory.TYPE_SMART_CARD_2XN, view8.getType(), true)) {
                                                    if (sFSanitizationHelper2.isValidSmartStatus2xnImpl(view8)) {
                                                        smartArrayList4.add(view8);
                                                    }
                                                } else if (StringsKt.equals(ViewHolderFactory.TYPE_SMART_GRID_2XN, view8.getType(), true)) {
                                                    if (SmartGrid2XNSanitizer.isValidAndApply(view8)) {
                                                        smartArrayList4.add(view8);
                                                    }
                                                } else if (StringsKt.equals(ViewHolderFactory.TYPE_SMART_CAROUSEL_CARD_2XN, view8.getType(), true)) {
                                                    if (SmartCarouselCard2XNSanitizer.isValidAndApply(view8)) {
                                                        smartArrayList4.add(view8);
                                                    }
                                                } else if (StringsKt.equals(ViewHolderFactory.TYPE_SMART_STATUS_TI, view8.getType(), true)) {
                                                    ArrayList<View> subViews10 = view8.getSubViews();
                                                    if (subViews10 != null && (view4 = (View) CollectionsKt.getOrNull(subViews10, 0)) != null) {
                                                        if (view4.getType().equals(SFSmartStatusTi.TYPE_SUBVIEW_SMART_STATUS_TI)) {
                                                            view4.getType();
                                                            smartArrayList4.add(view8);
                                                            z12 = zIsValidWidgetImpl2;
                                                        } else {
                                                            view4.getType();
                                                            smartArrayList4.add(view4);
                                                            z12 = false;
                                                        }
                                                        zIsValidWidgetImpl2 = z12;
                                                    }
                                                    zIsValidWidgetImpl2 = zIsValidWidgetImpl2;
                                                } else if (isCacheResponse || (list3 = view8.mItems) == null || !list3.isEmpty() || !SFViewUtils.INSTANCE.isSFCacheItemConfig(view8)) {
                                                    List<Item> list7 = view8.mItems;
                                                    if ((list7 != null && list7.size() > 0) || isRefresh) {
                                                        smartArrayList4.add(view8);
                                                    }
                                                } else {
                                                    view8.getType();
                                                    zIsValidWidgetImpl2 = false;
                                                }
                                            }
                                            str8 = ViewHolderFactory.TYPE_COMBO_TABLE;
                                        }
                                        if (StringsKt.equals(str8, view8.getType(), true)) {
                                            HashMap<Long, View> map7 = new HashMap<>();
                                            if (previousResponse != null && (renderList = previousResponse.getRenderList()) != null) {
                                                for (Object obj7 : renderList) {
                                                    if (obj7 instanceof View) {
                                                        View view13 = (View) obj7;
                                                        if (view13.getId() != null && (subViews = view13.getSubViews()) != null) {
                                                            for (View view14 : subViews) {
                                                                if (view14 != null && ViewHolderFactory.TYPE_COMBO_TABLE_LIST_TI.equals(view14.getType()) && (id2 = view14.getId()) != null) {
                                                                    map7.put(Long.valueOf(id2.longValue()), view14);
                                                                    Unit unit18 = Unit.INSTANCE;
                                                                }
                                                            }
                                                            Unit unit19 = Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                                Unit unit20 = Unit.INSTANCE;
                                            }
                                            ArrayList<View> subViews11 = view8.getSubViews();
                                            if (subViews11 != null) {
                                                map2 = map5;
                                                INSTANCE.copyDestinationFieldImpl(subViews11, true, map7, previousResponse, response);
                                                response2 = response;
                                                Unit unit21 = Unit.INSTANCE;
                                            } else {
                                                response2 = response;
                                                map2 = map5;
                                            }
                                        } else {
                                            response2 = response;
                                            map2 = map5;
                                            if (StringsKt.equals(ViewHolderFactory.TYPE_SMART_STATUS_4XN, view8.getType(), true) && view8.getSubViews() != null) {
                                                view8.setSubViews(LevelUpUtils.getFilteredSubViewList(view8.getSubViews()));
                                                Unit unit22 = Unit.INSTANCE;
                                            }
                                        }
                                        if (zIsValidWidgetImpl2) {
                                            smartArrayList4.add(view8);
                                        }
                                    }
                                    z10 = isCacheResponse;
                                    recentManager2 = recentManager;
                                    recoUtils2 = recoUtils;
                                    str11 = str7;
                                    smartArrayList5 = smartArrayList3;
                                    map4 = map2;
                                    str10 = str6;
                                    jCurrentTimeMillis = j12;
                                } else {
                                    view8.getTitle();
                                    view8.getId();
                                    view8.getType();
                                    List<Item> items9 = view8.getItems();
                                    view8.getItems().size();
                                    Objects.toString(items9);
                                    if (SFVerticalDataFormatter.INSTANCE.checkVisibility(view8.getPropertiesMap())) {
                                        smartArrayList3 = smartArrayList5;
                                        smartArrayList3.add(view8);
                                    }
                                }
                                str7 = str11;
                                z10 = isCacheResponse;
                                recentManager2 = recentManager;
                                recoUtils2 = recoUtils;
                                str11 = str7;
                                smartArrayList5 = smartArrayList3;
                                map4 = map2;
                                str10 = str6;
                                jCurrentTimeMillis = j12;
                            } else if (!SFVerticalDataFormatter.INSTANCE.checkVisibility(view8.getPropertiesMap())) {
                                view8.getId();
                                view8.getType();
                                view8.getId();
                                view8.getType();
                            } else if (!SFWidgetFactory.isApiOnlyWidget(view8.getType()) || !z10 || SFWidgetFactory.isOverruleInterstitialWidget(view8) || SFWidgetFactory.isOverrideInterstitialWidget(view8)) {
                                IWidgetProvider widgetProvider = SFWidgetFactory.getWidgetProvider(view8);
                                if (widgetProvider != null && widgetProvider.isValid() && !linkedHashMap.containsKey(Integer.valueOf(widgetProvider.getWidgetType())) && sFSanitizationHelper2.isSFWidgetSupportedForUiType(view8)) {
                                    view8.setGaKey(response2.getGaKey());
                                    view8.setItemData(z10);
                                    linkedHashMap.put(Integer.valueOf(widgetProvider.getWidgetType()), widgetProvider);
                                    if (!isRefresh && (type = view8.getType()) != null && type.length() != 0 && SFWidgetFactory.isSFPopupWidget(view8.getType())) {
                                        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.VaiTyLF
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                SFSanitizationHelper.sanitize$lambda$36$lambda$34$lambda$9(view8, z10);
                                            }
                                        });
                                    }
                                } else if (linkedHashMap.containsKey(widgetProvider != null ? Integer.valueOf(widgetProvider.getWidgetType()) : null) && !isRefresh) {
                                    Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.utils.ROakya
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            SFSanitizationHelper.sanitize$lambda$36$lambda$34$lambda$12(view8, response2, z10);
                                        }
                                    });
                                }
                            }
                        } else {
                            map2 = map4;
                            str6 = str10;
                            j12 = jCurrentTimeMillis;
                        }
                        smartArrayList3 = smartArrayList5;
                        str7 = str11;
                        z10 = isCacheResponse;
                        recentManager2 = recentManager;
                        recoUtils2 = recoUtils;
                        str11 = str7;
                        smartArrayList5 = smartArrayList3;
                        map4 = map2;
                        str10 = str6;
                        jCurrentTimeMillis = j12;
                    }
                    map = map4;
                    str4 = str10;
                    j11 = jCurrentTimeMillis;
                    smartArrayList2 = smartArrayList5;
                    str5 = str11;
                }
                recentManager2 = recentManager;
                recoUtils2 = recoUtils;
                str11 = str5;
                smartArrayList5 = smartArrayList2;
                userId = userId;
                arrayList4 = arrayList4;
                map4 = map;
                str10 = str4;
                jCurrentTimeMillis = j11;
            }
            str = str10;
            str2 = userId;
            j10 = jCurrentTimeMillis;
            arrayList = arrayList4;
            i10 = 0;
            str3 = str11;
            smartArrayList = smartArrayList5;
            Unit unit23 = Unit.INSTANCE;
        } else {
            str = str10;
            str2 = userId;
            j10 = jCurrentTimeMillis;
            arrayList = arrayList4;
            i10 = 0;
            str3 = "getItems(...)";
            smartArrayList = smartArrayList5;
        }
        response2.setSfParseTime(System.currentTimeMillis() - j10);
        int i33 = i10;
        int i34 = i33;
        String str13 = null;
        for (Object obj8 : smartArrayList4) {
            int i35 = i34 + 1;
            if (i34 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view15 = (View) obj8;
            if (view15.getTooltipMap() != null) {
                ArrayList<Item> arrayList11 = view15.getTooltipMap().get("highlight");
                if (!(arrayList11 == null || arrayList11.isEmpty())) {
                    str13 = "highlight";
                }
            }
            if (Intrinsics.areEqual(view15.getStateMap().get(SFConstants.IS_AUTO_TOOLTIP_PRESENT), Boolean.TRUE)) {
                i33 = 1;
            } else if (view15.getTooltipMap() != null) {
                ArrayList<Item> arrayList12 = view15.getTooltipMap().get("auto");
                if (!(arrayList12 == null || arrayList12.isEmpty())) {
                    i33 = 1;
                }
            }
            if (view15.getTooltipMap() == null) {
                i16 = i34;
                view = view15;
                arrayList3 = arrayList;
            } else {
                ArrayList<Item> arrayList13 = view15.getTooltipMap().get("walkthrough");
                if (arrayList13 == null || arrayList13.isEmpty()) {
                    i16 = i34;
                    view = view15;
                    arrayList3 = arrayList;
                } else {
                    int i36 = i34;
                    TooltipViewAddressModel tooltipViewAddressModel = new TooltipViewAddressModel(i36, view15, null, 4, null);
                    i16 = i36;
                    view = view15;
                    arrayList3 = arrayList;
                    arrayList3.add(tooltipViewAddressModel);
                }
            }
            Object obj9 = view.getStateMap().get(SFConstants.VIEW_WALKTHROUGH_INDEX_LIST);
            List list8 = obj9 instanceof List ? (List) obj9 : null;
            List list9 = list8;
            if (!(list9 == null || list9.isEmpty())) {
                Iterator it13 = list8.iterator();
                while (it13.hasNext()) {
                    arrayList3.add(new TooltipViewAddressModel(i16, view, (TooltipItemAddressModel) it13.next()));
                }
                view.getTitle();
                Objects.toString(view.getStateMap().get(SFConstants.VIEW_WALKTHROUGH_INDEX_LIST));
            }
            arrayList = arrayList3;
            i34 = i35;
        }
        ArrayList arrayList14 = arrayList;
        IWidgetProvider iWidgetProvider2 = (IWidgetProvider) linkedHashMap.get(104);
        Objects.toString(iWidgetProvider2);
        boolean z20 = iWidgetProvider2 instanceof BaseWidgetProvider;
        if (z20) {
            BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider2;
            iWidgetProvider = iWidgetProvider2;
            i11 = i33;
            i12 = 1;
            if (baseWidgetProvider.getView().getItems().size() == 1 && (propertiesMap = baseWidgetProvider.getView().getPropertiesMap()) != null) {
                propertiesMap.remove((Object) SFConstants.NAV_BAR_TYPE);
            }
        } else {
            iWidgetProvider = iWidgetProvider2;
            i11 = i33;
            i12 = 1;
        }
        if (z20) {
            BaseWidgetProvider baseWidgetProvider2 = (BaseWidgetProvider) iWidgetProvider;
            List<Item> items10 = baseWidgetProvider2.getView().getItems();
            Intrinsics.checkNotNullExpressionValue(items10, str3);
            if (items10.isEmpty()) {
                i13 = i11;
            } else {
                if (baseWidgetProvider2.getView().getTooltipMap() != null) {
                    ArrayList<Item> arrayList15 = baseWidgetProvider2.getView().getTooltipMap().get("walkthrough");
                    if (((arrayList15 == null || arrayList15.isEmpty()) ? i12 : 0) == 0) {
                        arrayList14.add(new TooltipViewAddressModel(104, baseWidgetProvider2.getView(), null, 4, null));
                    }
                }
                if (baseWidgetProvider2.getView().getTooltipMap() != null) {
                    ArrayList<Item> arrayList16 = baseWidgetProvider2.getView().getTooltipMap().get("highlight");
                    if (((arrayList16 == null || arrayList16.isEmpty()) ? i12 : 0) == 0) {
                        i14 = i11;
                        str13 = "highlight";
                    } else if (Intrinsics.areEqual(baseWidgetProvider2.getView().getStateMap().get(SFConstants.IS_AUTO_TOOLTIP_PRESENT), Boolean.TRUE)) {
                        i14 = i12;
                    } else {
                        if (baseWidgetProvider2.getView().getTooltipMap() != null) {
                            arrayList2 = baseWidgetProvider2.getView().getTooltipMap().get("auto");
                            if (arrayList2 != null) {
                                i15 = i12;
                            } else {
                                i15 = i12;
                            }
                            if (i15 == 0) {
                                i14 = i12;
                            }
                        }
                        i14 = i11;
                    }
                } else if (Intrinsics.areEqual(baseWidgetProvider2.getView().getStateMap().get(SFConstants.IS_AUTO_TOOLTIP_PRESENT), Boolean.TRUE)) {
                    i14 = i12;
                } else {
                    if (baseWidgetProvider2.getView().getTooltipMap() != null) {
                        arrayList2 = baseWidgetProvider2.getView().getTooltipMap().get("auto");
                        if (arrayList2 != null || arrayList2.isEmpty()) {
                            i15 = i12;
                        } else {
                            i15 = 0;
                        }
                        if (i15 == 0) {
                            i14 = i12;
                        }
                    }
                    i14 = i11;
                }
                Object obj10 = baseWidgetProvider2.getView().getStateMap().get(SFConstants.VIEW_WALKTHROUGH_INDEX_LIST);
                List list10 = obj10 instanceof List ? (List) obj10 : null;
                Objects.toString(list10);
                List list11 = list10;
                if (((list11 == null || list11.isEmpty()) ? i12 : 0) == 0) {
                    Iterator it14 = list10.iterator();
                    while (it14.hasNext()) {
                        arrayList14.add(new TooltipViewAddressModel(104, baseWidgetProvider2.getView(), (TooltipItemAddressModel) it14.next()));
                    }
                }
                arrayList14.toString();
                i13 = i14;
            }
        } else {
            i13 = i11;
        }
        arrayList14.toString();
        String str14 = arrayList14.isEmpty() ? (Intrinsics.areEqual(str13, "highlight") || i13 == 0) ? str13 : "auto" : "walkthrough";
        Layout layout3 = response2.getLayout();
        Integer numValueOf = layout3 != null ? Integer.valueOf(layout3.separatorHeight) : null;
        Layout layout4 = response2.getLayout();
        PageDataModel pageDataModel = new PageDataModel(numValueOf, layout4 != null ? layout4.separatorColor : null);
        Trace.endSection();
        UserContext context4 = response2.getContext();
        String mrequestid = context4 != null ? context4.getMrequestid() : null;
        String gaKey = response2.getGaKey();
        String verticalName2 = response2.getVerticalName();
        Object imageUrl = response2.getImageUrl();
        String string4 = imageUrl != null ? imageUrl.toString() : null;
        Layout layout5 = response2.getLayout();
        return new SanitizedResponseModel(smartArrayList4, linkedHashMap, smartArrayList, mrequestid, gaKey, verticalName2, clientType, gaEnableListener, string4, layout5 != null ? layout5.getPageBgColor() : null, str2, response2.getDataSource(), getStorefrontUiTypeFrom(response), str, response.getPageId(), response.getLangId(), isCacheResponse, arrayList14, pageDataModel, str14);
    }

    public final void setUpCopyVideoStateOver$storefront_release(View newView, HashMap<Long, View> map) {
        Intrinsics.checkNotNullParameter(newView, "newView");
        Intrinsics.checkNotNullParameter(map, "map");
        View view = map.get(newView.getId());
        if (view != null) {
            newView.getItems().get(0).getStateMap().putAll(view.getItems().get(0).getStateMap());
            return;
        }
        HashMap<Object, Object> stateMap = newView.getItems().get(0).getStateMap();
        Pair pair = TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.AUDIO_MUTE, Boolean.valueOf(initialAudioMuteFromViewProperties$storefront_release(newView)));
        SFConstants.VIDEO_STATE_KEYS video_state_keys = SFConstants.VIDEO_STATE_KEYS.PAUSE;
        Boolean bool = Boolean.FALSE;
        stateMap.putAll(MapsKt.hashMapOf(pair, TuplesKt.to(video_state_keys, bool), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.VH_ATTACHED_TO_WINDOW, bool), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.ENDED, bool), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.PLAY_COUNT, 0), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.START_TIME, 0L), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.VIDEO_CURRENT_POS, 0L), TuplesKt.to(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT, bool)));
    }

    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    public final void setupCopyOverImpl(final View newView, Object config, HashMap<Long, View> map, SanitizedResponseModel previousResponse, HomeResponse response) {
        String userId;
        String userId2;
        String userId3;
        String userId4;
        UserContext context;
        User user;
        UserContext context2;
        User user2;
        UserContext context3;
        User user3;
        Intrinsics.checkNotNullParameter(newView, "newView");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof Map) {
            Map map2 = (Map) config;
            JSONObject jSONObject = new JSONObject(map2);
            String strOptString = jSONObject.optString(SFConstants.DESTINATION_FIELD, "");
            View view = map != null ? map.get(newView.getId()) : null;
            if ((previousResponse != null ? previousResponse.getUserId() : null) != null) {
                if (previousResponse != null) {
                    userId = previousResponse.getUserId();
                } else {
                    userId = null;
                }
                if (userId == null) {
                    return;
                }
                if (response != null || (context2 = response.getContext()) == null || (user2 = context2.getUser()) == null) {
                    userId2 = null;
                } else {
                    userId2 = user2.getUserId();
                }
                if (userId2 == null) {
                    return;
                }
                userId3 = previousResponse.getUserId();
                if (response != null || (context = response.getContext()) == null || (user = context.getUser()) == null) {
                    userId4 = null;
                } else {
                    userId4 = user.getUserId();
                }
                if (StringsKt.equals(userId3, userId4, true) || map2.isEmpty()) {
                    return;
                }
                if ((view != null ? view.getExternalConfig() : null) == null || !checkCacheAndNetworkResponseEquality(previousResponse, response)) {
                    return;
                }
            } else if (((response == null || (context3 = response.getContext()) == null || (user3 = context3.getUser()) == null) ? null : user3.getUserId()) != null) {
                if (previousResponse != null) {
                    userId = previousResponse.getUserId();
                } else {
                    userId = null;
                }
                if (userId == null) {
                    if (response != null) {
                        userId2 = null;
                    } else {
                        userId2 = null;
                    }
                    if (userId2 == null) {
                        userId3 = previousResponse.getUserId();
                        if (response != null) {
                            userId4 = null;
                        } else {
                            userId4 = null;
                        }
                        if (StringsKt.equals(userId3, userId4, true)) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (view != null) {
                newView.getStateMap().put(SFConstants.SHOW_SHIMMER, view.getStateMap().get(SFConstants.SHOW_SHIMMER));
                if (view.getStateMap().containsKey(SFConstants.VERTICAL_CUSTOM_STATE)) {
                    newView.getStateMap().put(SFConstants.VERTICAL_CUSTOM_STATE, view.getStateMap().get(SFConstants.VERTICAL_CUSTOM_STATE));
                }
                List<Item> items = view.getItems();
                Function1<? super List<Item>, Unit> sFSanitizationHelper$setupCopyOverImpl$1$funcSetItems$1 = new SFSanitizationHelper$setupCopyOverImpl$1$funcSetItems$1(newView);
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("destination_field2");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            if (Intrinsics.areEqual(jSONArrayOptJSONArray.getString(i10), SFAsyncDataSourceManager.DESTINATION_HEADER)) {
                                if (newView.getHeader() == null) {
                                    newView.setHeader(new Header());
                                }
                                newView.setHeader(view.getHeader());
                            }
                        }
                    }
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                }
                if (StringsKt.equals(SFAsyncDataSourceManager.DESTINATION_VIEWS, strOptString, true)) {
                    newView.setSubViews(view.getSubViews());
                    return;
                }
                if (StringsKt.equals(SFAsyncDataSourceManager.DESTINATION_CUSTOM_DATA, strOptString, true)) {
                    Set<Object> setKeySet = view.getStateMap().keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    for (Object obj : setKeySet) {
                        if (!Intrinsics.areEqual(SFConstants.ORIGINAL_DESTINATION_ITEMS, obj)) {
                            HashMap<Object, Object> stateMap = newView.getStateMap();
                            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                            stateMap.put(obj, view.getStateMap().get(obj));
                        }
                    }
                    items = view.getmViewItems();
                    sFSanitizationHelper$setupCopyOverImpl$1$funcSetItems$1 = new SFSanitizationHelper$setupCopyOverImpl$1$2(newView);
                }
                if (StringsKt.equals(SFAsyncDataSourceManager.DESTINATION_VIEW_ITEMS, strOptString, true)) {
                    items = view.getmViewItems();
                    sFSanitizationHelper$setupCopyOverImpl$1$funcSetItems$1 = new SFSanitizationHelper$setupCopyOverImpl$1$3(newView);
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = view.isCacheResponse();
                if (SFViewUtils.INSTANCE.isSFCacheItemConfig(newView)) {
                    HashMap<Object, Object> stateMap2 = newView.getStateMap();
                    Boolean bool = Boolean.TRUE;
                    stateMap2.put(SFConstants.SKIP_SUBVIEW_VALIDATION, bool);
                    Object obj2 = view.getStateMap().get(SFConstants.ORIGINAL_DESTINATION_ITEMS);
                    Collection collection = obj2 instanceof Collection ? (Collection) obj2 : null;
                    items = collection instanceof List ? (List) collection : null;
                    HashMap<Object, Object> stateMap3 = view.getStateMap();
                    Intrinsics.checkNotNullExpressionValue(stateMap3, "getStateMap(...)");
                    if (stateMap3.containsKey(SFConstants.CACHE_PROGRESS_ITEMS)) {
                        HashMap<Object, Object> stateMap4 = newView.getStateMap();
                        Boolean bool2 = Boolean.FALSE;
                        Object orDefault = stateMap4.getOrDefault(SFConstants.IS_CACHE_PROGRESS_ITEMS_COPIED, bool2);
                        if (Intrinsics.areEqual(orDefault instanceof Boolean ? (Boolean) orDefault : null, bool2)) {
                            Object obj3 = view.getStateMap().get(SFConstants.CACHE_PROGRESS_ITEMS);
                            Collection<? extends Item> collection2 = obj3 instanceof Collection ? (Collection) obj3 : null;
                            if (collection2 != null) {
                                items.addAll(0, collection2);
                                newView.getStateMap().put(SFConstants.IS_CACHE_PROGRESS_ITEMS_COPIED, bool);
                            }
                        }
                    }
                    booleanRef.element = false;
                }
                if (items != null) {
                    INSTANCE.copyOverItems(items, sFSanitizationHelper$setupCopyOverImpl$1$funcSetItems$1, new Function0() { // from class: net.one97.storefront.utils.CPitRVD
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SFSanitizationHelper.setupCopyOverImpl$lambda$46$lambda$45$lambda$44(newView, booleanRef);
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x019b, code lost:
    
        if (r0.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN) == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01dd, code lost:
    
        if (r0.equals(net.one97.storefront.utils.ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN) == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01e8, code lost:
    
        if (r0.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN_V2) == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0249, code lost:
    
        if (r0.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_CAROUSEL_4) == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x024d, code lost:
    
        r0 = r13.getItems();
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0251, code lost:
    
        if (r0 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0253, code lost:
    
        r1 = r0.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0257, code lost:
    
        if (r1 > 0) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0259, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0262, code lost:
    
        if ("smart-icon-scroll-ticker".equals(r13.getType()) == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x026c, code lost:
    
        if ("v1".equals(r12.getStorefrontUiType()) != false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0276, code lost:
    
        if (net.one97.storefront.utils.ViewHolderFactory.SMART_ICON_TICKER.equals(r13.getType()) == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0280, code lost:
    
        if ("v1".equals(r12.getStorefrontUiType()) != false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x028e, code lost:
    
        if (net.one97.storefront.utils.ViewHolderFactory.getViewTypeMap().containsKey(r13.getType()) == false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0290, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0291, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02d2, code lost:
    
        if (r0.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN) == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x02d5, code lost:
    
        r0 = r13.getItems();
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x02d9, code lost:
    
        if (r0 == null) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x02db, code lost:
    
        r1 = r0.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x02df, code lost:
    
        if (r1 > 0) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x02e1, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x02ec, code lost:
    
        if (net.one97.storefront.utils.SFConstants.HEADER_4XN.equals(r13.getType()) == false) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x02f9, code lost:
    
        if ("v2".equals(r12.getStorefrontUiType()) != false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0303, code lost:
    
        if ("smart-icon-scroll-ticker".equals(r13.getType()) == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x030d, code lost:
    
        if ("v1".equals(r12.getStorefrontUiType()) != false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0317, code lost:
    
        if (net.one97.storefront.utils.ViewHolderFactory.SMART_ICON_TICKER.equals(r13.getType()) == false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0321, code lost:
    
        if ("v1".equals(r12.getStorefrontUiType()) != false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x032f, code lost:
    
        if (net.one97.storefront.utils.ViewHolderFactory.getViewTypeMap().containsKey(r13.getType()) == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0331, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0332, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00da, code lost:
    
        if (r0.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_SMART_ICON_GRID) == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0175, code lost:
    
        if (r0.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_CAROUSEL_TICKER) == false) goto L222;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean validSubViewImpl(net.one97.storefront.modal.sfcommon.View r12, net.one97.storefront.modal.sfcommon.View r13) {
        /*
            Method dump skipped, instruction units count: 908
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.utils.SFSanitizationHelper.validSubViewImpl(net.one97.storefront.modal.sfcommon.View, net.one97.storefront.modal.sfcommon.View):boolean");
    }

    public final void validateConfig$storefront_release(List<? extends View> viewList) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        for (View view : viewList) {
            Object externalConfig = view.getExternalConfig();
            Map<?, ?> map = externalConfig instanceof Map ? (Map) externalConfig : null;
            if (map == null || !SFUtils.INSTANCE.parseObject(map.getOrDefault("df_segment", Boolean.FALSE))) {
                RecoUtils.Companion companion = RecoUtils.INSTANCE;
                if (!companion.isConfigSupported$storefront_release(view) && companion.isLocalReminderConfig(view)) {
                    view.resetmExternalConfig();
                }
            } else {
                LogUtils.d("SFUtils", "Segmentation support requested for " + view.getType() + " " + view.getId());
                if (INSTANCE.getDestinationData(view, map).isEmpty()) {
                    LogUtils.d("SFUtils", "resetting config for " + view.getType() + " " + view.getId() + " due to segmentation support");
                    view.resetmExternalConfig();
                }
            }
        }
    }

    private final List<Integer> parseColumnLayout(String columnLayout) {
        List listSplit$default = StringsKt.split$default((CharSequence) columnLayout, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (String str : arrayList2) {
            Integer intOrNull = StringsKt.toIntOrNull(str);
            if (intOrNull == null) {
                throw new IllegalArgumentException(gVZkz.IfCpZMTqtWCq + str);
            }
            arrayList3.add(intOrNull);
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sanitize$lambda$36$lambda$34$lambda$12(View view, HomeResponse homeResponse, boolean z10) {
        String str;
        String string;
        SFUtils sFUtils = SFUtils.INSTANCE;
        String type = view.getType();
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        HashMap<String, Object> customEventMapForPDSPopup = sFUtils.getCustomEventMapForPDSPopup(type, (Item) CollectionsKt.getOrNull(items, 0), SFConstants.INTERSTITIAL_DROPPED, "duplicate_widget_type");
        if (customEventMapForPDSPopup != null) {
            customEventMapForPDSPopup.put("vertical_name", view.getVerticalName());
            customEventMapForPDSPopup.put("screenName", homeResponse.getGaKey());
            Object id2 = view.getId();
            if (id2 == null) {
                id2 = "";
            }
            customEventMapForPDSPopup.put("view_id", id2);
            List<Item> items2 = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
            Item item = (Item) CollectionsKt.getOrNull(items2, 0);
            String ctCampaignId = item != null ? item.getCtCampaignId() : null;
            if (ctCampaignId == null || ctCampaignId.length() == 0) {
                Long id3 = view.getId();
                List<Item> items3 = view.getItems();
                Intrinsics.checkNotNullExpressionValue(items3, "getItems(...)");
                Item item2 = (Item) CollectionsKt.getOrNull(items3, 0);
                customEventMapForPDSPopup.put("event_label", id3 + "_" + (item2 != null ? item2.getmId() : null));
            } else {
                List<Item> items4 = view.getItems();
                Intrinsics.checkNotNullExpressionValue(items4, "getItems(...)");
                Item item3 = (Item) CollectionsKt.getOrNull(items4, 0);
                customEventMapForPDSPopup.put("event_label", item3 != null ? item3.getCtCampaignId() : null);
            }
            String storefrontId = view.getStorefrontId();
            if (storefrontId != null && (string = storefrontId.toString()) != null) {
                customEventMapForPDSPopup.put(GAUtil.STOREFRONT_ID, string);
            }
            customEventMapForPDSPopup.put("event_label4", z10 ? "CacheResponse" : "NetworkResponse");
            if (SFWidgetFactory.isOverrideInterstitialWidget(view)) {
                str = SFConstants.PDS_POPUP_OVERRIDE;
            } else {
                str = SFWidgetFactory.isOverruleInterstitialWidget(view) ? SFConstants.PDS_POPUP_OVERRULE : SFConstants.PDS_POPUP_NORMAL;
            }
            customEventMapForPDSPopup.put("event_label3", str);
        }
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (communicationListener != null) {
            communicationListener.sendCustomEventWithMap(lqJkkIVotwJU.PcPhpuoX, customEventMapForPDSPopup, SFArtifact.getInstance().getContext());
        }
    }
}
