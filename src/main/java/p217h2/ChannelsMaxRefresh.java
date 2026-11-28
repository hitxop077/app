package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: h2.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0019"}, d2 = {"Lh2/Bv3FS;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "maxRefreshCount", "", "isMaxRefreshRequired", "<init>", "(IZ)V", "component1", "()I", "component2", "()Z", "copy", "(IZ)Lh2/Bv3FS;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getMaxRefreshCount", "Z", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChannelsMaxRefresh implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("isMaxRefreshRequired")
    private final boolean isMaxRefreshRequired;

    @SerializedName("maxRefresh")
    private final int maxRefreshCount;

    public ChannelsMaxRefresh(int i10, boolean z10) {
        this.maxRefreshCount = i10;
        this.isMaxRefreshRequired = z10;
    }

    public static /* synthetic */ ChannelsMaxRefresh copy$default(ChannelsMaxRefresh channelsMaxRefresh, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = channelsMaxRefresh.maxRefreshCount;
        }
        if ((i11 & 2) != 0) {
            z10 = channelsMaxRefresh.isMaxRefreshRequired;
        }
        return channelsMaxRefresh.copy(i10, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxRefreshCount() {
        return this.maxRefreshCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsMaxRefreshRequired() {
        return this.isMaxRefreshRequired;
    }

    public final ChannelsMaxRefresh copy(int maxRefreshCount, boolean isMaxRefreshRequired) {
        return new ChannelsMaxRefresh(maxRefreshCount, isMaxRefreshRequired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelsMaxRefresh)) {
            return false;
        }
        ChannelsMaxRefresh channelsMaxRefresh = (ChannelsMaxRefresh) other;
        return this.maxRefreshCount == channelsMaxRefresh.maxRefreshCount && this.isMaxRefreshRequired == channelsMaxRefresh.isMaxRefreshRequired;
    }

    public final int getMaxRefreshCount() {
        return this.maxRefreshCount;
    }

    public int hashCode() {
        return (Integer.hashCode(this.maxRefreshCount) * 31) + Boolean.hashCode(this.isMaxRefreshRequired);
    }

    public final boolean isMaxRefreshRequired() {
        return this.isMaxRefreshRequired;
    }

    public String toString() {
        return "ChannelsMaxRefresh(maxRefreshCount=" + this.maxRefreshCount + ", isMaxRefreshRequired=" + this.isMaxRefreshRequired + ")";
    }
}
