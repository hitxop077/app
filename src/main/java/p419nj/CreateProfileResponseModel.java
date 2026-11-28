package p419nj;

import Lj.N1vNRFSd;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: nj.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnj/MY3jR;", "LLj/N1vNRFSd;", "", "requestId", "Lnj/AAnYcst;", "respDetails", "<init>", "(Ljava/lang/String;Lnj/AAnYcst;)V", "component1", "()Ljava/lang/String;", "component2", "()Lnj/AAnYcst;", "copy", "(Ljava/lang/String;Lnj/AAnYcst;)Lnj/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRequestId", "Lnj/AAnYcst;", "getRespDetails", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CreateProfileResponseModel extends N1vNRFSd {
    public static final int $stable = 8;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respDetails")
    private final CreateProfileResponseStatus respDetails;

    public CreateProfileResponseModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CreateProfileResponseModel copy$default(CreateProfileResponseModel createProfileResponseModel, String str, CreateProfileResponseStatus createProfileResponseStatus, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = createProfileResponseModel.requestId;
        }
        if ((i10 & 2) != 0) {
            createProfileResponseStatus = createProfileResponseModel.respDetails;
        }
        return createProfileResponseModel.copy(str, createProfileResponseStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CreateProfileResponseStatus getRespDetails() {
        return this.respDetails;
    }

    public final CreateProfileResponseModel copy(String requestId, CreateProfileResponseStatus respDetails) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new CreateProfileResponseModel(requestId, respDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateProfileResponseModel)) {
            return false;
        }
        CreateProfileResponseModel createProfileResponseModel = (CreateProfileResponseModel) other;
        return Intrinsics.areEqual(this.requestId, createProfileResponseModel.requestId) && Intrinsics.areEqual(this.respDetails, createProfileResponseModel.respDetails);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final CreateProfileResponseStatus getRespDetails() {
        return this.respDetails;
    }

    public int hashCode() {
        int iHashCode = this.requestId.hashCode() * 31;
        CreateProfileResponseStatus createProfileResponseStatus = this.respDetails;
        return iHashCode + (createProfileResponseStatus == null ? 0 : createProfileResponseStatus.hashCode());
    }

    public String toString() {
        return "CreateProfileResponseModel(requestId=" + this.requestId + ", respDetails=" + this.respDetails + ")";
    }

    public /* synthetic */ CreateProfileResponseModel(String str, CreateProfileResponseStatus createProfileResponseStatus, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : createProfileResponseStatus);
    }

    public CreateProfileResponseModel(String requestId, CreateProfileResponseStatus createProfileResponseStatus) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.requestId = requestId;
        this.respDetails = createProfileResponseStatus;
    }
}
