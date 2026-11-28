package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk extends IJRPaytmDataModel {

    @AAnYcst(ScanNPayPaymentsConstants.BODY)
    private final Gyx10a body;

    @AAnYcst(ScanNPayPaymentsConstants.HEAD)
    private final NUIvmoc head;

    public VI3TfJlk() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VI3TfJlk copy$default(VI3TfJlk vI3TfJlk, NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nUIvmoc = vI3TfJlk.head;
        }
        if ((i10 & 2) != 0) {
            gyx10a = vI3TfJlk.body;
        }
        return vI3TfJlk.copy(nUIvmoc, gyx10a);
    }

    public final NUIvmoc component1() {
        return this.head;
    }

    public final Gyx10a component2() {
        return this.body;
    }

    public final VI3TfJlk copy(NUIvmoc nUIvmoc, Gyx10a gyx10a) {
        return new VI3TfJlk(nUIvmoc, gyx10a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return Intrinsics.areEqual(this.head, vI3TfJlk.head) && Intrinsics.areEqual(this.body, vI3TfJlk.body);
    }

    public final Gyx10a getBody() {
        return this.body;
    }

    public final NUIvmoc getHead() {
        return this.head;
    }

    public int hashCode() {
        NUIvmoc nUIvmoc = this.head;
        int iHashCode = (nUIvmoc != null ? nUIvmoc.hashCode() : 0) * 31;
        Gyx10a gyx10a = this.body;
        return iHashCode + (gyx10a != null ? gyx10a.hashCode() : 0);
    }

    public String toString() {
        return "AuthorisedEditSubscriptionResponse(head=" + this.head + ", body=" + this.body + ")";
    }

    public /* synthetic */ VI3TfJlk(NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : nUIvmoc, (i10 & 2) != 0 ? null : gyx10a);
    }

    public VI3TfJlk(NUIvmoc nUIvmoc, Gyx10a gyx10a) {
        this.head = nUIvmoc;
        this.body = gyx10a;
    }
}
