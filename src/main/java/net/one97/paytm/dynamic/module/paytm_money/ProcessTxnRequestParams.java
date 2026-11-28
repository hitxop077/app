package net.one97.paytm.dynamic.module.paytm_money;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/ProcessTxnRequestParams;", "", "txnToken", "", "mid", "upiFlow", "subscriptionMaxAmount", "paymentFlow", "upiPushRequestParams", "Lnet/one97/paytm/dynamic/module/paytm_money/UpiPushRequestParams;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/dynamic/module/paytm_money/UpiPushRequestParams;)V", "getTxnToken", "()Ljava/lang/String;", "getMid", "getUpiFlow", "getSubscriptionMaxAmount", "getPaymentFlow", "getUpiPushRequestParams", "()Lnet/one97/paytm/dynamic/module/paytm_money/UpiPushRequestParams;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProcessTxnRequestParams {
    public static final int $stable = 8;

    @SerializedName("mid")
    private final String mid;

    @SerializedName("paymentFlow")
    private final String paymentFlow;

    @SerializedName("subscriptionMaxAmount")
    private final String subscriptionMaxAmount;

    @SerializedName("txnToken")
    private final String txnToken;

    @SerializedName("upiFlow")
    private final String upiFlow;

    @SerializedName("upiPushRequestParams")
    private final UpiPushRequestParams upiPushRequestParams;

    public ProcessTxnRequestParams(String txnToken, String mid, String upiFlow, String subscriptionMaxAmount, String paymentFlow, UpiPushRequestParams upiPushRequestParams) {
        Intrinsics.checkNotNullParameter(txnToken, "txnToken");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(upiFlow, "upiFlow");
        Intrinsics.checkNotNullParameter(subscriptionMaxAmount, "subscriptionMaxAmount");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(upiPushRequestParams, "upiPushRequestParams");
        this.txnToken = txnToken;
        this.mid = mid;
        this.upiFlow = upiFlow;
        this.subscriptionMaxAmount = subscriptionMaxAmount;
        this.paymentFlow = paymentFlow;
        this.upiPushRequestParams = upiPushRequestParams;
    }

    public static /* synthetic */ ProcessTxnRequestParams copy$default(ProcessTxnRequestParams processTxnRequestParams, String str, String str2, String str3, String str4, String str5, UpiPushRequestParams upiPushRequestParams, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = processTxnRequestParams.txnToken;
        }
        if ((i10 & 2) != 0) {
            str2 = processTxnRequestParams.mid;
        }
        if ((i10 & 4) != 0) {
            str3 = processTxnRequestParams.upiFlow;
        }
        if ((i10 & 8) != 0) {
            str4 = processTxnRequestParams.subscriptionMaxAmount;
        }
        if ((i10 & 16) != 0) {
            str5 = processTxnRequestParams.paymentFlow;
        }
        if ((i10 & 32) != 0) {
            upiPushRequestParams = processTxnRequestParams.upiPushRequestParams;
        }
        String str6 = str5;
        UpiPushRequestParams upiPushRequestParams2 = upiPushRequestParams;
        return processTxnRequestParams.copy(str, str2, str3, str4, str6, upiPushRequestParams2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxnToken() {
        return this.txnToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUpiFlow() {
        return this.upiFlow;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubscriptionMaxAmount() {
        return this.subscriptionMaxAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPaymentFlow() {
        return this.paymentFlow;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final UpiPushRequestParams getUpiPushRequestParams() {
        return this.upiPushRequestParams;
    }

    public final ProcessTxnRequestParams copy(String txnToken, String mid, String upiFlow, String subscriptionMaxAmount, String paymentFlow, UpiPushRequestParams upiPushRequestParams) {
        Intrinsics.checkNotNullParameter(txnToken, "txnToken");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(upiFlow, "upiFlow");
        Intrinsics.checkNotNullParameter(subscriptionMaxAmount, "subscriptionMaxAmount");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(upiPushRequestParams, "upiPushRequestParams");
        return new ProcessTxnRequestParams(txnToken, mid, upiFlow, subscriptionMaxAmount, paymentFlow, upiPushRequestParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessTxnRequestParams)) {
            return false;
        }
        ProcessTxnRequestParams processTxnRequestParams = (ProcessTxnRequestParams) other;
        return Intrinsics.areEqual(this.txnToken, processTxnRequestParams.txnToken) && Intrinsics.areEqual(this.mid, processTxnRequestParams.mid) && Intrinsics.areEqual(this.upiFlow, processTxnRequestParams.upiFlow) && Intrinsics.areEqual(this.subscriptionMaxAmount, processTxnRequestParams.subscriptionMaxAmount) && Intrinsics.areEqual(this.paymentFlow, processTxnRequestParams.paymentFlow) && Intrinsics.areEqual(this.upiPushRequestParams, processTxnRequestParams.upiPushRequestParams);
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getPaymentFlow() {
        return this.paymentFlow;
    }

    public final String getSubscriptionMaxAmount() {
        return this.subscriptionMaxAmount;
    }

    public final String getTxnToken() {
        return this.txnToken;
    }

    public final String getUpiFlow() {
        return this.upiFlow;
    }

    public final UpiPushRequestParams getUpiPushRequestParams() {
        return this.upiPushRequestParams;
    }

    public int hashCode() {
        return (((((((((this.txnToken.hashCode() * 31) + this.mid.hashCode()) * 31) + this.upiFlow.hashCode()) * 31) + this.subscriptionMaxAmount.hashCode()) * 31) + this.paymentFlow.hashCode()) * 31) + this.upiPushRequestParams.hashCode();
    }

    public String toString() {
        return "ProcessTxnRequestParams(txnToken=" + this.txnToken + ", mid=" + this.mid + ", upiFlow=" + this.upiFlow + ", subscriptionMaxAmount=" + this.subscriptionMaxAmount + ", paymentFlow=" + this.paymentFlow + ", upiPushRequestParams=" + this.upiPushRequestParams + ")";
    }
}
