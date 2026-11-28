package Oj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: Oj.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0011¨\u0006$"}, d2 = {"LOj/RFQ3AA8;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "status", "respCode", "respMessage", "requestId", "LOj/LNd998w;", "respDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LOj/LNd998w;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()LOj/LNd998w;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LOj/LNd998w;)LOj/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getRespCode", "getRespMessage", "getRequestId", "LOj/LNd998w;", "getRespDetails", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginServiceActionResponse extends SFMiYa {
    public static final int $stable = 0;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respCode")
    private final String respCode;

    @SerializedName("respDetails")
    private final LNd998w respDetails;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName("status")
    private final String status;

    public UpiPluginServiceActionResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UpiPluginServiceActionResponse copy$default(UpiPluginServiceActionResponse upiPluginServiceActionResponse, String str, String str2, String str3, String str4, LNd998w lNd998w, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginServiceActionResponse.status;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginServiceActionResponse.respCode;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginServiceActionResponse.respMessage;
        }
        if ((i10 & 8) != 0) {
            str4 = upiPluginServiceActionResponse.requestId;
        }
        if ((i10 & 16) != 0) {
            lNd998w = upiPluginServiceActionResponse.respDetails;
        }
        LNd998w lNd998w2 = lNd998w;
        String str5 = str3;
        return upiPluginServiceActionResponse.copy(str, str2, str5, str4, lNd998w2);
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
    public final LNd998w getRespDetails() {
        return this.respDetails;
    }

    public final UpiPluginServiceActionResponse copy(String status, String respCode, String respMessage, String requestId, LNd998w respDetails) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new UpiPluginServiceActionResponse(status, respCode, respMessage, requestId, respDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginServiceActionResponse)) {
            return false;
        }
        UpiPluginServiceActionResponse upiPluginServiceActionResponse = (UpiPluginServiceActionResponse) other;
        return Intrinsics.areEqual(this.status, upiPluginServiceActionResponse.status) && Intrinsics.areEqual(this.respCode, upiPluginServiceActionResponse.respCode) && Intrinsics.areEqual(this.respMessage, upiPluginServiceActionResponse.respMessage) && Intrinsics.areEqual(this.requestId, upiPluginServiceActionResponse.requestId) && Intrinsics.areEqual(this.respDetails, upiPluginServiceActionResponse.respDetails);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final LNd998w getRespDetails() {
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
        LNd998w lNd998w = this.respDetails;
        return iHashCode + (lNd998w == null ? 0 : lNd998w.hashCode());
    }

    public String toString() {
        return "UpiPluginServiceActionResponse(status=" + this.status + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", requestId=" + this.requestId + ", respDetails=" + this.respDetails + ")";
    }

    public /* synthetic */ UpiPluginServiceActionResponse(String str, String str2, String str3, String str4, LNd998w lNd998w, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? null : lNd998w);
    }

    public UpiPluginServiceActionResponse(String status, String respCode, String respMessage, String requestId, LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.status = status;
        this.respCode = respCode;
        this.respMessage = respMessage;
        this.requestId = requestId;
        this.respDetails = lNd998w;
    }
}
