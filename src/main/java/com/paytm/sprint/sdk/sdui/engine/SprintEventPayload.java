package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.SprintEventSink;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bBK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bJ\u001a\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SprintEventPayload;", "", "name", "", "sourceId", "sourceType", "value", "fields", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getSourceId", "getSourceType", "getValue", "getFields", "()Ljava/util/Map;", "applyTo", "", "overlay", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "toValues", "overlayOn", "parent", "eventSink", "Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintEventPayload {
    public static final String KEY_NAME = "event.name";
    public static final String KEY_SOURCE_ID = "event.source.id";
    public static final String KEY_SOURCE_TYPE = "event.source.type";
    public static final String KEY_VALUE = "event.value";
    public static final String PREFIX = "event.";
    private final Map<String, Object> fields;
    private final String name;
    private final String sourceId;
    private final String sourceType;
    private final String value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Db.AAnYcst lenientJson = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.L6ItbIS
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SprintEventPayload.lenientJson$lambda$2((Db.N1vNRFSd) obj);
        }
    }, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SprintEventPayload$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonPrimitive;", "p", "primitiveValue", "(Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Object;", "", "raw", "Lkotlinx/serialization/json/JsonElement;", "parseJsonOrNull", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "name", "", "payload", "sourceId", "sourceType", "Lcom/paytm/sprint/sdk/sdui/engine/SprintEventPayload;", "fromStringMap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/sprint/sdk/sdui/engine/SprintEventPayload;", "", "out", "key", "element", "", "flattenInto", "(Ljava/util/Map;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)V", "PREFIX", "Ljava/lang/String;", "KEY_NAME", "KEY_SOURCE_ID", "KEY_SOURCE_TYPE", "KEY_VALUE", "LDb/AAnYcst;", "lenientJson", "LDb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SprintEventPayload fromStringMap$default(Companion companion, String str, Map map, String str2, String str3, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            return companion.fromStringMap(str, map, str2, str3);
        }

        private final JsonElement parseJsonOrNull(String raw) {
            Object objM429constructorimpl;
            String string = StringsKt.trim((CharSequence) raw).toString();
            if ((!StringsKt.startsWith$default(string, "{", false, 2, (Object) null) || !StringsKt.endsWith$default(string, "}", false, 2, (Object) null)) && (!StringsKt.startsWith$default(string, "[", false, 2, (Object) null) || !StringsKt.endsWith$default(string, "]", false, 2, (Object) null))) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(SprintEventPayload.lenientJson.oZ7qYn(string));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return (JsonElement) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }

        private final Object primitiveValue(JsonPrimitive p10) {
            if (p10.qLLw0g()) {
                return p10.dUI84();
            }
            Boolean boolOsx7Pl0E = Db.JQAVH.osx7Pl0E(p10);
            if (boolOsx7Pl0E != null) {
                return boolOsx7Pl0E;
            }
            Long lRtsRj = Db.JQAVH.rtsRj(p10);
            if (lRtsRj != null) {
                return Long.valueOf(lRtsRj.longValue());
            }
            Double dRjljd6i = Db.JQAVH.rjljd6i(p10);
            return dRjljd6i != null ? Double.valueOf(dRjljd6i.doubleValue()) : p10.dUI84();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void flattenInto(Map<String, Object> out, String key, JsonElement element) {
            Intrinsics.checkNotNullParameter(out, "out");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(element, "element");
            if (element instanceof JsonObject) {
                for (Map.Entry entry : ((Map) element).entrySet()) {
                    String str = (String) entry.getKey();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    SprintEventPayload.INSTANCE.flattenInto(out, key + "." + str, jsonElement);
                }
                return;
            }
            if (!(element instanceof JsonArray)) {
                if (element instanceof JsonPrimitive) {
                    out.put(key, primitiveValue((JsonPrimitive) element));
                    return;
                } else {
                    if (!Intrinsics.areEqual(element, JsonNull.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    out.put(key, "");
                    return;
                }
            }
            int i10 = 0;
            for (Object obj : (Iterable) element) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SprintEventPayload.INSTANCE.flattenInto(out, key + "." + i10, (JsonElement) obj);
                i10 = i11;
            }
        }

        public final SprintEventPayload fromStringMap(String name, Map<String, String> payload, String sourceId, String sourceType) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(payload, "payload");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : payload.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Companion companion = SprintEventPayload.INSTANCE;
                JsonElement jsonOrNull = companion.parseJsonOrNull(value);
                if (jsonOrNull == null) {
                    jsonOrNull = Db.JQAVH.eLbhX59K(value);
                }
                companion.flattenInto(linkedHashMap, key, jsonOrNull);
            }
            return new SprintEventPayload(name, sourceId, sourceType, payload.get("value"), linkedHashMap);
        }

        private Companion() {
        }
    }

    public SprintEventPayload(String name, String str, String str2, String str3, Map<String, ? extends Object> fields) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fields, "fields");
        this.name = name;
        this.sourceId = str;
        this.sourceType = str2;
        this.value = str3;
        this.fields = fields;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lenientJson$lambda$2(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.dUI84(true);
        Json.osx7Pl0E(true);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ BindsValue overlayOn$default(SprintEventPayload sprintEventPayload, BindsValue bindsValue, SprintEventSink sprintEventSink, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            sprintEventSink = null;
        }
        return sprintEventPayload.overlayOn(bindsValue, sprintEventSink);
    }

    public final void applyTo(BindsValue overlay) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        overlay.setValues(toValues());
    }

    public final Map<String, Object> getFields() {
        return this.fields;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public final String getValue() {
        return this.value;
    }

    public final BindsValue overlayOn(BindsValue parent, SprintEventSink eventSink) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        BindsValue bindsValue = new BindsValue(parent, null, null, null, null, null, 62, null);
        applyTo(bindsValue);
        Map<String, Object> mapInstanceLocalSnapshot = parent.instanceLocalSnapshot();
        if (!mapInstanceLocalSnapshot.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapInstanceLocalSnapshot.size()));
            Iterator<T> it2 = mapInstanceLocalSnapshot.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put("event." + ((String) entry.getKey()), entry.getValue());
            }
            bindsValue.setValues(linkedHashMap);
        }
        bindsValue.setEventSink(eventSink);
        return bindsValue;
    }

    public final Map<String, Object> toValues() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(KEY_NAME, this.name);
        String str = this.sourceId;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put(KEY_SOURCE_ID, str);
        String str2 = this.sourceType;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put(KEY_SOURCE_TYPE, str2);
        String str3 = this.value;
        linkedHashMap.put(KEY_VALUE, str3 != null ? str3 : "");
        for (Map.Entry<String, Object> entry : this.fields.entrySet()) {
            String key = entry.getKey();
            linkedHashMap.put("event." + key, entry.getValue());
        }
        return linkedHashMap;
    }

    public /* synthetic */ SprintEventPayload(String str, String str2, String str3, String str4, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? MapsKt.emptyMap() : map);
    }
}
