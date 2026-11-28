package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b\u0012\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\bHÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b%\u0010&J\u008e\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010\u001dR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b9\u0010\u001fR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010!R)\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\b8\u0006¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\b<\u0010\u001fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010=\u001a\u0004\b>\u0010$R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010?\u001a\u0004\b@\u0010&¨\u0006A"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeParams;", "", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "component", "Landroidx/compose/ui/JQAVH;", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindsValue", "", "", "data", "Lkotlin/Function1;", "", "onClickHandler", "Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;", "", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "eventActions", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "actionDispatcher", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;Landroidx/compose/ui/JQAVH;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlinx/coroutines/QLaNltKD;)V", "component1", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "component2", "()Landroidx/compose/ui/JQAVH;", "component3", "()Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "component4", "()Ljava/util/Map;", "component5", "()Lkotlin/jvm/functions/Function1;", "component6", "component7", "()Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "component8", "()Lkotlinx/coroutines/QLaNltKD;", "copy", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;Landroidx/compose/ui/JQAVH;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeParams;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Custom;", "getComponent", "Landroidx/compose/ui/JQAVH;", "getModifier", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "getBindsValue", "Ljava/util/Map;", "getData", "Lkotlin/jvm/functions/Function1;", "getOnClickHandler", "getEventActions", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "getActionDispatcher", "Lkotlinx/coroutines/QLaNltKD;", "getCoroutineScope", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CustomNodeParams {
    public static final int $stable = 8;
    private final ActionDispatcher actionDispatcher;
    private final BindsValue bindsValue;
    private final LayoutComponent.Custom component;
    private final kotlinx.coroutines.QLaNltKD coroutineScope;
    private final Map<String, String> data;
    private final Map<ActionEvent, List<Action>> eventActions;
    private final androidx.compose.ui.JQAVH modifier;
    private final Function1<String, Unit> onClickHandler;

    /* JADX WARN: Multi-variable type inference failed */
    public CustomNodeParams(LayoutComponent.Custom component, androidx.compose.ui.JQAVH modifier, BindsValue bindsValue, Map<String, String> data, Function1<? super String, Unit> onClickHandler, Map<ActionEvent, ? extends List<? extends Action>> eventActions, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(bindsValue, "bindsValue");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClickHandler, "onClickHandler");
        Intrinsics.checkNotNullParameter(eventActions, "eventActions");
        this.component = component;
        this.modifier = modifier;
        this.bindsValue = bindsValue;
        this.data = data;
        this.onClickHandler = onClickHandler;
        this.eventActions = eventActions;
        this.actionDispatcher = actionDispatcher;
        this.coroutineScope = qLaNltKD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomNodeParams copy$default(CustomNodeParams customNodeParams, LayoutComponent.Custom custom, androidx.compose.ui.JQAVH jqavh, BindsValue bindsValue, Map map, Function1 function1, Map map2, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            custom = customNodeParams.component;
        }
        if ((i10 & 2) != 0) {
            jqavh = customNodeParams.modifier;
        }
        if ((i10 & 4) != 0) {
            bindsValue = customNodeParams.bindsValue;
        }
        if ((i10 & 8) != 0) {
            map = customNodeParams.data;
        }
        if ((i10 & 16) != 0) {
            function1 = customNodeParams.onClickHandler;
        }
        if ((i10 & 32) != 0) {
            map2 = customNodeParams.eventActions;
        }
        if ((i10 & 64) != 0) {
            actionDispatcher = customNodeParams.actionDispatcher;
        }
        if ((i10 & 128) != 0) {
            qLaNltKD = customNodeParams.coroutineScope;
        }
        ActionDispatcher actionDispatcher2 = actionDispatcher;
        kotlinx.coroutines.QLaNltKD qLaNltKD2 = qLaNltKD;
        Function1 function2 = function1;
        Map map3 = map2;
        return customNodeParams.copy(custom, jqavh, bindsValue, map, function2, map3, actionDispatcher2, qLaNltKD2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LayoutComponent.Custom getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final androidx.compose.ui.JQAVH getModifier() {
        return this.modifier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BindsValue getBindsValue() {
        return this.bindsValue;
    }

    public final Map<String, String> component4() {
        return this.data;
    }

    public final Function1<String, Unit> component5() {
        return this.onClickHandler;
    }

    public final Map<ActionEvent, List<Action>> component6() {
        return this.eventActions;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ActionDispatcher getActionDispatcher() {
        return this.actionDispatcher;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final kotlinx.coroutines.QLaNltKD getCoroutineScope() {
        return this.coroutineScope;
    }

    public final CustomNodeParams copy(LayoutComponent.Custom component, androidx.compose.ui.JQAVH modifier, BindsValue bindsValue, Map<String, String> data, Function1<? super String, Unit> onClickHandler, Map<ActionEvent, ? extends List<? extends Action>> eventActions, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(bindsValue, "bindsValue");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClickHandler, "onClickHandler");
        Intrinsics.checkNotNullParameter(eventActions, "eventActions");
        return new CustomNodeParams(component, modifier, bindsValue, data, onClickHandler, eventActions, actionDispatcher, coroutineScope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomNodeParams)) {
            return false;
        }
        CustomNodeParams customNodeParams = (CustomNodeParams) other;
        return Intrinsics.areEqual(this.component, customNodeParams.component) && Intrinsics.areEqual(this.modifier, customNodeParams.modifier) && Intrinsics.areEqual(this.bindsValue, customNodeParams.bindsValue) && Intrinsics.areEqual(this.data, customNodeParams.data) && Intrinsics.areEqual(this.onClickHandler, customNodeParams.onClickHandler) && Intrinsics.areEqual(this.eventActions, customNodeParams.eventActions) && Intrinsics.areEqual(this.actionDispatcher, customNodeParams.actionDispatcher) && Intrinsics.areEqual(this.coroutineScope, customNodeParams.coroutineScope);
    }

    public final ActionDispatcher getActionDispatcher() {
        return this.actionDispatcher;
    }

    public final BindsValue getBindsValue() {
        return this.bindsValue;
    }

    public final LayoutComponent.Custom getComponent() {
        return this.component;
    }

    public final kotlinx.coroutines.QLaNltKD getCoroutineScope() {
        return this.coroutineScope;
    }

    public final Map<String, String> getData() {
        return this.data;
    }

    public final Map<ActionEvent, List<Action>> getEventActions() {
        return this.eventActions;
    }

    public final androidx.compose.ui.JQAVH getModifier() {
        return this.modifier;
    }

    public final Function1<String, Unit> getOnClickHandler() {
        return this.onClickHandler;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.component.hashCode() * 31) + this.modifier.hashCode()) * 31) + this.bindsValue.hashCode()) * 31) + this.data.hashCode()) * 31) + this.onClickHandler.hashCode()) * 31) + this.eventActions.hashCode()) * 31;
        ActionDispatcher actionDispatcher = this.actionDispatcher;
        int iHashCode2 = (iHashCode + (actionDispatcher == null ? 0 : actionDispatcher.hashCode())) * 31;
        kotlinx.coroutines.QLaNltKD qLaNltKD = this.coroutineScope;
        return iHashCode2 + (qLaNltKD != null ? qLaNltKD.hashCode() : 0);
    }

    public String toString() {
        return "CustomNodeParams(component=" + this.component + ", modifier=" + this.modifier + ", bindsValue=" + this.bindsValue + ", data=" + this.data + ", onClickHandler=" + this.onClickHandler + ", eventActions=" + this.eventActions + ", actionDispatcher=" + this.actionDispatcher + ", coroutineScope=" + this.coroutineScope + ")";
    }

    public /* synthetic */ CustomNodeParams(LayoutComponent.Custom custom, androidx.compose.ui.JQAVH jqavh, BindsValue bindsValue, Map map, Function1 function1, Map map2, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(custom, jqavh, bindsValue, map, function1, (i10 & 32) != 0 ? MapsKt.emptyMap() : map2, (i10 & 64) != 0 ? null : actionDispatcher, (i10 & 128) != 0 ? null : qLaNltKD);
    }
}
