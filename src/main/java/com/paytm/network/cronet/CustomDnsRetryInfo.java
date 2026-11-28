package com.paytm.network.cronet;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/paytm/network/cronet/CustomDnsRetryInfo;", "", "dnsServer", "", "resolvedIps", "", "attemptIndex", "", "wasSticky", "", "latencyMs", "", "<init>", "(Ljava/lang/String;Ljava/util/List;IZJ)V", "getDnsServer", "()Ljava/lang/String;", "getResolvedIps", "()Ljava/util/List;", "getAttemptIndex", "()I", "getWasSticky", "()Z", "getLatencyMs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CustomDnsRetryInfo {
    private final int attemptIndex;
    private final String dnsServer;
    private final long latencyMs;
    private final List<String> resolvedIps;
    private final boolean wasSticky;

    public CustomDnsRetryInfo(String dnsServer, List<String> resolvedIps, int i10, boolean z10, long j10) {
        Intrinsics.checkNotNullParameter(dnsServer, "dnsServer");
        Intrinsics.checkNotNullParameter(resolvedIps, "resolvedIps");
        this.dnsServer = dnsServer;
        this.resolvedIps = resolvedIps;
        this.attemptIndex = i10;
        this.wasSticky = z10;
        this.latencyMs = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomDnsRetryInfo copy$default(CustomDnsRetryInfo customDnsRetryInfo, String str, List list, int i10, boolean z10, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = customDnsRetryInfo.dnsServer;
        }
        if ((i11 & 2) != 0) {
            list = customDnsRetryInfo.resolvedIps;
        }
        if ((i11 & 4) != 0) {
            i10 = customDnsRetryInfo.attemptIndex;
        }
        if ((i11 & 8) != 0) {
            z10 = customDnsRetryInfo.wasSticky;
        }
        if ((i11 & 16) != 0) {
            j10 = customDnsRetryInfo.latencyMs;
        }
        long j11 = j10;
        return customDnsRetryInfo.copy(str, list, i10, z10, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDnsServer() {
        return this.dnsServer;
    }

    public final List<String> component2() {
        return this.resolvedIps;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAttemptIndex() {
        return this.attemptIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getWasSticky() {
        return this.wasSticky;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLatencyMs() {
        return this.latencyMs;
    }

    public final CustomDnsRetryInfo copy(String dnsServer, List<String> resolvedIps, int attemptIndex, boolean wasSticky, long latencyMs) {
        Intrinsics.checkNotNullParameter(dnsServer, "dnsServer");
        Intrinsics.checkNotNullParameter(resolvedIps, "resolvedIps");
        return new CustomDnsRetryInfo(dnsServer, resolvedIps, attemptIndex, wasSticky, latencyMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomDnsRetryInfo)) {
            return false;
        }
        CustomDnsRetryInfo customDnsRetryInfo = (CustomDnsRetryInfo) other;
        return Intrinsics.areEqual(this.dnsServer, customDnsRetryInfo.dnsServer) && Intrinsics.areEqual(this.resolvedIps, customDnsRetryInfo.resolvedIps) && this.attemptIndex == customDnsRetryInfo.attemptIndex && this.wasSticky == customDnsRetryInfo.wasSticky && this.latencyMs == customDnsRetryInfo.latencyMs;
    }

    public final int getAttemptIndex() {
        return this.attemptIndex;
    }

    public final String getDnsServer() {
        return this.dnsServer;
    }

    public final long getLatencyMs() {
        return this.latencyMs;
    }

    public final List<String> getResolvedIps() {
        return this.resolvedIps;
    }

    public final boolean getWasSticky() {
        return this.wasSticky;
    }

    public int hashCode() {
        return Long.hashCode(this.latencyMs) + ((Boolean.hashCode(this.wasSticky) + ((Integer.hashCode(this.attemptIndex) + ((this.resolvedIps.hashCode() + (this.dnsServer.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "CustomDnsRetryInfo(dnsServer=" + this.dnsServer + ", resolvedIps=" + this.resolvedIps + ", attemptIndex=" + this.attemptIndex + ", wasSticky=" + this.wasSticky + ", latencyMs=" + this.latencyMs + ")";
    }
}
