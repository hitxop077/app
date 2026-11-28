package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst extends IJRPaytmDataModel {

    @p580t0.AAnYcst(ScanNPayPaymentsConstants.BODY)
    private final RFQ3AA8 body;

    @p580t0.AAnYcst(ScanNPayPaymentsConstants.HEAD)
    private final LNd998w head;

    public AAnYcst() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, LNd998w lNd998w, RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lNd998w = aAnYcst.head;
        }
        if ((i10 & 2) != 0) {
            rfq3aa8 = aAnYcst.body;
        }
        return aAnYcst.copy(lNd998w, rfq3aa8);
    }

    public final LNd998w component1() {
        return this.head;
    }

    public final RFQ3AA8 component2() {
        return this.body;
    }

    public final AAnYcst copy(LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
        return new AAnYcst(lNd998w, rfq3aa8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.head, aAnYcst.head) && Intrinsics.areEqual(this.body, aAnYcst.body);
    }

    public final RFQ3AA8 getBody() {
        return this.body;
    }

    public final LNd998w getHead() {
        return this.head;
    }

    public int hashCode() {
        LNd998w lNd998w = this.head;
        int iHashCode = (lNd998w != null ? lNd998w.hashCode() : 0) * 31;
        RFQ3AA8 rfq3aa8 = this.body;
        return iHashCode + (rfq3aa8 != null ? rfq3aa8.hashCode() : 0);
    }

    public String toString() {
        return "ActiveSubscriptionRequest(head=" + this.head + ", body=" + this.body + ")";
    }

    public /* synthetic */ AAnYcst(LNd998w lNd998w, RFQ3AA8 rfq3aa8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : lNd998w, (i10 & 2) != 0 ? null : rfq3aa8);
    }

    public AAnYcst(LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
        this.head = lNd998w;
        this.body = rfq3aa8;
    }
}
