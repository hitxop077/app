package com.paytm.sprint.sdk.debug;

import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001:\u0002<=B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010%J\t\u00104\u001a\u00020\u0011HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0092\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00112\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\rHÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019¨\u0006>"}, d2 = {"Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry;", "", "timestampMs", "", "componentPath", "", "eventType", "eventName", "outcome", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$Outcome;", "gateReason", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$GateReason;", "count", "", "emitKey", "condition", "conditionResult", "", "rearmed", "payloadSummary", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$Outcome;Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$GateReason;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;)V", "getTimestampMs", "()J", "getComponentPath", "()Ljava/lang/String;", "getEventType", "getEventName", "getOutcome", "()Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$Outcome;", "getGateReason", "()Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$GateReason;", "getCount", "()I", "getEmitKey", "getCondition", "getConditionResult", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRearmed", "()Z", "getPayloadSummary", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$Outcome;Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$GateReason;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;)Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "Outcome", "GateReason", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnalyticsTraceEntry {
    public static final int $stable = 0;
    private final String componentPath;
    private final String condition;
    private final Boolean conditionResult;
    private final int count;
    private final String emitKey;
    private final String eventName;
    private final String eventType;
    private final GateReason gateReason;
    private final Outcome outcome;
    private final String payloadSummary;
    private final boolean rearmed;
    private final long timestampMs;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$GateReason;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "NO_CONFIG", "CONDITION_FALSE", "THRESHOLD_NOT_MET", "DEBOUNCE", "ONCE_SCOPE", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum GateReason {
        NO_CONFIG("no analytics config"),
        CONDITION_FALSE("dropped: condition false"),
        THRESHOLD_NOT_MET("dropped: threshold"),
        DEBOUNCE("dropped: debounce"),
        ONCE_SCOPE("dropped: already fired");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String label;

        GateReason(String str) {
            this.label = str;
        }

        public static EnumEntries<GateReason> getEntries() {
            return $ENTRIES;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "EMITTED", "GATED", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Outcome {
        EMITTED,
        GATED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Outcome> getEntries() {
            return $ENTRIES;
        }
    }

    public AnalyticsTraceEntry(long j10, String componentPath, String eventType, String str, Outcome outcome, GateReason gateReason, int i10, String str2, String str3, Boolean bool, boolean z10, String str4) {
        Intrinsics.checkNotNullParameter(componentPath, "componentPath");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this.timestampMs = j10;
        this.componentPath = componentPath;
        this.eventType = eventType;
        this.eventName = str;
        this.outcome = outcome;
        this.gateReason = gateReason;
        this.count = i10;
        this.emitKey = str2;
        this.condition = str3;
        this.conditionResult = bool;
        this.rearmed = z10;
        this.payloadSummary = str4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestampMs() {
        return this.timestampMs;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getConditionResult() {
        return this.conditionResult;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getRearmed() {
        return this.rearmed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPayloadSummary() {
        return this.payloadSummary;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComponentPath() {
        return this.componentPath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Outcome getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GateReason getGateReason() {
        return this.gateReason;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEmitKey() {
        return this.emitKey;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCondition() {
        return this.condition;
    }

    public final AnalyticsTraceEntry copy(long timestampMs, String componentPath, String eventType, String eventName, Outcome outcome, GateReason gateReason, int count, String emitKey, String condition, Boolean conditionResult, boolean rearmed, String payloadSummary) {
        Intrinsics.checkNotNullParameter(componentPath, "componentPath");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        return new AnalyticsTraceEntry(timestampMs, componentPath, eventType, eventName, outcome, gateReason, count, emitKey, condition, conditionResult, rearmed, payloadSummary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsTraceEntry)) {
            return false;
        }
        AnalyticsTraceEntry analyticsTraceEntry = (AnalyticsTraceEntry) other;
        return this.timestampMs == analyticsTraceEntry.timestampMs && Intrinsics.areEqual(this.componentPath, analyticsTraceEntry.componentPath) && Intrinsics.areEqual(this.eventType, analyticsTraceEntry.eventType) && Intrinsics.areEqual(this.eventName, analyticsTraceEntry.eventName) && this.outcome == analyticsTraceEntry.outcome && this.gateReason == analyticsTraceEntry.gateReason && this.count == analyticsTraceEntry.count && Intrinsics.areEqual(this.emitKey, analyticsTraceEntry.emitKey) && Intrinsics.areEqual(this.condition, analyticsTraceEntry.condition) && Intrinsics.areEqual(this.conditionResult, analyticsTraceEntry.conditionResult) && this.rearmed == analyticsTraceEntry.rearmed && Intrinsics.areEqual(this.payloadSummary, analyticsTraceEntry.payloadSummary);
    }

    public final String getComponentPath() {
        return this.componentPath;
    }

    public final String getCondition() {
        return this.condition;
    }

    public final Boolean getConditionResult() {
        return this.conditionResult;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getEmitKey() {
        return this.emitKey;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final GateReason getGateReason() {
        return this.gateReason;
    }

    public final Outcome getOutcome() {
        return this.outcome;
    }

    public final String getPayloadSummary() {
        return this.payloadSummary;
    }

    public final boolean getRearmed() {
        return this.rearmed;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.timestampMs) * 31) + this.componentPath.hashCode()) * 31) + this.eventType.hashCode()) * 31;
        String str = this.eventName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.outcome.hashCode()) * 31;
        GateReason gateReason = this.gateReason;
        int iHashCode3 = (((iHashCode2 + (gateReason == null ? 0 : gateReason.hashCode())) * 31) + Integer.hashCode(this.count)) * 31;
        String str2 = this.emitKey;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.condition;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.conditionResult;
        int iHashCode6 = (((iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.rearmed)) * 31;
        String str4 = this.payloadSummary;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "AnalyticsTraceEntry(timestampMs=" + this.timestampMs + ", componentPath=" + this.componentPath + ", eventType=" + this.eventType + ", eventName=" + this.eventName + ", outcome=" + this.outcome + ", gateReason=" + this.gateReason + ", count=" + this.count + ", emitKey=" + this.emitKey + ", condition=" + this.condition + ", conditionResult=" + this.conditionResult + ", rearmed=" + this.rearmed + ", payloadSummary=" + this.payloadSummary + ")";
    }

    public /* synthetic */ AnalyticsTraceEntry(long j10, String str, String str2, String str3, Outcome outcome, GateReason gateReason, int i10, String str4, String str5, Boolean bool, boolean z10, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, str, str2, str3, outcome, (i11 & 32) != 0 ? null : gateReason, (i11 & 64) != 0 ? 1 : i10, (i11 & 128) != 0 ? null : str4, (i11 & 256) != 0 ? null : str5, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z10, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str6);
    }
}
