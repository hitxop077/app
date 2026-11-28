package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR2\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/TipDetails;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "tipMov", "", "tipAmounts", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/TipAmount;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/Double;Ljava/util/ArrayList;)V", "getTipMov", "()Ljava/lang/Double;", "setTipMov", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getTipAmounts", "()Ljava/util/ArrayList;", "setTipAmounts", "(Ljava/util/ArrayList;)V", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/util/ArrayList;)Lnet/one97/paytm/scanner/models/singleapi/TipDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TipDetails implements IJRDataModel {

    @SerializedName("tipAmounts")
    private ArrayList<TipAmount> tipAmounts;

    @SerializedName("tipMov")
    private Double tipMov;

    public TipDetails() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TipDetails copy$default(TipDetails tipDetails, Double d10, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = tipDetails.tipMov;
        }
        if ((i10 & 2) != 0) {
            arrayList = tipDetails.tipAmounts;
        }
        return tipDetails.copy(d10, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getTipMov() {
        return this.tipMov;
    }

    public final ArrayList<TipAmount> component2() {
        return this.tipAmounts;
    }

    public final TipDetails copy(Double tipMov, ArrayList<TipAmount> tipAmounts) {
        return new TipDetails(tipMov, tipAmounts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipDetails)) {
            return false;
        }
        TipDetails tipDetails = (TipDetails) other;
        return Intrinsics.areEqual((Object) this.tipMov, (Object) tipDetails.tipMov) && Intrinsics.areEqual(this.tipAmounts, tipDetails.tipAmounts);
    }

    public final ArrayList<TipAmount> getTipAmounts() {
        return this.tipAmounts;
    }

    public final Double getTipMov() {
        return this.tipMov;
    }

    public int hashCode() {
        Double d10 = this.tipMov;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        ArrayList<TipAmount> arrayList = this.tipAmounts;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setTipAmounts(ArrayList<TipAmount> arrayList) {
        this.tipAmounts = arrayList;
    }

    public final void setTipMov(Double d10) {
        this.tipMov = d10;
    }

    public String toString() {
        return "TipDetails(tipMov=" + this.tipMov + ", tipAmounts=" + this.tipAmounts + ")";
    }

    public TipDetails(Double d10, ArrayList<TipAmount> arrayList) {
        this.tipMov = d10;
        this.tipAmounts = arrayList;
    }

    public /* synthetic */ TipDetails(Double d10, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : arrayList);
    }
}
