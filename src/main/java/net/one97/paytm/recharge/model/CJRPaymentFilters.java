package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R2\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRPaymentFilters;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "enablePaymentModes", "Ljava/util/ArrayList;", "Lnet/one97/paytm/recharge/model/CJREnablePaymentMode;", "Lkotlin/collections/ArrayList;", "is8DigitBin", "", "<init>", "(Ljava/util/ArrayList;Z)V", "getEnablePaymentModes", "()Ljava/util/ArrayList;", "setEnablePaymentModes", "(Ljava/util/ArrayList;)V", "()Z", "set8DigitBin", "(Z)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRPaymentFilters extends IJRPaytmDataModel {

    @SerializedName("enablePaymentMode")
    private ArrayList<CJREnablePaymentMode> enablePaymentModes;

    @SerializedName("is8DigitBin")
    private boolean is8DigitBin;

    public /* synthetic */ CJRPaymentFilters(ArrayList arrayList, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRPaymentFilters copy$default(CJRPaymentFilters cJRPaymentFilters, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = cJRPaymentFilters.enablePaymentModes;
        }
        if ((i10 & 2) != 0) {
            z10 = cJRPaymentFilters.is8DigitBin;
        }
        return cJRPaymentFilters.copy(arrayList, z10);
    }

    public final ArrayList<CJREnablePaymentMode> component1() {
        return this.enablePaymentModes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIs8DigitBin() {
        return this.is8DigitBin;
    }

    public final CJRPaymentFilters copy(ArrayList<CJREnablePaymentMode> enablePaymentModes, boolean is8DigitBin) {
        return new CJRPaymentFilters(enablePaymentModes, is8DigitBin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRPaymentFilters)) {
            return false;
        }
        CJRPaymentFilters cJRPaymentFilters = (CJRPaymentFilters) other;
        return Intrinsics.areEqual(this.enablePaymentModes, cJRPaymentFilters.enablePaymentModes) && this.is8DigitBin == cJRPaymentFilters.is8DigitBin;
    }

    public final ArrayList<CJREnablePaymentMode> getEnablePaymentModes() {
        return this.enablePaymentModes;
    }

    public int hashCode() {
        ArrayList<CJREnablePaymentMode> arrayList = this.enablePaymentModes;
        return ((arrayList == null ? 0 : arrayList.hashCode()) * 31) + Boolean.hashCode(this.is8DigitBin);
    }

    public final boolean is8DigitBin() {
        return this.is8DigitBin;
    }

    public final void set8DigitBin(boolean z10) {
        this.is8DigitBin = z10;
    }

    public final void setEnablePaymentModes(ArrayList<CJREnablePaymentMode> arrayList) {
        this.enablePaymentModes = arrayList;
    }

    public String toString() {
        return "CJRPaymentFilters(enablePaymentModes=" + this.enablePaymentModes + ", is8DigitBin=" + this.is8DigitBin + ")";
    }

    public CJRPaymentFilters(ArrayList<CJREnablePaymentMode> arrayList, boolean z10) {
        this.enablePaymentModes = arrayList;
        this.is8DigitBin = z10;
    }
}
