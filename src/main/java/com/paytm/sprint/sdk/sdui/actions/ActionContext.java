package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011B_\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0012Jb\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jo\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;", "", "stateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "templateResolver", "Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;", "currentValue", "", "componentId", "formId", "eventPayload", "", "bindsValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "eventSink", "Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;)V", "(Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)V", "getStateProvider", "()Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "getTemplateResolver", "()Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;", "getCurrentValue", "()Ljava/lang/String;", "getComponentId", "getFormId", "getEventPayload", "()Ljava/util/Map;", "getBindsValue", "()Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "getEventSink", "()Lcom/paytm/sprint/sdk/sdui/actions/SprintEventSink;", "copy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ActionContext {
    public static final int $stable = 8;
    private final BindsValue bindsValue;
    private final String componentId;
    private final String currentValue;
    private final Map<String, String> eventPayload;
    private final SprintEventSink eventSink;
    private final String formId;
    private final StateProvider stateProvider;
    private final TemplateResolver templateResolver;

    public ActionContext(StateProvider stateProvider, TemplateResolver templateResolver, String str, String str2, String str3, Map<String, String> eventPayload, BindsValue bindsValue, SprintEventSink sprintEventSink) {
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(templateResolver, "templateResolver");
        Intrinsics.checkNotNullParameter(eventPayload, "eventPayload");
        this.stateProvider = stateProvider;
        this.templateResolver = templateResolver;
        this.currentValue = str;
        this.componentId = str2;
        this.formId = str3;
        this.eventPayload = eventPayload;
        this.bindsValue = bindsValue;
        this.eventSink = sprintEventSink;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActionContext copy$default(ActionContext actionContext, StateProvider stateProvider, TemplateResolver templateResolver, String str, String str2, String str3, Map map, BindsValue bindsValue, SprintEventSink sprintEventSink, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            stateProvider = actionContext.stateProvider;
        }
        if ((i10 & 2) != 0) {
            templateResolver = actionContext.templateResolver;
        }
        if ((i10 & 4) != 0) {
            str = actionContext.currentValue;
        }
        if ((i10 & 8) != 0) {
            str2 = actionContext.componentId;
        }
        if ((i10 & 16) != 0) {
            str3 = actionContext.formId;
        }
        if ((i10 & 32) != 0) {
            map = actionContext.eventPayload;
        }
        if ((i10 & 64) != 0) {
            bindsValue = actionContext.bindsValue;
        }
        if ((i10 & 128) != 0) {
            sprintEventSink = actionContext.eventSink;
        }
        BindsValue bindsValue2 = bindsValue;
        SprintEventSink sprintEventSink2 = sprintEventSink;
        String str4 = str3;
        Map map2 = map;
        return actionContext.copy(stateProvider, templateResolver, str, str2, str4, map2, bindsValue2, sprintEventSink2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StateProvider getStateProvider() {
        return this.stateProvider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TemplateResolver getTemplateResolver() {
        return this.templateResolver;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCurrentValue() {
        return this.currentValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFormId() {
        return this.formId;
    }

    public final Map<String, String> component6() {
        return this.eventPayload;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BindsValue getBindsValue() {
        return this.bindsValue;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SprintEventSink getEventSink() {
        return this.eventSink;
    }

    public final ActionContext copy(StateProvider stateProvider, TemplateResolver templateResolver, String currentValue, String componentId, String formId, Map<String, String> eventPayload, BindsValue bindsValue, SprintEventSink eventSink) {
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(templateResolver, "templateResolver");
        Intrinsics.checkNotNullParameter(eventPayload, "eventPayload");
        return new ActionContext(stateProvider, templateResolver, currentValue, componentId, formId, eventPayload, bindsValue, eventSink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionContext)) {
            return false;
        }
        ActionContext actionContext = (ActionContext) other;
        return Intrinsics.areEqual(this.stateProvider, actionContext.stateProvider) && Intrinsics.areEqual(this.templateResolver, actionContext.templateResolver) && Intrinsics.areEqual(this.currentValue, actionContext.currentValue) && Intrinsics.areEqual(this.componentId, actionContext.componentId) && Intrinsics.areEqual(this.formId, actionContext.formId) && Intrinsics.areEqual(this.eventPayload, actionContext.eventPayload) && Intrinsics.areEqual(this.bindsValue, actionContext.bindsValue) && Intrinsics.areEqual(this.eventSink, actionContext.eventSink);
    }

    public final BindsValue getBindsValue() {
        return this.bindsValue;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final String getCurrentValue() {
        return this.currentValue;
    }

    public final Map<String, String> getEventPayload() {
        return this.eventPayload;
    }

    public final SprintEventSink getEventSink() {
        return this.eventSink;
    }

    public final String getFormId() {
        return this.formId;
    }

    public final StateProvider getStateProvider() {
        return this.stateProvider;
    }

    public final TemplateResolver getTemplateResolver() {
        return this.templateResolver;
    }

    public int hashCode() {
        int iHashCode = ((this.stateProvider.hashCode() * 31) + this.templateResolver.hashCode()) * 31;
        String str = this.currentValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.componentId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formId;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.eventPayload.hashCode()) * 31;
        BindsValue bindsValue = this.bindsValue;
        int iHashCode5 = (iHashCode4 + (bindsValue == null ? 0 : bindsValue.hashCode())) * 31;
        SprintEventSink sprintEventSink = this.eventSink;
        return iHashCode5 + (sprintEventSink != null ? sprintEventSink.hashCode() : 0);
    }

    public String toString() {
        return "ActionContext(stateProvider=" + this.stateProvider + ", templateResolver=" + this.templateResolver + ", currentValue=" + this.currentValue + ", componentId=" + this.componentId + ", formId=" + this.formId + ", eventPayload=" + this.eventPayload + ", bindsValue=" + this.bindsValue + ", eventSink=" + this.eventSink + ")";
    }

    public static /* synthetic */ ActionContext copy$default(ActionContext actionContext, StateProvider stateProvider, TemplateResolver templateResolver, String str, String str2, String str3, Map map, BindsValue bindsValue, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            stateProvider = actionContext.stateProvider;
        }
        if ((i10 & 2) != 0) {
            templateResolver = actionContext.templateResolver;
        }
        if ((i10 & 4) != 0) {
            str = actionContext.currentValue;
        }
        if ((i10 & 8) != 0) {
            str2 = actionContext.componentId;
        }
        if ((i10 & 16) != 0) {
            str3 = actionContext.formId;
        }
        if ((i10 & 32) != 0) {
            map = actionContext.eventPayload;
        }
        if ((i10 & 64) != 0) {
            bindsValue = actionContext.bindsValue;
        }
        Map map2 = map;
        BindsValue bindsValue2 = bindsValue;
        String str4 = str3;
        String str5 = str;
        return actionContext.copy(stateProvider, templateResolver, str5, str2, str4, map2, bindsValue2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public final /* synthetic */ ActionContext copy(StateProvider stateProvider, TemplateResolver templateResolver, String currentValue, String componentId, String formId, Map eventPayload, BindsValue bindsValue) {
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(templateResolver, "templateResolver");
        Intrinsics.checkNotNullParameter(eventPayload, "eventPayload");
        return copy(stateProvider, templateResolver, currentValue, componentId, formId, eventPayload, bindsValue, this.eventSink);
    }

    public /* synthetic */ ActionContext(StateProvider stateProvider, TemplateResolver templateResolver, String str, String str2, String str3, Map map, BindsValue bindsValue, SprintEventSink sprintEventSink, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(stateProvider, templateResolver, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? MapsKt.emptyMap() : map, (i10 & 64) != 0 ? null : bindsValue, (i10 & 128) != 0 ? null : sprintEventSink);
    }

    public /* synthetic */ ActionContext(StateProvider stateProvider, TemplateResolver templateResolver, String str, String str2, String str3, Map map, BindsValue bindsValue, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(stateProvider, templateResolver, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? MapsKt.emptyMap() : map, (i10 & 64) != 0 ? null : bindsValue);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public /* synthetic */ ActionContext(StateProvider stateProvider, TemplateResolver templateResolver, String str, String str2, String str3, Map eventPayload, BindsValue bindsValue) {
        this(stateProvider, templateResolver, str, str2, str3, eventPayload, bindsValue, null);
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(templateResolver, "templateResolver");
        Intrinsics.checkNotNullParameter(eventPayload, "eventPayload");
    }
}
