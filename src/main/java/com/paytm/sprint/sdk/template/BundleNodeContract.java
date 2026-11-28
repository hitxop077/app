package com.paytm.sprint.sdk.template;

import Db.JQAVH;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfigKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"Bg\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003Ji\u0010\u001b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleNodeContract;", "", "props", "", "", "Lcom/paytm/sprint/sdk/template/BundlePropSpec;", DataProviderConfigKt.DATASOURCE_TYPE_LOCAL, "Lkotlinx/serialization/json/JsonElement;", "events", "exposes", "", "deprecated", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "getProps", "()Ljava/util/Map;", "getLocal", "getEvents", "getExposes", "()Ljava/util/List;", "getDeprecated", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BundleNodeContract {
    private final String deprecated;
    private final Map<String, JsonElement> events;
    private final List<String> exposes;
    private final Map<String, JsonElement> local;
    private final Map<String, BundlePropSpec> props;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleNodeContract$Companion;", "", "<init>", "()V", "parseAll", "", "", "Lcom/paytm/sprint/sdk/template/BundleNodeContract;", "element", "Lkotlinx/serialization/json/JsonElement;", "parse", "obj", "Lkotlinx/serialization/json/JsonObject;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BundleNodeContract parse(JsonObject obj) {
            ArrayList arrayList;
            Pair pair;
            Boolean boolOsx7Pl0E;
            Intrinsics.checkNotNullParameter(obj, "obj");
            Object obj2 = obj.get("props");
            Map mapEmptyMap = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject == null) {
                    pair = null;
                } else {
                    Object obj3 = jsonObject.get("type");
                    JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    String strDUI84 = jsonPrimitive != null ? JQAVH.dUI84(jsonPrimitive) : null;
                    JsonElement jsonElement2 = (JsonElement) jsonObject.get("default");
                    Object obj4 = jsonObject.get("required");
                    JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    pair = TuplesKt.to(str, new BundlePropSpec(strDUI84, jsonElement2, (jsonPrimitive2 == null || (boolOsx7Pl0E = JQAVH.osx7Pl0E(jsonPrimitive2)) == null) ? false : boolOsx7Pl0E.booleanValue()));
                }
                if (pair != null) {
                    arrayList2.add(pair);
                }
            }
            Map map = MapsKt.toMap(arrayList2);
            Object obj5 = obj.get(DataProviderConfigKt.DATASOURCE_TYPE_LOCAL);
            Map mapEmptyMap2 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt.emptyMap();
            }
            Map map2 = mapEmptyMap2;
            Object obj6 = obj.get("events");
            Map mapEmptyMap3 = obj6 instanceof JsonObject ? (JsonObject) obj6 : null;
            if (mapEmptyMap3 == null) {
                mapEmptyMap3 = MapsKt.emptyMap();
            }
            Map map3 = mapEmptyMap3;
            Object obj7 = obj.get("exposes");
            JsonArray jsonArray = obj7 instanceof JsonArray ? (JsonArray) obj7 : null;
            if (jsonArray != null) {
                ArrayList arrayList3 = new ArrayList();
                for (JsonElement jsonElement3 : jsonArray) {
                    JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                    String strDUI85 = jsonPrimitive3 != null ? JQAVH.dUI84(jsonPrimitive3) : null;
                    if (strDUI85 != null) {
                        arrayList3.add(strDUI85);
                    }
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            Object obj8 = obj.get("deprecated");
            JsonPrimitive jsonPrimitive4 = obj8 instanceof JsonPrimitive ? (JsonPrimitive) obj8 : null;
            return new BundleNodeContract(map, map2, map3, arrayList, jsonPrimitive4 != null ? JQAVH.dUI84(jsonPrimitive4) : null);
        }

        public final Map<String, BundleNodeContract> parseAll(JsonElement element) {
            JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
            if (jsonObject == null) {
                return MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                JsonObject jsonObject2 = value instanceof JsonObject ? (JsonObject) value : null;
                if (jsonObject2 == null) {
                    SprintLogger sprintLogger = SprintLogger.INSTANCE;
                    SprintLogger.Level level = SprintLogger.Level.WARN;
                    if (sprintLogger.isEnabled(level)) {
                        sprintLogger.log(level, "BundleNodeContract", "contracts['" + key + "'] is not an object — skipping");
                    }
                } else {
                    linkedHashMap.put(key, parse(jsonObject2));
                }
            }
            return linkedHashMap;
        }

        private Companion() {
        }
    }

    public BundleNodeContract() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BundleNodeContract copy$default(BundleNodeContract bundleNodeContract, Map map, Map map2, Map map3, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = bundleNodeContract.props;
        }
        if ((i10 & 2) != 0) {
            map2 = bundleNodeContract.local;
        }
        if ((i10 & 4) != 0) {
            map3 = bundleNodeContract.events;
        }
        if ((i10 & 8) != 0) {
            list = bundleNodeContract.exposes;
        }
        if ((i10 & 16) != 0) {
            str = bundleNodeContract.deprecated;
        }
        String str2 = str;
        Map map4 = map3;
        return bundleNodeContract.copy(map, map2, map4, list, str2);
    }

    public final Map<String, BundlePropSpec> component1() {
        return this.props;
    }

    public final Map<String, JsonElement> component2() {
        return this.local;
    }

    public final Map<String, JsonElement> component3() {
        return this.events;
    }

    public final List<String> component4() {
        return this.exposes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeprecated() {
        return this.deprecated;
    }

    public final BundleNodeContract copy(Map<String, BundlePropSpec> props, Map<String, ? extends JsonElement> local, Map<String, ? extends JsonElement> events, List<String> exposes, String deprecated) {
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(events, "events");
        return new BundleNodeContract(props, local, events, exposes, deprecated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleNodeContract)) {
            return false;
        }
        BundleNodeContract bundleNodeContract = (BundleNodeContract) other;
        return Intrinsics.areEqual(this.props, bundleNodeContract.props) && Intrinsics.areEqual(this.local, bundleNodeContract.local) && Intrinsics.areEqual(this.events, bundleNodeContract.events) && Intrinsics.areEqual(this.exposes, bundleNodeContract.exposes) && Intrinsics.areEqual(this.deprecated, bundleNodeContract.deprecated);
    }

    public final String getDeprecated() {
        return this.deprecated;
    }

    public final Map<String, JsonElement> getEvents() {
        return this.events;
    }

    public final List<String> getExposes() {
        return this.exposes;
    }

    public final Map<String, JsonElement> getLocal() {
        return this.local;
    }

    public final Map<String, BundlePropSpec> getProps() {
        return this.props;
    }

    public int hashCode() {
        int iHashCode = ((((this.props.hashCode() * 31) + this.local.hashCode()) * 31) + this.events.hashCode()) * 31;
        List<String> list = this.exposes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.deprecated;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "BundleNodeContract(props=" + this.props + ", local=" + this.local + ", events=" + this.events + ", exposes=" + this.exposes + ", deprecated=" + this.deprecated + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BundleNodeContract(Map<String, BundlePropSpec> props, Map<String, ? extends JsonElement> local, Map<String, ? extends JsonElement> events, List<String> list, String str) {
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(events, "events");
        this.props = props;
        this.local = local;
        this.events = events;
        this.exposes = list;
        this.deprecated = str;
    }

    public /* synthetic */ BundleNodeContract(Map map, Map map2, Map map3, List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? MapsKt.emptyMap() : map, (i10 & 2) != 0 ? MapsKt.emptyMap() : map2, (i10 & 4) != 0 ? MapsKt.emptyMap() : map3, (i10 & 8) != 0 ? null : list, (i10 & 16) != 0 ? null : str);
    }
}
