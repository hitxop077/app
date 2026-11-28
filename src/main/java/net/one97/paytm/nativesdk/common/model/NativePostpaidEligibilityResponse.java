package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityResponse;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "status", "", "code", "baseResponse", "Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityBaseResponse;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityBaseResponse;)V", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getCode", "setCode", "getBaseResponse", "()Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityBaseResponse;", "setBaseResponse", "(Lnet/one97/paytm/nativesdk/common/model/NativePostpaidEligibilityBaseResponse;)V", "isPostpaidEligibilitySuccess", "", "eligibilityPayload", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativePostpaidEligibilityResponse extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("baseResponse")
    private NativePostpaidEligibilityBaseResponse baseResponse;

    @SerializedName("code")
    private String code;

    @SerializedName("status")
    private String status;

    public NativePostpaidEligibilityResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ NativePostpaidEligibilityResponse copy$default(NativePostpaidEligibilityResponse nativePostpaidEligibilityResponse, String str, String str2, NativePostpaidEligibilityBaseResponse nativePostpaidEligibilityBaseResponse, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nativePostpaidEligibilityResponse.status;
        }
        if ((i10 & 2) != 0) {
            str2 = nativePostpaidEligibilityResponse.code;
        }
        if ((i10 & 4) != 0) {
            nativePostpaidEligibilityBaseResponse = nativePostpaidEligibilityResponse.baseResponse;
        }
        return nativePostpaidEligibilityResponse.copy(str, str2, nativePostpaidEligibilityBaseResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NativePostpaidEligibilityBaseResponse getBaseResponse() {
        return this.baseResponse;
    }

    public final NativePostpaidEligibilityResponse copy(String status, String code, NativePostpaidEligibilityBaseResponse baseResponse) {
        return new NativePostpaidEligibilityResponse(status, code, baseResponse);
    }

    public final NativePostpaidEligibilityBaseResponse eligibilityPayload() {
        return this.baseResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativePostpaidEligibilityResponse)) {
            return false;
        }
        NativePostpaidEligibilityResponse nativePostpaidEligibilityResponse = (NativePostpaidEligibilityResponse) other;
        return Intrinsics.areEqual(this.status, nativePostpaidEligibilityResponse.status) && Intrinsics.areEqual(this.code, nativePostpaidEligibilityResponse.code) && Intrinsics.areEqual(this.baseResponse, nativePostpaidEligibilityResponse.baseResponse);
    }

    public final NativePostpaidEligibilityBaseResponse getBaseResponse() {
        return this.baseResponse;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.code;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        NativePostpaidEligibilityBaseResponse nativePostpaidEligibilityBaseResponse = this.baseResponse;
        return iHashCode2 + (nativePostpaidEligibilityBaseResponse != null ? nativePostpaidEligibilityBaseResponse.hashCode() : 0);
    }

    public final boolean isPostpaidEligibilitySuccess() {
        return StringsKt.equals(this.status, "SUCCESS", true) && this.baseResponse != null;
    }

    public final void setBaseResponse(NativePostpaidEligibilityBaseResponse nativePostpaidEligibilityBaseResponse) {
        this.baseResponse = nativePostpaidEligibilityBaseResponse;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "NativePostpaidEligibilityResponse(status=" + this.status + ", code=" + this.code + ", baseResponse=" + this.baseResponse + ")";
    }

    public /* synthetic */ NativePostpaidEligibilityResponse(String str, String str2, NativePostpaidEligibilityBaseResponse nativePostpaidEligibilityBaseResponse, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : nativePostpaidEligibilityBaseResponse);
    }

    public NativePostpaidEligibilityResponse(String str, String str2, NativePostpaidEligibilityBaseResponse nativePostpaidEligibilityBaseResponse) {
        this.status = str;
        this.code = str2;
        this.baseResponse = nativePostpaidEligibilityBaseResponse;
    }
}
