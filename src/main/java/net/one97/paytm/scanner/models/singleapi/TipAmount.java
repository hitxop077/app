package net.one97.paytm.scanner.models.singleapi;

import Jk.lHPv.dmEsJK;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ&\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/TipAmount;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "amount", "", "mostTipped", "", "<init>", "(Ljava/lang/Double;Ljava/lang/Boolean;)V", "getAmount", "()Ljava/lang/Double;", "setAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getMostTipped", "()Ljava/lang/Boolean;", "setMostTipped", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Boolean;)Lnet/one97/paytm/scanner/models/singleapi/TipAmount;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TipAmount implements IJRDataModel {

    @SerializedName("amount")
    private Double amount;

    @SerializedName("mostTipped")
    private Boolean mostTipped;

    public TipAmount() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TipAmount copy$default(TipAmount tipAmount, Double d10, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = tipAmount.amount;
        }
        if ((i10 & 2) != 0) {
            bool = tipAmount.mostTipped;
        }
        return tipAmount.copy(d10, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getMostTipped() {
        return this.mostTipped;
    }

    public final TipAmount copy(Double amount, Boolean mostTipped) {
        return new TipAmount(amount, mostTipped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipAmount)) {
            return false;
        }
        TipAmount tipAmount = (TipAmount) other;
        return Intrinsics.areEqual((Object) this.amount, (Object) tipAmount.amount) && Intrinsics.areEqual(this.mostTipped, tipAmount.mostTipped);
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final Boolean getMostTipped() {
        return this.mostTipped;
    }

    public int hashCode() {
        Double d10 = this.amount;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Boolean bool = this.mostTipped;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final void setAmount(Double d10) {
        this.amount = d10;
    }

    public final void setMostTipped(Boolean bool) {
        this.mostTipped = bool;
    }

    public TipAmount(Double d10, Boolean bool) {
        this.amount = d10;
        this.mostTipped = bool;
    }

    public String toString() {
        return "TipAmount(amount=" + this.amount + ", mostTipped=" + this.mostTipped + dmEsJK.SjZLojGgmSXAFkl;
    }

    public /* synthetic */ TipAmount(Double d10, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : bool);
    }
}
