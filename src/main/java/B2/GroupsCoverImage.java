package B2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: B2.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"LB2/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "startRange", "endRange", "", "url", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)LB2/RFQ3AA8;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getStartRange", "getEndRange", "Ljava/lang/String;", "getUrl", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GroupsCoverImage implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("endRange")
    private final Integer endRange;

    @SerializedName("startRange")
    private final Integer startRange;

    @SerializedName("url")
    private final String url;

    public GroupsCoverImage() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GroupsCoverImage copy$default(GroupsCoverImage groupsCoverImage, Integer num, Integer num2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = groupsCoverImage.startRange;
        }
        if ((i10 & 2) != 0) {
            num2 = groupsCoverImage.endRange;
        }
        if ((i10 & 4) != 0) {
            str = groupsCoverImage.url;
        }
        return groupsCoverImage.copy(num, num2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStartRange() {
        return this.startRange;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getEndRange() {
        return this.endRange;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final GroupsCoverImage copy(Integer startRange, Integer endRange, String url) {
        return new GroupsCoverImage(startRange, endRange, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupsCoverImage)) {
            return false;
        }
        GroupsCoverImage groupsCoverImage = (GroupsCoverImage) other;
        return Intrinsics.areEqual(this.startRange, groupsCoverImage.startRange) && Intrinsics.areEqual(this.endRange, groupsCoverImage.endRange) && Intrinsics.areEqual(this.url, groupsCoverImage.url);
    }

    public final Integer getEndRange() {
        return this.endRange;
    }

    public final Integer getStartRange() {
        return this.startRange;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        Integer num = this.startRange;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.endRange;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.url;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GroupsCoverImage(startRange=" + this.startRange + ", endRange=" + this.endRange + ", url=" + this.url + ")";
    }

    public GroupsCoverImage(Integer num, Integer num2, String str) {
        this.startRange = num;
        this.endRange = num2;
        this.url = str;
    }

    public /* synthetic */ GroupsCoverImage(Integer num, Integer num2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? -1 : num, (i10 & 2) != 0 ? -1 : num2, (i10 & 4) != 0 ? "" : str);
    }
}
