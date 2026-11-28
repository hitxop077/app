package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016Jb\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0007\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001e\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000e¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;", "Ljava/io/Serializable;", "resultStatus", "", SDKConstants.GA_KEY_RESULT_CODE, "resultMsg", "resultMsgRegional", "isRedirect", "", "retry", "bankRetry", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getResultStatus", "()Ljava/lang/String;", "setResultStatus", "(Ljava/lang/String;)V", "getResultCode", "setResultCode", "getResultMsg", "setResultMsg", "getResultMsgRegional", "()Ljava/lang/Boolean;", "setRedirect", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getRetry", "setRetry", "getBankRetry", "setBankRetry", "resultMsgRegionalSafe", "getResultMsgRegionalSafe", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResultInfo implements Serializable {
    public static final int $stable = 8;
    private Boolean bankRetry;
    private Boolean isRedirect;
    private String resultCode;
    private String resultMsg;
    private final String resultMsgRegional;
    private String resultStatus;
    private Boolean retry;

    public ResultInfo(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3) {
        this.resultStatus = str;
        this.resultCode = str2;
        this.resultMsg = str3;
        this.resultMsgRegional = str4;
        this.isRedirect = bool;
        this.retry = bool2;
        this.bankRetry = bool3;
    }

    public static /* synthetic */ ResultInfo copy$default(ResultInfo resultInfo, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = resultInfo.resultStatus;
        }
        if ((i10 & 2) != 0) {
            str2 = resultInfo.resultCode;
        }
        if ((i10 & 4) != 0) {
            str3 = resultInfo.resultMsg;
        }
        if ((i10 & 8) != 0) {
            str4 = resultInfo.resultMsgRegional;
        }
        if ((i10 & 16) != 0) {
            bool = resultInfo.isRedirect;
        }
        if ((i10 & 32) != 0) {
            bool2 = resultInfo.retry;
        }
        if ((i10 & 64) != 0) {
            bool3 = resultInfo.bankRetry;
        }
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        Boolean bool6 = bool;
        String str5 = str3;
        return resultInfo.copy(str, str2, str5, str4, bool6, bool4, bool5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResultStatus() {
        return this.resultStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResultCode() {
        return this.resultCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResultMsg() {
        return this.resultMsg;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResultMsgRegional() {
        return this.resultMsgRegional;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsRedirect() {
        return this.isRedirect;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getRetry() {
        return this.retry;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getBankRetry() {
        return this.bankRetry;
    }

    public final ResultInfo copy(String resultStatus, String resultCode, String resultMsg, String resultMsgRegional, Boolean isRedirect, Boolean retry, Boolean bankRetry) {
        return new ResultInfo(resultStatus, resultCode, resultMsg, resultMsgRegional, isRedirect, retry, bankRetry);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultInfo)) {
            return false;
        }
        ResultInfo resultInfo = (ResultInfo) other;
        return Intrinsics.areEqual(this.resultStatus, resultInfo.resultStatus) && Intrinsics.areEqual(this.resultCode, resultInfo.resultCode) && Intrinsics.areEqual(this.resultMsg, resultInfo.resultMsg) && Intrinsics.areEqual(this.resultMsgRegional, resultInfo.resultMsgRegional) && Intrinsics.areEqual(this.isRedirect, resultInfo.isRedirect) && Intrinsics.areEqual(this.retry, resultInfo.retry) && Intrinsics.areEqual(this.bankRetry, resultInfo.bankRetry);
    }

    public final Boolean getBankRetry() {
        return this.bankRetry;
    }

    public final String getResultCode() {
        return this.resultCode;
    }

    public final String getResultMsg() {
        return this.resultMsg;
    }

    public final String getResultMsgRegional() {
        return this.resultMsgRegional;
    }

    public final String getResultMsgRegionalSafe() {
        String str = this.resultMsgRegional;
        return (str == null || str.length() == 0) ? this.resultMsg : this.resultMsgRegional;
    }

    public final String getResultStatus() {
        return this.resultStatus;
    }

    public final Boolean getRetry() {
        return this.retry;
    }

    public int hashCode() {
        String str = this.resultStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resultCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resultMsg;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.resultMsgRegional;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isRedirect;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.retry;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.bankRetry;
        return iHashCode6 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final Boolean isRedirect() {
        return this.isRedirect;
    }

    public final void setBankRetry(Boolean bool) {
        this.bankRetry = bool;
    }

    public final void setRedirect(Boolean bool) {
        this.isRedirect = bool;
    }

    public final void setResultCode(String str) {
        this.resultCode = str;
    }

    public final void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public final void setResultStatus(String str) {
        this.resultStatus = str;
    }

    public final void setRetry(Boolean bool) {
        this.retry = bool;
    }

    public String toString() {
        return "ResultInfo(resultStatus=" + this.resultStatus + ", resultCode=" + this.resultCode + ", resultMsg=" + this.resultMsg + ", resultMsgRegional=" + this.resultMsgRegional + ", isRedirect=" + this.isRedirect + ", retry=" + this.retry + ", bankRetry=" + this.bankRetry + ")";
    }
}
