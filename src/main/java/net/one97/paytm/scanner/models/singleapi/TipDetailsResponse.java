package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/TipDetailsResponse;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "tipAmount", "Lnet/one97/paytm/scanner/models/singleapi/TipAmountResponse;", "<init>", "(Lnet/one97/paytm/scanner/models/singleapi/TipAmountResponse;)V", "getTipAmount", "()Lnet/one97/paytm/scanner/models/singleapi/TipAmountResponse;", "setTipAmount", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TipDetailsResponse implements IJRDataModel {

    @SerializedName("tipAmount")
    private TipAmountResponse tipAmount;

    public TipDetailsResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TipDetailsResponse copy$default(TipDetailsResponse tipDetailsResponse, TipAmountResponse tipAmountResponse, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            tipAmountResponse = tipDetailsResponse.tipAmount;
        }
        return tipDetailsResponse.copy(tipAmountResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TipAmountResponse getTipAmount() {
        return this.tipAmount;
    }

    public final TipDetailsResponse copy(TipAmountResponse tipAmount) {
        return new TipDetailsResponse(tipAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TipDetailsResponse) && Intrinsics.areEqual(this.tipAmount, ((TipDetailsResponse) other).tipAmount);
    }

    public final TipAmountResponse getTipAmount() {
        return this.tipAmount;
    }

    public int hashCode() {
        TipAmountResponse tipAmountResponse = this.tipAmount;
        if (tipAmountResponse == null) {
            return 0;
        }
        return tipAmountResponse.hashCode();
    }

    public final void setTipAmount(TipAmountResponse tipAmountResponse) {
        this.tipAmount = tipAmountResponse;
    }

    public String toString() {
        return "TipDetailsResponse(tipAmount=" + this.tipAmount + ")";
    }

    public TipDetailsResponse(TipAmountResponse tipAmountResponse) {
        this.tipAmount = tipAmountResponse;
    }

    public /* synthetic */ TipDetailsResponse(TipAmountResponse tipAmountResponse, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : tipAmountResponse);
    }
}
