package p765z8;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: z8.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B[\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJd\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b$\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b%\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b&\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b'\u0010\u000e¨\u0006("}, d2 = {"Lz8/LNd998w;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/oauth/networkmodule/OauthDataModel;", "", "workflowId", "workflowStatus", "nextStep", "status", "message", "responseCode", "requestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lz8/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getWorkflowId", "getWorkflowStatus", "getNextStep", "getStatus", "getMessage", "getResponseCode", "getRequestId", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DebStatusAPIModel extends PBNetworkDataModel {

    @SerializedName("message")
    private final String message;

    @SerializedName("nextStep")
    private final String nextStep;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("status")
    private final String status;

    @SerializedName("workflowId")
    private final String workflowId;

    @SerializedName("workflowStatus")
    private final String workflowStatus;

    public DebStatusAPIModel() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ DebStatusAPIModel copy$default(DebStatusAPIModel debStatusAPIModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = debStatusAPIModel.workflowId;
        }
        if ((i10 & 2) != 0) {
            str2 = debStatusAPIModel.workflowStatus;
        }
        if ((i10 & 4) != 0) {
            str3 = debStatusAPIModel.nextStep;
        }
        if ((i10 & 8) != 0) {
            str4 = debStatusAPIModel.status;
        }
        if ((i10 & 16) != 0) {
            str5 = debStatusAPIModel.message;
        }
        if ((i10 & 32) != 0) {
            str6 = debStatusAPIModel.responseCode;
        }
        if ((i10 & 64) != 0) {
            str7 = debStatusAPIModel.requestId;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return debStatusAPIModel.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWorkflowId() {
        return this.workflowId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkflowStatus() {
        return this.workflowStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNextStep() {
        return this.nextStep;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final DebStatusAPIModel copy(String workflowId, String workflowStatus, String nextStep, String status, String message, String responseCode, String requestId) {
        return new DebStatusAPIModel(workflowId, workflowStatus, nextStep, status, message, responseCode, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebStatusAPIModel)) {
            return false;
        }
        DebStatusAPIModel debStatusAPIModel = (DebStatusAPIModel) other;
        return Intrinsics.areEqual(this.workflowId, debStatusAPIModel.workflowId) && Intrinsics.areEqual(this.workflowStatus, debStatusAPIModel.workflowStatus) && Intrinsics.areEqual(this.nextStep, debStatusAPIModel.nextStep) && Intrinsics.areEqual(this.status, debStatusAPIModel.status) && Intrinsics.areEqual(this.message, debStatusAPIModel.message) && Intrinsics.areEqual(this.responseCode, debStatusAPIModel.responseCode) && Intrinsics.areEqual(this.requestId, debStatusAPIModel.requestId);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getNextStep() {
        return this.nextStep;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getWorkflowId() {
        return this.workflowId;
    }

    public final String getWorkflowStatus() {
        return this.workflowStatus;
    }

    public int hashCode() {
        String str = this.workflowId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.workflowStatus;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nextStep;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.message;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.responseCode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.requestId;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "DebStatusAPIModel(workflowId=" + this.workflowId + ", workflowStatus=" + this.workflowStatus + ", nextStep=" + this.nextStep + ", status=" + this.status + ", message=" + this.message + ", responseCode=" + this.responseCode + ", requestId=" + this.requestId + ")";
    }

    public /* synthetic */ DebStatusAPIModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7);
    }

    public DebStatusAPIModel(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.workflowId = str;
        this.workflowStatus = str2;
        this.nextStep = str3;
        this.status = str4;
        this.message = str5;
        this.responseCode = str6;
        this.requestId = str7;
    }
}
