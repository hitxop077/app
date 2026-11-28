package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.SprintScreenStateHolder;
import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B¹\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00020\u0011\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00150\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u000b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010%J\u001f\u0010(\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\n2\u0006\u0010'\u001a\u00020#H\u0017¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010.R&\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010/R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00150\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00100R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00101R\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00102R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00103R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00104R\u0014\u00107\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/NestedWindowedItemProvider;", "Landroidx/compose/foundation/lazy/layout/JmXmcSi;", "", "Lkotlinx/serialization/json/JsonElement;", "items", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "component", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindValue", "Lkotlin/Function1;", "", "", "keyOf", "contentTypeOf", "", "hasItemClick", "hasItemLongPress", "", "Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "listEventActions", "", "onClickHandler", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "actionDispatcher", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "componentPath", "Lcom/paytm/sprint/sdk/SprintScreenStateHolder;", "stateHolder", "Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;", "analyticsEngine", "<init>", "(Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZLjava/util/Map;Lkotlin/jvm/functions/Function1;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlinx/coroutines/QLaNltKD;Ljava/lang/String;Lcom/paytm/sprint/sdk/SprintScreenStateHolder;Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;)V", "index", "", "getKey", "(I)Ljava/lang/Object;", "getContentType", "key", "Item", "(ILjava/lang/Object;Landroidx/compose/runtime/SFMiYa;I)V", "Ljava/util/List;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "Lkotlin/jvm/functions/Function1;", "Z", "Ljava/util/Map;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "Lkotlinx/coroutines/QLaNltKD;", "Ljava/lang/String;", "Lcom/paytm/sprint/sdk/SprintScreenStateHolder;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;", "getItemCount", "()I", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class NestedWindowedItemProvider implements androidx.compose.foundation.lazy.layout.JmXmcSi {
    private final ActionDispatcher actionDispatcher;
    private final AnalyticsEngine analyticsEngine;
    private final BindsValue bindValue;
    private final LayoutComponent.LazyList component;
    private final String componentPath;
    private final Function1<Integer, String> contentTypeOf;
    private final kotlinx.coroutines.QLaNltKD coroutineScope;
    private final boolean hasItemClick;
    private final boolean hasItemLongPress;
    private final List<JsonElement> items;
    private final Function1<Integer, String> keyOf;
    private final Map<ActionEvent, List<Action>> listEventActions;
    private final Function1<String, Unit> onClickHandler;
    private final SprintScreenStateHolder stateHolder;

    /* JADX WARN: Multi-variable type inference failed */
    public NestedWindowedItemProvider(List<? extends JsonElement> items, LayoutComponent.LazyList component, BindsValue bindValue, Function1<? super Integer, String> keyOf, Function1<? super Integer, String> contentTypeOf, boolean z10, boolean z11, Map<ActionEvent, ? extends List<? extends Action>> listEventActions, Function1<? super String, Unit> onClickHandler, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD coroutineScope, String componentPath, SprintScreenStateHolder sprintScreenStateHolder, AnalyticsEngine analyticsEngine) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        Intrinsics.checkNotNullParameter(keyOf, "keyOf");
        Intrinsics.checkNotNullParameter(contentTypeOf, "contentTypeOf");
        Intrinsics.checkNotNullParameter(listEventActions, "listEventActions");
        Intrinsics.checkNotNullParameter(onClickHandler, "onClickHandler");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(componentPath, "componentPath");
        this.items = items;
        this.component = component;
        this.bindValue = bindValue;
        this.keyOf = keyOf;
        this.contentTypeOf = contentTypeOf;
        this.hasItemClick = z10;
        this.hasItemLongPress = z11;
        this.listEventActions = listEventActions;
        this.onClickHandler = onClickHandler;
        this.actionDispatcher = actionDispatcher;
        this.coroutineScope = coroutineScope;
        this.componentPath = componentPath;
        this.stateHolder = sprintScreenStateHolder;
        this.analyticsEngine = analyticsEngine;
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public void Item(int i10, Object key, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        Intrinsics.checkNotNullParameter(key, "key");
        sFMiYa.rJCQt16(268476852);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(268476852, i11, -1, "com.paytm.sprint.sdk.sdui.engine.NestedWindowedItemProvider.Item (DynamicLayout.kt:4423)");
        }
        JsonElement jsonElement = this.items.get(i10);
        LayoutComponent layoutComponent = (LayoutComponent) DynamicLayoutKt.resolveMultiTemplateItem(this.component.getItemTemplates(), this.component.getItemTypeKey(), this.component.getItemTypeExpr(), this.component.getItemTemplate(), jsonElement, this.bindValue).component1();
        if (layoutComponent != null) {
            int size = this.items.size();
            BindsValue bindsValue = this.bindValue;
            LayoutComponent.LazyList lazyList = this.component;
            DynamicLayoutKt.RenderLazyListItemBody(layoutComponent, jsonElement, i10, size, bindsValue, lazyList, lazyList.getItems(), this.hasItemClick, this.hasItemLongPress, this.listEventActions, this.onClickHandler, this.actionDispatcher, this.coroutineScope, this.componentPath, this.stateHolder, this.analyticsEngine, null, 0, sFMiYa, (i11 << 6) & 896, 0, 196608);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public Object getContentType(int index) {
        return this.contentTypeOf.invoke(Integer.valueOf(index));
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public /* bridge */ /* synthetic */ int getIndex(Object obj) {
        return super.getIndex(obj);
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.compose.foundation.lazy.layout.JmXmcSi
    public Object getKey(int index) {
        return this.keyOf.invoke(Integer.valueOf(index));
    }
}
