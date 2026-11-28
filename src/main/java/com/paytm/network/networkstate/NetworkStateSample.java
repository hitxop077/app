package com.paytm.network.networkstate;

import com.paytm.network.NetworkState;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/paytm/network/networkstate/NetworkStateSample;", "", "state", "Lcom/paytm/network/NetworkState;", "timeStamp", "", "<init>", "(Lcom/paytm/network/NetworkState;J)V", "getState", "()Lcom/paytm/network/NetworkState;", "getTimeStamp", "()J", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NetworkStateSample {
    private final NetworkState state;
    private final long timeStamp;

    public NetworkStateSample(NetworkState state, long j10) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.timeStamp = j10;
    }

    public static /* synthetic */ NetworkStateSample copy$default(NetworkStateSample networkStateSample, NetworkState networkState, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            networkState = networkStateSample.state;
        }
        if ((i10 & 2) != 0) {
            j10 = networkStateSample.timeStamp;
        }
        return networkStateSample.copy(networkState, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NetworkState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final NetworkStateSample copy(NetworkState state, long timeStamp) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new NetworkStateSample(state, timeStamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkStateSample)) {
            return false;
        }
        NetworkStateSample networkStateSample = (NetworkStateSample) other;
        return this.state == networkStateSample.state && this.timeStamp == networkStateSample.timeStamp;
    }

    public final NetworkState getState() {
        return this.state;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        return Long.hashCode(this.timeStamp) + (this.state.hashCode() * 31);
    }

    public String toString() {
        return "NetworkStateSample(state=" + this.state + ", timeStamp=" + this.timeStamp + ")";
    }
}
