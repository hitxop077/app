package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsConfig;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "", "<init>", "()V", "Rich", "Simple", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig$Rich;", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig$Simple;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class NudgeConfig {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig$Simple;", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "spec", "Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeSpec;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeSpec;)V", "getSpec", "()Lcom/paytm/sprint/sdk/sdui/engine/SimpleNudgeSpec;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Simple extends NudgeConfig {
        public static final int $stable = 0;
        private final SimpleNudgeSpec spec;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Simple(SimpleNudgeSpec spec) {
            super(null);
            Intrinsics.checkNotNullParameter(spec, "spec");
            this.spec = spec;
        }

        public static /* synthetic */ Simple copy$default(Simple simple, SimpleNudgeSpec simpleNudgeSpec, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                simpleNudgeSpec = simple.spec;
            }
            return simple.copy(simpleNudgeSpec);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SimpleNudgeSpec getSpec() {
            return this.spec;
        }

        public final Simple copy(SimpleNudgeSpec spec) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            return new Simple(spec);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Simple) && Intrinsics.areEqual(this.spec, ((Simple) other).spec);
        }

        public final SimpleNudgeSpec getSpec() {
            return this.spec;
        }

        public int hashCode() {
            return this.spec.hashCode();
        }

        public String toString() {
            return "Simple(spec=" + this.spec + ")";
        }
    }

    public /* synthetic */ NudgeConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private NudgeConfig() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig$Rich;", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "content", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "appearance", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeAppearanceConfig;", "dismissConfig", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeDismissConfig;", "eventActions", "Lkotlinx/serialization/json/JsonElement;", "analytics", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/engine/NudgeAppearanceConfig;Lcom/paytm/sprint/sdk/sdui/engine/NudgeDismissConfig;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;)V", "getContent", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getAppearance", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeAppearanceConfig;", "getDismissConfig", "()Lcom/paytm/sprint/sdk/sdui/engine/NudgeDismissConfig;", "getEventActions", "()Lkotlinx/serialization/json/JsonElement;", "getAnalytics", "()Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rich extends NudgeConfig {
        public static final int $stable = 0;
        private final AnalyticsConfig analytics;
        private final NudgeAppearanceConfig appearance;
        private final LayoutComponent content;
        private final NudgeDismissConfig dismissConfig;
        private final JsonElement eventActions;

        public /* synthetic */ Rich(LayoutComponent layoutComponent, NudgeAppearanceConfig nudgeAppearanceConfig, NudgeDismissConfig nudgeDismissConfig, JsonElement jsonElement, AnalyticsConfig analyticsConfig, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(layoutComponent, (i10 & 2) != 0 ? new NudgeAppearanceConfig(null, null, 3, null) : nudgeAppearanceConfig, (i10 & 4) != 0 ? new NudgeDismissConfig(null, null, 3, null) : nudgeDismissConfig, (i10 & 8) != 0 ? null : jsonElement, (i10 & 16) != 0 ? null : analyticsConfig);
        }

        public static /* synthetic */ Rich copy$default(Rich rich, LayoutComponent layoutComponent, NudgeAppearanceConfig nudgeAppearanceConfig, NudgeDismissConfig nudgeDismissConfig, JsonElement jsonElement, AnalyticsConfig analyticsConfig, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                layoutComponent = rich.content;
            }
            if ((i10 & 2) != 0) {
                nudgeAppearanceConfig = rich.appearance;
            }
            if ((i10 & 4) != 0) {
                nudgeDismissConfig = rich.dismissConfig;
            }
            if ((i10 & 8) != 0) {
                jsonElement = rich.eventActions;
            }
            if ((i10 & 16) != 0) {
                analyticsConfig = rich.analytics;
            }
            AnalyticsConfig analyticsConfig2 = analyticsConfig;
            NudgeDismissConfig nudgeDismissConfig2 = nudgeDismissConfig;
            return rich.copy(layoutComponent, nudgeAppearanceConfig, nudgeDismissConfig2, jsonElement, analyticsConfig2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LayoutComponent getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final NudgeAppearanceConfig getAppearance() {
            return this.appearance;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final NudgeDismissConfig getDismissConfig() {
            return this.dismissConfig;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        public final Rich copy(LayoutComponent content, NudgeAppearanceConfig appearance, NudgeDismissConfig dismissConfig, JsonElement eventActions, AnalyticsConfig analytics) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(appearance, "appearance");
            Intrinsics.checkNotNullParameter(dismissConfig, "dismissConfig");
            return new Rich(content, appearance, dismissConfig, eventActions, analytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rich)) {
                return false;
            }
            Rich rich = (Rich) other;
            return Intrinsics.areEqual(this.content, rich.content) && Intrinsics.areEqual(this.appearance, rich.appearance) && Intrinsics.areEqual(this.dismissConfig, rich.dismissConfig) && Intrinsics.areEqual(this.eventActions, rich.eventActions) && Intrinsics.areEqual(this.analytics, rich.analytics);
        }

        public final AnalyticsConfig getAnalytics() {
            return this.analytics;
        }

        public final NudgeAppearanceConfig getAppearance() {
            return this.appearance;
        }

        public final LayoutComponent getContent() {
            return this.content;
        }

        public final NudgeDismissConfig getDismissConfig() {
            return this.dismissConfig;
        }

        public final JsonElement getEventActions() {
            return this.eventActions;
        }

        public int hashCode() {
            int iHashCode = ((((this.content.hashCode() * 31) + this.appearance.hashCode()) * 31) + this.dismissConfig.hashCode()) * 31;
            JsonElement jsonElement = this.eventActions;
            int iHashCode2 = (iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            AnalyticsConfig analyticsConfig = this.analytics;
            return iHashCode2 + (analyticsConfig != null ? analyticsConfig.hashCode() : 0);
        }

        public String toString() {
            return "Rich(content=" + this.content + ", appearance=" + this.appearance + ", dismissConfig=" + this.dismissConfig + ", eventActions=" + this.eventActions + ", analytics=" + this.analytics + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rich(LayoutComponent content, NudgeAppearanceConfig appearance, NudgeDismissConfig dismissConfig, JsonElement jsonElement, AnalyticsConfig analyticsConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(appearance, "appearance");
            Intrinsics.checkNotNullParameter(dismissConfig, "dismissConfig");
            this.content = content;
            this.appearance = appearance;
            this.dismissConfig = dismissConfig;
            this.eventActions = jsonElement;
            this.analytics = analyticsConfig;
        }
    }
}
