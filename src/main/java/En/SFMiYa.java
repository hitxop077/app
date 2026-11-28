package En;

import Db.Jg4Z0Io9;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SFMiYa {
    public static final Db.AAnYcst aXYSYCVY;
    public static final Set dUI84;
    public static final Set eLbhX59K;
    public static final SFMiYa eszJ2B0a;
    public static final Set ivfTYNl;
    public static final Set oZ7qYn;
    public static final Set osx7Pl0E;
    public static final Set qLLw0g;
    public static final Set rjljd6i;
    public static final Set zDWsfFRp;
    public static final Set zPJpxWz;

    static {
        SFMiYa sFMiYa = new SFMiYa();
        eszJ2B0a = sFMiYa;
        aXYSYCVY = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: En.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFMiYa.rtsRj((Db.N1vNRFSd) obj);
            }
        }, 1, null);
        eLbhX59K = sFMiYa.oyaOvpOs(SfResponseData.INSTANCE.serializer().getDescriptor());
        zDWsfFRp = sFMiYa.oyaOvpOs(PageData.INSTANCE.serializer().getDescriptor());
        ivfTYNl = sFMiYa.oyaOvpOs(JmXmcSi.INSTANCE.serializer().getDescriptor());
        osx7Pl0E = sFMiYa.oyaOvpOs(ItemData.INSTANCE.serializer().getDescriptor());
        dUI84 = sFMiYa.oyaOvpOs(LayoutData.INSTANCE.serializer().getDescriptor());
        oZ7qYn = sFMiYa.oyaOvpOs(MetaLayoutData.INSTANCE.serializer().getDescriptor());
        rjljd6i = sFMiYa.oyaOvpOs(HeaderData.INSTANCE.serializer().getDescriptor());
        zPJpxWz = sFMiYa.oyaOvpOs(UserContext.INSTANCE.serializer().getDescriptor());
        qLLw0g = sFMiYa.oyaOvpOs(User.INSTANCE.serializer().getDescriptor());
    }

    public static final Unit rtsRj(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.ivfTYNl(false);
        Json.eLbhX59K(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    public final JsonArray aXYSYCVY(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get(str);
        if (obj instanceof JsonArray) {
            return (JsonArray) obj;
        }
        return null;
    }

    public final void bsO5Vo(Map map, String str, List list) {
        if (list.isEmpty()) {
            map.remove(str);
        } else {
            map.put(str, new JsonArray(list));
        }
    }

    public final void dUI84(SfResponseData sfResponseData, JsonObject jsonObject) {
        UserContext context;
        LayoutData layout;
        sfResponseData.qLLw0g(rJCQt16(jsonObject, eLbhX59K));
        JsonArray jsonArrayAXYSYCVY = aXYSYCVY(jsonObject, Ac.RFQ3AA8.GTM_KEY_PAGE);
        if (jsonArrayAXYSYCVY != null) {
            int i10 = 0;
            for (Object obj : sfResponseData.getPages()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PageData pageData = (PageData) obj;
                Object orNull = CollectionsKt.getOrNull(jsonArrayAXYSYCVY, i10);
                JsonObject jsonObject2 = orNull instanceof JsonObject ? (JsonObject) orNull : null;
                if (jsonObject2 != null) {
                    eszJ2B0a.osx7Pl0E(pageData, jsonObject2);
                }
                i10 = i11;
            }
        }
        JsonObject jsonObjectN84TFkA9 = n84TFkA9(jsonObject, "layout");
        if (jsonObjectN84TFkA9 != null && (layout = sfResponseData.getLayout()) != null) {
            layout.ivfTYNl(eszJ2B0a.rJCQt16(jsonObjectN84TFkA9, dUI84));
        }
        JsonObject jsonObjectN84TFkA10 = n84TFkA9(jsonObject, "context");
        if (jsonObjectN84TFkA10 == null || (context = sfResponseData.getContext()) == null) {
            return;
        }
        eszJ2B0a.zDWsfFRp(context, jsonObjectN84TFkA10);
    }

    public final Map eLbhX59K(JsonElement jsonElement) {
        return MapsKt.toMutableMap(Db.JQAVH.yxejkub(jsonElement));
    }

    public final void ivfTYNl(ItemData itemData, JsonObject jsonObject) {
        itemData.yxejkub(rJCQt16(jsonObject, osx7Pl0E));
        JsonArray jsonArrayAXYSYCVY = aXYSYCVY(jsonObject, "child_items");
        if (jsonArrayAXYSYCVY != null) {
            int i10 = 0;
            for (Object obj : itemData.getChildItems()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PageData pageData = (PageData) obj;
                Object orNull = CollectionsKt.getOrNull(jsonArrayAXYSYCVY, i10);
                JsonObject jsonObject2 = orNull instanceof JsonObject ? (JsonObject) orNull : null;
                if (jsonObject2 != null) {
                    eszJ2B0a.osx7Pl0E(pageData, jsonObject2);
                }
                i10 = i11;
            }
        }
    }

    public final Db.AAnYcst jAM6dcNA() {
        return aXYSYCVY;
    }

    public final String mTWLV(SfResponseData response, List popup, List nonUi) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(nonUi, "nonUi");
        Map mutableMap = MapsKt.toMutableMap(uTIfLNK0(response));
        List list = popup;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(uYRSwDm((JmXmcSi) it2.next()));
        }
        bsO5Vo(mutableMap, "popup", arrayList);
        List list2 = nonUi;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(uYRSwDm((JmXmcSi) it3.next()));
        }
        bsO5Vo(mutableMap, "non-ui-widget", arrayList2);
        return aXYSYCVY.aXYSYCVY(JsonElement.INSTANCE.serializer(), new JsonObject(mutableMap));
    }

    public final JsonObject n84TFkA9(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get(str);
        if (obj instanceof JsonObject) {
            return (JsonObject) obj;
        }
        return null;
    }

    public final void oZ7qYn(JmXmcSi jmXmcSi, JsonObject jsonObject) {
        MetaLayoutData metaLayout;
        HeaderData headerData;
        jmXmcSi.rtsRj(rJCQt16(jsonObject, ivfTYNl));
        JsonArray jsonArrayAXYSYCVY = aXYSYCVY(jsonObject, "items");
        int i10 = 0;
        if (jsonArrayAXYSYCVY != null) {
            int i11 = 0;
            for (Object obj : jmXmcSi.getItems()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ItemData itemData = (ItemData) obj;
                Object orNull = CollectionsKt.getOrNull(jsonArrayAXYSYCVY, i11);
                JsonObject jsonObject2 = orNull instanceof JsonObject ? (JsonObject) orNull : null;
                if (jsonObject2 != null) {
                    eszJ2B0a.ivfTYNl(itemData, jsonObject2);
                }
                i11 = i12;
            }
        }
        JsonArray jsonArrayAXYSYCVY2 = aXYSYCVY(jsonObject, SFAsyncDataSourceManager.DESTINATION_VIEWS);
        if (jsonArrayAXYSYCVY2 != null) {
            int i13 = 0;
            for (Object obj2 : jmXmcSi.getSubViews()) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JmXmcSi jmXmcSi2 = (JmXmcSi) obj2;
                Object orNull2 = CollectionsKt.getOrNull(jsonArrayAXYSYCVY2, i13);
                JsonObject jsonObject3 = orNull2 instanceof JsonObject ? (JsonObject) orNull2 : null;
                if (jsonObject3 != null) {
                    eszJ2B0a.oZ7qYn(jmXmcSi2, jsonObject3);
                }
                i13 = i14;
            }
        }
        JsonArray jsonArrayAXYSYCVY3 = aXYSYCVY(jsonObject, "viewItems");
        if (jsonArrayAXYSYCVY3 != null) {
            for (Object obj3 : jmXmcSi.getViewItems()) {
                int i15 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ItemData itemData2 = (ItemData) obj3;
                Object orNull3 = CollectionsKt.getOrNull(jsonArrayAXYSYCVY3, i10);
                JsonObject jsonObject4 = orNull3 instanceof JsonObject ? (JsonObject) orNull3 : null;
                if (jsonObject4 != null) {
                    eszJ2B0a.ivfTYNl(itemData2, jsonObject4);
                }
                i10 = i15;
            }
        }
        JsonObject jsonObjectN84TFkA9 = n84TFkA9(jsonObject, SFAsyncDataSourceManager.DESTINATION_HEADER);
        if (jsonObjectN84TFkA9 != null && (headerData = jmXmcSi.getNet.one97.storefront.mapper.SFAsyncDataSourceManager.DESTINATION_HEADER java.lang.String()) != null) {
            headerData.aXYSYCVY(eszJ2B0a.rJCQt16(jsonObjectN84TFkA9, rjljd6i));
        }
        JsonObject jsonObjectN84TFkA10 = n84TFkA9(jsonObject, "meta_layout");
        if (jsonObjectN84TFkA10 == null || (metaLayout = jmXmcSi.getMetaLayout()) == null) {
            return;
        }
        metaLayout.zDWsfFRp(eszJ2B0a.rJCQt16(jsonObjectN84TFkA10, oZ7qYn));
    }

    public final void osx7Pl0E(PageData pageData, JsonObject jsonObject) {
        pageData.zDWsfFRp(rJCQt16(jsonObject, zDWsfFRp));
        JsonArray jsonArrayAXYSYCVY = aXYSYCVY(jsonObject, SFAsyncDataSourceManager.DESTINATION_VIEWS);
        if (jsonArrayAXYSYCVY != null) {
            int i10 = 0;
            for (Object obj : pageData.getViews()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JmXmcSi jmXmcSi = (JmXmcSi) obj;
                Object orNull = CollectionsKt.getOrNull(jsonArrayAXYSYCVY, i10);
                JsonObject jsonObject2 = orNull instanceof JsonObject ? (JsonObject) orNull : null;
                if (jsonObject2 != null) {
                    eszJ2B0a.oZ7qYn(jmXmcSi, jsonObject2);
                }
                i10 = i11;
            }
        }
    }

    public final Set oyaOvpOs(Ab.XbU7b xbU7b) {
        IntRange intRangeUntil = RangesKt.until(0, xbU7b.ivfTYNl());
        HashSet hashSet = new HashSet();
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            hashSet.add(xbU7b.osx7Pl0E(((IntIterator) it2).nextInt()));
        }
        return hashSet;
    }

    public final JsonObject q1ORKN(PageData pageData) {
        Map mapELbhX59K = eLbhX59K(aXYSYCVY.ivfTYNl(PageData.INSTANCE.serializer(), pageData));
        List views = pageData.getViews();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(views, 10));
        Iterator it2 = views.iterator();
        while (it2.hasNext()) {
            arrayList.add(uYRSwDm((JmXmcSi) it2.next()));
        }
        bsO5Vo(mapELbhX59K, SFAsyncDataSourceManager.DESTINATION_VIEWS, arrayList);
        mapELbhX59K.putAll(pageData.getExtras());
        return new JsonObject(mapELbhX59K);
    }

    public final JsonObject qLLw0g(ItemData itemData) {
        Map mapELbhX59K = eLbhX59K(aXYSYCVY.ivfTYNl(ItemData.INSTANCE.serializer(), itemData));
        if (!itemData.getChildItems().isEmpty()) {
            List childItems = itemData.getChildItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(childItems, 10));
            Iterator it2 = childItems.iterator();
            while (it2.hasNext()) {
                arrayList.add(q1ORKN((PageData) it2.next()));
            }
            bsO5Vo(mapELbhX59K, "child_items", arrayList);
        }
        mapELbhX59K.putAll(itemData.getExtras());
        return new JsonObject(mapELbhX59K);
    }

    public final Map rJCQt16(JsonObject jsonObject, Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            if (!set.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return MapsKt.toMutableMap(linkedHashMap);
    }

    public final SfResponseData rjljd6i(String rawJson) {
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        Db.AAnYcst aAnYcst = aXYSYCVY;
        SfResponseData sfResponseData = (SfResponseData) aAnYcst.zDWsfFRp(SfResponseData.INSTANCE.serializer(), rawJson);
        JsonElement jsonElementOZ7qYn = aAnYcst.oZ7qYn(rawJson);
        JsonObject jsonObject = jsonElementOZ7qYn instanceof JsonObject ? (JsonObject) jsonElementOZ7qYn : null;
        if (jsonObject != null) {
            eszJ2B0a.dUI84(sfResponseData, jsonObject);
        }
        return sfResponseData;
    }

    public final JsonObject uTIfLNK0(SfResponseData sfResponseData) {
        Map mapELbhX59K = eLbhX59K(aXYSYCVY.ivfTYNl(SfResponseData.INSTANCE.serializer(), sfResponseData));
        List pages = sfResponseData.getPages();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages, 10));
        Iterator it2 = pages.iterator();
        while (it2.hasNext()) {
            arrayList.add(q1ORKN((PageData) it2.next()));
        }
        bsO5Vo(mapELbhX59K, Ac.RFQ3AA8.GTM_KEY_PAGE, arrayList);
        LayoutData layout = sfResponseData.getLayout();
        if (layout != null) {
            mapELbhX59K.put("layout", eszJ2B0a.yxejkub(aXYSYCVY.ivfTYNl(LayoutData.INSTANCE.serializer(), layout), layout.getExtras()));
        }
        UserContext context = sfResponseData.getContext();
        if (context != null) {
            mapELbhX59K.put("context", eszJ2B0a.zPJpxWz(context));
        }
        mapELbhX59K.putAll(sfResponseData.getQ7.SFMiYa.EXTRAS java.lang.String());
        return new JsonObject(mapELbhX59K);
    }

    public final JsonObject uYRSwDm(JmXmcSi jmXmcSi) {
        Map mapELbhX59K = eLbhX59K(aXYSYCVY.ivfTYNl(JmXmcSi.INSTANCE.serializer(), jmXmcSi));
        List items = jmXmcSi.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator it2 = items.iterator();
        while (it2.hasNext()) {
            arrayList.add(qLLw0g((ItemData) it2.next()));
        }
        bsO5Vo(mapELbhX59K, "items", arrayList);
        List subViews = jmXmcSi.getSubViews();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(subViews, 10));
        Iterator it3 = subViews.iterator();
        while (it3.hasNext()) {
            arrayList2.add(uYRSwDm((JmXmcSi) it3.next()));
        }
        bsO5Vo(mapELbhX59K, SFAsyncDataSourceManager.DESTINATION_VIEWS, arrayList2);
        List viewItems = jmXmcSi.getViewItems();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(viewItems, 10));
        Iterator it4 = viewItems.iterator();
        while (it4.hasNext()) {
            arrayList3.add(qLLw0g((ItemData) it4.next()));
        }
        bsO5Vo(mapELbhX59K, "viewItems", arrayList3);
        HeaderData headerData = jmXmcSi.getNet.one97.storefront.mapper.SFAsyncDataSourceManager.DESTINATION_HEADER java.lang.String();
        if (headerData != null) {
            mapELbhX59K.put(SFAsyncDataSourceManager.DESTINATION_HEADER, eszJ2B0a.yxejkub(aXYSYCVY.ivfTYNl(HeaderData.INSTANCE.serializer(), headerData), headerData.getExtras()));
        }
        MetaLayoutData metaLayout = jmXmcSi.getMetaLayout();
        if (metaLayout != null) {
            mapELbhX59K.put("meta_layout", eszJ2B0a.yxejkub(aXYSYCVY.ivfTYNl(MetaLayoutData.INSTANCE.serializer(), metaLayout), metaLayout.getExtras()));
        }
        mapELbhX59K.putAll(jmXmcSi.getQ7.SFMiYa.EXTRAS java.lang.String());
        return new JsonObject(mapELbhX59K);
    }

    public final JsonObject yxejkub(JsonElement jsonElement, Map map) {
        if (map.isEmpty()) {
            return Db.JQAVH.yxejkub(jsonElement);
        }
        Map mapELbhX59K = eLbhX59K(jsonElement);
        mapELbhX59K.putAll(map);
        return new JsonObject(mapELbhX59K);
    }

    public final void zDWsfFRp(UserContext userContext, JsonObject jsonObject) {
        User user;
        userContext.zDWsfFRp(rJCQt16(jsonObject, zPJpxWz));
        JsonObject jsonObjectN84TFkA9 = n84TFkA9(jsonObject, PaytmDbTables$ContactLogColumns.USER);
        if (jsonObjectN84TFkA9 == null || (user = userContext.getUser()) == null) {
            return;
        }
        user.eLbhX59K(eszJ2B0a.rJCQt16(jsonObjectN84TFkA9, qLLw0g));
    }

    public final JsonObject zPJpxWz(UserContext userContext) {
        Db.AAnYcst aAnYcst = aXYSYCVY;
        Map mapELbhX59K = eLbhX59K(aAnYcst.ivfTYNl(UserContext.INSTANCE.serializer(), userContext));
        User user = userContext.getUser();
        if (user != null) {
            mapELbhX59K.put(PaytmDbTables$ContactLogColumns.USER, eszJ2B0a.yxejkub(aAnYcst.ivfTYNl(User.INSTANCE.serializer(), user), user.getExtras()));
        }
        mapELbhX59K.putAll(userContext.getExtras());
        return new JsonObject(mapELbhX59K);
    }
}
