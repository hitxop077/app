package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XR9Xco extends IJRPaytmDataModel {

    @AAnYcst(ScanNPayPaymentsConstants.BODY)
    private final H8UuVVi body;

    @AAnYcst(ScanNPayPaymentsConstants.HEAD)
    private final LksRT6 head;

    public XR9Xco() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ XR9Xco copy$default(XR9Xco xR9Xco, LksRT6 lksRT6, H8UuVVi h8UuVVi, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lksRT6 = xR9Xco.head;
        }
        if ((i10 & 2) != 0) {
            h8UuVVi = xR9Xco.body;
        }
        return xR9Xco.copy(lksRT6, h8UuVVi);
    }

    public final LksRT6 component1() {
        return this.head;
    }

    public final H8UuVVi component2() {
        return this.body;
    }

    public final XR9Xco copy(LksRT6 lksRT6, H8UuVVi h8UuVVi) {
        return new XR9Xco(lksRT6, h8UuVVi);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XR9Xco)) {
            return false;
        }
        XR9Xco xR9Xco = (XR9Xco) obj;
        return Intrinsics.areEqual(this.head, xR9Xco.head) && Intrinsics.areEqual(this.body, xR9Xco.body);
    }

    public final H8UuVVi getBody() {
        return this.body;
    }

    public final LksRT6 getHead() {
        return this.head;
    }

    public int hashCode() {
        LksRT6 lksRT6 = this.head;
        int iHashCode = (lksRT6 != null ? lksRT6.hashCode() : 0) * 31;
        H8UuVVi h8UuVVi = this.body;
        return iHashCode + (h8UuVVi != null ? h8UuVVi.hashCode() : 0);
    }

    public String toString() {
        return "EditSubscriptionResponse(head=" + this.head + ", body=" + this.body + ")";
    }

    public /* synthetic */ XR9Xco(LksRT6 lksRT6, H8UuVVi h8UuVVi, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : lksRT6, (i10 & 2) != 0 ? null : h8UuVVi);
    }

    public XR9Xco(LksRT6 lksRT6, H8UuVVi h8UuVVi) {
        this.head = lksRT6;
        this.body = h8UuVVi;
    }
}
