package p389mk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.MY3jR;

/* JADX INFO: renamed from: mk.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0011¨\u0006$"}, d2 = {"Lmk/LNd998w;", "Lnet/one97/paytm/pluginupi/common/model/MY3jR;", "", "status", "responseCode", "responseMessage", "requestId", "Lmk/RFQ3AA8;", "respDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmk/RFQ3AA8;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lmk/RFQ3AA8;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmk/RFQ3AA8;)Lmk/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getResponseCode", "getResponseMessage", "getRequestId", "Lmk/RFQ3AA8;", "getRespDetails", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginCommonMapperStatusModel extends MY3jR {
    public static final int $stable = 0;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respDetails")
    private final UpiPluginCommonMapperStatusDetail respDetails;

    @SerializedName("respCode")
    private final String responseCode;

    @SerializedName("respMessage")
    private final String responseMessage;

    @SerializedName("status")
    private final String status;

    public UpiPluginCommonMapperStatusModel(String status, String responseCode, String responseMessage, String requestId, UpiPluginCommonMapperStatusDetail respDetails) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(respDetails, "respDetails");
        this.status = status;
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
        this.requestId = requestId;
        this.respDetails = respDetails;
    }

    public static /* synthetic */ UpiPluginCommonMapperStatusModel copy$default(UpiPluginCommonMapperStatusModel upiPluginCommonMapperStatusModel, String str, String str2, String str3, String str4, UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginCommonMapperStatusModel.status;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginCommonMapperStatusModel.responseCode;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginCommonMapperStatusModel.responseMessage;
        }
        if ((i10 & 8) != 0) {
            str4 = upiPluginCommonMapperStatusModel.requestId;
        }
        if ((i10 & 16) != 0) {
            upiPluginCommonMapperStatusDetail = upiPluginCommonMapperStatusModel.respDetails;
        }
        UpiPluginCommonMapperStatusDetail upiPluginCommonMapperStatusDetail2 = upiPluginCommonMapperStatusDetail;
        String str5 = str3;
        return upiPluginCommonMapperStatusModel.copy(str, str2, str5, str4, upiPluginCommonMapperStatusDetail2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResponseMessage() {
        return this.responseMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UpiPluginCommonMapperStatusDetail getRespDetails() {
        return this.respDetails;
    }

    public final UpiPluginCommonMapperStatusModel copy(String status, String responseCode, String responseMessage, String requestId, UpiPluginCommonMapperStatusDetail respDetails) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        Intrinsics.checkNotNullParameter(responseMessage, "responseMessage");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(respDetails, "respDetails");
        return new UpiPluginCommonMapperStatusModel(status, responseCode, responseMessage, requestId, respDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginCommonMapperStatusModel)) {
            return false;
        }
        UpiPluginCommonMapperStatusModel upiPluginCommonMapperStatusModel = (UpiPluginCommonMapperStatusModel) other;
        return Intrinsics.areEqual(this.status, upiPluginCommonMapperStatusModel.status) && Intrinsics.areEqual(this.responseCode, upiPluginCommonMapperStatusModel.responseCode) && Intrinsics.areEqual(this.responseMessage, upiPluginCommonMapperStatusModel.responseMessage) && Intrinsics.areEqual(this.requestId, upiPluginCommonMapperStatusModel.requestId) && Intrinsics.areEqual(this.respDetails, upiPluginCommonMapperStatusModel.respDetails);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final UpiPluginCommonMapperStatusDetail getRespDetails() {
        return this.respDetails;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getResponseMessage() {
        return this.responseMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((((this.status.hashCode() * 31) + this.responseCode.hashCode()) * 31) + this.responseMessage.hashCode()) * 31) + this.requestId.hashCode()) * 31) + this.respDetails.hashCode();
    }

    public String toString() {
        return "UpiPluginCommonMapperStatusModel(status=" + this.status + ", responseCode=" + this.responseCode + ", responseMessage=" + this.responseMessage + ", requestId=" + this.requestId + ", respDetails=" + this.respDetails + ")";
    }
}
