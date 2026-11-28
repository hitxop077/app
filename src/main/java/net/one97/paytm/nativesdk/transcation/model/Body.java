package net.one97.paytm.nativesdk.transcation.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/model/Body;", "Ljava/io/Serializable;", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;", "txnInfo", "", PMConstants.CALL_BACK_URL, "", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;Ljava/lang/Object;Ljava/lang/String;)V", "getResultInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;", "setResultInfo", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;)V", "getTxnInfo", "()Ljava/lang/Object;", "setTxnInfo", "(Ljava/lang/Object;)V", "getCallBackUrl", "()Ljava/lang/String;", "setCallBackUrl", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body implements Serializable {
    public static final int $stable = 8;
    private String callBackUrl;
    private ResultInfo resultInfo;
    private Object txnInfo;

    public Body(ResultInfo resultInfo, Object obj, String str) {
        this.resultInfo = resultInfo;
        this.txnInfo = obj;
        this.callBackUrl = str;
    }

    public static /* synthetic */ Body copy$default(Body body, ResultInfo resultInfo, Object obj, String str, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            resultInfo = body.resultInfo;
        }
        if ((i10 & 2) != 0) {
            obj = body.txnInfo;
        }
        if ((i10 & 4) != 0) {
            str = body.callBackUrl;
        }
        return body.copy(resultInfo, obj, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getTxnInfo() {
        return this.txnInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCallBackUrl() {
        return this.callBackUrl;
    }

    public final Body copy(ResultInfo resultInfo, Object txnInfo, String callBackUrl) {
        return new Body(resultInfo, txnInfo, callBackUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.resultInfo, body.resultInfo) && Intrinsics.areEqual(this.txnInfo, body.txnInfo) && Intrinsics.areEqual(this.callBackUrl, body.callBackUrl);
    }

    public final String getCallBackUrl() {
        return this.callBackUrl;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final Object getTxnInfo() {
        return this.txnInfo;
    }

    public int hashCode() {
        ResultInfo resultInfo = this.resultInfo;
        int iHashCode = (resultInfo == null ? 0 : resultInfo.hashCode()) * 31;
        Object obj = this.txnInfo;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.callBackUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setCallBackUrl(String str) {
        this.callBackUrl = str;
    }

    public final void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public final void setTxnInfo(Object obj) {
        this.txnInfo = obj;
    }

    public String toString() {
        return "Body(resultInfo=" + this.resultInfo + ", txnInfo=" + this.txnInfo + ", callBackUrl=" + this.callBackUrl + ")";
    }
}
