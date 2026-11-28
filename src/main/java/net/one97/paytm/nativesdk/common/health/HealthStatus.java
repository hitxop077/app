package net.one97.paytm.nativesdk.common.health;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/common/health/HealthStatus;", "", "isHealthy", "", "sdkVersion", "", "checks", "", "Lnet/one97/paytm/nativesdk/common/health/CheckResult;", "issues", "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "()Z", "getSdkVersion", "()Ljava/lang/String;", "getChecks", "()Ljava/util/List;", "getIssues", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HealthStatus {
    public static final int $stable = 8;
    private final List<CheckResult> checks;
    private final boolean isHealthy;
    private final List<String> issues;
    private final String sdkVersion;

    public HealthStatus(boolean z10, String sdkVersion, List<CheckResult> checks, List<String> issues) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(issues, "issues");
        this.isHealthy = z10;
        this.sdkVersion = sdkVersion;
        this.checks = checks;
        this.issues = issues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HealthStatus copy$default(HealthStatus healthStatus, boolean z10, String str, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = healthStatus.isHealthy;
        }
        if ((i10 & 2) != 0) {
            str = healthStatus.sdkVersion;
        }
        if ((i10 & 4) != 0) {
            list = healthStatus.checks;
        }
        if ((i10 & 8) != 0) {
            list2 = healthStatus.issues;
        }
        return healthStatus.copy(z10, str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsHealthy() {
        return this.isHealthy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final List<CheckResult> component3() {
        return this.checks;
    }

    public final List<String> component4() {
        return this.issues;
    }

    public final HealthStatus copy(boolean isHealthy, String sdkVersion, List<CheckResult> checks, List<String> issues) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(issues, "issues");
        return new HealthStatus(isHealthy, sdkVersion, checks, issues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthStatus)) {
            return false;
        }
        HealthStatus healthStatus = (HealthStatus) other;
        return this.isHealthy == healthStatus.isHealthy && Intrinsics.areEqual(this.sdkVersion, healthStatus.sdkVersion) && Intrinsics.areEqual(this.checks, healthStatus.checks) && Intrinsics.areEqual(this.issues, healthStatus.issues);
    }

    public final List<CheckResult> getChecks() {
        return this.checks;
    }

    public final List<String> getIssues() {
        return this.issues;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isHealthy) * 31) + this.sdkVersion.hashCode()) * 31) + this.checks.hashCode()) * 31) + this.issues.hashCode();
    }

    public final boolean isHealthy() {
        return this.isHealthy;
    }

    public String toString() {
        return "HealthStatus(isHealthy=" + this.isHealthy + ", sdkVersion=" + this.sdkVersion + ", checks=" + this.checks + ", issues=" + this.issues + ")";
    }
}
