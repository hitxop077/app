package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.actions.ActionParser;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\"\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LazyListScrollPolicy;", "", "<init>", "()V", "shouldTrackScroll", "", "list", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "actionDispatcherPresent", "scrollInteractionValue", "", "", "", "position", "delta", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyListScrollPolicy {
    public static final int $stable = 0;
    public static final LazyListScrollPolicy INSTANCE = new LazyListScrollPolicy();

    private LazyListScrollPolicy() {
    }

    public final Map<String, Integer> scrollInteractionValue(int position, int delta) {
        return MapsKt.mapOf(TuplesKt.to("position", Integer.valueOf(position)), TuplesKt.to("delta", Integer.valueOf(delta)));
    }

    public final boolean shouldTrackScroll(LayoutComponent.LazyList list, BindsValue bindValue, boolean actionDispatcherPresent) {
        JsonElement eventActions;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        if (!list.getUseLazy() || !actionDispatcherPresent || (eventActions = list.getEventActions()) == null) {
            return false;
        }
        List<Action> list2 = ActionParser.INSTANCE.parseEventActions(DataProviderResolutionEngine.INSTANCE.resolveJsonTemplates(eventActions, bindValue)).get(ActionEvent.ON_SCROLL);
        return list2 != null && (list2.isEmpty() ^ true);
    }
}
