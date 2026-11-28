package net.one97.paytm.nativesdk.unified_onus;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.unified_onus.model.PaymentFilters;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/unified_onus/OnUsDiscoveryRequestParams;", "", "applyAmountBasedBankOffers", "", "applyAmountBasedSubventionOffers", "paymentFilters", "Lnet/one97/paytm/nativesdk/unified_onus/model/PaymentFilters;", "<init>", "(ZZLnet/one97/paytm/nativesdk/unified_onus/model/PaymentFilters;)V", "getApplyAmountBasedBankOffers", "()Z", "setApplyAmountBasedBankOffers", "(Z)V", "getApplyAmountBasedSubventionOffers", "setApplyAmountBasedSubventionOffers", "getPaymentFilters", "()Lnet/one97/paytm/nativesdk/unified_onus/model/PaymentFilters;", "setPaymentFilters", "(Lnet/one97/paytm/nativesdk/unified_onus/model/PaymentFilters;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnUsDiscoveryRequestParams {
    public static final int $stable = 8;
    private boolean applyAmountBasedBankOffers;
    private boolean applyAmountBasedSubventionOffers;
    private PaymentFilters paymentFilters;

    public OnUsDiscoveryRequestParams(boolean z10, boolean z11, PaymentFilters paymentFilters) {
        Intrinsics.checkNotNullParameter(paymentFilters, "paymentFilters");
        this.applyAmountBasedBankOffers = z10;
        this.applyAmountBasedSubventionOffers = z11;
        this.paymentFilters = paymentFilters;
    }

    public static /* synthetic */ OnUsDiscoveryRequestParams copy$default(OnUsDiscoveryRequestParams onUsDiscoveryRequestParams, boolean z10, boolean z11, PaymentFilters paymentFilters, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = onUsDiscoveryRequestParams.applyAmountBasedBankOffers;
        }
        if ((i10 & 2) != 0) {
            z11 = onUsDiscoveryRequestParams.applyAmountBasedSubventionOffers;
        }
        if ((i10 & 4) != 0) {
            paymentFilters = onUsDiscoveryRequestParams.paymentFilters;
        }
        return onUsDiscoveryRequestParams.copy(z10, z11, paymentFilters);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getApplyAmountBasedBankOffers() {
        return this.applyAmountBasedBankOffers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getApplyAmountBasedSubventionOffers() {
        return this.applyAmountBasedSubventionOffers;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaymentFilters getPaymentFilters() {
        return this.paymentFilters;
    }

    public final OnUsDiscoveryRequestParams copy(boolean applyAmountBasedBankOffers, boolean applyAmountBasedSubventionOffers, PaymentFilters paymentFilters) {
        Intrinsics.checkNotNullParameter(paymentFilters, "paymentFilters");
        return new OnUsDiscoveryRequestParams(applyAmountBasedBankOffers, applyAmountBasedSubventionOffers, paymentFilters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnUsDiscoveryRequestParams)) {
            return false;
        }
        OnUsDiscoveryRequestParams onUsDiscoveryRequestParams = (OnUsDiscoveryRequestParams) other;
        return this.applyAmountBasedBankOffers == onUsDiscoveryRequestParams.applyAmountBasedBankOffers && this.applyAmountBasedSubventionOffers == onUsDiscoveryRequestParams.applyAmountBasedSubventionOffers && Intrinsics.areEqual(this.paymentFilters, onUsDiscoveryRequestParams.paymentFilters);
    }

    public final boolean getApplyAmountBasedBankOffers() {
        return this.applyAmountBasedBankOffers;
    }

    public final boolean getApplyAmountBasedSubventionOffers() {
        return this.applyAmountBasedSubventionOffers;
    }

    public final PaymentFilters getPaymentFilters() {
        return this.paymentFilters;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.applyAmountBasedBankOffers) * 31) + Boolean.hashCode(this.applyAmountBasedSubventionOffers)) * 31) + this.paymentFilters.hashCode();
    }

    public final void setApplyAmountBasedBankOffers(boolean z10) {
        this.applyAmountBasedBankOffers = z10;
    }

    public final void setApplyAmountBasedSubventionOffers(boolean z10) {
        this.applyAmountBasedSubventionOffers = z10;
    }

    public final void setPaymentFilters(PaymentFilters paymentFilters) {
        Intrinsics.checkNotNullParameter(paymentFilters, "<set-?>");
        this.paymentFilters = paymentFilters;
    }

    public String toString() {
        return "OnUsDiscoveryRequestParams(applyAmountBasedBankOffers=" + this.applyAmountBasedBankOffers + ", applyAmountBasedSubventionOffers=" + this.applyAmountBasedSubventionOffers + ", paymentFilters=" + this.paymentFilters + ")";
    }

    public /* synthetic */ OnUsDiscoveryRequestParams(boolean z10, boolean z11, PaymentFilters paymentFilters, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, paymentFilters);
    }
}
