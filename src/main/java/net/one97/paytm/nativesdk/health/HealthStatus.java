package net.one97.paytm.nativesdk.health;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/health/HealthStatus;", "", "ok", "", "sdkVersion", "", "message", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getOk", "()Z", "getSdkVersion", "()Ljava/lang/String;", "getMessage", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HealthStatus {
    public static final int $stable = 0;
    private final String message;
    private final boolean ok;
    private final String sdkVersion;

    public HealthStatus(boolean z10, String sdkVersion, String message) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(message, "message");
        this.ok = z10;
        this.sdkVersion = sdkVersion;
        this.message = message;
    }

    public static /* synthetic */ HealthStatus copy$default(HealthStatus healthStatus, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = healthStatus.ok;
        }
        if ((i10 & 2) != 0) {
            str = healthStatus.sdkVersion;
        }
        if ((i10 & 4) != 0) {
            str2 = healthStatus.message;
        }
        return healthStatus.copy(z10, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final HealthStatus copy(boolean ok2, String sdkVersion, String message) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(message, "message");
        return new HealthStatus(ok2, sdkVersion, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthStatus)) {
            return false;
        }
        HealthStatus healthStatus = (HealthStatus) other;
        return this.ok == healthStatus.ok && Intrinsics.areEqual(this.sdkVersion, healthStatus.sdkVersion) && Intrinsics.areEqual(this.message, healthStatus.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.ok) * 31) + this.sdkVersion.hashCode()) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "HealthStatus(ok=" + this.ok + ", sdkVersion=" + this.sdkVersion + ", message=" + this.message + ")";
    }
}
