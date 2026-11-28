package p170fh;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: fh.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b#\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b$\u0010\f¨\u0006%"}, d2 = {"Lfh/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "totalSpentAmt", "totalReceivedAmt", "", "totalSpentCount", "totalReceivedCount", "totalInvestedAmt", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;)V", "component1", "()Ljava/lang/Double;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;)Lfh/AAnYcst;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getTotalSpentAmt", "getTotalReceivedAmt", "Ljava/lang/Integer;", "getTotalSpentCount", "getTotalReceivedCount", "getTotalInvestedAmt", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserTagAmountSummary extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("totalInvestedAmt")
    private final Double totalInvestedAmt;

    @SerializedName("totalReceivedAmt")
    private final Double totalReceivedAmt;

    @SerializedName("totalReceivedCount")
    private final Integer totalReceivedCount;

    @SerializedName("totalSpentAmt")
    private final Double totalSpentAmt;

    @SerializedName("totalSpentCount")
    private final Integer totalSpentCount;

    public UserTagAmountSummary() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UserTagAmountSummary copy$default(UserTagAmountSummary userTagAmountSummary, Double d10, Double d11, Integer num, Integer num2, Double d12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = userTagAmountSummary.totalSpentAmt;
        }
        if ((i10 & 2) != 0) {
            d11 = userTagAmountSummary.totalReceivedAmt;
        }
        if ((i10 & 4) != 0) {
            num = userTagAmountSummary.totalSpentCount;
        }
        if ((i10 & 8) != 0) {
            num2 = userTagAmountSummary.totalReceivedCount;
        }
        if ((i10 & 16) != 0) {
            d12 = userTagAmountSummary.totalInvestedAmt;
        }
        Double d13 = d12;
        Integer num3 = num;
        return userTagAmountSummary.copy(d10, d11, num3, num2, d13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getTotalSpentAmt() {
        return this.totalSpentAmt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getTotalReceivedAmt() {
        return this.totalReceivedAmt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTotalSpentCount() {
        return this.totalSpentCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTotalReceivedCount() {
        return this.totalReceivedCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getTotalInvestedAmt() {
        return this.totalInvestedAmt;
    }

    public final UserTagAmountSummary copy(Double totalSpentAmt, Double totalReceivedAmt, Integer totalSpentCount, Integer totalReceivedCount, Double totalInvestedAmt) {
        return new UserTagAmountSummary(totalSpentAmt, totalReceivedAmt, totalSpentCount, totalReceivedCount, totalInvestedAmt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserTagAmountSummary)) {
            return false;
        }
        UserTagAmountSummary userTagAmountSummary = (UserTagAmountSummary) other;
        return Intrinsics.areEqual((Object) this.totalSpentAmt, (Object) userTagAmountSummary.totalSpentAmt) && Intrinsics.areEqual((Object) this.totalReceivedAmt, (Object) userTagAmountSummary.totalReceivedAmt) && Intrinsics.areEqual(this.totalSpentCount, userTagAmountSummary.totalSpentCount) && Intrinsics.areEqual(this.totalReceivedCount, userTagAmountSummary.totalReceivedCount) && Intrinsics.areEqual((Object) this.totalInvestedAmt, (Object) userTagAmountSummary.totalInvestedAmt);
    }

    public final Double getTotalInvestedAmt() {
        return this.totalInvestedAmt;
    }

    public final Double getTotalReceivedAmt() {
        return this.totalReceivedAmt;
    }

    public final Integer getTotalReceivedCount() {
        return this.totalReceivedCount;
    }

    public final Double getTotalSpentAmt() {
        return this.totalSpentAmt;
    }

    public final Integer getTotalSpentCount() {
        return this.totalSpentCount;
    }

    public int hashCode() {
        Double d10 = this.totalSpentAmt;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.totalReceivedAmt;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.totalSpentCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalReceivedCount;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d12 = this.totalInvestedAmt;
        return iHashCode4 + (d12 != null ? d12.hashCode() : 0);
    }

    public String toString() {
        return "UserTagAmountSummary(totalSpentAmt=" + this.totalSpentAmt + ", totalReceivedAmt=" + this.totalReceivedAmt + ", totalSpentCount=" + this.totalSpentCount + ", totalReceivedCount=" + this.totalReceivedCount + ", totalInvestedAmt=" + this.totalInvestedAmt + ")";
    }

    public /* synthetic */ UserTagAmountSummary(Double d10, Double d11, Integer num, Integer num2, Double d12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : d11, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : num2, (i10 & 16) != 0 ? null : d12);
    }

    public UserTagAmountSummary(Double d10, Double d11, Integer num, Integer num2, Double d12) {
        this.totalSpentAmt = d10;
        this.totalReceivedAmt = d11;
        this.totalSpentCount = num;
        this.totalReceivedCount = num2;
        this.totalInvestedAmt = d12;
    }
}
