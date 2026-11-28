package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b extends IJRPaytmDataModel {

    @AAnYcst(SDKConstants.GA_KEY_RESULT_INFO)
    private Bv3FS resultInfo;

    @AAnYcst("subscriptionDetails")
    private List<MY3jR> subscriptionDetails;

    public XbU7b() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XbU7b copy$default(XbU7b xbU7b, List list, Bv3FS bv3FS, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = xbU7b.subscriptionDetails;
        }
        if ((i10 & 2) != 0) {
            bv3FS = xbU7b.resultInfo;
        }
        return xbU7b.copy(list, bv3FS);
    }

    public final List<MY3jR> component1() {
        return this.subscriptionDetails;
    }

    public final Bv3FS component2() {
        return this.resultInfo;
    }

    public final XbU7b copy(List<MY3jR> list, Bv3FS bv3FS) {
        return new XbU7b(list, bv3FS);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.subscriptionDetails, xbU7b.subscriptionDetails) && Intrinsics.areEqual(this.resultInfo, xbU7b.resultInfo);
    }

    public final Bv3FS getResultInfo() {
        return this.resultInfo;
    }

    public final List<MY3jR> getSubscriptionDetails() {
        return this.subscriptionDetails;
    }

    public int hashCode() {
        List<MY3jR> list = this.subscriptionDetails;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        Bv3FS bv3FS = this.resultInfo;
        return iHashCode + (bv3FS != null ? bv3FS.hashCode() : 0);
    }

    public final void setResultInfo(Bv3FS bv3FS) {
        this.resultInfo = bv3FS;
    }

    public final void setSubscriptionDetails(List<MY3jR> list) {
        this.subscriptionDetails = list;
    }

    public String toString() {
        return "ActiveSubscriptionsBody(subscriptionDetails=" + this.subscriptionDetails + ", resultInfo=" + this.resultInfo + ")";
    }

    public /* synthetic */ XbU7b(List list, Bv3FS bv3FS, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : bv3FS);
    }

    public XbU7b(List<MY3jR> list, Bv3FS bv3FS) {
        this.subscriptionDetails = list;
        this.resultInfo = bv3FS;
    }
}
