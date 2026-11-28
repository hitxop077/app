package p248i2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: i2.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Li2/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "versionCode", "Li2/LNd998w;", "whitelistConfig", "<init>", "(Ljava/lang/String;Li2/LNd998w;)V", "component1", "()Ljava/lang/String;", "component2", "()Li2/LNd998w;", "copy", "(Ljava/lang/String;Li2/LNd998w;)Li2/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVersionCode", "Li2/LNd998w;", "getWhitelistConfig", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EventFluxVersionConfigItem implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("androidVersionCode")
    private final String versionCode;

    @SerializedName("whitelist")
    private final WhiteListConfig whitelistConfig;

    public EventFluxVersionConfigItem(String versionCode, WhiteListConfig whitelistConfig) {
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        Intrinsics.checkNotNullParameter(whitelistConfig, "whitelistConfig");
        this.versionCode = versionCode;
        this.whitelistConfig = whitelistConfig;
    }

    public static /* synthetic */ EventFluxVersionConfigItem copy$default(EventFluxVersionConfigItem eventFluxVersionConfigItem, String str, WhiteListConfig whiteListConfig, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = eventFluxVersionConfigItem.versionCode;
        }
        if ((i10 & 2) != 0) {
            whiteListConfig = eventFluxVersionConfigItem.whitelistConfig;
        }
        return eventFluxVersionConfigItem.copy(str, whiteListConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WhiteListConfig getWhitelistConfig() {
        return this.whitelistConfig;
    }

    public final EventFluxVersionConfigItem copy(String versionCode, WhiteListConfig whitelistConfig) {
        Intrinsics.checkNotNullParameter(versionCode, "versionCode");
        Intrinsics.checkNotNullParameter(whitelistConfig, "whitelistConfig");
        return new EventFluxVersionConfigItem(versionCode, whitelistConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventFluxVersionConfigItem)) {
            return false;
        }
        EventFluxVersionConfigItem eventFluxVersionConfigItem = (EventFluxVersionConfigItem) other;
        return Intrinsics.areEqual(this.versionCode, eventFluxVersionConfigItem.versionCode) && Intrinsics.areEqual(this.whitelistConfig, eventFluxVersionConfigItem.whitelistConfig);
    }

    public final String getVersionCode() {
        return this.versionCode;
    }

    public final WhiteListConfig getWhitelistConfig() {
        return this.whitelistConfig;
    }

    public int hashCode() {
        return (this.versionCode.hashCode() * 31) + this.whitelistConfig.hashCode();
    }

    public String toString() {
        return "EventFluxVersionConfigItem(versionCode=" + this.versionCode + ", whitelistConfig=" + this.whitelistConfig + ")";
    }
}
