package Hf;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hf.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ8\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR$\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"LHf/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "", "_200", "Non200", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)LHf/AAnYcst;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "get_200", "getNon200", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfflineEventConfigResponse implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("Non200")
    private final List<String> Non200;

    @SerializedName("200")
    private final List<String> _200;

    public OfflineEventConfigResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfflineEventConfigResponse copy$default(OfflineEventConfigResponse offlineEventConfigResponse, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = offlineEventConfigResponse._200;
        }
        if ((i10 & 2) != 0) {
            list2 = offlineEventConfigResponse.Non200;
        }
        return offlineEventConfigResponse.copy(list, list2);
    }

    public final List<String> component1() {
        return this._200;
    }

    public final List<String> component2() {
        return this.Non200;
    }

    public final OfflineEventConfigResponse copy(List<String> _200, List<String> Non200) {
        return new OfflineEventConfigResponse(_200, Non200);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineEventConfigResponse)) {
            return false;
        }
        OfflineEventConfigResponse offlineEventConfigResponse = (OfflineEventConfigResponse) other;
        return Intrinsics.areEqual(this._200, offlineEventConfigResponse._200) && Intrinsics.areEqual(this.Non200, offlineEventConfigResponse.Non200);
    }

    public final List<String> getNon200() {
        return this.Non200;
    }

    public final List<String> get_200() {
        return this._200;
    }

    public int hashCode() {
        List<String> list = this._200;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.Non200;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "OfflineEventConfigResponse(_200=" + this._200 + ", Non200=" + this.Non200 + ")";
    }

    public OfflineEventConfigResponse(List<String> list, List<String> list2) {
        this._200 = list;
        this.Non200 = list2;
    }

    public /* synthetic */ OfflineEventConfigResponse(List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }
}
