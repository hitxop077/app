package Lj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Lj.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"LLj/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/MY3jR;", "", "status", "respCode", "respMessage", "requestId", "LLj/HicDZW;", "respDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLj/HicDZW;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()LLj/HicDZW;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLj/HicDZW;)LLj/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getRespCode", "getRespMessage", "getRequestId", "LLj/HicDZW;", "getRespDetails", "setRespDetails", "(LLj/HicDZW;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetOtpV3Response extends net.one97.paytm.pluginupi.common.model.MY3jR {
    public static final int $stable = 8;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respCode")
    private final String respCode;

    @SerializedName("respDetails")
    private UpiPluginGetOtpPollConfig respDetails;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName("status")
    private final String status;

    public /* synthetic */ GetOtpV3Response(String str, String str2, String str3, String str4, UpiPluginGetOtpPollConfig upiPluginGetOtpPollConfig, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? new UpiPluginGetOtpPollConfig(null, null, 3, null) : upiPluginGetOtpPollConfig);
    }

    public static /* synthetic */ GetOtpV3Response copy$default(GetOtpV3Response getOtpV3Response, String str, String str2, String str3, String str4, UpiPluginGetOtpPollConfig upiPluginGetOtpPollConfig, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = getOtpV3Response.status;
        }
        if ((i10 & 2) != 0) {
            str2 = getOtpV3Response.respCode;
        }
        if ((i10 & 4) != 0) {
            str3 = getOtpV3Response.respMessage;
        }
        if ((i10 & 8) != 0) {
            str4 = getOtpV3Response.requestId;
        }
        if ((i10 & 16) != 0) {
            upiPluginGetOtpPollConfig = getOtpV3Response.respDetails;
        }
        UpiPluginGetOtpPollConfig upiPluginGetOtpPollConfig2 = upiPluginGetOtpPollConfig;
        String str5 = str3;
        return getOtpV3Response.copy(str, str2, str5, str4, upiPluginGetOtpPollConfig2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UpiPluginGetOtpPollConfig getRespDetails() {
        return this.respDetails;
    }

    public final GetOtpV3Response copy(String status, String respCode, String respMessage, String requestId, UpiPluginGetOtpPollConfig respDetails) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new GetOtpV3Response(status, respCode, respMessage, requestId, respDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetOtpV3Response)) {
            return false;
        }
        GetOtpV3Response getOtpV3Response = (GetOtpV3Response) other;
        return Intrinsics.areEqual(this.status, getOtpV3Response.status) && Intrinsics.areEqual(this.respCode, getOtpV3Response.respCode) && Intrinsics.areEqual(this.respMessage, getOtpV3Response.respMessage) && Intrinsics.areEqual(this.requestId, getOtpV3Response.requestId) && Intrinsics.areEqual(this.respDetails, getOtpV3Response.respDetails);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final UpiPluginGetOtpPollConfig getRespDetails() {
        return this.respDetails;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((this.status.hashCode() * 31) + this.respCode.hashCode()) * 31) + this.respMessage.hashCode()) * 31) + this.requestId.hashCode()) * 31;
        UpiPluginGetOtpPollConfig upiPluginGetOtpPollConfig = this.respDetails;
        return iHashCode + (upiPluginGetOtpPollConfig == null ? 0 : upiPluginGetOtpPollConfig.hashCode());
    }

    public final void setRespDetails(UpiPluginGetOtpPollConfig upiPluginGetOtpPollConfig) {
        this.respDetails = upiPluginGetOtpPollConfig;
    }

    public String toString() {
        return "GetOtpV3Response(status=" + this.status + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", requestId=" + this.requestId + ", respDetails=" + this.respDetails + ")";
    }

    public GetOtpV3Response(String status, String respCode, String respMessage, String requestId, UpiPluginGetOtpPollConfig upiPluginGetOtpPollConfig) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.status = status;
        this.respCode = respCode;
        this.respMessage = respMessage;
        this.requestId = requestId;
        this.respDetails = upiPluginGetOtpPollConfig;
    }
}
