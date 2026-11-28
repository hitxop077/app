package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003J[\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00068"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/PGFPOSinglePayOptionResponse;", "", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "merchantDetails", "Lnet/one97/paytm/nativesdk/common/model/MerchantDetails;", "userDetails", "Lnet/one97/paytm/nativesdk/common/model/UserDetails;", "orderId", "", "mid", "txnToken", "amount", "balanceInfo", "Lnet/one97/paytm/nativesdk/common/model/BalanceInfo;", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;Lnet/one97/paytm/nativesdk/common/model/MerchantDetails;Lnet/one97/paytm/nativesdk/common/model/UserDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/BalanceInfo;)V", "getPaymentModes", "()Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "setPaymentModes", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;)V", "getMerchantDetails", "()Lnet/one97/paytm/nativesdk/common/model/MerchantDetails;", "setMerchantDetails", "(Lnet/one97/paytm/nativesdk/common/model/MerchantDetails;)V", "getUserDetails", "()Lnet/one97/paytm/nativesdk/common/model/UserDetails;", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "getMid", "setMid", "getTxnToken", "setTxnToken", "getAmount", "setAmount", "getBalanceInfo", "()Lnet/one97/paytm/nativesdk/common/model/BalanceInfo;", "setBalanceInfo", "(Lnet/one97/paytm/nativesdk/common/model/BalanceInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PGFPOSinglePayOptionResponse {
    public static final int $stable = 8;
    private String amount;
    private BalanceInfo balanceInfo;
    private MerchantDetails merchantDetails;
    private String mid;
    private String orderId;
    private PaymentModes paymentModes;
    private String txnToken;
    private final UserDetails userDetails;

    public PGFPOSinglePayOptionResponse(PaymentModes paymentModes, MerchantDetails merchantDetails, UserDetails userDetails, String orderId, String mid, String txnToken, String amount, BalanceInfo balanceInfo) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        Intrinsics.checkNotNullParameter(merchantDetails, "merchantDetails");
        Intrinsics.checkNotNullParameter(userDetails, "userDetails");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(txnToken, "txnToken");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.paymentModes = paymentModes;
        this.merchantDetails = merchantDetails;
        this.userDetails = userDetails;
        this.orderId = orderId;
        this.mid = mid;
        this.txnToken = txnToken;
        this.amount = amount;
        this.balanceInfo = balanceInfo;
    }

    public static /* synthetic */ PGFPOSinglePayOptionResponse copy$default(PGFPOSinglePayOptionResponse pGFPOSinglePayOptionResponse, PaymentModes paymentModes, MerchantDetails merchantDetails, UserDetails userDetails, String str, String str2, String str3, String str4, BalanceInfo balanceInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            paymentModes = pGFPOSinglePayOptionResponse.paymentModes;
        }
        if ((i10 & 2) != 0) {
            merchantDetails = pGFPOSinglePayOptionResponse.merchantDetails;
        }
        if ((i10 & 4) != 0) {
            userDetails = pGFPOSinglePayOptionResponse.userDetails;
        }
        if ((i10 & 8) != 0) {
            str = pGFPOSinglePayOptionResponse.orderId;
        }
        if ((i10 & 16) != 0) {
            str2 = pGFPOSinglePayOptionResponse.mid;
        }
        if ((i10 & 32) != 0) {
            str3 = pGFPOSinglePayOptionResponse.txnToken;
        }
        if ((i10 & 64) != 0) {
            str4 = pGFPOSinglePayOptionResponse.amount;
        }
        if ((i10 & 128) != 0) {
            balanceInfo = pGFPOSinglePayOptionResponse.balanceInfo;
        }
        String str5 = str4;
        BalanceInfo balanceInfo2 = balanceInfo;
        String str6 = str2;
        String str7 = str3;
        return pGFPOSinglePayOptionResponse.copy(paymentModes, merchantDetails, userDetails, str, str6, str7, str5, balanceInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentModes getPaymentModes() {
        return this.paymentModes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MerchantDetails getMerchantDetails() {
        return this.merchantDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UserDetails getUserDetails() {
        return this.userDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTxnToken() {
        return this.txnToken;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final BalanceInfo getBalanceInfo() {
        return this.balanceInfo;
    }

    public final PGFPOSinglePayOptionResponse copy(PaymentModes paymentModes, MerchantDetails merchantDetails, UserDetails userDetails, String orderId, String mid, String txnToken, String amount, BalanceInfo balanceInfo) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        Intrinsics.checkNotNullParameter(merchantDetails, "merchantDetails");
        Intrinsics.checkNotNullParameter(userDetails, "userDetails");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(txnToken, "txnToken");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new PGFPOSinglePayOptionResponse(paymentModes, merchantDetails, userDetails, orderId, mid, txnToken, amount, balanceInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PGFPOSinglePayOptionResponse)) {
            return false;
        }
        PGFPOSinglePayOptionResponse pGFPOSinglePayOptionResponse = (PGFPOSinglePayOptionResponse) other;
        return Intrinsics.areEqual(this.paymentModes, pGFPOSinglePayOptionResponse.paymentModes) && Intrinsics.areEqual(this.merchantDetails, pGFPOSinglePayOptionResponse.merchantDetails) && Intrinsics.areEqual(this.userDetails, pGFPOSinglePayOptionResponse.userDetails) && Intrinsics.areEqual(this.orderId, pGFPOSinglePayOptionResponse.orderId) && Intrinsics.areEqual(this.mid, pGFPOSinglePayOptionResponse.mid) && Intrinsics.areEqual(this.txnToken, pGFPOSinglePayOptionResponse.txnToken) && Intrinsics.areEqual(this.amount, pGFPOSinglePayOptionResponse.amount) && Intrinsics.areEqual(this.balanceInfo, pGFPOSinglePayOptionResponse.balanceInfo);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final BalanceInfo getBalanceInfo() {
        return this.balanceInfo;
    }

    public final MerchantDetails getMerchantDetails() {
        return this.merchantDetails;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final PaymentModes getPaymentModes() {
        return this.paymentModes;
    }

    public final String getTxnToken() {
        return this.txnToken;
    }

    public final UserDetails getUserDetails() {
        return this.userDetails;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.paymentModes.hashCode() * 31) + this.merchantDetails.hashCode()) * 31) + this.userDetails.hashCode()) * 31) + this.orderId.hashCode()) * 31) + this.mid.hashCode()) * 31) + this.txnToken.hashCode()) * 31) + this.amount.hashCode()) * 31;
        BalanceInfo balanceInfo = this.balanceInfo;
        return iHashCode + (balanceInfo == null ? 0 : balanceInfo.hashCode());
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setBalanceInfo(BalanceInfo balanceInfo) {
        this.balanceInfo = balanceInfo;
    }

    public final void setMerchantDetails(MerchantDetails merchantDetails) {
        Intrinsics.checkNotNullParameter(merchantDetails, "<set-?>");
        this.merchantDetails = merchantDetails;
    }

    public final void setMid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mid = str;
    }

    public final void setOrderId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.orderId = str;
    }

    public final void setPaymentModes(PaymentModes paymentModes) {
        Intrinsics.checkNotNullParameter(paymentModes, "<set-?>");
        this.paymentModes = paymentModes;
    }

    public final void setTxnToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.txnToken = str;
    }

    public String toString() {
        return "PGFPOSinglePayOptionResponse(paymentModes=" + this.paymentModes + ", merchantDetails=" + this.merchantDetails + ", userDetails=" + this.userDetails + ", orderId=" + this.orderId + ", mid=" + this.mid + ", txnToken=" + this.txnToken + ", amount=" + this.amount + ", balanceInfo=" + this.balanceInfo + ")";
    }
}
