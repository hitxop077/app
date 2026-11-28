package com.paytm.sprint.sdk.analytics;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003Jt\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u000eHÖ\u0001J\t\u00105\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001f¨\u00066"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsState;", "", "eventType", "Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;", "component", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "analyticsConfig", "Lcom/paytm/sprint/sdk/analytics/EventConfig;", "dataJson", "Lkotlinx/serialization/json/JsonElement;", "interactionValue", "componentPath", "", "itemIndex", "", "itemScope", "Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;", "emitKeyGeneration", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/analytics/EventConfig;Lkotlinx/serialization/json/JsonElement;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;Ljava/lang/String;)V", "getEventType", "()Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;", "getComponent", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getAnalyticsConfig", "()Lcom/paytm/sprint/sdk/analytics/EventConfig;", "getDataJson", "()Lkotlinx/serialization/json/JsonElement;", "getInteractionValue", "()Ljava/lang/Object;", "getComponentPath", "()Ljava/lang/String;", "getItemIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItemScope", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;", "getEmitKeyGeneration", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionEvent;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/analytics/EventConfig;Lkotlinx/serialization/json/JsonElement;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;Ljava/lang/String;)Lcom/paytm/sprint/sdk/analytics/AnalyticsState;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnalyticsState {
    public static final int $stable = 8;
    private final EventConfig analyticsConfig;
    private final LayoutComponent component;
    private final String componentPath;
    private final JsonElement dataJson;
    private final String emitKeyGeneration;
    private final ActionEvent eventType;
    private final Object interactionValue;
    private final Integer itemIndex;
    private final AnalyticsItemScope itemScope;

    public AnalyticsState(ActionEvent eventType, LayoutComponent component, EventConfig eventConfig, JsonElement jsonElement, Object obj, String componentPath, Integer num, AnalyticsItemScope analyticsItemScope, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(componentPath, "componentPath");
        this.eventType = eventType;
        this.component = component;
        this.analyticsConfig = eventConfig;
        this.dataJson = jsonElement;
        this.interactionValue = obj;
        this.componentPath = componentPath;
        this.itemIndex = num;
        this.itemScope = analyticsItemScope;
        this.emitKeyGeneration = str;
    }

    public static /* synthetic */ AnalyticsState copy$default(AnalyticsState analyticsState, ActionEvent actionEvent, LayoutComponent layoutComponent, EventConfig eventConfig, JsonElement jsonElement, Object obj, String str, Integer num, AnalyticsItemScope analyticsItemScope, String str2, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            actionEvent = analyticsState.eventType;
        }
        if ((i10 & 2) != 0) {
            layoutComponent = analyticsState.component;
        }
        if ((i10 & 4) != 0) {
            eventConfig = analyticsState.analyticsConfig;
        }
        if ((i10 & 8) != 0) {
            jsonElement = analyticsState.dataJson;
        }
        if ((i10 & 16) != 0) {
            obj = analyticsState.interactionValue;
        }
        if ((i10 & 32) != 0) {
            str = analyticsState.componentPath;
        }
        if ((i10 & 64) != 0) {
            num = analyticsState.itemIndex;
        }
        if ((i10 & 128) != 0) {
            analyticsItemScope = analyticsState.itemScope;
        }
        if ((i10 & 256) != 0) {
            str2 = analyticsState.emitKeyGeneration;
        }
        AnalyticsItemScope analyticsItemScope2 = analyticsItemScope;
        String str3 = str2;
        String str4 = str;
        Integer num2 = num;
        Object obj3 = obj;
        EventConfig eventConfig2 = eventConfig;
        return analyticsState.copy(actionEvent, layoutComponent, eventConfig2, jsonElement, obj3, str4, num2, analyticsItemScope2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ActionEvent getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LayoutComponent getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EventConfig getAnalyticsConfig() {
        return this.analyticsConfig;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonElement getDataJson() {
        return this.dataJson;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getInteractionValue() {
        return this.interactionValue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getComponentPath() {
        return this.componentPath;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getItemIndex() {
        return this.itemIndex;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AnalyticsItemScope getItemScope() {
        return this.itemScope;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEmitKeyGeneration() {
        return this.emitKeyGeneration;
    }

    public final AnalyticsState copy(ActionEvent eventType, LayoutComponent component, EventConfig analyticsConfig, JsonElement dataJson, Object interactionValue, String componentPath, Integer itemIndex, AnalyticsItemScope itemScope, String emitKeyGeneration) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(componentPath, "componentPath");
        return new AnalyticsState(eventType, component, analyticsConfig, dataJson, interactionValue, componentPath, itemIndex, itemScope, emitKeyGeneration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsState)) {
            return false;
        }
        AnalyticsState analyticsState = (AnalyticsState) other;
        return this.eventType == analyticsState.eventType && Intrinsics.areEqual(this.component, analyticsState.component) && Intrinsics.areEqual(this.analyticsConfig, analyticsState.analyticsConfig) && Intrinsics.areEqual(this.dataJson, analyticsState.dataJson) && Intrinsics.areEqual(this.interactionValue, analyticsState.interactionValue) && Intrinsics.areEqual(this.componentPath, analyticsState.componentPath) && Intrinsics.areEqual(this.itemIndex, analyticsState.itemIndex) && Intrinsics.areEqual(this.itemScope, analyticsState.itemScope) && Intrinsics.areEqual(this.emitKeyGeneration, analyticsState.emitKeyGeneration);
    }

    public final EventConfig getAnalyticsConfig() {
        return this.analyticsConfig;
    }

    public final LayoutComponent getComponent() {
        return this.component;
    }

    public final String getComponentPath() {
        return this.componentPath;
    }

    public final JsonElement getDataJson() {
        return this.dataJson;
    }

    public final String getEmitKeyGeneration() {
        return this.emitKeyGeneration;
    }

    public final ActionEvent getEventType() {
        return this.eventType;
    }

    public final Object getInteractionValue() {
        return this.interactionValue;
    }

    public final Integer getItemIndex() {
        return this.itemIndex;
    }

    public final AnalyticsItemScope getItemScope() {
        return this.itemScope;
    }

    public int hashCode() {
        int iHashCode = ((this.eventType.hashCode() * 31) + this.component.hashCode()) * 31;
        EventConfig eventConfig = this.analyticsConfig;
        int iHashCode2 = (iHashCode + (eventConfig == null ? 0 : eventConfig.hashCode())) * 31;
        JsonElement jsonElement = this.dataJson;
        int iHashCode3 = (iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        Object obj = this.interactionValue;
        int iHashCode4 = (((iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31) + this.componentPath.hashCode()) * 31;
        Integer num = this.itemIndex;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        AnalyticsItemScope analyticsItemScope = this.itemScope;
        int iHashCode6 = (iHashCode5 + (analyticsItemScope == null ? 0 : analyticsItemScope.hashCode())) * 31;
        String str = this.emitKeyGeneration;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "AnalyticsState(eventType=" + this.eventType + ", component=" + this.component + ", analyticsConfig=" + this.analyticsConfig + ", dataJson=" + this.dataJson + ", interactionValue=" + this.interactionValue + ", componentPath=" + this.componentPath + ", itemIndex=" + this.itemIndex + ", itemScope=" + this.itemScope + ", emitKeyGeneration=" + this.emitKeyGeneration + ")";
    }

    public /* synthetic */ AnalyticsState(ActionEvent actionEvent, LayoutComponent layoutComponent, EventConfig eventConfig, JsonElement jsonElement, Object obj, String str, Integer num, AnalyticsItemScope analyticsItemScope, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionEvent, layoutComponent, eventConfig, jsonElement, obj, str, (i10 & 64) != 0 ? null : num, (i10 & 128) != 0 ? null : analyticsItemScope, (i10 & 256) != 0 ? null : str2);
    }
}
