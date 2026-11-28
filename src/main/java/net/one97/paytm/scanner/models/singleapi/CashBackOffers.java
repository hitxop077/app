package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR*\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/CashBackOffers;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "fetchSupercashOffers", "", "eligibleInstruments", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/CashBackInstrument;", "Lkotlin/collections/ArrayList;", "<init>", "(ZLjava/util/ArrayList;)V", "getFetchSupercashOffers", "()Z", "getEligibleInstruments", "()Ljava/util/ArrayList;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CashBackOffers implements IJRDataModel {

    @SerializedName("supercashPayModes")
    private final ArrayList<CashBackInstrument> eligibleInstruments;

    @SerializedName("fetchSupercashOffers")
    private final boolean fetchSupercashOffers;

    public CashBackOffers(boolean z10, ArrayList<CashBackInstrument> arrayList) {
        this.fetchSupercashOffers = z10;
        this.eligibleInstruments = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CashBackOffers copy$default(CashBackOffers cashBackOffers, boolean z10, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = cashBackOffers.fetchSupercashOffers;
        }
        if ((i10 & 2) != 0) {
            arrayList = cashBackOffers.eligibleInstruments;
        }
        return cashBackOffers.copy(z10, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFetchSupercashOffers() {
        return this.fetchSupercashOffers;
    }

    public final ArrayList<CashBackInstrument> component2() {
        return this.eligibleInstruments;
    }

    public final CashBackOffers copy(boolean fetchSupercashOffers, ArrayList<CashBackInstrument> eligibleInstruments) {
        return new CashBackOffers(fetchSupercashOffers, eligibleInstruments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashBackOffers)) {
            return false;
        }
        CashBackOffers cashBackOffers = (CashBackOffers) other;
        return this.fetchSupercashOffers == cashBackOffers.fetchSupercashOffers && Intrinsics.areEqual(this.eligibleInstruments, cashBackOffers.eligibleInstruments);
    }

    public final ArrayList<CashBackInstrument> getEligibleInstruments() {
        return this.eligibleInstruments;
    }

    public final boolean getFetchSupercashOffers() {
        return this.fetchSupercashOffers;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.fetchSupercashOffers) * 31;
        ArrayList<CashBackInstrument> arrayList = this.eligibleInstruments;
        return iHashCode + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public String toString() {
        return "CashBackOffers(fetchSupercashOffers=" + this.fetchSupercashOffers + ", eligibleInstruments=" + this.eligibleInstruments + ")";
    }
}
