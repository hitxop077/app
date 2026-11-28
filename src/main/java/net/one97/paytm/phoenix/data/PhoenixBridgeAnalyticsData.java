package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J8\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixBridgeAnalyticsData;", "", "count", "", "versionCalled", "isLatestVersionCalled", "", "skipTimeout", "<init>", "(IIZLjava/lang/Boolean;)V", "getCount", "()I", "setCount", "(I)V", "getVersionCalled", "setVersionCalled", "()Z", "setLatestVersionCalled", "(Z)V", "getSkipTimeout", "()Ljava/lang/Boolean;", "setSkipTimeout", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(IIZLjava/lang/Boolean;)Lnet/one97/paytm/phoenix/data/PhoenixBridgeAnalyticsData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoenixBridgeAnalyticsData {
    public static final int $stable = 8;
    private int count;
    private boolean isLatestVersionCalled;
    private Boolean skipTimeout;
    private int versionCalled;

    public PhoenixBridgeAnalyticsData(int i10, int i11, boolean z10, Boolean bool) {
        this.count = i10;
        this.versionCalled = i11;
        this.isLatestVersionCalled = z10;
        this.skipTimeout = bool;
    }

    public static /* synthetic */ PhoenixBridgeAnalyticsData copy$default(PhoenixBridgeAnalyticsData phoenixBridgeAnalyticsData, int i10, int i11, boolean z10, Boolean bool, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = phoenixBridgeAnalyticsData.count;
        }
        if ((i12 & 2) != 0) {
            i11 = phoenixBridgeAnalyticsData.versionCalled;
        }
        if ((i12 & 4) != 0) {
            z10 = phoenixBridgeAnalyticsData.isLatestVersionCalled;
        }
        if ((i12 & 8) != 0) {
            bool = phoenixBridgeAnalyticsData.skipTimeout;
        }
        return phoenixBridgeAnalyticsData.copy(i10, i11, z10, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersionCalled() {
        return this.versionCalled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsLatestVersionCalled() {
        return this.isLatestVersionCalled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSkipTimeout() {
        return this.skipTimeout;
    }

    public final PhoenixBridgeAnalyticsData copy(int count, int versionCalled, boolean isLatestVersionCalled, Boolean skipTimeout) {
        return new PhoenixBridgeAnalyticsData(count, versionCalled, isLatestVersionCalled, skipTimeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoenixBridgeAnalyticsData)) {
            return false;
        }
        PhoenixBridgeAnalyticsData phoenixBridgeAnalyticsData = (PhoenixBridgeAnalyticsData) other;
        return this.count == phoenixBridgeAnalyticsData.count && this.versionCalled == phoenixBridgeAnalyticsData.versionCalled && this.isLatestVersionCalled == phoenixBridgeAnalyticsData.isLatestVersionCalled && Intrinsics.areEqual(this.skipTimeout, phoenixBridgeAnalyticsData.skipTimeout);
    }

    public final int getCount() {
        return this.count;
    }

    public final Boolean getSkipTimeout() {
        return this.skipTimeout;
    }

    public final int getVersionCalled() {
        return this.versionCalled;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.count) * 31) + Integer.hashCode(this.versionCalled)) * 31) + Boolean.hashCode(this.isLatestVersionCalled)) * 31;
        Boolean bool = this.skipTimeout;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final boolean isLatestVersionCalled() {
        return this.isLatestVersionCalled;
    }

    public final void setCount(int i10) {
        this.count = i10;
    }

    public final void setLatestVersionCalled(boolean z10) {
        this.isLatestVersionCalled = z10;
    }

    public final void setSkipTimeout(Boolean bool) {
        this.skipTimeout = bool;
    }

    public final void setVersionCalled(int i10) {
        this.versionCalled = i10;
    }

    public String toString() {
        return "PhoenixBridgeAnalyticsData(count=" + this.count + ", versionCalled=" + this.versionCalled + ", isLatestVersionCalled=" + this.isLatestVersionCalled + ", skipTimeout=" + this.skipTimeout + ")";
    }

    public /* synthetic */ PhoenixBridgeAnalyticsData(int i10, int i11, boolean z10, Boolean bool, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, z10, (i12 & 8) != 0 ? Boolean.FALSE : bool);
    }
}
