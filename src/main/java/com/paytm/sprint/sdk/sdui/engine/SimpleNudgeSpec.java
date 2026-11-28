package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0089\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006="}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeSpec;", "", "id", "", "title", "message", "showWhen", "trigger", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeTriggerConfig;", "appearance", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAppearanceConfig;", "dismiss", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeDismissConfig;", "actions", "", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeActionSpec;", "policy", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgePolicyConfig;", "analytics", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAnalyticsConfig;", "events", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeEventsConfig;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeTriggerConfig;Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAppearanceConfig;Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeDismissConfig;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgePolicyConfig;Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeEventsConfig;)V", "getId", "()Ljava/lang/String;", "getTitle", "getMessage", "getShowWhen", "getTrigger", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeTriggerConfig;", "getAppearance", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAppearanceConfig;", "getDismiss", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeDismissConfig;", "getActions", "()Ljava/util/List;", "getPolicy", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgePolicyConfig;", "getAnalytics", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeAnalyticsConfig;", "getEvents", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeEventsConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SimpleNudgeSpec {
    public static final int $stable = 8;
    private final List<SimpleNudgeActionSpec> actions;
    private final SimpleNudgeAnalyticsConfig analytics;
    private final SimpleNudgeAppearanceConfig appearance;
    private final SimpleNudgeDismissConfig dismiss;
    private final SimpleNudgeEventsConfig events;
    private final String id;
    private final String message;
    private final SimpleNudgePolicyConfig policy;
    private final String showWhen;
    private final String title;
    private final SimpleNudgeTriggerConfig trigger;

    public SimpleNudgeSpec(String str, String title, String str2, String str3, SimpleNudgeTriggerConfig trigger, SimpleNudgeAppearanceConfig simpleNudgeAppearanceConfig, SimpleNudgeDismissConfig dismiss, List<SimpleNudgeActionSpec> actions, SimpleNudgePolicyConfig policy, SimpleNudgeAnalyticsConfig simpleNudgeAnalyticsConfig, SimpleNudgeEventsConfig simpleNudgeEventsConfig) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(policy, "policy");
        this.id = str;
        this.title = title;
        this.message = str2;
        this.showWhen = str3;
        this.trigger = trigger;
        this.appearance = simpleNudgeAppearanceConfig;
        this.dismiss = dismiss;
        this.actions = actions;
        this.policy = policy;
        this.analytics = simpleNudgeAnalyticsConfig;
        this.events = simpleNudgeEventsConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SimpleNudgeSpec copy$default(SimpleNudgeSpec simpleNudgeSpec, String str, String str2, String str3, String str4, SimpleNudgeTriggerConfig simpleNudgeTriggerConfig, SimpleNudgeAppearanceConfig simpleNudgeAppearanceConfig, SimpleNudgeDismissConfig simpleNudgeDismissConfig, List list, SimpleNudgePolicyConfig simpleNudgePolicyConfig, SimpleNudgeAnalyticsConfig simpleNudgeAnalyticsConfig, SimpleNudgeEventsConfig simpleNudgeEventsConfig, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = simpleNudgeSpec.id;
        }
        if ((i10 & 2) != 0) {
            str2 = simpleNudgeSpec.title;
        }
        if ((i10 & 4) != 0) {
            str3 = simpleNudgeSpec.message;
        }
        if ((i10 & 8) != 0) {
            str4 = simpleNudgeSpec.showWhen;
        }
        if ((i10 & 16) != 0) {
            simpleNudgeTriggerConfig = simpleNudgeSpec.trigger;
        }
        if ((i10 & 32) != 0) {
            simpleNudgeAppearanceConfig = simpleNudgeSpec.appearance;
        }
        if ((i10 & 64) != 0) {
            simpleNudgeDismissConfig = simpleNudgeSpec.dismiss;
        }
        if ((i10 & 128) != 0) {
            list = simpleNudgeSpec.actions;
        }
        if ((i10 & 256) != 0) {
            simpleNudgePolicyConfig = simpleNudgeSpec.policy;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            simpleNudgeAnalyticsConfig = simpleNudgeSpec.analytics;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            simpleNudgeEventsConfig = simpleNudgeSpec.events;
        }
        SimpleNudgeAnalyticsConfig simpleNudgeAnalyticsConfig2 = simpleNudgeAnalyticsConfig;
        SimpleNudgeEventsConfig simpleNudgeEventsConfig2 = simpleNudgeEventsConfig;
        List list2 = list;
        SimpleNudgePolicyConfig simpleNudgePolicyConfig2 = simpleNudgePolicyConfig;
        SimpleNudgeAppearanceConfig simpleNudgeAppearanceConfig2 = simpleNudgeAppearanceConfig;
        SimpleNudgeDismissConfig simpleNudgeDismissConfig2 = simpleNudgeDismissConfig;
        SimpleNudgeTriggerConfig simpleNudgeTriggerConfig2 = simpleNudgeTriggerConfig;
        String str5 = str3;
        return simpleNudgeSpec.copy(str, str2, str5, str4, simpleNudgeTriggerConfig2, simpleNudgeAppearanceConfig2, simpleNudgeDismissConfig2, list2, simpleNudgePolicyConfig2, simpleNudgeAnalyticsConfig2, simpleNudgeEventsConfig2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SimpleNudgeAnalyticsConfig getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SimpleNudgeEventsConfig getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShowWhen() {
        return this.showWhen;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SimpleNudgeTriggerConfig getTrigger() {
        return this.trigger;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SimpleNudgeAppearanceConfig getAppearance() {
        return this.appearance;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SimpleNudgeDismissConfig getDismiss() {
        return this.dismiss;
    }

    public final List<SimpleNudgeActionSpec> component8() {
        return this.actions;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SimpleNudgePolicyConfig getPolicy() {
        return this.policy;
    }

    public final SimpleNudgeSpec copy(String id2, String title, String message, String showWhen, SimpleNudgeTriggerConfig trigger, SimpleNudgeAppearanceConfig appearance, SimpleNudgeDismissConfig dismiss, List<SimpleNudgeActionSpec> actions, SimpleNudgePolicyConfig policy, SimpleNudgeAnalyticsConfig analytics, SimpleNudgeEventsConfig events) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(policy, "policy");
        return new SimpleNudgeSpec(id2, title, message, showWhen, trigger, appearance, dismiss, actions, policy, analytics, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleNudgeSpec)) {
            return false;
        }
        SimpleNudgeSpec simpleNudgeSpec = (SimpleNudgeSpec) other;
        return Intrinsics.areEqual(this.id, simpleNudgeSpec.id) && Intrinsics.areEqual(this.title, simpleNudgeSpec.title) && Intrinsics.areEqual(this.message, simpleNudgeSpec.message) && Intrinsics.areEqual(this.showWhen, simpleNudgeSpec.showWhen) && Intrinsics.areEqual(this.trigger, simpleNudgeSpec.trigger) && Intrinsics.areEqual(this.appearance, simpleNudgeSpec.appearance) && Intrinsics.areEqual(this.dismiss, simpleNudgeSpec.dismiss) && Intrinsics.areEqual(this.actions, simpleNudgeSpec.actions) && Intrinsics.areEqual(this.policy, simpleNudgeSpec.policy) && Intrinsics.areEqual(this.analytics, simpleNudgeSpec.analytics) && Intrinsics.areEqual(this.events, simpleNudgeSpec.events);
    }

    public final List<SimpleNudgeActionSpec> getActions() {
        return this.actions;
    }

    public final SimpleNudgeAnalyticsConfig getAnalytics() {
        return this.analytics;
    }

    public final SimpleNudgeAppearanceConfig getAppearance() {
        return this.appearance;
    }

    public final SimpleNudgeDismissConfig getDismiss() {
        return this.dismiss;
    }

    public final SimpleNudgeEventsConfig getEvents() {
        return this.events;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMessage() {
        return this.message;
    }

    public final SimpleNudgePolicyConfig getPolicy() {
        return this.policy;
    }

    public final String getShowWhen() {
        return this.showWhen;
    }

    public final String getTitle() {
        return this.title;
    }

    public final SimpleNudgeTriggerConfig getTrigger() {
        return this.trigger;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showWhen;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.trigger.hashCode()) * 31;
        SimpleNudgeAppearanceConfig simpleNudgeAppearanceConfig = this.appearance;
        int iHashCode4 = (((((((iHashCode3 + (simpleNudgeAppearanceConfig == null ? 0 : simpleNudgeAppearanceConfig.hashCode())) * 31) + this.dismiss.hashCode()) * 31) + this.actions.hashCode()) * 31) + this.policy.hashCode()) * 31;
        SimpleNudgeAnalyticsConfig simpleNudgeAnalyticsConfig = this.analytics;
        int iHashCode5 = (iHashCode4 + (simpleNudgeAnalyticsConfig == null ? 0 : simpleNudgeAnalyticsConfig.hashCode())) * 31;
        SimpleNudgeEventsConfig simpleNudgeEventsConfig = this.events;
        return iHashCode5 + (simpleNudgeEventsConfig != null ? simpleNudgeEventsConfig.hashCode() : 0);
    }

    public String toString() {
        return "SimpleNudgeSpec(id=" + this.id + ", title=" + this.title + ", message=" + this.message + ", showWhen=" + this.showWhen + ", trigger=" + this.trigger + ", appearance=" + this.appearance + ", dismiss=" + this.dismiss + ", actions=" + this.actions + ", policy=" + this.policy + ", analytics=" + this.analytics + ", events=" + this.events + ")";
    }

    public /* synthetic */ SimpleNudgeSpec(String str, String str2, String str3, String str4, SimpleNudgeTriggerConfig simpleNudgeTriggerConfig, SimpleNudgeAppearanceConfig simpleNudgeAppearanceConfig, SimpleNudgeDismissConfig simpleNudgeDismissConfig, List list, SimpleNudgePolicyConfig simpleNudgePolicyConfig, SimpleNudgeAnalyticsConfig simpleNudgeAnalyticsConfig, SimpleNudgeEventsConfig simpleNudgeEventsConfig, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? new SimpleNudgeTriggerConfig(null, 1, null) : simpleNudgeTriggerConfig, (i10 & 32) != 0 ? null : simpleNudgeAppearanceConfig, (i10 & 64) != 0 ? new SimpleNudgeDismissConfig(null, 1, null) : simpleNudgeDismissConfig, (i10 & 128) != 0 ? CollectionsKt.emptyList() : list, (i10 & 256) != 0 ? new SimpleNudgePolicyConfig(null, null, 3, null) : simpleNudgePolicyConfig, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : simpleNudgeAnalyticsConfig, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : simpleNudgeEventsConfig);
    }
}
