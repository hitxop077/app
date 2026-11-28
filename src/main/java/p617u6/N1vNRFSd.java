package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd extends IJRPaytmDataModel {

    @AAnYcst(ScanNPayPaymentsConstants.BODY)
    private XbU7b body;

    @AAnYcst(ScanNPayPaymentsConstants.HEAD)
    private GU39Hcg head;

    public N1vNRFSd() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ N1vNRFSd copy$default(N1vNRFSd n1vNRFSd, GU39Hcg gU39Hcg, XbU7b xbU7b, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gU39Hcg = n1vNRFSd.head;
        }
        if ((i10 & 2) != 0) {
            xbU7b = n1vNRFSd.body;
        }
        return n1vNRFSd.copy(gU39Hcg, xbU7b);
    }

    public final GU39Hcg component1() {
        return this.head;
    }

    public final XbU7b component2() {
        return this.body;
    }

    public final N1vNRFSd copy(GU39Hcg gU39Hcg, XbU7b xbU7b) {
        return new N1vNRFSd(gU39Hcg, xbU7b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.head, n1vNRFSd.head) && Intrinsics.areEqual(this.body, n1vNRFSd.body);
    }

    public final XbU7b getBody() {
        return this.body;
    }

    public final GU39Hcg getHead() {
        return this.head;
    }

    public int hashCode() {
        GU39Hcg gU39Hcg = this.head;
        int iHashCode = (gU39Hcg != null ? gU39Hcg.hashCode() : 0) * 31;
        XbU7b xbU7b = this.body;
        return iHashCode + (xbU7b != null ? xbU7b.hashCode() : 0);
    }

    public final void setBody(XbU7b xbU7b) {
        this.body = xbU7b;
    }

    public final void setHead(GU39Hcg gU39Hcg) {
        this.head = gU39Hcg;
    }

    public String toString() {
        return "ActiveSubscriptionResponse(head=" + this.head + ", body=" + this.body + ")";
    }

    public /* synthetic */ N1vNRFSd(GU39Hcg gU39Hcg, XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : gU39Hcg, (i10 & 2) != 0 ? null : xbU7b);
    }

    public N1vNRFSd(GU39Hcg gU39Hcg, XbU7b xbU7b) {
        this.head = gU39Hcg;
        this.body = xbU7b;
    }
}
