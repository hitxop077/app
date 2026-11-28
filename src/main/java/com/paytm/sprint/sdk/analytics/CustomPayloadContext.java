package com.paytm.sprint.sdk.analytics;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0015\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010E\u001a\u00020\u0016HÆ\u0003J«\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016HÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u000201HÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010.\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b/\u0010%R\u0013\u00100\u001a\u0004\u0018\u0001018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u0001018F¢\u0006\u0006\u001a\u0004\b5\u00103R\u0013\u00106\u001a\u0004\u0018\u0001018F¢\u0006\u0006\u001a\u0004\b7\u00103¨\u0006L"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;", "", "payloadTag", "", "eventType", "eventName", "timestamp", "", "componentId", "componentType", "componentPath", "interactionData", "Lcom/paytm/sprint/sdk/analytics/InteractionData;", "dataJson", "Lkotlinx/serialization/json/JsonElement;", "configProperties", "", "screenUrl", "pageContext", "itemScope", "Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;", "rawState", "Lcom/paytm/sprint/sdk/analytics/AnalyticsState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/InteractionData;Lkotlinx/serialization/json/JsonElement;Ljava/util/Map;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;Lcom/paytm/sprint/sdk/analytics/AnalyticsState;)V", "getPayloadTag", "()Ljava/lang/String;", "getEventType", "getEventName", "getTimestamp", "()J", "getComponentId", "getComponentType", "getComponentPath", "getInteractionData", "()Lcom/paytm/sprint/sdk/analytics/InteractionData;", "getDataJson", "()Lkotlinx/serialization/json/JsonElement;", "getConfigProperties", "()Ljava/util/Map;", "getScreenUrl", "getPageContext", "getItemScope", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsItemScope;", "getRawState", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsState;", "parentItem", "getParentItem", "parentItemIndex", "", "getParentItemIndex", "()Ljava/lang/Integer;", "parentItemCount", "getParentItemCount", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "getItemCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CustomPayloadContext {
    public static final int $stable = 8;
    private final String componentId;
    private final String componentPath;
    private final String componentType;
    private final Map<String, String> configProperties;
    private final JsonElement dataJson;
    private final String eventName;
    private final String eventType;
    private final InteractionData interactionData;
    private final AnalyticsItemScope itemScope;
    private final JsonElement pageContext;
    private final String payloadTag;
    private final AnalyticsState rawState;
    private final String screenUrl;
    private final long timestamp;

    public CustomPayloadContext(String payloadTag, String eventType, String eventName, long j10, String str, String componentType, String componentPath, InteractionData interactionData, JsonElement jsonElement, Map<String, String> map, String str2, JsonElement jsonElement2, AnalyticsItemScope analyticsItemScope, AnalyticsState rawState) {
        Intrinsics.checkNotNullParameter(payloadTag, "payloadTag");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(componentPath, "componentPath");
        Intrinsics.checkNotNullParameter(interactionData, "interactionData");
        Intrinsics.checkNotNullParameter(map, LwAUqfUpxBRxY.AScyUpxOJDIw);
        Intrinsics.checkNotNullParameter(rawState, "rawState");
        this.payloadTag = payloadTag;
        this.eventType = eventType;
        this.eventName = eventName;
        this.timestamp = j10;
        this.componentId = str;
        this.componentType = componentType;
        this.componentPath = componentPath;
        this.interactionData = interactionData;
        this.dataJson = jsonElement;
        this.configProperties = map;
        this.screenUrl = str2;
        this.pageContext = jsonElement2;
        this.itemScope = analyticsItemScope;
        this.rawState = rawState;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayloadTag() {
        return this.payloadTag;
    }

    public final Map<String, String> component10() {
        return this.configProperties;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getScreenUrl() {
        return this.screenUrl;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final JsonElement getPageContext() {
        return this.pageContext;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final AnalyticsItemScope getItemScope() {
        return this.itemScope;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final AnalyticsState getRawState() {
        return this.rawState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getComponentType() {
        return this.componentType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getComponentPath() {
        return this.componentPath;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final InteractionData getInteractionData() {
        return this.interactionData;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final JsonElement getDataJson() {
        return this.dataJson;
    }

    public final CustomPayloadContext copy(String payloadTag, String eventType, String eventName, long timestamp, String componentId, String componentType, String componentPath, InteractionData interactionData, JsonElement dataJson, Map<String, String> configProperties, String screenUrl, JsonElement pageContext, AnalyticsItemScope itemScope, AnalyticsState rawState) {
        Intrinsics.checkNotNullParameter(payloadTag, "payloadTag");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(componentPath, "componentPath");
        Intrinsics.checkNotNullParameter(interactionData, "interactionData");
        Intrinsics.checkNotNullParameter(configProperties, "configProperties");
        Intrinsics.checkNotNullParameter(rawState, "rawState");
        return new CustomPayloadContext(payloadTag, eventType, eventName, timestamp, componentId, componentType, componentPath, interactionData, dataJson, configProperties, screenUrl, pageContext, itemScope, rawState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomPayloadContext)) {
            return false;
        }
        CustomPayloadContext customPayloadContext = (CustomPayloadContext) other;
        return Intrinsics.areEqual(this.payloadTag, customPayloadContext.payloadTag) && Intrinsics.areEqual(this.eventType, customPayloadContext.eventType) && Intrinsics.areEqual(this.eventName, customPayloadContext.eventName) && this.timestamp == customPayloadContext.timestamp && Intrinsics.areEqual(this.componentId, customPayloadContext.componentId) && Intrinsics.areEqual(this.componentType, customPayloadContext.componentType) && Intrinsics.areEqual(this.componentPath, customPayloadContext.componentPath) && Intrinsics.areEqual(this.interactionData, customPayloadContext.interactionData) && Intrinsics.areEqual(this.dataJson, customPayloadContext.dataJson) && Intrinsics.areEqual(this.configProperties, customPayloadContext.configProperties) && Intrinsics.areEqual(this.screenUrl, customPayloadContext.screenUrl) && Intrinsics.areEqual(this.pageContext, customPayloadContext.pageContext) && Intrinsics.areEqual(this.itemScope, customPayloadContext.itemScope) && Intrinsics.areEqual(this.rawState, customPayloadContext.rawState);
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final String getComponentPath() {
        return this.componentPath;
    }

    public final String getComponentType() {
        return this.componentType;
    }

    public final Map<String, String> getConfigProperties() {
        return this.configProperties;
    }

    public final JsonElement getDataJson() {
        return this.dataJson;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final InteractionData getInteractionData() {
        return this.interactionData;
    }

    public final Integer getItemCount() {
        AnalyticsItemScope analyticsItemScope = this.itemScope;
        if (analyticsItemScope != null) {
            return analyticsItemScope.getItemCount();
        }
        return null;
    }

    public final AnalyticsItemScope getItemScope() {
        return this.itemScope;
    }

    public final JsonElement getPageContext() {
        return this.pageContext;
    }

    public final JsonElement getParentItem() {
        AnalyticsItemScope analyticsItemScope = this.itemScope;
        if (analyticsItemScope != null) {
            return analyticsItemScope.getParentItem();
        }
        return null;
    }

    public final Integer getParentItemCount() {
        AnalyticsItemScope analyticsItemScope = this.itemScope;
        if (analyticsItemScope != null) {
            return analyticsItemScope.getParentItemCount();
        }
        return null;
    }

    public final Integer getParentItemIndex() {
        AnalyticsItemScope analyticsItemScope = this.itemScope;
        if (analyticsItemScope != null) {
            return analyticsItemScope.getParentItemIndex();
        }
        return null;
    }

    public final String getPayloadTag() {
        return this.payloadTag;
    }

    public final AnalyticsState getRawState() {
        return this.rawState;
    }

    public final String getScreenUrl() {
        return this.screenUrl;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = ((((((this.payloadTag.hashCode() * 31) + this.eventType.hashCode()) * 31) + this.eventName.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31;
        String str = this.componentId;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.componentType.hashCode()) * 31) + this.componentPath.hashCode()) * 31) + this.interactionData.hashCode()) * 31;
        JsonElement jsonElement = this.dataJson;
        int iHashCode3 = (((iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31) + this.configProperties.hashCode()) * 31;
        String str2 = this.screenUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonElement jsonElement2 = this.pageContext;
        int iHashCode5 = (iHashCode4 + (jsonElement2 == null ? 0 : jsonElement2.hashCode())) * 31;
        AnalyticsItemScope analyticsItemScope = this.itemScope;
        return ((iHashCode5 + (analyticsItemScope != null ? analyticsItemScope.hashCode() : 0)) * 31) + this.rawState.hashCode();
    }

    public String toString() {
        return "CustomPayloadContext(payloadTag=" + this.payloadTag + ", eventType=" + this.eventType + ", eventName=" + this.eventName + ", timestamp=" + this.timestamp + ", componentId=" + this.componentId + ", componentType=" + this.componentType + ", componentPath=" + this.componentPath + ", interactionData=" + this.interactionData + ", dataJson=" + this.dataJson + ", configProperties=" + this.configProperties + ", screenUrl=" + this.screenUrl + ", pageContext=" + this.pageContext + ", itemScope=" + this.itemScope + ", rawState=" + this.rawState + ")";
    }

    public /* synthetic */ CustomPayloadContext(String str, String str2, String str3, long j10, String str4, String str5, String str6, InteractionData interactionData, JsonElement jsonElement, Map map, String str7, JsonElement jsonElement2, AnalyticsItemScope analyticsItemScope, AnalyticsState analyticsState, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j10, str4, str5, str6, interactionData, jsonElement, map, str7, jsonElement2, (i10 & 4096) != 0 ? null : analyticsItemScope, analyticsState);
    }
}
