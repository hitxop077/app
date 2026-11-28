package com.paytm.sprint.sdk.debug;

import com.paytm.network.utils.RedirectTrail;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001BÃ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u0015\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00109\u001a\u00020\u0012HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u0016HÆ\u0003JÉ\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0016HÆ\u0001J\u0013\u0010>\u001a\u00020\u00122\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020\u0016HÖ\u0001J\t\u0010A\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006B"}, d2 = {"Lcom/paytm/sprint/sdk/debug/ActionLogEntry;", "", "timestampMs", "", "durationMs", "eventKey", "", "sourceComponentId", "actionType", "resolvedParams", "", "customDelegate", "customMethod", "customScope", "branchTaken", "goBackOptions", "dispatchTarget", "isDrop", "", "dropReason", "rawJsonSnippet", "count", "", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;I)V", "getTimestampMs", "()J", "getDurationMs", "getEventKey", "()Ljava/lang/String;", "getSourceComponentId", "getActionType", "getResolvedParams", "()Ljava/util/Map;", "getCustomDelegate", "getCustomMethod", "getCustomScope", "getBranchTaken", "getGoBackOptions", "getDispatchTarget", "()Z", "getDropReason", "getRawJsonSnippet", "getCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ActionLogEntry {
    public static final int $stable = 8;
    private final String actionType;
    private final String branchTaken;
    private final int count;
    private final String customDelegate;
    private final String customMethod;
    private final String customScope;
    private final String dispatchTarget;
    private final String dropReason;
    private final long durationMs;
    private final String eventKey;
    private final String goBackOptions;
    private final boolean isDrop;
    private final String rawJsonSnippet;
    private final Map<String, String> resolvedParams;
    private final String sourceComponentId;
    private final long timestampMs;

    public ActionLogEntry(long j10, long j11, String str, String str2, String actionType, Map<String, String> resolvedParams, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, String str9, String str10, int i10) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(resolvedParams, "resolvedParams");
        this.timestampMs = j10;
        this.durationMs = j11;
        this.eventKey = str;
        this.sourceComponentId = str2;
        this.actionType = actionType;
        this.resolvedParams = resolvedParams;
        this.customDelegate = str3;
        this.customMethod = str4;
        this.customScope = str5;
        this.branchTaken = str6;
        this.goBackOptions = str7;
        this.dispatchTarget = str8;
        this.isDrop = z10;
        this.dropReason = str9;
        this.rawJsonSnippet = str10;
        this.count = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActionLogEntry copy$default(ActionLogEntry actionLogEntry, long j10, long j11, String str, String str2, String str3, Map map, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, String str10, String str11, int i10, int i11, Object obj) {
        long j12 = (i11 & 1) != 0 ? actionLogEntry.timestampMs : j10;
        return actionLogEntry.copy(j12, (i11 & 2) != 0 ? actionLogEntry.durationMs : j11, (i11 & 4) != 0 ? actionLogEntry.eventKey : str, (i11 & 8) != 0 ? actionLogEntry.sourceComponentId : str2, (i11 & 16) != 0 ? actionLogEntry.actionType : str3, (i11 & 32) != 0 ? actionLogEntry.resolvedParams : map, (i11 & 64) != 0 ? actionLogEntry.customDelegate : str4, (i11 & 128) != 0 ? actionLogEntry.customMethod : str5, (i11 & 256) != 0 ? actionLogEntry.customScope : str6, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? actionLogEntry.branchTaken : str7, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? actionLogEntry.goBackOptions : str8, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? actionLogEntry.dispatchTarget : str9, (i11 & 4096) != 0 ? actionLogEntry.isDrop : z10, (i11 & 8192) != 0 ? actionLogEntry.dropReason : str10, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? actionLogEntry.rawJsonSnippet : str11, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? actionLogEntry.count : i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestampMs() {
        return this.timestampMs;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBranchTaken() {
        return this.branchTaken;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getGoBackOptions() {
        return this.goBackOptions;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDispatchTarget() {
        return this.dispatchTarget;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsDrop() {
        return this.isDrop;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDropReason() {
        return this.dropReason;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRawJsonSnippet() {
        return this.rawJsonSnippet;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventKey() {
        return this.eventKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSourceComponentId() {
        return this.sourceComponentId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    public final Map<String, String> component6() {
        return this.resolvedParams;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCustomDelegate() {
        return this.customDelegate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCustomMethod() {
        return this.customMethod;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCustomScope() {
        return this.customScope;
    }

    public final ActionLogEntry copy(long timestampMs, long durationMs, String eventKey, String sourceComponentId, String actionType, Map<String, String> resolvedParams, String customDelegate, String customMethod, String customScope, String branchTaken, String goBackOptions, String dispatchTarget, boolean isDrop, String dropReason, String rawJsonSnippet, int count) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(resolvedParams, "resolvedParams");
        return new ActionLogEntry(timestampMs, durationMs, eventKey, sourceComponentId, actionType, resolvedParams, customDelegate, customMethod, customScope, branchTaken, goBackOptions, dispatchTarget, isDrop, dropReason, rawJsonSnippet, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionLogEntry)) {
            return false;
        }
        ActionLogEntry actionLogEntry = (ActionLogEntry) other;
        return this.timestampMs == actionLogEntry.timestampMs && this.durationMs == actionLogEntry.durationMs && Intrinsics.areEqual(this.eventKey, actionLogEntry.eventKey) && Intrinsics.areEqual(this.sourceComponentId, actionLogEntry.sourceComponentId) && Intrinsics.areEqual(this.actionType, actionLogEntry.actionType) && Intrinsics.areEqual(this.resolvedParams, actionLogEntry.resolvedParams) && Intrinsics.areEqual(this.customDelegate, actionLogEntry.customDelegate) && Intrinsics.areEqual(this.customMethod, actionLogEntry.customMethod) && Intrinsics.areEqual(this.customScope, actionLogEntry.customScope) && Intrinsics.areEqual(this.branchTaken, actionLogEntry.branchTaken) && Intrinsics.areEqual(this.goBackOptions, actionLogEntry.goBackOptions) && Intrinsics.areEqual(this.dispatchTarget, actionLogEntry.dispatchTarget) && this.isDrop == actionLogEntry.isDrop && Intrinsics.areEqual(this.dropReason, actionLogEntry.dropReason) && Intrinsics.areEqual(this.rawJsonSnippet, actionLogEntry.rawJsonSnippet) && this.count == actionLogEntry.count;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getBranchTaken() {
        return this.branchTaken;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCustomDelegate() {
        return this.customDelegate;
    }

    public final String getCustomMethod() {
        return this.customMethod;
    }

    public final String getCustomScope() {
        return this.customScope;
    }

    public final String getDispatchTarget() {
        return this.dispatchTarget;
    }

    public final String getDropReason() {
        return this.dropReason;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final String getEventKey() {
        return this.eventKey;
    }

    public final String getGoBackOptions() {
        return this.goBackOptions;
    }

    public final String getRawJsonSnippet() {
        return this.rawJsonSnippet;
    }

    public final Map<String, String> getResolvedParams() {
        return this.resolvedParams;
    }

    public final String getSourceComponentId() {
        return this.sourceComponentId;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.timestampMs) * 31) + Long.hashCode(this.durationMs)) * 31;
        String str = this.eventKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sourceComponentId;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.actionType.hashCode()) * 31) + this.resolvedParams.hashCode()) * 31;
        String str3 = this.customDelegate;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customMethod;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.customScope;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.branchTaken;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.goBackOptions;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.dispatchTarget;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Boolean.hashCode(this.isDrop)) * 31;
        String str9 = this.dropReason;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.rawJsonSnippet;
        return ((iHashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31) + Integer.hashCode(this.count);
    }

    public final boolean isDrop() {
        return this.isDrop;
    }

    public String toString() {
        return "ActionLogEntry(timestampMs=" + this.timestampMs + ", durationMs=" + this.durationMs + ", eventKey=" + this.eventKey + ", sourceComponentId=" + this.sourceComponentId + ", actionType=" + this.actionType + ", resolvedParams=" + this.resolvedParams + ", customDelegate=" + this.customDelegate + ", customMethod=" + this.customMethod + ", customScope=" + this.customScope + ", branchTaken=" + this.branchTaken + ", goBackOptions=" + this.goBackOptions + ", dispatchTarget=" + this.dispatchTarget + ", isDrop=" + this.isDrop + ", dropReason=" + this.dropReason + ", rawJsonSnippet=" + this.rawJsonSnippet + ", count=" + this.count + ")";
    }

    public /* synthetic */ ActionLogEntry(long j10, long j11, String str, String str2, String str3, Map map, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, String str10, String str11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i11 & 2) != 0 ? 0L : j11, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, str3, (i11 & 32) != 0 ? MapsKt.emptyMap() : map, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : str6, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str8, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str9, (i11 & 4096) != 0 ? false : z10, (i11 & 8192) != 0 ? null : str10, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str11, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? 1 : i10);
    }
}
