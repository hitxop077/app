package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;

/* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/Bv3FS;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "requestTime", "Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "result", "<init>", "(JLnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;)V", "component1", "()J", "component2", "()Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "copy", "(JLnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;)Lnet/one97/paytm/upi/transaction/common/models/Bv3FS;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getRequestTime", "setRequestTime", "(J)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;", "getResult", "setResult", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JmXmcSi;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentCombinationResult implements IJRDataModel {

    @SerializedName("requestTime")
    private long requestTime;

    @SerializedName("result")
    private PaymentCombinationAPIResponse result;

    public PaymentCombinationResult(long j10, PaymentCombinationAPIResponse result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.requestTime = j10;
        this.result = result;
    }

    public static /* synthetic */ PaymentCombinationResult copy$default(PaymentCombinationResult paymentCombinationResult, long j10, PaymentCombinationAPIResponse paymentCombinationAPIResponse, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = paymentCombinationResult.requestTime;
        }
        if ((i10 & 2) != 0) {
            paymentCombinationAPIResponse = paymentCombinationResult.result;
        }
        return paymentCombinationResult.copy(j10, paymentCombinationAPIResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRequestTime() {
        return this.requestTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PaymentCombinationAPIResponse getResult() {
        return this.result;
    }

    public final PaymentCombinationResult copy(long requestTime, PaymentCombinationAPIResponse result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new PaymentCombinationResult(requestTime, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentCombinationResult)) {
            return false;
        }
        PaymentCombinationResult paymentCombinationResult = (PaymentCombinationResult) other;
        return this.requestTime == paymentCombinationResult.requestTime && Intrinsics.areEqual(this.result, paymentCombinationResult.result);
    }

    public final long getRequestTime() {
        return this.requestTime;
    }

    public final PaymentCombinationAPIResponse getResult() {
        return this.result;
    }

    public int hashCode() {
        return (Long.hashCode(this.requestTime) * 31) + this.result.hashCode();
    }

    public final void setRequestTime(long j10) {
        this.requestTime = j10;
    }

    public final void setResult(PaymentCombinationAPIResponse paymentCombinationAPIResponse) {
        Intrinsics.checkNotNullParameter(paymentCombinationAPIResponse, "<set-?>");
        this.result = paymentCombinationAPIResponse;
    }

    public String toString() {
        return "PaymentCombinationResult(requestTime=" + this.requestTime + ", result=" + this.result + ")";
    }
}
