package Mh;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mh.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JX\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0013R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b\u000b\u0010\u0017¨\u0006,"}, d2 = {"LMh/XbU7b;", "LMh/MY3jR;", "", "httpCode", "", "message", "LMh/AAnYcst;", "response", "responseCode", "status", "", "isRetryable", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;LMh/AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "()LMh/AAnYcst;", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;LMh/AAnYcst;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)LMh/XbU7b;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getHttpCode", "Ljava/lang/String;", "getMessage", "LMh/AAnYcst;", "getResponse", "getResponseCode", "setResponseCode", "(Ljava/lang/String;)V", "getStatus", "Ljava/lang/Boolean;", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransactionGetTagResponse extends MY3jR {
    public static final int $stable = 8;

    @SerializedName("httpCode")
    private final Integer httpCode;

    @SerializedName("retryable")
    private final Boolean isRetryable;

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final Response response;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("status")
    private final String status;

    public TransactionGetTagResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ TransactionGetTagResponse copy$default(TransactionGetTagResponse transactionGetTagResponse, Integer num, String str, Response response, String str2, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = transactionGetTagResponse.httpCode;
        }
        if ((i10 & 2) != 0) {
            str = transactionGetTagResponse.message;
        }
        if ((i10 & 4) != 0) {
            response = transactionGetTagResponse.response;
        }
        if ((i10 & 8) != 0) {
            str2 = transactionGetTagResponse.responseCode;
        }
        if ((i10 & 16) != 0) {
            str3 = transactionGetTagResponse.status;
        }
        if ((i10 & 32) != 0) {
            bool = transactionGetTagResponse.isRetryable;
        }
        String str4 = str3;
        Boolean bool2 = bool;
        return transactionGetTagResponse.copy(num, str, response, str2, str4, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Response getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsRetryable() {
        return this.isRetryable;
    }

    public final TransactionGetTagResponse copy(Integer httpCode, String message, Response response, String responseCode, String status, Boolean isRetryable) {
        return new TransactionGetTagResponse(httpCode, message, response, responseCode, status, isRetryable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionGetTagResponse)) {
            return false;
        }
        TransactionGetTagResponse transactionGetTagResponse = (TransactionGetTagResponse) other;
        return Intrinsics.areEqual(this.httpCode, transactionGetTagResponse.httpCode) && Intrinsics.areEqual(this.message, transactionGetTagResponse.message) && Intrinsics.areEqual(this.response, transactionGetTagResponse.response) && Intrinsics.areEqual(this.responseCode, transactionGetTagResponse.responseCode) && Intrinsics.areEqual(this.status, transactionGetTagResponse.status) && Intrinsics.areEqual(this.isRetryable, transactionGetTagResponse.isRetryable);
    }

    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Response getResponse() {
        return this.response;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.httpCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Response response = this.response;
        int iHashCode3 = (iHashCode2 + (response == null ? 0 : response.hashCode())) * 31;
        String str2 = this.responseCode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isRetryable;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isRetryable() {
        return this.isRetryable;
    }

    public final void setResponseCode(String str) {
        this.responseCode = str;
    }

    public String toString() {
        return "TransactionGetTagResponse(httpCode=" + this.httpCode + ", message=" + this.message + ", response=" + this.response + ", responseCode=" + this.responseCode + ", status=" + this.status + ", isRetryable=" + this.isRetryable + ")";
    }

    public /* synthetic */ TransactionGetTagResponse(Integer num, String str, Response response, String str2, String str3, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : response, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? Boolean.FALSE : bool);
    }

    public TransactionGetTagResponse(Integer num, String str, Response response, String str2, String str3, Boolean bool) {
        this.httpCode = num;
        this.message = str;
        this.response = response;
        this.responseCode = str2;
        this.status = str3;
        this.isRetryable = bool;
    }
}
