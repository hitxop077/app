package net.one97.storefront.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.reco.RecoDismissModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001a0\u0019J@\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00170!j\b\u0012\u0004\u0012\u00020\u0017`\"H\u0002J\u001a\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0005H\u0002J\u001c\u0010&\u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010$\u001a\u00020\u0017H\u0002J\u0018\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010$\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0005J\u0012\u0010+\u001a\u00020\u0012*\u00020\u00172\u0006\u0010,\u001a\u00020\u001dJ\n\u0010,\u001a\u00020\u001d*\u00020\u0017J\u0014\u0010-\u001a\u0004\u0018\u00010\u0001*\u00020\u00172\u0006\u0010.\u001a\u00020\u001dJ\n\u0010/\u001a\u00020\u001d*\u00020\u0017J\u0014\u00100\u001a\u0004\u0018\u00010\u0001*\u00020\u00142\u0006\u00101\u001a\u000202J\n\u00103\u001a\u000202*\u00020\u0014J\u000e\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0005J\n\u00106\u001a\u00020\u0005*\u00020\u0014J\u000e\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0014J(\u00109\u001a\u00020\u0012\"\u0004\b\u0000\u0010:2\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u0002H:\u0018\u00010!j\n\u0012\u0004\u0012\u0002H:\u0018\u0001`\"J\u0016\u0010;\u001a\u0012\u0012\u0004\u0012\u00020<0!j\b\u0012\u0004\u0012\u00020<`\"J\u000e\u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u00020<J4\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\u00140!j\b\u0012\u0004\u0012\u00020\u0014`\"2\u001a\u0010@\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010!j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\"H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\bj\b\u0012\u0004\u0012\u00020\u0005`\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR+\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\r0\bj\b\u0012\u0004\u0012\u00020\r`\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000e\u0010\u000b¨\u0006A"}, d2 = {"Lnet/one97/storefront/utils/LevelUpUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "DEFAULT_CACHE_VALUE", "hashSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getHashSet", "()Ljava/util/HashSet;", "subViewIdMap", "", "getSubViewIdMap", "subViewIdMap$delegate", "Lkotlin/Lazy;", "upiLevelUpVerticalDataFormatter", "", "originalView", "Lnet/one97/storefront/modal/sfcommon/View;", "list", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "callbackListener", "Lnet/one97/storefront/listeners/IVerticalCallbackListener;", "", "addDataToFormattedList", "isEventFluxFired", "", "itemTags", "itemList", "formattedItemList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "fetchDataForItemTag", "data", "displayMode", "formatData", "value", "getNumerator", "getItemTagValueFromSF", "itemKey", "setComplete", "isComplete", "setStatus", "status", "isStatusDone", "setCurrentItemPosition", "position", "", "getLastSelectedItemPosition", "print", "s", "getUniqueId", "dismissSubView", "subView", "setClosedSubViewList", "T", "getClosedSubViewList", "Lnet/one97/storefront/modal/reco/RecoDismissModel;", "addToList", "subViewModel", "getFilteredSubViewList", "sfSubViews", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LevelUpUtils {
    public static final int $stable;
    private static final String DEFAULT_CACHE_VALUE = "-1";
    public static final LevelUpUtils INSTANCE = new LevelUpUtils();
    private static final String TAG = "LevelupUtils";
    private static final HashSet<String> hashSet;

    /* JADX INFO: renamed from: subViewIdMap$delegate, reason: from kotlin metadata */
    private static final Lazy subViewIdMap;

    static {
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("NUMBER");
        hashSet2.add(SFConstants.TEXT_FORMAT);
        hashSet2.add("BOOLEAN");
        hashSet = hashSet2;
        subViewIdMap = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LevelUpUtils.subViewIdMap_delegate$lambda$1();
            }
        });
        $stable = 8;
    }

    private LevelUpUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0170 A[Catch: Exception -> 0x0145, TryCatch #2 {Exception -> 0x0145, blocks: (B:49:0x0138, B:51:0x013e, B:58:0x0153, B:61:0x015a, B:64:0x0176, B:67:0x017e, B:71:0x0187, B:73:0x01c5, B:81:0x01db, B:84:0x01e2, B:86:0x01e8, B:87:0x01ea, B:126:0x0276, B:128:0x027c, B:130:0x0280, B:88:0x01f2, B:91:0x01fb, B:93:0x0201, B:95:0x0206, B:99:0x020f, B:101:0x0215, B:104:0x021d, B:106:0x0223, B:113:0x0231, B:115:0x0237, B:120:0x0252, B:122:0x0258, B:123:0x026d, B:125:0x0273, B:63:0x0170), top: B:151:0x0138 }] */
    private final void addDataToFormattedList(boolean isEventFluxFired, String itemTags, List<Item> itemList, ArrayList<Item> formattedItemList) {
        boolean z10;
        boolean z11;
        boolean objectToBoolean;
        Integer intOrNull;
        Integer intOrNull2;
        Item.LayoutData layout;
        print("Sithara, addDataToFormattedList ");
        List listSplit$default = itemTags != null ? StringsKt.split$default((CharSequence) itemTags, new String[]{","}, false, 0, 6, (Object) null) : null;
        boolean z12 = true;
        boolean z13 = listSplit$default != null && listSplit$default.size() == 1;
        boolean z14 = !z13;
        print("Sithara, allItemToBeFetched " + z14 + " ");
        boolean z15 = true;
        for (Item item : itemList) {
            print("Sithara, for loop " + z14 + " and if condition == " + (((!z13 || (listSplit$default != null && listSplit$default.contains(item.getTag()) == z12)) && !TextUtils.isEmpty(item.getTag())) ? z12 : false));
            if ((!z13 || (listSplit$default != null && listSplit$default.contains(item.getTag()) == z12)) && !TextUtils.isEmpty(item.getTag())) {
                String tag = item.getTag();
                Intrinsics.checkNotNullExpressionValue(tag, "getTag(...)");
                String itemTagValueFromSF = getItemTagValueFromSF(item, tag);
                print("Sithara, isEventFluxFired " + isEventFluxFired + " and itemTagValue " + itemTagValueFromSF);
                SFJsonObject customProperties = item.getCustomProperties();
                String string = customProperties != null ? customProperties.getString("steps") : null;
                Object orDefault = item.getStateMap().getOrDefault(SFConstants.LEVEL_UP_PREV_CACHE_VAL, DEFAULT_CACHE_VALUE);
                print("Sithara, previousCacheValue  = " + orDefault + " , cacheResponse = " + item.isCacheResponse());
                if (!isEventFluxFired || Intrinsics.areEqual(orDefault, DEFAULT_CACHE_VALUE) || Intrinsics.areEqual(orDefault, itemTagValueFromSF) || !Intrinsics.areEqual(string, itemTagValueFromSF)) {
                    z10 = false;
                } else {
                    print("Sithara, item status changed");
                    z10 = true;
                }
                HashMap<Object, Object> stateMap = item.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                stateMap.put(SFConstants.LEVEL_UP_PREV_CACHE_VAL, itemTagValueFromSF);
                try {
                    SFJsonObject customProperties2 = item.getCustomProperties();
                    String string2 = customProperties2 != null ? customProperties2.getString("display_mode") : null;
                    if (string2 == null || string2.length() == 0) {
                        print("Invalid display mode");
                        string2 = "BOOLEAN";
                    } else {
                        HashSet<String> hashSet2 = hashSet;
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String upperCase = string2.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        if (!hashSet2.contains(upperCase)) {
                            print("Invalid display mode");
                            string2 = "BOOLEAN";
                        }
                    }
                    if (Intrinsics.areEqual(string2, "NUMBER")) {
                        if ((string != null ? StringsKt.toIntOrNull(string) : null) == null) {
                            string2 = "BOOLEAN";
                        }
                    }
                    String strFetchDataForItemTag = fetchDataForItemTag(item, string2);
                    StringBuilder sb2 = new StringBuilder();
                    boolean z16 = z10;
                    sb2.append("Sithara, formattedNumeratorValue == ");
                    sb2.append(strFetchDataForItemTag);
                    print(sb2.toString());
                    print("Sithara, displayMode == " + string2);
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String upperCase2 = string2.toUpperCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    if (upperCase2 != null) {
                        int iHashCode = upperCase2.hashCode();
                        if (iHashCode != -1981034679) {
                            if (iHashCode != 2571565) {
                                if (iHashCode == 782694408 && upperCase2.equals("BOOLEAN")) {
                                    Item.LayoutData layout2 = item.getLayout();
                                    if (layout2 != null) {
                                        layout2.mLabel = "";
                                    }
                                    objectToBoolean = SFUtils.INSTANCE.parseObjectToBoolean(strFetchDataForItemTag);
                                }
                            } else if (upperCase2.equals(SFConstants.TEXT_FORMAT) && (layout = item.getLayout()) != null) {
                                layout.mLabel = strFetchDataForItemTag;
                            }
                            objectToBoolean = false;
                        } else {
                            if (upperCase2.equals("NUMBER")) {
                                int iIntValue = (strFetchDataForItemTag == null || (intOrNull2 = StringsKt.toIntOrNull(strFetchDataForItemTag)) == null) ? 0 : intOrNull2.intValue();
                                int iIntValue2 = (string == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) ? 0 : intOrNull.intValue();
                                if (iIntValue >= iIntValue2 && iIntValue != 0 && iIntValue2 != 0) {
                                    Item.LayoutData layout3 = item.getLayout();
                                    if (layout3 != null) {
                                        layout3.mLabel = iIntValue + "/" + iIntValue2;
                                    }
                                    objectToBoolean = true;
                                } else if (iIntValue <= 0 || iIntValue2 <= 0) {
                                    Item.LayoutData layout4 = item.getLayout();
                                    if (layout4 != null) {
                                        layout4.mLabel = "";
                                    }
                                } else {
                                    Item.LayoutData layout5 = item.getLayout();
                                    if (layout5 != null) {
                                        layout5.mLabel = iIntValue + "/" + iIntValue2;
                                    }
                                }
                            }
                            objectToBoolean = false;
                        }
                    } else {
                        objectToBoolean = false;
                    }
                    Item.LayoutData layout6 = item.getLayout();
                    print("Sithara, final label == " + (layout6 != null ? layout6.mLabel : null));
                    print("Sithara, completedStatus == " + objectToBoolean);
                    if (objectToBoolean) {
                        z11 = true;
                        try {
                            setComplete(item, true);
                            if (z16) {
                                setStatus(item, true);
                            }
                        } catch (Exception unused) {
                            print("Sithara, Exception in parsing numerator and denominator");
                        }
                    } else {
                        z11 = true;
                        try {
                            setComplete(item, false);
                            z15 = false;
                        } catch (Exception unused2) {
                            z15 = false;
                            print("Sithara, Exception in parsing numerator and denominator");
                        }
                    }
                } catch (Exception unused3) {
                    z11 = true;
                }
                formattedItemList.add(item);
                item.getmName();
                z12 = z11;
            } else {
                z11 = z12;
            }
            formattedItemList.add(item);
            item.getmName();
            z12 = z11;
        }
        print("Sithara, AFTER FOR LOOP allItemStateCompleted == " + z15);
    }

    private final String fetchDataForItemTag(Item data, String displayMode) {
        String tag = data.getTag();
        String itemTagValueFromSF = (tag == null || tag.length() == 0) ? null : getItemTagValueFromSF(data, tag);
        if (itemTagValueFromSF == null) {
            itemTagValueFromSF = getNumerator(data);
        }
        print("Sithara, value hree == " + itemTagValueFromSF);
        String data2 = formatData(itemTagValueFromSF, displayMode);
        print("Sithara, fetchDataForItemTag == " + data2);
        return data2;
    }

    private final String formatData(String value, String displayMode) {
        Integer intOrNull;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = displayMode.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int iHashCode = upperCase.hashCode();
        if (iHashCode == -1981034679) {
            if (!upperCase.equals("NUMBER") || value == null || (intOrNull = StringsKt.toIntOrNull(value)) == null) {
                return null;
            }
            return intOrNull.toString();
        }
        if (iHashCode != 2571565) {
            if (iHashCode == 782694408 && upperCase.equals("BOOLEAN")) {
                return String.valueOf(SFUtils.INSTANCE.parseObjectToBoolean(value));
            }
        } else if (upperCase.equals(SFConstants.TEXT_FORMAT)) {
            return value;
        }
        return null;
    }

    @JvmStatic
    public static final ArrayList<View> getFilteredSubViewList(ArrayList<View> sfSubViews) {
        ArrayList<View> arrayList = new ArrayList<>();
        HashMap map = new HashMap();
        Iterator<RecoDismissModel> it2 = INSTANCE.getClosedSubViewList().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            RecoDismissModel next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            RecoDismissModel recoDismissModel = next;
            map.put(recoDismissModel.getId(), Long.valueOf(recoDismissModel.getTime()));
        }
        if (sfSubViews != null) {
            try {
                if (!sfSubViews.isEmpty()) {
                    Iterator<View> it3 = sfSubViews.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        View next2 = it3.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        View view = next2;
                        if (((Long) map.get(INSTANCE.getUniqueId(view))) == null) {
                            arrayList.add(view);
                        }
                    }
                    return arrayList;
                }
            } catch (ConcurrentModificationException e10) {
                LevelUpUtils levelUpUtils = INSTANCE;
                String message = e10.getMessage();
                if (message == null) {
                    message = "ConcurrentModificationException in getFilteredSubViewList ";
                }
                levelUpUtils.print(message);
                return sfSubViews == null ? new ArrayList<>() : sfSubViews;
            }
        }
        return arrayList;
    }

    private final String getNumerator(Item data) {
        try {
            SFJsonObject customProperties = data.getCustomProperties();
            if (customProperties != null) {
                return customProperties.getString("def_value");
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashSet subViewIdMap_delegate$lambda$1() {
        return new HashSet();
    }

    public final void addToList(RecoDismissModel subViewModel) {
        Intrinsics.checkNotNullParameter(subViewModel, "subViewModel");
        ArrayList<RecoDismissModel> closedSubViewList = getClosedSubViewList();
        ArrayList arrayList = new ArrayList();
        arrayList.add(subViewModel);
        arrayList.addAll(closedSubViewList);
        setClosedSubViewList(arrayList);
    }

    public final void dismissSubView(View subView) {
        Intrinsics.checkNotNullParameter(subView, "subView");
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        Long LEVEL_UP_CACHING_TIME = SFConstants.LEVEL_UP_CACHING_TIME;
        Intrinsics.checkNotNullExpressionValue(LEVEL_UP_CACHING_TIME, "LEVEL_UP_CACHING_TIME");
        addToList(new RecoDismissModel(getUniqueId(subView), System.currentTimeMillis() + communicationListener.getGTMLong(SFGTMConstants.SF_LEVEL_UP_CACHING_TIME, LEVEL_UP_CACHING_TIME.longValue())));
    }

    public final ArrayList<RecoDismissModel> getClosedSubViewList() {
        ArrayList<RecoDismissModel> arrayList = new ArrayList<>();
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strBsO5Vo = mY3jR.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME).bsO5Vo(SFConstants.DISMISS_LEVEL_UP_LIST, "", false);
        if (strBsO5Vo != null) {
            if (strBsO5Vo.length() == 0) {
                return arrayList;
            }
            arrayList = (ArrayList) SFGsonUtils.INSTANCE.getMGson().fromJson(strBsO5Vo, new TypeToken<List<? extends RecoDismissModel>>() { // from class: net.one97.storefront.utils.LevelUpUtils$getClosedSubViewList$type$1
            }.getType());
            ArrayList arrayList2 = new ArrayList();
            Iterator<RecoDismissModel> it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                RecoDismissModel next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                RecoDismissModel recoDismissModel = next;
                if (recoDismissModel.getTime() < System.currentTimeMillis()) {
                    arrayList2.add(recoDismissModel);
                }
            }
            arrayList.removeAll(arrayList2);
            setClosedSubViewList(arrayList);
        }
        return arrayList;
    }

    public final HashSet<String> getHashSet() {
        return hashSet;
    }

    public final String getItemTagValueFromSF(Item data, String itemKey) {
        String numerator;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Object verticalData = SFCacheUtils.INSTANCE.getVerticalData(itemKey);
        if (verticalData == null || (numerator = verticalData.toString()) == null) {
            numerator = getNumerator(data);
        }
        print("Sithara, getItemTagValueFromSF gor key " + itemKey + " is == " + numerator);
        return numerator;
    }

    public final int getLastSelectedItemPosition(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object obj = view.getStateMap().get(SFConstants.LEVEL_UP_SELECTED_ITEM_OLD_POSITION);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final HashSet<Long> getSubViewIdMap() {
        return (HashSet) subViewIdMap.getValue();
    }

    public final String getUniqueId(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getId().toString();
    }

    public final boolean isComplete(Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return Intrinsics.areEqual(item.getStateMap().get(SFConstants.LEVEL_UP_IS_COMPLETED), Boolean.TRUE);
    }

    public final boolean isStatusDone(Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return Intrinsics.areEqual(item.getStateMap().get(SFConstants.LEVEL_UP_ITEM_STATUS_DONE), Boolean.TRUE);
    }

    public final void print(String s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        LogUtils.d("LevelUpUtils_MAIN", s10);
    }

    public final <T> void setClosedSubViewList(ArrayList<T> list) {
        String json = SFGsonUtils.INSTANCE.getMGson().toJson(list);
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context context = SFArtifact.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mY3jR.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME).wtGiK9b(SFConstants.DISMISS_LEVEL_UP_LIST, json, false);
    }

    public final void setComplete(Item item, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        print("Sithara,isComplete setter ==  " + z10);
        item.getStateMap().put(SFConstants.LEVEL_UP_IS_COMPLETED, Boolean.valueOf(z10));
        item.setRatio(String.valueOf(isComplete(item)));
    }

    public final Object setCurrentItemPosition(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getStateMap().put(SFConstants.LEVEL_UP_SELECTED_ITEM_OLD_POSITION, Integer.valueOf(i10));
    }

    public final Object setStatus(Item item, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return item.getStateMap().put(SFConstants.LEVEL_UP_ITEM_STATUS_DONE, Boolean.valueOf(z10));
    }

    public final void upiLevelUpVerticalDataFormatter(View originalView, List<? extends Item> list, IVerticalCallbackListener<List<Item>> callbackListener) {
        List<Item> arrayList;
        HashMap<Object, Object> stateMap;
        HashMap<Object, Object> stateMap2;
        List listTake;
        HashMap<Object, Object> stateMap3;
        HashMap<Object, Object> stateMap4;
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        print("Sithara, upiLevelUpVerticalDataFormatter called");
        Object obj = (originalView == null || (stateMap4 = originalView.getStateMap()) == null) ? null : stateMap4.get(SFConstants.ITEM_TAG_UPDATE);
        print("Sithara, itemTags here  " + obj);
        Object obj2 = (originalView == null || (stateMap3 = originalView.getStateMap()) == null) ? null : stateMap3.get(SFConstants.LEVEL_UP_EVENT_FLUX_FIRED);
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        print("Sithara, eventFluxFired   " + zBooleanValue);
        if (!TypeIntrinsics.isMutableList(list)) {
            list = null;
        }
        if (list == null || (listTake = CollectionsKt.take(list, 4)) == null || (arrayList = CollectionsKt.toMutableList((Collection) listTake)) == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList<Item> arrayList2 = new ArrayList<>();
        addDataToFormattedList(zBooleanValue, obj instanceof String ? (String) obj : null, arrayList, arrayList2);
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: net.one97.storefront.utils.LevelUpUtils$upiLevelUpVerticalDataFormatter$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
                return ComparisonsKt.compareValues(Boolean.valueOf(levelUpUtils.isComplete((Item) t11)), Boolean.valueOf(levelUpUtils.isComplete((Item) t10)));
            }
        });
        if (originalView != null && (stateMap2 = originalView.getStateMap()) != null) {
            stateMap2.put(SFConstants.LEVEL_UP_EVENT_FLUX_FIRED, Boolean.FALSE);
        }
        if (originalView != null && (stateMap = originalView.getStateMap()) != null) {
            stateMap.put(SFConstants.ITEM_TAG_UPDATE, null);
        }
        callbackListener.onSuccess(CollectionsKt.toMutableList((Collection) listSortedWith));
    }
}
