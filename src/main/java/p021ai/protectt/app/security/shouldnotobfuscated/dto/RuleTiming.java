package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001e"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/RuleTiming;", "", "ruleId", "", "state", "", "reason", "detectedAtMs", "", "durationFromStartMs", "(ILjava/lang/String;Ljava/lang/String;JJ)V", "getDetectedAtMs", "()J", "getDurationFromStartMs", "getReason", "()Ljava/lang/String;", "getRuleId", "()I", "getState", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RuleTiming {
    private final long detectedAtMs;
    private final long durationFromStartMs;
    private final String reason;
    private final int ruleId;
    private final String state;

    public RuleTiming(int i10, String state, String str, long j10, long j11) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.ruleId = i10;
        this.state = state;
        this.reason = str;
        this.detectedAtMs = j10;
        this.durationFromStartMs = j11;
    }

    public static /* synthetic */ RuleTiming copy$default(RuleTiming ruleTiming, int i10, String str, String str2, long j10, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = ruleTiming.ruleId;
        }
        if ((i11 & 2) != 0) {
            str = ruleTiming.state;
        }
        if ((i11 & 4) != 0) {
            str2 = ruleTiming.reason;
        }
        if ((i11 & 8) != 0) {
            j10 = ruleTiming.detectedAtMs;
        }
        if ((i11 & 16) != 0) {
            j11 = ruleTiming.durationFromStartMs;
        }
        long j12 = j11;
        String str3 = str2;
        return ruleTiming.copy(i10, str, str3, j10, j12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRuleId() {
        return this.ruleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDetectedAtMs() {
        return this.detectedAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getDurationFromStartMs() {
        return this.durationFromStartMs;
    }

    public final RuleTiming copy(int ruleId, String state, String reason, long detectedAtMs, long durationFromStartMs) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new RuleTiming(ruleId, state, reason, detectedAtMs, durationFromStartMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RuleTiming)) {
            return false;
        }
        RuleTiming ruleTiming = (RuleTiming) other;
        return this.ruleId == ruleTiming.ruleId && Intrinsics.areEqual(this.state, ruleTiming.state) && Intrinsics.areEqual(this.reason, ruleTiming.reason) && this.detectedAtMs == ruleTiming.detectedAtMs && this.durationFromStartMs == ruleTiming.durationFromStartMs;
    }

    public final long getDetectedAtMs() {
        return this.detectedAtMs;
    }

    public final long getDurationFromStartMs() {
        return this.durationFromStartMs;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int getRuleId() {
        return this.ruleId;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        int iIhueSqAL = YEvqLi.ihueSqAL(this.state, Integer.hashCode(this.ruleId) * 31, 31);
        String str = this.reason;
        return Long.hashCode(this.durationFromStartMs) + ((Long.hashCode(this.detectedAtMs) + ((iIhueSqAL + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public String toString() {
        return "RuleTiming(ruleId=" + this.ruleId + ", state=" + this.state + ", reason=" + this.reason + ", detectedAtMs=" + this.detectedAtMs + ", durationFromStartMs=" + this.durationFromStartMs + ")";
    }
}
