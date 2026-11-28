package p170fh;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: fh.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ`\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0012R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001c¨\u00063"}, d2 = {"Lfh/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "userId", "month", CJRConstants.PAGE_NO, "", "Lfh/RFQ3AA8;", "userTagsSummary", "Lfh/MY3jR;", "paginationParams", "Lfh/AAnYcst;", "userTagAmountSummary", "", "fromCache", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lfh/MY3jR;Lfh/AAnYcst;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "()Lfh/MY3jR;", "component6", "()Lfh/AAnYcst;", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lfh/MY3jR;Lfh/AAnYcst;Z)Lfh/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserId", "getMonth", "getPageNo", "Ljava/util/List;", "getUserTagsSummary", "Lfh/MY3jR;", "getPaginationParams", "Lfh/AAnYcst;", "getUserTagAmountSummary", "Z", "getFromCache", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserTagsSummaryData extends IJRPaytmDataModel {
    public static final int $stable = 8;
    private final transient boolean fromCache;

    @SerializedName("month")
    private final String month;

    @SerializedName(CJRConstants.PAGE_NO)
    private final String pageNo;

    @SerializedName("paginationParams")
    private final PaginationParams paginationParams;

    @SerializedName("userId")
    private final String userId;

    @SerializedName("userTagAmountSummary")
    private final UserTagAmountSummary userTagAmountSummary;

    @SerializedName("userTagsSummary")
    private final List<UserTagSummary> userTagsSummary;

    public /* synthetic */ UserTagsSummaryData(String str, String str2, String str3, List list, PaginationParams paginationParams, UserTagAmountSummary userTagAmountSummary, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, (i10 & 16) != 0 ? null : paginationParams, (i10 & 32) != 0 ? null : userTagAmountSummary, (i10 & 64) != 0 ? false : z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserTagsSummaryData copy$default(UserTagsSummaryData userTagsSummaryData, String str, String str2, String str3, List list, PaginationParams paginationParams, UserTagAmountSummary userTagAmountSummary, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userTagsSummaryData.userId;
        }
        if ((i10 & 2) != 0) {
            str2 = userTagsSummaryData.month;
        }
        if ((i10 & 4) != 0) {
            str3 = userTagsSummaryData.pageNo;
        }
        if ((i10 & 8) != 0) {
            list = userTagsSummaryData.userTagsSummary;
        }
        if ((i10 & 16) != 0) {
            paginationParams = userTagsSummaryData.paginationParams;
        }
        if ((i10 & 32) != 0) {
            userTagAmountSummary = userTagsSummaryData.userTagAmountSummary;
        }
        if ((i10 & 64) != 0) {
            z10 = userTagsSummaryData.fromCache;
        }
        UserTagAmountSummary userTagAmountSummary2 = userTagAmountSummary;
        boolean z11 = z10;
        PaginationParams paginationParams2 = paginationParams;
        String str4 = str3;
        return userTagsSummaryData.copy(str, str2, str4, list, paginationParams2, userTagAmountSummary2, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageNo() {
        return this.pageNo;
    }

    public final List<UserTagSummary> component4() {
        return this.userTagsSummary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PaginationParams getPaginationParams() {
        return this.paginationParams;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final UserTagAmountSummary getUserTagAmountSummary() {
        return this.userTagAmountSummary;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getFromCache() {
        return this.fromCache;
    }

    public final UserTagsSummaryData copy(String userId, String month, String pageNo, List<UserTagSummary> userTagsSummary, PaginationParams paginationParams, UserTagAmountSummary userTagAmountSummary, boolean fromCache) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(pageNo, "pageNo");
        Intrinsics.checkNotNullParameter(userTagsSummary, "userTagsSummary");
        return new UserTagsSummaryData(userId, month, pageNo, userTagsSummary, paginationParams, userTagAmountSummary, fromCache);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserTagsSummaryData)) {
            return false;
        }
        UserTagsSummaryData userTagsSummaryData = (UserTagsSummaryData) other;
        return Intrinsics.areEqual(this.userId, userTagsSummaryData.userId) && Intrinsics.areEqual(this.month, userTagsSummaryData.month) && Intrinsics.areEqual(this.pageNo, userTagsSummaryData.pageNo) && Intrinsics.areEqual(this.userTagsSummary, userTagsSummaryData.userTagsSummary) && Intrinsics.areEqual(this.paginationParams, userTagsSummaryData.paginationParams) && Intrinsics.areEqual(this.userTagAmountSummary, userTagsSummaryData.userTagAmountSummary) && this.fromCache == userTagsSummaryData.fromCache;
    }

    public final boolean getFromCache() {
        return this.fromCache;
    }

    public final String getMonth() {
        return this.month;
    }

    public final String getPageNo() {
        return this.pageNo;
    }

    public final PaginationParams getPaginationParams() {
        return this.paginationParams;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final UserTagAmountSummary getUserTagAmountSummary() {
        return this.userTagAmountSummary;
    }

    public final List<UserTagSummary> getUserTagsSummary() {
        return this.userTagsSummary;
    }

    public int hashCode() {
        int iHashCode = ((((((this.userId.hashCode() * 31) + this.month.hashCode()) * 31) + this.pageNo.hashCode()) * 31) + this.userTagsSummary.hashCode()) * 31;
        PaginationParams paginationParams = this.paginationParams;
        int iHashCode2 = (iHashCode + (paginationParams == null ? 0 : paginationParams.hashCode())) * 31;
        UserTagAmountSummary userTagAmountSummary = this.userTagAmountSummary;
        return ((iHashCode2 + (userTagAmountSummary != null ? userTagAmountSummary.hashCode() : 0)) * 31) + Boolean.hashCode(this.fromCache);
    }

    public String toString() {
        return "UserTagsSummaryData(userId=" + this.userId + ", month=" + this.month + ", pageNo=" + this.pageNo + ", userTagsSummary=" + this.userTagsSummary + ", paginationParams=" + this.paginationParams + ", userTagAmountSummary=" + this.userTagAmountSummary + ", fromCache=" + this.fromCache + ")";
    }

    public UserTagsSummaryData(String userId, String month, String pageNo, List<UserTagSummary> userTagsSummary, PaginationParams paginationParams, UserTagAmountSummary userTagAmountSummary, boolean z10) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(pageNo, "pageNo");
        Intrinsics.checkNotNullParameter(userTagsSummary, "userTagsSummary");
        this.userId = userId;
        this.month = month;
        this.pageNo = pageNo;
        this.userTagsSummary = userTagsSummary;
        this.paginationParams = paginationParams;
        this.userTagAmountSummary = userTagAmountSummary;
        this.fromCache = z10;
    }
}
