package p765z8;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: z8.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002Bg\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018Jp\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b'\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b(\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b)\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b*\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b+\u0010\u0010R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0018¨\u0006."}, d2 = {"Lz8/W7Cnq5;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/oauth/networkmodule/OauthDataModel;", "", "workflowId", "workflowStatus", "nextStep", "status", "message", "responseCode", "requestId", "Lz8/GU39Hcg;", "responseData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz8/GU39Hcg;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Lz8/GU39Hcg;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz8/GU39Hcg;)Lz8/W7Cnq5;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getWorkflowId", "getWorkflowStatus", "getNextStep", "getStatus", "getMessage", "getResponseCode", "getRequestId", "Lz8/GU39Hcg;", "getResponseData", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InitiateDebAPIModel extends PBNetworkDataModel {

    @SerializedName("message")
    private final String message;

    @SerializedName("nextStep")
    private final String nextStep;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("responseData")
    private final InitiateDebResponseAPIModel responseData;

    @SerializedName("status")
    private final String status;

    @SerializedName("workflowId")
    private final String workflowId;

    @SerializedName("workflowStatus")
    private final String workflowStatus;

    public InitiateDebAPIModel() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ InitiateDebAPIModel copy$default(InitiateDebAPIModel initiateDebAPIModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, InitiateDebResponseAPIModel initiateDebResponseAPIModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = initiateDebAPIModel.workflowId;
        }
        if ((i10 & 2) != 0) {
            str2 = initiateDebAPIModel.workflowStatus;
        }
        if ((i10 & 4) != 0) {
            str3 = initiateDebAPIModel.nextStep;
        }
        if ((i10 & 8) != 0) {
            str4 = initiateDebAPIModel.status;
        }
        if ((i10 & 16) != 0) {
            str5 = initiateDebAPIModel.message;
        }
        if ((i10 & 32) != 0) {
            str6 = initiateDebAPIModel.responseCode;
        }
        if ((i10 & 64) != 0) {
            str7 = initiateDebAPIModel.requestId;
        }
        if ((i10 & 128) != 0) {
            initiateDebResponseAPIModel = initiateDebAPIModel.responseData;
        }
        String str8 = str7;
        InitiateDebResponseAPIModel initiateDebResponseAPIModel2 = initiateDebResponseAPIModel;
        String str9 = str5;
        String str10 = str6;
        return initiateDebAPIModel.copy(str, str2, str3, str4, str9, str10, str8, initiateDebResponseAPIModel2);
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

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final InitiateDebResponseAPIModel getResponseData() {
        return this.responseData;
    }

    public final InitiateDebAPIModel copy(String workflowId, String workflowStatus, String nextStep, String status, String message, String responseCode, String requestId, InitiateDebResponseAPIModel responseData) {
        return new InitiateDebAPIModel(workflowId, workflowStatus, nextStep, status, message, responseCode, requestId, responseData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitiateDebAPIModel)) {
            return false;
        }
        InitiateDebAPIModel initiateDebAPIModel = (InitiateDebAPIModel) other;
        return Intrinsics.areEqual(this.workflowId, initiateDebAPIModel.workflowId) && Intrinsics.areEqual(this.workflowStatus, initiateDebAPIModel.workflowStatus) && Intrinsics.areEqual(this.nextStep, initiateDebAPIModel.nextStep) && Intrinsics.areEqual(this.status, initiateDebAPIModel.status) && Intrinsics.areEqual(this.message, initiateDebAPIModel.message) && Intrinsics.areEqual(this.responseCode, initiateDebAPIModel.responseCode) && Intrinsics.areEqual(this.requestId, initiateDebAPIModel.requestId) && Intrinsics.areEqual(this.responseData, initiateDebAPIModel.responseData);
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

    public final InitiateDebResponseAPIModel getResponseData() {
        return this.responseData;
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
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        InitiateDebResponseAPIModel initiateDebResponseAPIModel = this.responseData;
        return iHashCode7 + (initiateDebResponseAPIModel != null ? initiateDebResponseAPIModel.hashCode() : 0);
    }

    public String toString() {
        return "InitiateDebAPIModel(workflowId=" + this.workflowId + ", workflowStatus=" + this.workflowStatus + ", nextStep=" + this.nextStep + ", status=" + this.status + ", message=" + this.message + ", responseCode=" + this.responseCode + ", requestId=" + this.requestId + ", responseData=" + this.responseData + ")";
    }

    public /* synthetic */ InitiateDebAPIModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, InitiateDebResponseAPIModel initiateDebResponseAPIModel, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : initiateDebResponseAPIModel);
    }

    public InitiateDebAPIModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, InitiateDebResponseAPIModel initiateDebResponseAPIModel) {
        this.workflowId = str;
        this.workflowStatus = str2;
        this.nextStep = str3;
        this.status = str4;
        this.message = str5;
        this.responseCode = str6;
        this.requestId = str7;
        this.responseData = initiateDebResponseAPIModel;
    }
}
