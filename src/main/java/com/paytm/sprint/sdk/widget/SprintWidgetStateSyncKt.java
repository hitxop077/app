package com.paytm.sprint.sdk.widget;

import Db.JQAVH;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0000\u001a\u000e\u0010\u0007\u001a\u00020\b*\u0004\u0018\u00010\u0006H\u0002¨\u0006\t"}, d2 = {"mergeWidgetState", "", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "state", "", "", "", "toStateJsonElement", "Lkotlinx/serialization/json/JsonElement;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintWidgetStateSyncKt {
    public static final void mergeWidgetState(BindsValue bindsValue, Map<String, ? extends Object> state) {
        Intrinsics.checkNotNullParameter(bindsValue, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.isEmpty()) {
            return;
        }
        try {
            JsonElement jsonRoot = bindsValue.getJsonRoot();
            JsonObject jsonObject = jsonRoot instanceof JsonObject ? (JsonObject) jsonRoot : null;
            if (jsonObject == null) {
                jsonObject = new JsonObject(MapsKt.emptyMap());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(state.size()));
            for (Object obj : state.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj).getKey(), toStateJsonElement(((Map.Entry) obj).getValue()));
            }
            BindsValue.setJsonData$default(bindsValue, (JsonElement) new JsonObject(MapsKt.plus(jsonObject, linkedHashMap)), false, false, 4, (Object) null);
        } catch (Exception unused) {
        }
    }

    private static final JsonElement toStateJsonElement(Object obj) {
        if (obj == null) {
            return JsonNull.INSTANCE;
        }
        if (obj instanceof Boolean) {
            return JQAVH.eszJ2B0a((Boolean) obj);
        }
        if (obj instanceof Number) {
            return JQAVH.aXYSYCVY((Number) obj);
        }
        return obj instanceof String ? JQAVH.eLbhX59K((String) obj) : JQAVH.eLbhX59K(obj.toString());
    }
}
