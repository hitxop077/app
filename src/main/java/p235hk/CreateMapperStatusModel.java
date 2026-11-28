package p235hk;

import Lj.N1vNRFSd;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: hk.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lhk/AAnYcst;", "LLj/N1vNRFSd;", "", "requestId", "Lhk/LNd998w;", "respDetails", "<init>", "(Ljava/lang/String;Lhk/LNd998w;)V", "component1", "()Ljava/lang/String;", "component2", "()Lhk/LNd998w;", "copy", "(Ljava/lang/String;Lhk/LNd998w;)Lhk/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRequestId", "Lhk/LNd998w;", "getRespDetails", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CreateMapperStatusModel extends N1vNRFSd {
    public static final int $stable = 0;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respDetails")
    private final StatusRespDetails respDetails;

    public CreateMapperStatusModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CreateMapperStatusModel copy$default(CreateMapperStatusModel createMapperStatusModel, String str, StatusRespDetails statusRespDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = createMapperStatusModel.requestId;
        }
        if ((i10 & 2) != 0) {
            statusRespDetails = createMapperStatusModel.respDetails;
        }
        return createMapperStatusModel.copy(str, statusRespDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StatusRespDetails getRespDetails() {
        return this.respDetails;
    }

    public final CreateMapperStatusModel copy(String requestId, StatusRespDetails respDetails) {
        return new CreateMapperStatusModel(requestId, respDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateMapperStatusModel)) {
            return false;
        }
        CreateMapperStatusModel createMapperStatusModel = (CreateMapperStatusModel) other;
        return Intrinsics.areEqual(this.requestId, createMapperStatusModel.requestId) && Intrinsics.areEqual(this.respDetails, createMapperStatusModel.respDetails);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final StatusRespDetails getRespDetails() {
        return this.respDetails;
    }

    public int hashCode() {
        String str = this.requestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        StatusRespDetails statusRespDetails = this.respDetails;
        return iHashCode + (statusRespDetails != null ? statusRespDetails.hashCode() : 0);
    }

    public String toString() {
        return "CreateMapperStatusModel(requestId=" + this.requestId + ", respDetails=" + this.respDetails + ")";
    }

    public /* synthetic */ CreateMapperStatusModel(String str, StatusRespDetails statusRespDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : statusRespDetails);
    }

    public CreateMapperStatusModel(String str, StatusRespDetails statusRespDetails) {
        this.requestId = str;
        this.respDetails = statusRespDetails;
    }
}
