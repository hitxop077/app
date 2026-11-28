package Mh;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mh.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJV\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\u0005\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b%\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"LMh/GU39Hcg;", "LMh/MY3jR;", "", "httpCode", "", "isRetryable", "message", "", "response", "responseCode", "status", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "()Ljava/lang/Object;", "component5", "component6", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)LMh/GU39Hcg;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHttpCode", "Z", "getMessage", "Ljava/lang/Object;", "getResponse", "getResponseCode", "getStatus", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TransactionSaveTagResponse extends MY3jR {
    public static final int $stable = 8;

    @SerializedName("httpCode")
    private final String httpCode;

    @SerializedName("retryable")
    private final boolean isRetryable;

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final Object response;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("status")
    private final String status;

    public TransactionSaveTagResponse() {
        this(null, false, null, null, null, null, 63, null);
    }

    public static /* synthetic */ TransactionSaveTagResponse copy$default(TransactionSaveTagResponse transactionSaveTagResponse, String str, boolean z10, String str2, Object obj, String str3, String str4, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = transactionSaveTagResponse.httpCode;
        }
        if ((i10 & 2) != 0) {
            z10 = transactionSaveTagResponse.isRetryable;
        }
        if ((i10 & 4) != 0) {
            str2 = transactionSaveTagResponse.message;
        }
        if ((i10 & 8) != 0) {
            obj = transactionSaveTagResponse.response;
        }
        if ((i10 & 16) != 0) {
            str3 = transactionSaveTagResponse.responseCode;
        }
        if ((i10 & 32) != 0) {
            str4 = transactionSaveTagResponse.status;
        }
        String str5 = str3;
        String str6 = str4;
        return transactionSaveTagResponse.copy(str, z10, str2, obj, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHttpCode() {
        return this.httpCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRetryable() {
        return this.isRetryable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final TransactionSaveTagResponse copy(String httpCode, boolean isRetryable, String message, Object response, String responseCode, String status) {
        return new TransactionSaveTagResponse(httpCode, isRetryable, message, response, responseCode, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionSaveTagResponse)) {
            return false;
        }
        TransactionSaveTagResponse transactionSaveTagResponse = (TransactionSaveTagResponse) other;
        return Intrinsics.areEqual(this.httpCode, transactionSaveTagResponse.httpCode) && this.isRetryable == transactionSaveTagResponse.isRetryable && Intrinsics.areEqual(this.message, transactionSaveTagResponse.message) && Intrinsics.areEqual(this.response, transactionSaveTagResponse.response) && Intrinsics.areEqual(this.responseCode, transactionSaveTagResponse.responseCode) && Intrinsics.areEqual(this.status, transactionSaveTagResponse.status);
    }

    public final String getHttpCode() {
        return this.httpCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Object getResponse() {
        return this.response;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.httpCode;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isRetryable)) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.response;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.responseCode;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.status;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isRetryable() {
        return this.isRetryable;
    }

    public String toString() {
        return "TransactionSaveTagResponse(httpCode=" + this.httpCode + ", isRetryable=" + this.isRetryable + ", message=" + this.message + ", response=" + this.response + ", responseCode=" + this.responseCode + ", status=" + this.status + ")";
    }

    public /* synthetic */ TransactionSaveTagResponse(String str, boolean z10, String str2, Object obj, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : obj, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4);
    }

    public TransactionSaveTagResponse(String str, boolean z10, String str2, Object obj, String str3, String str4) {
        this.httpCode = str;
        this.isRetryable = z10;
        this.message = str2;
        this.response = obj;
        this.responseCode = str3;
        this.status = str4;
    }
}
