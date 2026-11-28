package net.one97.paytm.phoenix.provider;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/phoenix/provider/ThreatDetectionStatus;", "", "success", "", "rule", "", "type", "", "vulnAction", "<init>", "(ZILjava/lang/String;Ljava/lang/String;)V", "getSuccess", "()Z", "getRule", "()I", "getType", "()Ljava/lang/String;", "getVulnAction", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "Companion", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ThreatDetectionStatus {
    public static final int $stable = 0;
    public static final String TYPE_BLOCK_MODE = "bm";
    public static final String TYPE_PROTECTT = "pt";
    public static final String VULN_ACTION_BLOCK = "Block";
    public static final String VULN_ACTION_LOG = "Log";
    public static final String VULN_ACTION_WARNING = "Warning";
    private final int rule;
    private final boolean success;
    private final String type;
    private final String vulnAction;

    public ThreatDetectionStatus(boolean z10, int i10, String type, String vulnAction) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(vulnAction, "vulnAction");
        this.success = z10;
        this.rule = i10;
        this.type = type;
        this.vulnAction = vulnAction;
    }

    public static /* synthetic */ ThreatDetectionStatus copy$default(ThreatDetectionStatus threatDetectionStatus, boolean z10, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = threatDetectionStatus.success;
        }
        if ((i11 & 2) != 0) {
            i10 = threatDetectionStatus.rule;
        }
        if ((i11 & 4) != 0) {
            str = threatDetectionStatus.type;
        }
        if ((i11 & 8) != 0) {
            str2 = threatDetectionStatus.vulnAction;
        }
        return threatDetectionStatus.copy(z10, i10, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRule() {
        return this.rule;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVulnAction() {
        return this.vulnAction;
    }

    public final ThreatDetectionStatus copy(boolean success, int rule, String type, String vulnAction) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(vulnAction, "vulnAction");
        return new ThreatDetectionStatus(success, rule, type, vulnAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThreatDetectionStatus)) {
            return false;
        }
        ThreatDetectionStatus threatDetectionStatus = (ThreatDetectionStatus) other;
        return this.success == threatDetectionStatus.success && this.rule == threatDetectionStatus.rule && Intrinsics.areEqual(this.type, threatDetectionStatus.type) && Intrinsics.areEqual(this.vulnAction, threatDetectionStatus.vulnAction);
    }

    public final int getRule() {
        return this.rule;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVulnAction() {
        return this.vulnAction;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.success) * 31) + Integer.hashCode(this.rule)) * 31) + this.type.hashCode()) * 31) + this.vulnAction.hashCode();
    }

    public String toString() {
        return "ThreatDetectionStatus(success=" + this.success + ", rule=" + this.rule + ", type=" + this.type + ", vulnAction=" + this.vulnAction + ")";
    }

    public /* synthetic */ ThreatDetectionStatus(boolean z10, int i10, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, str, (i11 & 8) != 0 ? "" : str2);
    }
}
