package net.one97.paytm.nativesdk.instruments.upicollect.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003JJ\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014¨\u0006-"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/models/ResponseBody;", "Ljava/io/Serializable;", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;", "vpa", "", "valid", "", "recurringDetails", "Lnet/one97/paytm/nativesdk/instruments/upicollect/models/RecurringDetails;", "cmId", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/instruments/upicollect/models/RecurringDetails;Ljava/lang/String;)V", "getResultInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;", "setResultInfo", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;)V", "getVpa", "()Ljava/lang/String;", "setVpa", "(Ljava/lang/String;)V", "getValid", "()Ljava/lang/Boolean;", "setValid", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getRecurringDetails", "()Lnet/one97/paytm/nativesdk/instruments/upicollect/models/RecurringDetails;", "setRecurringDetails", "(Lnet/one97/paytm/nativesdk/instruments/upicollect/models/RecurringDetails;)V", "getCmId", "setCmId", "component1", "component2", "component3", "component4", "component5", "copy", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/instruments/upicollect/models/RecurringDetails;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/instruments/upicollect/models/ResponseBody;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResponseBody implements Serializable {
    public static final int $stable = 8;
    private String cmId;
    private RecurringDetails recurringDetails;
    private ResultInfo resultInfo;
    private Boolean valid;
    private String vpa;

    public ResponseBody(ResultInfo resultInfo, String str, Boolean bool, RecurringDetails recurringDetails, String str2) {
        this.resultInfo = resultInfo;
        this.vpa = str;
        this.valid = bool;
        this.recurringDetails = recurringDetails;
        this.cmId = str2;
    }

    public static /* synthetic */ ResponseBody copy$default(ResponseBody responseBody, ResultInfo resultInfo, String str, Boolean bool, RecurringDetails recurringDetails, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            resultInfo = responseBody.resultInfo;
        }
        if ((i10 & 2) != 0) {
            str = responseBody.vpa;
        }
        if ((i10 & 4) != 0) {
            bool = responseBody.valid;
        }
        if ((i10 & 8) != 0) {
            recurringDetails = responseBody.recurringDetails;
        }
        if ((i10 & 16) != 0) {
            str2 = responseBody.cmId;
        }
        String str3 = str2;
        Boolean bool2 = bool;
        return responseBody.copy(resultInfo, str, bool2, recurringDetails, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getValid() {
        return this.valid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RecurringDetails getRecurringDetails() {
        return this.recurringDetails;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCmId() {
        return this.cmId;
    }

    public final ResponseBody copy(ResultInfo resultInfo, String vpa, Boolean valid, RecurringDetails recurringDetails, String cmId) {
        return new ResponseBody(resultInfo, vpa, valid, recurringDetails, cmId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseBody)) {
            return false;
        }
        ResponseBody responseBody = (ResponseBody) other;
        return Intrinsics.areEqual(this.resultInfo, responseBody.resultInfo) && Intrinsics.areEqual(this.vpa, responseBody.vpa) && Intrinsics.areEqual(this.valid, responseBody.valid) && Intrinsics.areEqual(this.recurringDetails, responseBody.recurringDetails) && Intrinsics.areEqual(this.cmId, responseBody.cmId);
    }

    public final String getCmId() {
        return this.cmId;
    }

    public final RecurringDetails getRecurringDetails() {
        return this.recurringDetails;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final Boolean getValid() {
        return this.valid;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        ResultInfo resultInfo = this.resultInfo;
        int iHashCode = (resultInfo == null ? 0 : resultInfo.hashCode()) * 31;
        String str = this.vpa;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.valid;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        RecurringDetails recurringDetails = this.recurringDetails;
        int iHashCode4 = (iHashCode3 + (recurringDetails == null ? 0 : recurringDetails.hashCode())) * 31;
        String str2 = this.cmId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCmId(String str) {
        this.cmId = str;
    }

    public final void setRecurringDetails(RecurringDetails recurringDetails) {
        this.recurringDetails = recurringDetails;
    }

    public final void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public final void setValid(Boolean bool) {
        this.valid = bool;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "ResponseBody(resultInfo=" + this.resultInfo + ", vpa=" + this.vpa + ", valid=" + this.valid + ", recurringDetails=" + this.recurringDetails + ", cmId=" + this.cmId + ")";
    }
}
