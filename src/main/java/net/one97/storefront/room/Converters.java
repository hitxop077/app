package net.one97.storefront.room;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.sql.Date;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/room/Converters;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Converters {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0007J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0016\u001a\u00020\u0007H\u0007J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0007H\u0007¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/room/Converters$Companion;", "", "<init>", "()V", "fromStringToItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "itemString", "", "fromItemToString", TooltipItemAddressModel.TYPE_ITEM, "toDate", "Ljava/sql/Date;", "dateLong", "", "(Ljava/lang/Long;)Ljava/sql/Date;", "fromDate", "date", "(Ljava/sql/Date;)Ljava/lang/Long;", "fromItemList", "items", "", "toItemList", "itemsString", "cacheDataTypeToString", "dataValue", "Lnet/one97/storefront/client/SFCacheDataType;", "stringToCacheDataType", "dataValueString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final String cacheDataTypeToString(SFCacheDataType dataValue) {
            Intrinsics.checkNotNullParameter(dataValue, "dataValue");
            return dataValue.toDataString();
        }

        @JvmStatic
        public final Long fromDate(Date date) {
            if (date != null) {
                return Long.valueOf(date.getTime());
            }
            return null;
        }

        @JvmStatic
        public final String fromItemList(List<? extends Item> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            String json = new Gson().toJson(items);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }

        @JvmStatic
        public final String fromItemToString(Item item) {
            String json = new Gson().toJson(item, new TypeToken<Item>() { // from class: net.one97.storefront.room.Converters$Companion$fromItemToString$type$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }

        @JvmStatic
        public final Item fromStringToItem(String itemString) {
            Type type = new TypeToken<Item>() { // from class: net.one97.storefront.room.Converters$Companion$fromStringToItem$myType$1
            }.getType();
            JsonReader jsonReader = new JsonReader(new StringReader(itemString != null ? StringsKt.trim((CharSequence) itemString).toString() : null));
            jsonReader.setLenient(true);
            try {
                Object objFromJson = new Gson().fromJson(jsonReader, type);
                Intrinsics.checkNotNull(objFromJson);
                return (Item) objFromJson;
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                SFArtifact.getInstance().getCommunicationListener().logErrorResponse(103, new HashMap<String, String>(e10) { // from class: net.one97.storefront.room.Converters$Companion$fromStringToItem$1
                    {
                        put(SFConstants.CRASH_LOGS, ExceptionsKt.stackTraceToString(e10));
                        put(SFConstants.RECO_ITEM_JSON, SFConstants.RECO_ITEM_JSON);
                        put(SFConstants.KIBANA_LOG_TYPE, SFConstants.RECO_ITEM_PARSING_FAILED_FROM_DB);
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ boolean containsKey(Object obj) {
                        if (obj == null ? true : obj instanceof String) {
                            return containsKey((String) obj);
                        }
                        return false;
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ boolean containsValue(Object obj) {
                        if (obj == null ? true : obj instanceof String) {
                            return containsValue((String) obj);
                        }
                        return false;
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
                        return getEntries();
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ /* synthetic */ Object get(Object obj) {
                        if (obj == null ? true : obj instanceof String) {
                            return get((String) obj);
                        }
                        return null;
                    }

                    public /* bridge */ Set<Map.Entry<String, String>> getEntries() {
                        return super.entrySet();
                    }

                    public /* bridge */ Set<String> getKeys() {
                        return super.keySet();
                    }

                    @Override // java.util.HashMap, java.util.Map
                    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                        return !(obj == null ? true : obj instanceof String) ? obj2 : getOrDefault((String) obj, (String) obj2);
                    }

                    public /* bridge */ int getSize() {
                        return super.size();
                    }

                    public /* bridge */ Collection<String> getValues() {
                        return super.values();
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ Set<String> keySet() {
                        return getKeys();
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                        if (obj == null ? true : obj instanceof String) {
                            return remove((String) obj);
                        }
                        return null;
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ int size() {
                        return getSize();
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ Collection<String> values() {
                        return getValues();
                    }

                    public /* bridge */ boolean containsKey(String str) {
                        return super.containsKey((Object) str);
                    }

                    public /* bridge */ boolean containsValue(String str) {
                        return super.containsValue((Object) str);
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ String get(Object obj) {
                        if (obj == null ? true : obj instanceof String) {
                            return get((String) obj);
                        }
                        return null;
                    }

                    public final /* bridge */ String getOrDefault(Object obj, String str) {
                        return !(obj == null ? true : obj instanceof String) ? str : getOrDefault((String) obj, str);
                    }

                    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                    public final /* bridge */ String remove(Object obj) {
                        if (obj == null ? true : obj instanceof String) {
                            return remove((String) obj);
                        }
                        return null;
                    }

                    public /* bridge */ String get(String str) {
                        return (String) super.get((Object) str);
                    }

                    public /* bridge */ String getOrDefault(String str, String str2) {
                        return (String) super.getOrDefault((Object) str, str2);
                    }

                    public /* bridge */ String remove(String str) {
                        return (String) super.remove((Object) str);
                    }

                    @Override // java.util.HashMap, java.util.Map
                    public final /* bridge */ boolean remove(Object obj, Object obj2) {
                        if (!(obj == null ? true : obj instanceof String)) {
                            return false;
                        }
                        if (obj2 != null ? obj2 instanceof String : true) {
                            return remove((String) obj, (String) obj2);
                        }
                        return false;
                    }

                    public /* bridge */ boolean remove(String str, String str2) {
                        return super.remove((Object) str, (Object) str2);
                    }
                });
                Item item = new Item();
                item.setmId(SFConstants.KIBANA_ID);
                return item;
            }
        }

        @JvmStatic
        public final SFCacheDataType stringToCacheDataType(String dataValueString) {
            Intrinsics.checkNotNullParameter(dataValueString, "dataValueString");
            return SFCacheDataType.INSTANCE.fromDataString(dataValueString);
        }

        @JvmStatic
        public final Date toDate(Long dateLong) {
            if (dateLong != null) {
                return new Date(dateLong.longValue());
            }
            return null;
        }

        @JvmStatic
        public final List<Item> toItemList(String itemsString) {
            Intrinsics.checkNotNullParameter(itemsString, "itemsString");
            Object objFromJson = SFGsonUtils.INSTANCE.getMGson().fromJson(itemsString, new TypeToken<List<? extends Item>>() { // from class: net.one97.storefront.room.Converters$Companion$toItemList$type$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final String cacheDataTypeToString(SFCacheDataType sFCacheDataType) {
        return INSTANCE.cacheDataTypeToString(sFCacheDataType);
    }

    @JvmStatic
    public static final Long fromDate(Date date) {
        return INSTANCE.fromDate(date);
    }

    @JvmStatic
    public static final String fromItemList(List<? extends Item> list) {
        return INSTANCE.fromItemList(list);
    }

    @JvmStatic
    public static final String fromItemToString(Item item) {
        return INSTANCE.fromItemToString(item);
    }

    @JvmStatic
    public static final Item fromStringToItem(String str) {
        return INSTANCE.fromStringToItem(str);
    }

    @JvmStatic
    public static final SFCacheDataType stringToCacheDataType(String str) {
        return INSTANCE.stringToCacheDataType(str);
    }

    @JvmStatic
    public static final Date toDate(Long l10) {
        return INSTANCE.toDate(l10);
    }

    @JvmStatic
    public static final List<Item> toItemList(String str) {
        return INSTANCE.toItemList(str);
    }
}
