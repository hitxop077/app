package p554s4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: s4.Lx1jI, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, d2 = {"Ls4/Lx1jI;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Ls4/Bv3FS;", "pagination", "", "hasMore", "", "Ls4/GU39Hcg;", "reminderList", "<init>", "(Ls4/Bv3FS;Ljava/lang/Boolean;Ljava/util/List;)V", "component1", "()Ls4/Bv3FS;", "component2", "()Ljava/lang/Boolean;", "component3", "()Ljava/util/List;", "copy", "(Ls4/Bv3FS;Ljava/lang/Boolean;Ljava/util/List;)Ls4/Lx1jI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ls4/Bv3FS;", "getPagination", "Ljava/lang/Boolean;", "getHasMore", "Ljava/util/List;", "getReminderList", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReminderListResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("hasMore")
    private final Boolean hasMore;

    @SerializedName("pagination")
    private final ReminderPaginationData pagination;

    @SerializedName("remindersList")
    private final List<ReminderApiData> reminderList;

    public ReminderListResponse(ReminderPaginationData reminderPaginationData, Boolean bool, List<ReminderApiData> list) {
        this.pagination = reminderPaginationData;
        this.hasMore = bool;
        this.reminderList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReminderListResponse copy$default(ReminderListResponse reminderListResponse, ReminderPaginationData reminderPaginationData, Boolean bool, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            reminderPaginationData = reminderListResponse.pagination;
        }
        if ((i10 & 2) != 0) {
            bool = reminderListResponse.hasMore;
        }
        if ((i10 & 4) != 0) {
            list = reminderListResponse.reminderList;
        }
        return reminderListResponse.copy(reminderPaginationData, bool, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReminderPaginationData getPagination() {
        return this.pagination;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final List<ReminderApiData> component3() {
        return this.reminderList;
    }

    public final ReminderListResponse copy(ReminderPaginationData pagination, Boolean hasMore, List<ReminderApiData> reminderList) {
        return new ReminderListResponse(pagination, hasMore, reminderList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReminderListResponse)) {
            return false;
        }
        ReminderListResponse reminderListResponse = (ReminderListResponse) other;
        return Intrinsics.areEqual(this.pagination, reminderListResponse.pagination) && Intrinsics.areEqual(this.hasMore, reminderListResponse.hasMore) && Intrinsics.areEqual(this.reminderList, reminderListResponse.reminderList);
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final ReminderPaginationData getPagination() {
        return this.pagination;
    }

    public final List<ReminderApiData> getReminderList() {
        return this.reminderList;
    }

    public int hashCode() {
        ReminderPaginationData reminderPaginationData = this.pagination;
        int iHashCode = (reminderPaginationData == null ? 0 : reminderPaginationData.hashCode()) * 31;
        Boolean bool = this.hasMore;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<ReminderApiData> list = this.reminderList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ReminderListResponse(pagination=" + this.pagination + ", hasMore=" + this.hasMore + ", reminderList=" + this.reminderList + ")";
    }
}
