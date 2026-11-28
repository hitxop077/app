package com.paytm.sprint.sdk.sdui.engine;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\f"}, d2 = {"SPRINT_PARENT_ITEM_KEYWORD", "", "DEFAULT_STATE_ONLY_JSON_KEYS", "", "getDEFAULT_STATE_ONLY_JSON_KEYS", "()Ljava/util/Set;", "jsonGraphShouldBumpForStateMerge", "", "oldRoot", "Lkotlinx/serialization/json/JsonElement;", "newRoot", "stateOnlyKeys", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BindsValueKt {
    private static final Set<String> DEFAULT_STATE_ONLY_JSON_KEYS = SetsKt.setOf((Object[]) new String[]{"to_mobile_search_query", "to_mobile_ime_is_number", "ime_switch_visible", "send_money_search"});
    public static final String SPRINT_PARENT_ITEM_KEYWORD = "sprintParentItem";

    public static final Set<String> getDEFAULT_STATE_ONLY_JSON_KEYS() {
        return DEFAULT_STATE_ONLY_JSON_KEYS;
    }

    public static final boolean jsonGraphShouldBumpForStateMerge(JsonElement jsonElement, JsonElement newRoot, Set<String> stateOnlyKeys) {
        Intrinsics.checkNotNullParameter(newRoot, "newRoot");
        Intrinsics.checkNotNullParameter(stateOnlyKeys, "stateOnlyKeys");
        if (jsonElement == null) {
            return true;
        }
        if (!(jsonElement instanceof JsonObject) || !(newRoot instanceof JsonObject)) {
            return !Intrinsics.areEqual(jsonElement, newRoot);
        }
        JsonObject jsonObject = (JsonObject) jsonElement;
        JsonObject jsonObject2 = (JsonObject) newRoot;
        for (String str : SetsKt.plus((Set) jsonObject.keySet(), (Iterable) jsonObject2.keySet())) {
            if (!Intrinsics.areEqual(jsonObject.get(str), jsonObject2.get(str)) && !stateOnlyKeys.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean jsonGraphShouldBumpForStateMerge$default(JsonElement jsonElement, JsonElement jsonElement2, Set set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = DEFAULT_STATE_ONLY_JSON_KEYS;
        }
        return jsonGraphShouldBumpForStateMerge(jsonElement, jsonElement2, set);
    }
}
