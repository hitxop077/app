package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy extends IJRPaytmDataModel {

    @AAnYcst(ScanNPayPaymentsConstants.BODY)
    private final SFMiYa body;

    @AAnYcst(ScanNPayPaymentsConstants.HEAD)
    private final U080F head;

    public VVpVRy() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VVpVRy copy$default(VVpVRy vVpVRy, U080F u080f, SFMiYa sFMiYa, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u080f = vVpVRy.head;
        }
        if ((i10 & 2) != 0) {
            sFMiYa = vVpVRy.body;
        }
        return vVpVRy.copy(u080f, sFMiYa);
    }

    public final U080F component1() {
        return this.head;
    }

    public final SFMiYa component2() {
        return this.body;
    }

    public final VVpVRy copy(U080F u080f, SFMiYa sFMiYa) {
        return new VVpVRy(u080f, sFMiYa);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return Intrinsics.areEqual(this.head, vVpVRy.head) && Intrinsics.areEqual(this.body, vVpVRy.body);
    }

    public final SFMiYa getBody() {
        return this.body;
    }

    public final U080F getHead() {
        return this.head;
    }

    public int hashCode() {
        U080F u080f = this.head;
        int iHashCode = (u080f != null ? u080f.hashCode() : 0) * 31;
        SFMiYa sFMiYa = this.body;
        return iHashCode + (sFMiYa != null ? sFMiYa.hashCode() : 0);
    }

    public String toString() {
        return "AuthorisedEditSubscriptionRequest(head=" + this.head + ", body=" + this.body + ")";
    }

    public /* synthetic */ VVpVRy(U080F u080f, SFMiYa sFMiYa, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : u080f, (i10 & 2) != 0 ? null : sFMiYa);
    }

    public VVpVRy(U080F u080f, SFMiYa sFMiYa) {
        this.head = u080f;
        this.body = sFMiYa;
    }
}
