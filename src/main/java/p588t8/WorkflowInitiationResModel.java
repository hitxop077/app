package p588t8;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: t8.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lt8/N1vNRFSd;", "Lt8/MY3jR;", "", "workflowId", "workflowName", "Lt8/LNd998w;", "responseData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lt8/LNd998w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getWorkflowId", "getWorkflowName", "Lt8/LNd998w;", "getResponseData", "()Lt8/LNd998w;", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WorkflowInitiationResModel extends MY3jR {

    @SerializedName("responseData")
    private final ResponseData responseData;

    @SerializedName("workflowId")
    private final String workflowId;

    @SerializedName("workflowStatus")
    private final String workflowName;

    public WorkflowInitiationResModel() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkflowInitiationResModel)) {
            return false;
        }
        WorkflowInitiationResModel workflowInitiationResModel = (WorkflowInitiationResModel) other;
        return Intrinsics.areEqual(this.workflowId, workflowInitiationResModel.workflowId) && Intrinsics.areEqual(this.workflowName, workflowInitiationResModel.workflowName) && Intrinsics.areEqual(this.responseData, workflowInitiationResModel.responseData);
    }

    public final ResponseData getResponseData() {
        return this.responseData;
    }

    public int hashCode() {
        String str = this.workflowId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.workflowName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ResponseData responseData = this.responseData;
        return iHashCode2 + (responseData != null ? responseData.hashCode() : 0);
    }

    public String toString() {
        return "WorkflowInitiationResModel(workflowId=" + this.workflowId + ", workflowName=" + this.workflowName + ", responseData=" + this.responseData + ")";
    }

    public /* synthetic */ WorkflowInitiationResModel(String str, String str2, ResponseData responseData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : responseData);
    }

    public WorkflowInitiationResModel(String str, String str2, ResponseData responseData) {
        this.workflowId = str;
        this.workflowName = str2;
        this.responseData = responseData;
    }
}
