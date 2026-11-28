package net.one97.paytm.recharge.model.v4;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u0003J\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\u001e\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u001e\u0010$J\u001f\u0010%\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b)\u0010*J'\u0010,\u001a\u0004\u0018\u00010 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0004¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u0004\u0018\u00010 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b9\u0010:J%\u0010=\u001a\u00020\u00042\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00162\u0006\u0010<\u001a\u00020\f¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b?\u0010\bJ\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\r\u0010D\u001a\u00020C¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\f¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bH\u0010GJ\u0015\u0010J\u001a\u00020C2\u0006\u0010I\u001a\u00020C¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bL\u0010GJ\u000f\u0010M\u001a\u0004\u0018\u00010@¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u0004\u0018\u00010O¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bR\u0010GJ\r\u0010S\u001a\u00020C¢\u0006\u0004\bS\u0010EJ\u0019\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020C0T¢\u0006\u0004\bU\u0010VR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020\f0W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001c\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010YR\"\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R(\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010G\"\u0004\b_\u0010`R(\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010a\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010(\"\u0004\b\u0010\u0010c¨\u0006d"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRCategoryDataHelper;", "", "<init>", "()V", "", "groupLevel", "Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;", "getGroupingDataForGroupLevel", "(I)Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;", "Landroidx/lifecycle/ZKBAd;", "getCategoryLiveData", "()Landroidx/lifecycle/ZKBAd;", "", "categoryId", "categoryData", "", "setCategoryData", "(Ljava/lang/String;Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;)V", "data", "addRelatedCategoryData", "getRelatedCategoryData", "(Ljava/lang/String;)Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;", "", "Lnet/one97/paytm/recharge/model/v4/CJRRelatedCategory;", "getRelatedCategories", "()Ljava/util/List;", "Lnet/one97/paytm/recharge/model/v4/CJRInputFieldsItem;", "getCategoryInputFields", "clear", "groupName", "getGroupingTitle", "(ILjava/lang/String;)Ljava/lang/String;", "Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "aggItem", "Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;", "groupAttrs", "(Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;)Ljava/lang/String;", "getGroupAttributes", "(ILjava/lang/String;)Lnet/one97/paytm/recharge/model/v4/GroupAttributesItem;", "getLastGroupingData", "()Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;", "getGroupItemList", "(ILjava/lang/String;)Ljava/util/List;", "parentIndex", "getGroupItem", "(ILjava/lang/String;I)Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "getAggItem", "(ILjava/lang/String;)Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "Lnet/one97/paytm/recharge/model/v4/CJRSelectedGroupItem;", "selectedGroupItem", "addSelectedGroupItem", "(ILnet/one97/paytm/recharge/model/v4/CJRSelectedGroupItem;)V", "removeSelectedGroupItem", "(ILjava/lang/String;)V", "removeAllSelections", "(I)V", "Lnet/one97/paytm/recharge/model/v4/CJRNextGroupData;", "getNextGroupItemData", "()Lnet/one97/paytm/recharge/model/v4/CJRNextGroupData;", "aggs", "key", "getIndexFromList", "(Ljava/util/List;Ljava/lang/String;)I", "getCategoryDataForGroupLevel", "", "isGroupAPICallRequired", "()Z", "Lorg/json/JSONObject;", "getFilterJSON", "()Lorg/json/JSONObject;", "getSelectedGroupItemsURLParams", "()Ljava/lang/String;", "getGroupFieldValuesForGA", "mMetaData", "getSelectedGroupFieldMeta", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "getProtectionURL", "getDealsFastForward", "()Ljava/lang/Boolean;", "Lorg/json/JSONArray;", "getNextGroupingJSONArray", "()Lorg/json/JSONArray;", "getURLQueryParams", "getNextGroupingPostBody", "Lkotlin/Pair;", "getNextSingleGroupPostBody", "()Lkotlin/Pair;", "Landroidx/lifecycle/AfGFIA;", "categoryIdObservable", "Landroidx/lifecycle/AfGFIA;", "categoryDataObservable", "", "rcCategoryDataList", "Ljava/util/Map;", "getCategoryId", "setCategoryId", "(Ljava/lang/String;)V", "value", "getCategoryData", "(Lnet/one97/paytm/recharge/model/v4/CJRCategoryData;)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRCategoryDataHelper {
    private AfGFIA categoryIdObservable = new AfGFIA();
    private AfGFIA categoryDataObservable = new AfGFIA();
    private Map<String, CJRCategoryData> rcCategoryDataList = new HashMap();

    private final CJRCategoryData getGroupingDataForGroupLevel(int groupLevel) {
        CJRCategoryData categoryData = getCategoryData();
        while (categoryData != null && categoryData.getGroupLevel() != groupLevel) {
            categoryData = categoryData.getNextLevelGroupingData();
        }
        return categoryData;
    }

    public final void addRelatedCategoryData(String categoryId, CJRCategoryData data) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.rcCategoryDataList.put(categoryId, data);
    }

    public final void addSelectedGroupItem(int groupLevel, CJRSelectedGroupItem selectedGroupItem) {
        Intrinsics.checkNotNullParameter(selectedGroupItem, "selectedGroupItem");
        CJRCategoryData groupingDataForGroupLevel = getGroupingDataForGroupLevel(groupLevel);
        if (groupingDataForGroupLevel != null) {
            groupingDataForGroupLevel.addItemToSelectedHashMap(selectedGroupItem);
        }
    }

    public final void clear() {
        setCategoryId(null);
        setCategoryData(null);
        Iterator<T> it2 = this.rcCategoryDataList.values().iterator();
        while (it2.hasNext()) {
            ((CJRCategoryData) it2.next()).removeAllSelections();
        }
        this.rcCategoryDataList.clear();
    }

    public final CJRAggsItem getAggItem(int groupLevel, String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        CJRCategoryData groupingDataForGroupLevel = getGroupingDataForGroupLevel(groupLevel);
        if (groupingDataForGroupLevel != null) {
            return groupingDataForGroupLevel.getGroupingItem(groupName);
        }
        return null;
    }

    public final CJRCategoryData getCategoryData() {
        return (CJRCategoryData) this.categoryDataObservable.getValue();
    }

    public final CJRCategoryData getCategoryDataForGroupLevel(int groupLevel) {
        for (CJRCategoryData categoryData = getCategoryData(); categoryData != null; categoryData = categoryData.getNextLevelGroupingData()) {
            if (categoryData.getGroupLevel() == groupLevel) {
                return categoryData;
            }
        }
        return null;
    }

    public final String getCategoryId() {
        String str = (String) this.categoryIdObservable.getValue();
        return str == null ? "" : str;
    }

    public final List<CJRInputFieldsItem> getCategoryInputFields() {
        CJRCategoryData categoryData = getCategoryData();
        if (categoryData != null) {
            return categoryData.getInputFields();
        }
        return null;
    }

    public final ZKBAd getCategoryLiveData() {
        return this.categoryDataObservable;
    }

    public final Boolean getDealsFastForward() {
        CJRCategoryData categoryData = getCategoryData();
        if (categoryData != null) {
            return Boolean.valueOf(categoryData.m1991getDealsFastForward());
        }
        return null;
    }

    public final JSONObject getFilterJSON() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (CJRCategoryData categoryData = getCategoryData(); categoryData != null; categoryData = categoryData.getNextLevelGroupingData()) {
            JSONArray filterJSON = categoryData.getFilterJSON();
            int length = filterJSON.length();
            for (int i10 = 0; i10 < length; i10++) {
                jSONArray.put(filterJSON.get(i10));
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("filters", jSONArray);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final GroupAttributesItem getGroupAttributes(int groupLevel, String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        for (CJRCategoryData categoryData = getCategoryData(); categoryData != null; categoryData = categoryData.getNextLevelGroupingData()) {
            if (categoryData.getGroupLevel() == groupLevel) {
                return categoryData.getGroupFieldV2(groupName);
            }
        }
        return null;
    }

    public final String getGroupFieldValuesForGA() {
        String groupInputFieldValuesForGA = "";
        for (CJRCategoryData categoryData = getCategoryData(); categoryData != null; categoryData = categoryData.getNextLevelGroupingData()) {
            groupInputFieldValuesForGA = Intrinsics.areEqual(groupInputFieldValuesForGA, "") ? categoryData.getGroupInputFieldValuesForGA() : groupInputFieldValuesForGA + "/" + categoryData.getGroupInputFieldValuesForGA();
        }
        return groupInputFieldValuesForGA;
    }

    public final CJRAggsItem getGroupItem(int groupLevel, String groupName, int parentIndex) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        List<CJRAggsItem> groupItemList = getGroupItemList(groupLevel, groupName);
        Integer numValueOf = groupItemList != null ? Integer.valueOf(groupItemList.size()) : null;
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() >= parentIndex) {
            return groupItemList.get(parentIndex);
        }
        return null;
    }

    public final List<CJRAggsItem> getGroupItemList(int groupLevel, String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        CJRCategoryData groupingDataForGroupLevel = getGroupingDataForGroupLevel(groupLevel);
        if (groupingDataForGroupLevel != null) {
            return groupingDataForGroupLevel.getGroupingItemList(groupName);
        }
        return null;
    }

    public final String getGroupingTitle(int groupLevel, String groupName) {
        String label;
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        GroupAttributesItem groupAttributes = getGroupAttributes(groupLevel, groupName);
        CJRAggsItem aggItem = getAggItem(groupLevel, groupName);
        if (aggItem != null && (label = aggItem.getLabel()) != null) {
            return label;
        }
        String displayName = groupAttributes != null ? groupAttributes.getDisplayName() : null;
        return displayName == null ? "" : displayName;
    }

    public final int getIndexFromList(List<CJRAggsItem> aggs, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (aggs != null) {
            Iterator<CJRAggsItem> it2 = aggs.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                if (StringsKt.equals(it2.next().getValue(), key, true)) {
                    return i10;
                }
                i10++;
            }
        }
        return -1;
    }

    public final CJRCategoryData getLastGroupingData() {
        CJRCategoryData categoryData = getCategoryData();
        if (categoryData != null) {
            return categoryData.getLastGroupingData();
        }
        return null;
    }

    public final CJRNextGroupData getNextGroupItemData() {
        GroupAttributesItem groupAttributesItem;
        CJRDeviceType type;
        String androidType;
        CJRCategoryData lastGroupingData = getLastGroupingData();
        CJRNextGroupData nextGroupItemData = lastGroupingData != null ? lastGroupingData.getNextGroupItemData() : null;
        if (nextGroupItemData == null || (groupAttributesItem = nextGroupItemData.getGroupAttributesItem()) == null || (type = groupAttributesItem.getType()) == null || (androidType = type.getAndroidType()) == null || !StringsKt.equals(androidType, "checkbox", true)) {
            return nextGroupItemData;
        }
        return null;
    }

    public final JSONArray getNextGroupingJSONArray() {
        CJRCategoryData lastGroupingData = getLastGroupingData();
        if (lastGroupingData != null) {
            return lastGroupingData.getNextGroupingJSONArray();
        }
        return null;
    }

    public final JSONObject getNextGroupingPostBody() throws JSONException {
        JSONObject filterJSON = getFilterJSON();
        JSONArray nextGroupingJSONArray = getNextGroupingJSONArray();
        if (nextGroupingJSONArray != null) {
            filterJSON.put("groups", nextGroupingJSONArray);
        }
        return filterJSON;
    }

    public final Pair<String, JSONObject> getNextSingleGroupPostBody() throws JSONException {
        JSONObject filterJSON = getFilterJSON();
        JSONArray nextGroupingJSONArray = getNextGroupingJSONArray();
        String strOptString = "";
        if ((nextGroupingJSONArray != null ? nextGroupingJSONArray.length() : 0) > 0) {
            try {
                Intrinsics.checkNotNull(nextGroupingJSONArray);
                strOptString = nextGroupingJSONArray.optString(0);
            } catch (Throwable unused) {
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(strOptString);
            Unit unit = Unit.INSTANCE;
            filterJSON.put("groups", jSONArray);
        }
        return new Pair<>(strOptString, filterJSON);
    }

    public final String getProtectionURL() {
        CJRProtectionUrl protectionUrl;
        CJRCategoryData categoryData = getCategoryData();
        if (categoryData == null || (protectionUrl = categoryData.getProtectionUrl()) == null) {
            return null;
        }
        return protectionUrl.getAndroid();
    }

    public final List<CJRRelatedCategory> getRelatedCategories() {
        ArrayList arrayList;
        List<CJRRelatedCategory> relatedCategories;
        CJRCategoryData categoryData = getCategoryData();
        if (categoryData == null || (relatedCategories = categoryData.getRelatedCategories()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : relatedCategories) {
                if (((CJRRelatedCategory) obj) != null) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null) {
            return arrayList;
        }
        return null;
    }

    public final CJRCategoryData getRelatedCategoryData(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        return this.rcCategoryDataList.get(categoryId);
    }

    public final JSONObject getSelectedGroupFieldMeta(JSONObject mMetaData) throws JSONException {
        Intrinsics.checkNotNullParameter(mMetaData, "mMetaData");
        for (CJRCategoryData categoryData = getCategoryData(); categoryData != null; categoryData = categoryData.getNextLevelGroupingData()) {
            for (CJRSelectedGroupItem cJRSelectedGroupItem : categoryData.getSelectedGroupItemHashMap().values()) {
                String groupName = cJRSelectedGroupItem.getGroupName();
                Intrinsics.checkNotNull(groupName);
                String value = cJRSelectedGroupItem.getValue();
                Intrinsics.checkNotNull(value);
                mMetaData.put(groupName, value);
            }
        }
        return mMetaData;
    }

    public final String getSelectedGroupItemsURLParams() {
        String str = "";
        for (CJRCategoryData categoryData = getCategoryData(); categoryData != null; categoryData = categoryData.getNextLevelGroupingData()) {
            str = str + categoryData.getSelectedItemsParams();
        }
        return str;
    }

    public final String getURLQueryParams() {
        CJRCategoryData categoryData = getCategoryData();
        if (categoryData != null) {
            return categoryData.getURLQueryParams();
        }
        return null;
    }

    public final boolean isGroupAPICallRequired() {
        CJRCategoryData lastGroupingData = getLastGroupingData();
        return lastGroupingData != null && lastGroupingData.isGroupAPICallRequired();
    }

    public final void removeAllSelections(int groupLevel) {
        CJRCategoryData groupingDataForGroupLevel = getGroupingDataForGroupLevel(groupLevel);
        if (groupingDataForGroupLevel != null) {
            groupingDataForGroupLevel.removeAllSelections();
        }
    }

    public final void removeSelectedGroupItem(int groupLevel, String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        CJRCategoryData groupingDataForGroupLevel = getGroupingDataForGroupLevel(groupLevel);
        if (groupingDataForGroupLevel != null) {
            groupingDataForGroupLevel.removeItemFromSelectedHashMap(groupName);
        }
        if (groupingDataForGroupLevel != null) {
            groupingDataForGroupLevel.setNextLevelGroupingData(null);
        }
    }

    public final void setCategoryData(CJRCategoryData cJRCategoryData) {
        this.categoryDataObservable.setValue(cJRCategoryData);
    }

    public final void setCategoryId(String str) {
        this.categoryIdObservable.setValue(str);
    }

    public final void setCategoryData(String categoryId, CJRCategoryData categoryData) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryData, "categoryData");
        addRelatedCategoryData(categoryId, categoryData);
        this.categoryIdObservable.setValue(categoryId);
        this.categoryDataObservable.setValue(categoryData);
    }

    public final String getGroupingTitle(CJRAggsItem aggItem, GroupAttributesItem groupAttrs) {
        String label;
        if (aggItem != null && (label = aggItem.getLabel()) != null) {
            return label;
        }
        String displayName = groupAttrs != null ? groupAttrs.getDisplayName() : null;
        return displayName == null ? "" : displayName;
    }
}
