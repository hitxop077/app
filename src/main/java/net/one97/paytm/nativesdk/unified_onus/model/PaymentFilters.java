package net.one97.paytm.nativesdk.unified_onus.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/unified_onus/model/PaymentFilters;", "", "enabledPaymentMode", "", "Lnet/one97/paytm/nativesdk/unified_onus/model/EnabledPaymentMode;", "applyBankOffer", "", "applySubventionOffer", "<init>", "(Ljava/util/List;ZZ)V", "getEnabledPaymentMode", "()Ljava/util/List;", "setEnabledPaymentMode", "(Ljava/util/List;)V", "getApplyBankOffer", "()Z", "setApplyBankOffer", "(Z)V", "getApplySubventionOffer", "setApplySubventionOffer", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentFilters {
    public static final int $stable = 8;

    @SerializedName("applyBankOffer")
    private boolean applyBankOffer;

    @SerializedName("applySubventionOffer")
    private boolean applySubventionOffer;

    @SerializedName("enabledPaymentMode")
    private List<EnabledPaymentMode> enabledPaymentMode;

    public PaymentFilters(List<EnabledPaymentMode> enabledPaymentMode, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(enabledPaymentMode, "enabledPaymentMode");
        this.enabledPaymentMode = enabledPaymentMode;
        this.applyBankOffer = z10;
        this.applySubventionOffer = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentFilters copy$default(PaymentFilters paymentFilters, List list, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = paymentFilters.enabledPaymentMode;
        }
        if ((i10 & 2) != 0) {
            z10 = paymentFilters.applyBankOffer;
        }
        if ((i10 & 4) != 0) {
            z11 = paymentFilters.applySubventionOffer;
        }
        return paymentFilters.copy(list, z10, z11);
    }

    public final List<EnabledPaymentMode> component1() {
        return this.enabledPaymentMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getApplyBankOffer() {
        return this.applyBankOffer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getApplySubventionOffer() {
        return this.applySubventionOffer;
    }

    public final PaymentFilters copy(List<EnabledPaymentMode> enabledPaymentMode, boolean applyBankOffer, boolean applySubventionOffer) {
        Intrinsics.checkNotNullParameter(enabledPaymentMode, "enabledPaymentMode");
        return new PaymentFilters(enabledPaymentMode, applyBankOffer, applySubventionOffer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentFilters)) {
            return false;
        }
        PaymentFilters paymentFilters = (PaymentFilters) other;
        return Intrinsics.areEqual(this.enabledPaymentMode, paymentFilters.enabledPaymentMode) && this.applyBankOffer == paymentFilters.applyBankOffer && this.applySubventionOffer == paymentFilters.applySubventionOffer;
    }

    public final boolean getApplyBankOffer() {
        return this.applyBankOffer;
    }

    public final boolean getApplySubventionOffer() {
        return this.applySubventionOffer;
    }

    public final List<EnabledPaymentMode> getEnabledPaymentMode() {
        return this.enabledPaymentMode;
    }

    public int hashCode() {
        return (((this.enabledPaymentMode.hashCode() * 31) + Boolean.hashCode(this.applyBankOffer)) * 31) + Boolean.hashCode(this.applySubventionOffer);
    }

    public final void setApplyBankOffer(boolean z10) {
        this.applyBankOffer = z10;
    }

    public final void setApplySubventionOffer(boolean z10) {
        this.applySubventionOffer = z10;
    }

    public final void setEnabledPaymentMode(List<EnabledPaymentMode> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.enabledPaymentMode = list;
    }

    public String toString() {
        return "PaymentFilters(enabledPaymentMode=" + this.enabledPaymentMode + ", applyBankOffer=" + this.applyBankOffer + ", applySubventionOffer=" + this.applySubventionOffer + ")";
    }
}
