package Nj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: renamed from: Nj.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010 R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010 R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010 R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"LNj/RFQ3AA8;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "status", "requestId", "respMessage", "respCode", "LNj/AAnYcst;", "respDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LNj/AAnYcst;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()LNj/AAnYcst;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LNj/AAnYcst;)LNj/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "setStatus", "(Ljava/lang/String;)V", "getRequestId", "setRequestId", "getRespMessage", "setRespMessage", "getRespCode", "setRespCode", "LNj/AAnYcst;", "getRespDetails", "setRespDetails", "(LNj/AAnYcst;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiRefreshAccountResponse extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("respDetails")
    private UpiRefreshAccountRespDetails respDetails;

    @SerializedName("respMessage")
    private String respMessage;

    @SerializedName("status")
    private String status;

    public UpiRefreshAccountResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UpiRefreshAccountResponse copy$default(UpiRefreshAccountResponse upiRefreshAccountResponse, String str, String str2, String str3, String str4, UpiRefreshAccountRespDetails upiRefreshAccountRespDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiRefreshAccountResponse.status;
        }
        if ((i10 & 2) != 0) {
            str2 = upiRefreshAccountResponse.requestId;
        }
        if ((i10 & 4) != 0) {
            str3 = upiRefreshAccountResponse.respMessage;
        }
        if ((i10 & 8) != 0) {
            str4 = upiRefreshAccountResponse.respCode;
        }
        if ((i10 & 16) != 0) {
            upiRefreshAccountRespDetails = upiRefreshAccountResponse.respDetails;
        }
        UpiRefreshAccountRespDetails upiRefreshAccountRespDetails2 = upiRefreshAccountRespDetails;
        String str5 = str3;
        return upiRefreshAccountResponse.copy(str, str2, str5, str4, upiRefreshAccountRespDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UpiRefreshAccountRespDetails getRespDetails() {
        return this.respDetails;
    }

    public final UpiRefreshAccountResponse copy(String status, String requestId, String respMessage, String respCode, UpiRefreshAccountRespDetails respDetails) {
        return new UpiRefreshAccountResponse(status, requestId, respMessage, respCode, respDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiRefreshAccountResponse)) {
            return false;
        }
        UpiRefreshAccountResponse upiRefreshAccountResponse = (UpiRefreshAccountResponse) other;
        return Intrinsics.areEqual(this.status, upiRefreshAccountResponse.status) && Intrinsics.areEqual(this.requestId, upiRefreshAccountResponse.requestId) && Intrinsics.areEqual(this.respMessage, upiRefreshAccountResponse.respMessage) && Intrinsics.areEqual(this.respCode, upiRefreshAccountResponse.respCode) && Intrinsics.areEqual(this.respDetails, upiRefreshAccountResponse.respDetails);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final UpiRefreshAccountRespDetails getRespDetails() {
        return this.respDetails;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.requestId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.respCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UpiRefreshAccountRespDetails upiRefreshAccountRespDetails = this.respDetails;
        return iHashCode4 + (upiRefreshAccountRespDetails != null ? upiRefreshAccountRespDetails.hashCode() : 0);
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setRespCode(String str) {
        this.respCode = str;
    }

    public final void setRespDetails(UpiRefreshAccountRespDetails upiRefreshAccountRespDetails) {
        this.respDetails = upiRefreshAccountRespDetails;
    }

    public final void setRespMessage(String str) {
        this.respMessage = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "UpiRefreshAccountResponse(status=" + this.status + ", requestId=" + this.requestId + ", respMessage=" + this.respMessage + ", respCode=" + this.respCode + ", respDetails=" + this.respDetails + ")";
    }

    public /* synthetic */ UpiRefreshAccountResponse(String str, String str2, String str3, String str4, UpiRefreshAccountRespDetails upiRefreshAccountRespDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? new UpiRefreshAccountRespDetails(null, null, null, 7, null) : upiRefreshAccountRespDetails);
    }

    public UpiRefreshAccountResponse(String str, String str2, String str3, String str4, UpiRefreshAccountRespDetails upiRefreshAccountRespDetails) {
        this.status = str;
        this.requestId = str2;
        this.respMessage = str3;
        this.respCode = str4;
        this.respDetails = upiRefreshAccountRespDetails;
    }
}
