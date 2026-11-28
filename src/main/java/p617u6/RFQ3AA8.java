package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 extends IJRPaytmDataModel {

    @AAnYcst("custId")
    private final String custId;

    @AAnYcst("detailRequired")
    private final boolean detailRequired;

    @AAnYcst("mid")
    private final String mid;

    public RFQ3AA8() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rfq3aa8.custId;
        }
        if ((i10 & 2) != 0) {
            str2 = rfq3aa8.mid;
        }
        if ((i10 & 4) != 0) {
            z10 = rfq3aa8.detailRequired;
        }
        return rfq3aa8.copy(str, str2, z10);
    }

    public final String component1() {
        return this.custId;
    }

    public final String component2() {
        return this.mid;
    }

    public final boolean component3() {
        return this.detailRequired;
    }

    public final RFQ3AA8 copy(String str, String str2, boolean z10) {
        return new RFQ3AA8(str, str2, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.custId, rfq3aa8.custId) && Intrinsics.areEqual(this.mid, rfq3aa8.mid) && this.detailRequired == rfq3aa8.detailRequired;
    }

    public final String getCustId() {
        return this.custId;
    }

    public final boolean getDetailRequired() {
        return this.detailRequired;
    }

    public final String getMid() {
        return this.mid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.custId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.mid;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z10 = this.detailRequired;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode2 + r10;
    }

    public String toString() {
        return "ActiveSubscriptionRequestBody(custId=" + this.custId + ", mid=" + this.mid + ", detailRequired=" + this.detailRequired + ")";
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? true : z10);
    }

    public RFQ3AA8(String str, String str2, boolean z10) {
        this.custId = str;
        this.mid = str2;
        this.detailRequired = z10;
    }
}
