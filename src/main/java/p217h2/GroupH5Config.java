package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: h2.XR9Xco, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, d2 = {"Lh2/XR9Xco;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "createSplitUrl", "splitDetailsUrl", "aid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh2/XR9Xco;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCreateSplitUrl", "getSplitDetailsUrl", "getAid", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GroupH5Config implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("aid")
    private final String aid;

    @SerializedName("createSplitUrl")
    private final String createSplitUrl;

    @SerializedName("splitDetailsUrl")
    private final String splitDetailsUrl;

    public GroupH5Config(String str, String str2, String str3) {
        this.createSplitUrl = str;
        this.splitDetailsUrl = str2;
        this.aid = str3;
    }

    public static /* synthetic */ GroupH5Config copy$default(GroupH5Config groupH5Config, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = groupH5Config.createSplitUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = groupH5Config.splitDetailsUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = groupH5Config.aid;
        }
        return groupH5Config.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreateSplitUrl() {
        return this.createSplitUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSplitDetailsUrl() {
        return this.splitDetailsUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAid() {
        return this.aid;
    }

    public final GroupH5Config copy(String createSplitUrl, String splitDetailsUrl, String aid) {
        return new GroupH5Config(createSplitUrl, splitDetailsUrl, aid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupH5Config)) {
            return false;
        }
        GroupH5Config groupH5Config = (GroupH5Config) other;
        return Intrinsics.areEqual(this.createSplitUrl, groupH5Config.createSplitUrl) && Intrinsics.areEqual(this.splitDetailsUrl, groupH5Config.splitDetailsUrl) && Intrinsics.areEqual(this.aid, groupH5Config.aid);
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getCreateSplitUrl() {
        return this.createSplitUrl;
    }

    public final String getSplitDetailsUrl() {
        return this.splitDetailsUrl;
    }

    public int hashCode() {
        String str = this.createSplitUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.splitDetailsUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.aid;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GroupH5Config(createSplitUrl=" + this.createSplitUrl + ", splitDetailsUrl=" + this.splitDetailsUrl + ", aid=" + this.aid + ")";
    }
}
