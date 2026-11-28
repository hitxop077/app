package p554s4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: s4.VI3TfJlk, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JX\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0017¨\u0006+"}, d2 = {"Ls4/VI3TfJlk;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "status", "", "httpCode", "message", "Ls4/VVpVRy;", "response", "responseCode", "", "retryable", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ls4/VVpVRy;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "()Ls4/VVpVRy;", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ls4/VVpVRy;Ljava/lang/String;Ljava/lang/Boolean;)Ls4/VI3TfJlk;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "Ljava/lang/Integer;", "getHttpCode", "getMessage", "Ls4/VVpVRy;", "getResponse", "getResponseCode", "Ljava/lang/Boolean;", "getRetryable", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemindersApiResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("httpCode")
    private final Integer httpCode;

    @SerializedName("message")
    private final String message;

    @SerializedName("response")
    private final ReminderResponseData response;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("retryable")
    private final Boolean retryable;

    @SerializedName("status")
    private final String status;

    public RemindersApiResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ RemindersApiResponse copy$default(RemindersApiResponse remindersApiResponse, String str, Integer num, String str2, ReminderResponseData reminderResponseData, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = remindersApiResponse.status;
        }
        if ((i10 & 2) != 0) {
            num = remindersApiResponse.httpCode;
        }
        if ((i10 & 4) != 0) {
            str2 = remindersApiResponse.message;
        }
        if ((i10 & 8) != 0) {
            reminderResponseData = remindersApiResponse.response;
        }
        if ((i10 & 16) != 0) {
            str3 = remindersApiResponse.responseCode;
        }
        if ((i10 & 32) != 0) {
            bool = remindersApiResponse.retryable;
        }
        String str4 = str3;
        Boolean bool2 = bool;
        return remindersApiResponse.copy(str, num, str2, reminderResponseData, str4, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ReminderResponseData getResponse() {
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

    public final RemindersApiResponse copy(String status, Integer httpCode, String message, ReminderResponseData response, String responseCode, Boolean retryable) {
        return new RemindersApiResponse(status, httpCode, message, response, responseCode, retryable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemindersApiResponse)) {
            return false;
        }
        RemindersApiResponse remindersApiResponse = (RemindersApiResponse) other;
        return Intrinsics.areEqual(this.status, remindersApiResponse.status) && Intrinsics.areEqual(this.httpCode, remindersApiResponse.httpCode) && Intrinsics.areEqual(this.message, remindersApiResponse.message) && Intrinsics.areEqual(this.response, remindersApiResponse.response) && Intrinsics.areEqual(this.responseCode, remindersApiResponse.responseCode) && Intrinsics.areEqual(this.retryable, remindersApiResponse.retryable);
    }

    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final ReminderResponseData getResponse() {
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
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.httpCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ReminderResponseData reminderResponseData = this.response;
        int iHashCode4 = (iHashCode3 + (reminderResponseData == null ? 0 : reminderResponseData.hashCode())) * 31;
        String str3 = this.responseCode;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.retryable;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "RemindersApiResponse(status=" + this.status + ", httpCode=" + this.httpCode + ", message=" + this.message + ", response=" + this.response + ", responseCode=" + this.responseCode + ", retryable=" + this.retryable + ")";
    }

    public /* synthetic */ RemindersApiResponse(String str, Integer num, String str2, ReminderResponseData reminderResponseData, String str3, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : reminderResponseData, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : bool);
    }

    public RemindersApiResponse(String str, Integer num, String str2, ReminderResponseData reminderResponseData, String str3, Boolean bool) {
        this.status = str;
        this.httpCode = num;
        this.message = str2;
        this.response = reminderResponseData;
        this.responseCode = str3;
        this.retryable = bool;
    }
}
