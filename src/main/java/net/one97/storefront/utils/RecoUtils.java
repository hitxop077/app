package net.one97.storefront.utils;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.customviews.RecoBottomSheetFragment;
import net.one97.storefront.modal.reco.RecoDismissModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ISFReminderHelper;
import net.one97.storefront.view.viewholder.SFReminderCapable;
import net.one97.storefront.view.viewholder.SFReminderHelper;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007J.\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007J@\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J8\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0006J&\u0010\u001a\u001a\u00020\u000e2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\u0012\u001a\u00020\u0013J.\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/utils/RecoUtils;", "", "<init>", "()V", "getFilteredItemList", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "recoList", "isDismissItemsRequired", "", "getReminderItemTypeList", "list", "openDismissalBottomSheet", "", "context", "Landroid/content/Context;", "items", "position", "", "callback", "Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "dismissReco", TooltipItemAddressModel.TYPE_ITEM, "addItemForCurrentSession", "getItemForCurrentSession", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoUtils {
    public static final int $stable = 0;
    private static final Map<String, Set<String>> reminderDataTypeSupportedMap;
    private static final Set<String> reminderItemSubviewTypes;
    private static final Set<String> reminderItemViewTypes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HashSet<String> sessionSet = new HashSet<>();
    private static final Set<String> reminderFamilyTypes = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, ViewHolderFactory.TYPE_SCROLL_REMINDER});
    private static final Set<String> reminderConfigWidgets = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, ViewHolderFactory.TYPE_SCROLL_REMINDER, "smart-icon-scroll-ticker"});

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006J\u0017\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J7\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0000¢\u0006\u0002\b\u001cJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b\u001fJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0002\b!J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0002\b#J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0007J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0002\b&J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J6\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u00062\b\u0010,\u001a\u0004\u0018\u00010\u00062\u0006\u0010-\u001a\u00020\u00192\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0006J<\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u001900j\b\u0012\u0004\u0012\u00020\u0019`12\u001a\u00102\u001a\u0016\u0012\u0004\u0012\u00020\u0019\u0018\u000100j\n\u0012\u0004\u0012\u00020\u0019\u0018\u0001`12\b\b\u0002\u00103\u001a\u00020\u0010J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0007J\u001a\u00108\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u00192\u0006\u00109\u001a\u00020\u0006H\u0007R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lnet/one97/storefront/utils/RecoUtils$Companion;", "", "<init>", "()V", "sessionSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "reminderFamilyTypes", "", "reminderConfigWidgets", "reminderDataTypeSupportedMap", "", "reminderItemViewTypes", "reminderItemSubviewTypes", "isReminderFamily", "", "type", "isConfigSupported", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "isConfigSupported$storefront_release", "isConfigSupportedExternal", "filterItems", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "list1", "secondaryConfig", "filterItems$storefront_release", "isItemDataTypeAllowed", "dataType", "isItemDataTypeAllowed$storefront_release", "getPossibleReminderItemWidgets", "getPossibleReminderItemWidgets$storefront_release", "getPossibleReminderItemSubviewWidgets", "getPossibleReminderItemSubviewWidgets$storefront_release", "isReminderWidget", "reminderWidgetView", "reminderWidgetView$storefront_release", "isLocalReminderConfig", "fireCustomActionEvent", "", "action", "label", "value", TooltipItemAddressModel.TYPE_ITEM, "apiUrl", "getFilterItemListInternal", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "recoList", "isDismissItemsRequired", "getReminderHelper", "Lnet/one97/storefront/view/viewholder/ISFReminderHelper;", "reminderVH", "Lnet/one97/storefront/view/viewholder/SFReminderCapable;", "createReminderRemoveEventMetaData", "hashCodeValue", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void fireCustomActionEvent$default(Companion companion, String str, String str2, String str3, Item item, String str4, int i10, Object obj) {
            if ((i10 & 16) != 0) {
                str4 = null;
            }
            companion.fireCustomActionEvent(str, str2, str3, item, str4);
        }

        public static /* synthetic */ ArrayList getFilterItemListInternal$default(Companion companion, ArrayList arrayList, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return companion.getFilterItemListInternal(arrayList, z10);
        }

        @JvmStatic
        public final String createReminderRemoveEventMetaData(Item item, String hashCodeValue) {
            String string;
            SFJsonObject customProperties;
            Intrinsics.checkNotNullParameter(hashCodeValue, "hashCodeValue");
            if (item == null || (customProperties = item.getCustomProperties()) == null || (string = customProperties.getString(SFConstants.SF_DISMISS_REFRESH_TAG)) == null) {
                string = "";
            }
            SFJsonObject sFJsonObject = new SFJsonObject();
            sFJsonObject.put(SFConstants.SF_VH_HASH_CODE, hashCodeValue);
            if (string.length() > 0) {
                sFJsonObject.put(SFConstants.SF_DISMISS_REFRESH_TAG, string);
            }
            return sFJsonObject.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final List<Item> filterItems$storefront_release(List<? extends Item> list1, Map<String, ? extends Object> secondaryConfig) {
            Map mapEmptyMap;
            boolean zContainsKey;
            List listSplit$default;
            Intrinsics.checkNotNullParameter(list1, "list1");
            Intrinsics.checkNotNullParameter(secondaryConfig, "secondaryConfig");
            Object obj = secondaryConfig.get(SFConstants.EX_TYPE);
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            } else {
                List list = listSplit$default;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String lowerCase = StringsKt.trim((CharSequence) it2.next()).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    arrayList.add(lowerCase);
                }
                mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
                for (Object obj2 : arrayList) {
                    mapEmptyMap.put(obj2, Boolean.TRUE);
                }
            }
            if (mapEmptyMap.isEmpty()) {
                return list1;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list1) {
                String dataType = ((Item) obj3).getDataType();
                if (dataType != null) {
                    String lowerCase2 = dataType.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    zContainsKey = mapEmptyMap.containsKey(lowerCase2);
                } else {
                    zContainsKey = false;
                }
                if (!zContainsKey) {
                    arrayList2.add(obj3);
                }
            }
            return arrayList2;
        }

        public final void fireCustomActionEvent(String action, String label, String value, Item item, String apiUrl) {
            String dataType;
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(item, "item");
            String parentType = item.getParentType();
            if (parentType != null && parentType.length() != 0 && (dataType = item.getDataType()) != null && dataType.length() != 0) {
                String parentType2 = item.getParentType();
                Intrinsics.checkNotNullExpressionValue(parentType2, "getParentType(...)");
                String dataType2 = isReminderFamily(parentType2) ? item.getDataType() : null;
                GaHandler.getInstance().sendRecoPulseEvent(item.getVerticalName(), item.getScreenName(), value, label, action, item.getParentType(), item.getParentId(), item.getItemType(), item.getmId(), item.getmTitle(), item.getCtVariantId(), item.getmGaCategory(), item.getStorefrontUiType(), dataType2, apiUrl);
            }
            GaHandler.getInstance().sendRecoPulseEvent(item.getVerticalName(), item.getScreenName(), value, label, action, item.getParentType(), item.getParentId(), item.getItemType(), item.getmId(), item.getmTitle(), item.getCtVariantId(), item.getmGaCategory(), item.getStorefrontUiType(), dataType2, apiUrl);
        }

        public final ArrayList<Item> getFilterItemListInternal(ArrayList<Item> recoList, boolean isDismissItemsRequired) {
            ArrayList<Item> arrayList = new ArrayList<>();
            ArrayList<Item> arrayList2 = new ArrayList<>();
            HashMap map = new HashMap();
            Iterator<RecoDismissModel> it2 = ValidateViewResponse.getRecoList().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                RecoDismissModel next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                RecoDismissModel recoDismissModel = next;
                map.put(recoDismissModel.getId(), Long.valueOf(recoDismissModel.getTime()));
            }
            if (recoList != null) {
                try {
                    if (!recoList.isEmpty()) {
                        Iterator<Item> it3 = recoList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                        while (it3.hasNext()) {
                            Item next2 = it3.next();
                            if ((next2 != null ? (Long) map.get(RecoUtilsKt.uniqueId(next2)) : null) == null) {
                                arrayList.add(next2);
                            } else if (isDismissItemsRequired) {
                                arrayList2.add(next2);
                            }
                        }
                    }
                } catch (ConcurrentModificationException e10) {
                    LogUtils.printStackTrace(e10);
                    if (isDismissItemsRequired) {
                        return new ArrayList<>();
                    }
                    return recoList == null ? new ArrayList<>() : recoList;
                }
            }
            return isDismissItemsRequired ? arrayList2 : arrayList;
        }

        public final Set<String> getPossibleReminderItemSubviewWidgets$storefront_release() {
            return RecoUtils.reminderItemSubviewTypes;
        }

        public final Set<String> getPossibleReminderItemWidgets$storefront_release() {
            return RecoUtils.reminderItemViewTypes;
        }

        @JvmStatic
        public final ISFReminderHelper getReminderHelper(SFReminderCapable reminderVH) {
            Intrinsics.checkNotNullParameter(reminderVH, "reminderVH");
            return new SFReminderHelper(reminderVH);
        }

        public final boolean isConfigSupported$storefront_release(View view) {
            return CollectionsKt.contains(RecoUtils.reminderConfigWidgets, view != null ? view.getType() : null);
        }

        public final boolean isConfigSupportedExternal(View view) {
            return isConfigSupported$storefront_release(view);
        }

        public final boolean isItemDataTypeAllowed$storefront_release(String type, String dataType) {
            boolean zContains;
            String lowerCase;
            Intrinsics.checkNotNullParameter(type, "type");
            if (RecoUtils.reminderDataTypeSupportedMap.containsKey(type)) {
                Set set = (Set) RecoUtils.reminderDataTypeSupportedMap.get(type);
                if (set != null) {
                    if (dataType != null) {
                        lowerCase = dataType.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    zContains = set.contains(lowerCase);
                } else {
                    zContains = false;
                }
                if (zContains) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isLocalReminderConfig(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (!SFViewUtils.INSTANCE.isSFCacheManagerConfig(view)) {
                return false;
            }
            Object externalConfig = view.getExternalConfig();
            Intrinsics.checkNotNull(externalConfig, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            return StringsKt.equals(SFConstants.SF_REMINDER, (String) ((Map) externalConfig).get("method"), true);
        }

        public final boolean isReminderFamily(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return RecoUtils.reminderConfigWidgets.contains(type);
        }

        @JvmStatic
        public final boolean isReminderWidget(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return reminderWidgetView$storefront_release().contains(type);
        }

        public final Set<String> reminderWidgetView$storefront_release() {
            return RecoUtils.reminderFamilyTypes;
        }

        private Companion() {
        }
    }

    static {
        Locale locale = Locale.ROOT;
        String lowerCase = SFConstants.COLLECT.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = SFConstants.PAYMENT.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        Pair pair = TuplesKt.to(ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, SetsKt.setOf((Object[]) new String[]{lowerCase, lowerCase2, null, ""}));
        String lowerCase3 = SFConstants.COLLECT.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        String lowerCase4 = SFConstants.PAYMENT.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        Pair pair2 = TuplesKt.to(ViewHolderFactory.TYPE_SCROLL_REMINDER, SetsKt.setOf((Object[]) new String[]{lowerCase3, lowerCase4, null, "", SFConstants.P2P_REMINDER}));
        String lowerCase5 = SFConstants.COLLECT.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
        String lowerCase6 = SFConstants.PAYMENT.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
        reminderDataTypeSupportedMap = MapsKt.mapOf(pair, pair2, TuplesKt.to("smart-icon-scroll-ticker", SetsKt.setOf((Object[]) new String[]{lowerCase5, lowerCase6, null, "", SFConstants.P2P_REMINDER})), TuplesKt.to(ViewHolderFactory.TYPE_CAROUSEL_TICKER, SetsKt.setOf((Object[]) new String[]{"", null})), TuplesKt.to(ViewHolderFactory.TYPE_RECO_RECHARGE, SetsKt.setOf((Object[]) new String[]{"", null})));
        reminderItemViewTypes = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, ViewHolderFactory.TYPE_SCROLL_REMINDER, ViewHolderFactory.TYPE_COMBO_STATIC, ViewHolderFactory.TYPE_COMBO_TABLE, ViewHolderFactory.TYPE_CAROUSEL_TICKER, "smart-icon-scroll-ticker"});
        reminderItemSubviewTypes = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_COMBO_REMINDER, ViewHolderFactory.TYPE_COMBO_TABLE_LIST_TI, "smart-icon-scroll-ticker"});
    }

    @JvmStatic
    public static final String createReminderRemoveEventMetaData(Item item, String str) {
        return INSTANCE.createReminderRemoveEventMetaData(item, str);
    }

    public static /* synthetic */ ArrayList getFilteredItemList$default(RecoUtils recoUtils, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return recoUtils.getFilteredItemList(arrayList, z10);
    }

    @JvmStatic
    public static final ISFReminderHelper getReminderHelper(SFReminderCapable sFReminderCapable) {
        return INSTANCE.getReminderHelper(sFReminderCapable);
    }

    @JvmStatic
    public static final boolean isReminderWidget(String str) {
        return INSTANCE.isReminderWidget(str);
    }

    public final void addItemForCurrentSession(ArrayList<Item> list, int position) {
        Intrinsics.checkNotNullParameter(list, "list");
        HashSet<String> hashSet = sessionSet;
        Item item = list.get(position);
        Intrinsics.checkNotNullExpressionValue(item, "get(...)");
        hashSet.add(RecoUtilsKt.uniqueId(item));
        Objects.toString(hashSet);
    }

    public final void dismissReco(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l10 = !Intrinsics.areEqual(item.getmReason(), SFConstants.CACHE_REMINDER_REASON) ? SFConstants.RECO_DISMISSAL_RANGE : SFConstants.CACHE_ITEM_DISMISSAL_RANGE;
        Intrinsics.checkNotNull(l10);
        ValidateViewResponse.addToRecoList(new RecoDismissModel(RecoUtilsKt.uniqueId(item), jCurrentTimeMillis + l10.longValue()));
    }

    public final ArrayList<Item> getFilteredItemList(ArrayList<Item> arrayList) {
        return getFilteredItemList$default(this, arrayList, false, 2, null);
    }

    public final ArrayList<Item> getItemForCurrentSession(ArrayList<Item> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        list.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!sessionSet.contains(RecoUtilsKt.uniqueId((Item) obj))) {
                arrayList.add(obj);
            }
        }
        ArrayList<Item> arrayList2 = new ArrayList<>(arrayList);
        arrayList2.size();
        return arrayList2;
    }

    public final ArrayList<Item> getReminderItemTypeList(ArrayList<Item> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList<Item> arrayList = new ArrayList<>();
        Iterator<Item> it2 = list.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Item next = it2.next();
            if (StringsKt.equals(SFConstants.RECCO_TYPE, next.getItemType(), true) || StringsKt.equals("otp_recco", next.getItemType(), true)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void openDismissalBottomSheet(Context context, ArrayList<Item> items, int position, RecoBottomSheetFragment.OnDismissActionListener callback, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (context instanceof FragmentActivity) {
            Item item = (Item) CollectionsKt.getOrNull(Companion.getFilterItemListInternal$default(INSTANCE, items, false, 2, null), position);
            if (item != null) {
                Bundle bundle = new Bundle();
                bundle.putSerializable(SFConstants.RECO_DISMISSAL_VIEW, item);
                bundle.putInt(SFConstants.RECO_POSITION, position);
                bundle.putBoolean("is_dark", customAction != null ? CustomActionHelper.INSTANCE.isPaytmColorSupported(customAction) : false);
                RecoBottomSheetFragment recoBottomSheetFragment = new RecoBottomSheetFragment();
                recoBottomSheetFragment.setArguments(bundle);
                recoBottomSheetFragment.show(((FragmentActivity) context).getSupportFragmentManager().rtsRj(), RecoBottomSheetFragment.class.getName());
                recoBottomSheetFragment.setOnDismissActionListener(callback);
            }
        }
    }

    public final ArrayList<Item> getFilteredItemList(ArrayList<Item> recoList, boolean isDismissItemsRequired) {
        return INSTANCE.getFilterItemListInternal(recoList, isDismissItemsRequired);
    }

    @Deprecated(message = "Please use the function which take custom action as input params")
    public final void openDismissalBottomSheet(Context context, ArrayList<Item> items, int position, RecoBottomSheetFragment.OnDismissActionListener callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callback, "callback");
        openDismissalBottomSheet(context, items, position, callback, null);
    }
}
