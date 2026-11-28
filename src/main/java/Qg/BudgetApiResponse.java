package Qg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Qg.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JX\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"LQg/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "httpCode", "status", "message", "LQg/AAnYcst;", "response", "responseCode", "", "retryable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQg/AAnYcst;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()LQg/AAnYcst;", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQg/AAnYcst;Ljava/lang/String;Ljava/lang/Boolean;)LQg/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHttpCode", "getStatus", "getMessage", "LQg/AAnYcst;", "getResponse", "getResponseCode", "Ljava/lang/Boolean;", "getRetryable", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BudgetApiResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("httpCode")
    private final String httpCode;

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final BudgetPayload response;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("retryable")
    private final Boolean retryable;

    @SerializedName("status")
    private final String status;

    public BudgetApiResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ BudgetApiResponse copy$default(BudgetApiResponse budgetApiResponse, String str, String str2, String str3, BudgetPayload budgetPayload, String str4, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = budgetApiResponse.httpCode;
        }
        if ((i10 & 2) != 0) {
            str2 = budgetApiResponse.status;
        }
        if ((i10 & 4) != 0) {
            str3 = budgetApiResponse.message;
        }
        if ((i10 & 8) != 0) {
            budgetPayload = budgetApiResponse.response;
        }
        if ((i10 & 16) != 0) {
            str4 = budgetApiResponse.responseCode;
        }
        if ((i10 & 32) != 0) {
            bool = budgetApiResponse.retryable;
        }
        String str5 = str4;
        Boolean bool2 = bool;
        return budgetApiResponse.copy(str, str2, str3, budgetPayload, str5, bool2);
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
    public final BudgetPayload getResponse() {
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

    public final BudgetApiResponse copy(String httpCode, String status, String message, BudgetPayload response, String responseCode, Boolean retryable) {
        return new BudgetApiResponse(httpCode, status, message, response, responseCode, retryable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudgetApiResponse)) {
            return false;
        }
        BudgetApiResponse budgetApiResponse = (BudgetApiResponse) other;
        return Intrinsics.areEqual(this.httpCode, budgetApiResponse.httpCode) && Intrinsics.areEqual(this.status, budgetApiResponse.status) && Intrinsics.areEqual(this.message, budgetApiResponse.message) && Intrinsics.areEqual(this.response, budgetApiResponse.response) && Intrinsics.areEqual(this.responseCode, budgetApiResponse.responseCode) && Intrinsics.areEqual(this.retryable, budgetApiResponse.retryable);
    }

    public final String getHttpCode() {
        return this.httpCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final BudgetPayload getResponse() {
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
        BudgetPayload budgetPayload = this.response;
        int iHashCode4 = (iHashCode3 + (budgetPayload == null ? 0 : budgetPayload.hashCode())) * 31;
        String str4 = this.responseCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.retryable;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BudgetApiResponse(httpCode=" + this.httpCode + ", status=" + this.status + ", message=" + this.message + ", response=" + this.response + ", responseCode=" + this.responseCode + ", retryable=" + this.retryable + ")";
    }

    public /* synthetic */ BudgetApiResponse(String str, String str2, String str3, BudgetPayload budgetPayload, String str4, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : budgetPayload, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : bool);
    }

    public BudgetApiResponse(String str, String str2, String str3, BudgetPayload budgetPayload, String str4, Boolean bool) {
        this.httpCode = str;
        this.status = str2;
        this.message = str3;
        this.response = budgetPayload;
        this.responseCode = str4;
        this.retryable = bool;
    }
}
