package p170fh;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: fh.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JX\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lfh/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "httpCode", "status", "message", "Lfh/N1vNRFSd;", "response", "responseCode", "", "retryable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfh/N1vNRFSd;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lfh/N1vNRFSd;", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfh/N1vNRFSd;Ljava/lang/String;Ljava/lang/Boolean;)Lfh/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHttpCode", "getStatus", "getMessage", "Lfh/N1vNRFSd;", "getResponse", "getResponseCode", "Ljava/lang/Boolean;", "getRetryable", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserTagSummaryResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("httpCode")
    private final String httpCode;

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final UserTagsSummaryData response;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("retryable")
    private final Boolean retryable;

    @SerializedName("status")
    private final String status;

    public UserTagSummaryResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ UserTagSummaryResponse copy$default(UserTagSummaryResponse userTagSummaryResponse, String str, String str2, String str3, UserTagsSummaryData userTagsSummaryData, String str4, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userTagSummaryResponse.httpCode;
        }
        if ((i10 & 2) != 0) {
            str2 = userTagSummaryResponse.status;
        }
        if ((i10 & 4) != 0) {
            str3 = userTagSummaryResponse.message;
        }
        if ((i10 & 8) != 0) {
            userTagsSummaryData = userTagSummaryResponse.response;
        }
        if ((i10 & 16) != 0) {
            str4 = userTagSummaryResponse.responseCode;
        }
        if ((i10 & 32) != 0) {
            bool = userTagSummaryResponse.retryable;
        }
        String str5 = str4;
        Boolean bool2 = bool;
        return userTagSummaryResponse.copy(str, str2, str3, userTagsSummaryData, str5, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHttpCode() {
        return this.httpCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UserTagsSummaryData getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getRetryable() {
        return this.retryable;
    }

    public final UserTagSummaryResponse copy(String httpCode, String status, String message, UserTagsSummaryData response, String responseCode, Boolean retryable) {
        return new UserTagSummaryResponse(httpCode, status, message, response, responseCode, retryable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserTagSummaryResponse)) {
            return false;
        }
        UserTagSummaryResponse userTagSummaryResponse = (UserTagSummaryResponse) other;
        return Intrinsics.areEqual(this.httpCode, userTagSummaryResponse.httpCode) && Intrinsics.areEqual(this.status, userTagSummaryResponse.status) && Intrinsics.areEqual(this.message, userTagSummaryResponse.message) && Intrinsics.areEqual(this.response, userTagSummaryResponse.response) && Intrinsics.areEqual(this.responseCode, userTagSummaryResponse.responseCode) && Intrinsics.areEqual(this.retryable, userTagSummaryResponse.retryable);
    }

    public final String getHttpCode() {
        return this.httpCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final UserTagsSummaryData getResponse() {
        return this.response;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final Boolean getRetryable() {
        return this.retryable;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.httpCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UserTagsSummaryData userTagsSummaryData = this.response;
        int iHashCode4 = (iHashCode3 + (userTagsSummaryData == null ? 0 : userTagsSummaryData.hashCode())) * 31;
        String str4 = this.responseCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.retryable;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "UserTagSummaryResponse(httpCode=" + this.httpCode + ", status=" + this.status + ", message=" + this.message + ", response=" + this.response + ", responseCode=" + this.responseCode + ", retryable=" + this.retryable + ")";
    }

    public /* synthetic */ UserTagSummaryResponse(String str, String str2, String str3, UserTagsSummaryData userTagsSummaryData, String str4, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : userTagsSummaryData, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : bool);
    }

    public UserTagSummaryResponse(String str, String str2, String str3, UserTagsSummaryData userTagsSummaryData, String str4, Boolean bool) {
        this.httpCode = str;
        this.status = str2;
        this.message = str3;
        this.response = userTagsSummaryData;
        this.responseCode = str4;
        this.retryable = bool;
    }
}
