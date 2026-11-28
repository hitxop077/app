package net.one97.paytm.nativesdk.common.model.merchantStatus;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016JJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\"\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/merchantStatus/ResultInfo;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "resultStatus", "", "resultCodeId", SDKConstants.GA_KEY_RESULT_CODE, "resultMsg", "retryable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getResultStatus", "()Ljava/lang/String;", "setResultStatus", "(Ljava/lang/String;)V", "getResultCodeId", "setResultCodeId", "getResultCode", "setResultCode", "getResultMsg", "setResultMsg", "getRetryable", "()Ljava/lang/Boolean;", "setRetryable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/nativesdk/common/model/merchantStatus/ResultInfo;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResultInfo extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
    private String resultCode;

    @SerializedName("resultCodeId")
    private String resultCodeId;

    @SerializedName("resultMsg")
    private String resultMsg;

    @SerializedName("resultStatus")
    private String resultStatus;

    @SerializedName("retryable")
    private Boolean retryable;

    public ResultInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ResultInfo copy$default(ResultInfo resultInfo, String str, String str2, String str3, String str4, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = resultInfo.resultStatus;
        }
        if ((i10 & 2) != 0) {
            str2 = resultInfo.resultCodeId;
        }
        if ((i10 & 4) != 0) {
            str3 = resultInfo.resultCode;
        }
        if ((i10 & 8) != 0) {
            str4 = resultInfo.resultMsg;
        }
        if ((i10 & 16) != 0) {
            bool = resultInfo.retryable;
        }
        Boolean bool2 = bool;
        String str5 = str3;
        return resultInfo.copy(str, str2, str5, str4, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResultStatus() {
        return this.resultStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResultCodeId() {
        return this.resultCodeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResultCode() {
        return this.resultCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResultMsg() {
        return this.resultMsg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getRetryable() {
        return this.retryable;
    }

    public final ResultInfo copy(String resultStatus, String resultCodeId, String resultCode, String resultMsg, Boolean retryable) {
        return new ResultInfo(resultStatus, resultCodeId, resultCode, resultMsg, retryable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultInfo)) {
            return false;
        }
        ResultInfo resultInfo = (ResultInfo) other;
        return Intrinsics.areEqual(this.resultStatus, resultInfo.resultStatus) && Intrinsics.areEqual(this.resultCodeId, resultInfo.resultCodeId) && Intrinsics.areEqual(this.resultCode, resultInfo.resultCode) && Intrinsics.areEqual(this.resultMsg, resultInfo.resultMsg) && Intrinsics.areEqual(this.retryable, resultInfo.retryable);
    }

    public final String getResultCode() {
        return this.resultCode;
    }

    public final String getResultCodeId() {
        return this.resultCodeId;
    }

    public final String getResultMsg() {
        return this.resultMsg;
    }

    public final String getResultStatus() {
        return this.resultStatus;
    }

    public final Boolean getRetryable() {
        return this.retryable;
    }

    public int hashCode() {
        String str = this.resultStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resultCodeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resultCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.resultMsg;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.retryable;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setResultCode(String str) {
        this.resultCode = str;
    }

    public final void setResultCodeId(String str) {
        this.resultCodeId = str;
    }

    public final void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public final void setResultStatus(String str) {
        this.resultStatus = str;
    }

    public final void setRetryable(Boolean bool) {
        this.retryable = bool;
    }

    public String toString() {
        return "ResultInfo(resultStatus=" + this.resultStatus + ", resultCodeId=" + this.resultCodeId + ", resultCode=" + this.resultCode + ", resultMsg=" + this.resultMsg + ", retryable=" + this.retryable + ")";
    }

    public /* synthetic */ ResultInfo(String str, String str2, String str3, String str4, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : bool);
    }

    public ResultInfo(String str, String str2, String str3, String str4, Boolean bool) {
        this.resultStatus = str;
        this.resultCodeId = str2;
        this.resultCode = str3;
        this.resultMsg = str4;
        this.retryable = bool;
    }
}
