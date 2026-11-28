package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r extends IJRPaytmDataModel {

    @AAnYcst(ScanNPayPaymentsConstants.BODY)
    private final JmXmcSi body;

    @AAnYcst(ScanNPayPaymentsConstants.HEAD)
    private final Jg4Z0Io9 head;

    public AXWzg4r() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ AXWzg4r copy$default(AXWzg4r aXWzg4r, Jg4Z0Io9 jg4Z0Io9, JmXmcSi jmXmcSi, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jg4Z0Io9 = aXWzg4r.head;
        }
        if ((i10 & 2) != 0) {
            jmXmcSi = aXWzg4r.body;
        }
        return aXWzg4r.copy(jg4Z0Io9, jmXmcSi);
    }

    public final Jg4Z0Io9 component1() {
        return this.head;
    }

    public final JmXmcSi component2() {
        return this.body;
    }

    public final AXWzg4r copy(Jg4Z0Io9 jg4Z0Io9, JmXmcSi jmXmcSi) {
        return new AXWzg4r(jg4Z0Io9, jmXmcSi);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AXWzg4r)) {
            return false;
        }
        AXWzg4r aXWzg4r = (AXWzg4r) obj;
        return Intrinsics.areEqual(this.head, aXWzg4r.head) && Intrinsics.areEqual(this.body, aXWzg4r.body);
    }

    public final JmXmcSi getBody() {
        return this.body;
    }

    public final Jg4Z0Io9 getHead() {
        return this.head;
    }

    public int hashCode() {
        Jg4Z0Io9 jg4Z0Io9 = this.head;
        int iHashCode = (jg4Z0Io9 != null ? jg4Z0Io9.hashCode() : 0) * 31;
        JmXmcSi jmXmcSi = this.body;
        return iHashCode + (jmXmcSi != null ? jmXmcSi.hashCode() : 0);
    }

    public String toString() {
        return "EditSubscriptionRequest(head=" + this.head + ", body=" + this.body + ")";
    }

    public /* synthetic */ AXWzg4r(Jg4Z0Io9 jg4Z0Io9, JmXmcSi jmXmcSi, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : jg4Z0Io9, (i10 & 2) != 0 ? null : jmXmcSi);
    }

    public AXWzg4r(Jg4Z0Io9 jg4Z0Io9, JmXmcSi jmXmcSi) {
        this.head = jg4Z0Io9;
        this.body = jmXmcSi;
    }
}
