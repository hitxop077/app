package p386mh;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: mh.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJX\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b'\u0010\u000e¨\u0006("}, d2 = {"Lmh/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "httpCode", "message", "", "response", "responseCode", "", "retryable", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Object;", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lmh/MY3jR;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHttpCode", "getMessage", "Ljava/lang/Object;", "getResponse", "getResponseCode", "Ljava/lang/Boolean;", "getRetryable", "getStatus", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HideUnHideResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("httpCode")
    private final String httpCode;

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final Object response;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("retryable")
    private final Boolean retryable;

    @SerializedName("status")
    private final String status;

    public HideUnHideResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ HideUnHideResponse copy$default(HideUnHideResponse hideUnHideResponse, String str, String str2, Object obj, String str3, Boolean bool, String str4, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = hideUnHideResponse.httpCode;
        }
        if ((i10 & 2) != 0) {
            str2 = hideUnHideResponse.message;
        }
        if ((i10 & 4) != 0) {
            obj = hideUnHideResponse.response;
        }
        if ((i10 & 8) != 0) {
            str3 = hideUnHideResponse.responseCode;
        }
        if ((i10 & 16) != 0) {
            bool = hideUnHideResponse.retryable;
        }
        if ((i10 & 32) != 0) {
            str4 = hideUnHideResponse.status;
        }
        Boolean bool2 = bool;
        String str5 = str4;
        return hideUnHideResponse.copy(str, str2, obj, str3, bool2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHttpCode() {
        return this.httpCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResponseCode() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getRetryable() {
        return this.retryable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final HideUnHideResponse copy(String httpCode, String message, Object response, String responseCode, Boolean retryable, String status) {
        return new HideUnHideResponse(httpCode, message, response, responseCode, retryable, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HideUnHideResponse)) {
            return false;
        }
        HideUnHideResponse hideUnHideResponse = (HideUnHideResponse) other;
        return Intrinsics.areEqual(this.httpCode, hideUnHideResponse.httpCode) && Intrinsics.areEqual(this.message, hideUnHideResponse.message) && Intrinsics.areEqual(this.response, hideUnHideResponse.response) && Intrinsics.areEqual(this.responseCode, hideUnHideResponse.responseCode) && Intrinsics.areEqual(this.retryable, hideUnHideResponse.retryable) && Intrinsics.areEqual(this.status, hideUnHideResponse.status);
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

    public final Boolean getRetryable() {
        return this.retryable;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.httpCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.response;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.responseCode;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.retryable;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.status;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "HideUnHideResponse(httpCode=" + this.httpCode + ", message=" + this.message + ", response=" + this.response + ", responseCode=" + this.responseCode + ", retryable=" + this.retryable + ", status=" + this.status + ")";
    }

    public /* synthetic */ HideUnHideResponse(String str, String str2, Object obj, String str3, Boolean bool, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : obj, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : str4);
    }

    public HideUnHideResponse(String str, String str2, Object obj, String str3, Boolean bool, String str4) {
        this.httpCode = str;
        this.message = str2;
        this.response = obj;
        this.responseCode = str3;
        this.retryable = bool;
        this.status = str4;
    }
}
