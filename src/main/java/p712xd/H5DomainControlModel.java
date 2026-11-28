package p712xd;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: xd.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJD\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lxd/GU39Hcg;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "enable", "allowRedirection", "", "", "blacklist", "whiteList", "<init>", "(ZZLjava/util/List;Ljava/util/List;)V", "component1", "()Z", "component2", "component3", "()Ljava/util/List;", "component4", "copy", "(ZZLjava/util/List;Ljava/util/List;)Lxd/GU39Hcg;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getEnable", "getAllowRedirection", "Ljava/util/List;", "getBlacklist", "getWhiteList", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class H5DomainControlModel extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("allowRedirection")
    private final boolean allowRedirection;

    @SerializedName("blacklist")
    private final List<String> blacklist;

    @SerializedName("enable")
    private final boolean enable;

    @SerializedName("whitelist")
    private final List<String> whiteList;

    public H5DomainControlModel(boolean z10, boolean z11, List<String> blacklist, List<String> whiteList) {
        Intrinsics.checkNotNullParameter(blacklist, "blacklist");
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        this.enable = z10;
        this.allowRedirection = z11;
        this.blacklist = blacklist;
        this.whiteList = whiteList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ H5DomainControlModel copy$default(H5DomainControlModel h5DomainControlModel, boolean z10, boolean z11, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = h5DomainControlModel.enable;
        }
        if ((i10 & 2) != 0) {
            z11 = h5DomainControlModel.allowRedirection;
        }
        if ((i10 & 4) != 0) {
            list = h5DomainControlModel.blacklist;
        }
        if ((i10 & 8) != 0) {
            list2 = h5DomainControlModel.whiteList;
        }
        return h5DomainControlModel.copy(z10, z11, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAllowRedirection() {
        return this.allowRedirection;
    }

    public final List<String> component3() {
        return this.blacklist;
    }

    public final List<String> component4() {
        return this.whiteList;
    }

    public final H5DomainControlModel copy(boolean enable, boolean allowRedirection, List<String> blacklist, List<String> whiteList) {
        Intrinsics.checkNotNullParameter(blacklist, "blacklist");
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        return new H5DomainControlModel(enable, allowRedirection, blacklist, whiteList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof H5DomainControlModel)) {
            return false;
        }
        H5DomainControlModel h5DomainControlModel = (H5DomainControlModel) other;
        return this.enable == h5DomainControlModel.enable && this.allowRedirection == h5DomainControlModel.allowRedirection && Intrinsics.areEqual(this.blacklist, h5DomainControlModel.blacklist) && Intrinsics.areEqual(this.whiteList, h5DomainControlModel.whiteList);
    }

    public final boolean getAllowRedirection() {
        return this.allowRedirection;
    }

    public final List<String> getBlacklist() {
        return this.blacklist;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.enable) * 31) + Boolean.hashCode(this.allowRedirection)) * 31) + this.blacklist.hashCode()) * 31) + this.whiteList.hashCode();
    }

    public String toString() {
        return "H5DomainControlModel(enable=" + this.enable + ", allowRedirection=" + this.allowRedirection + ", blacklist=" + this.blacklist + ", whiteList=" + this.whiteList + ")";
    }
}
