package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a extends IJRPaytmDataModel {

    @AAnYcst(SDKConstants.GA_KEY_RESULT_INFO)
    private final O5Z56VT6 resultInfo;

    @AAnYcst("subscriptionStatus")
    private final String subscriptionStatus;

    public Gyx10a() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Gyx10a copy$default(Gyx10a gyx10a, String str, O5Z56VT6 o5z56vt6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gyx10a.subscriptionStatus;
        }
        if ((i10 & 2) != 0) {
            o5z56vt6 = gyx10a.resultInfo;
        }
        return gyx10a.copy(str, o5z56vt6);
    }

    public final String component1() {
        return this.subscriptionStatus;
    }

    public final O5Z56VT6 component2() {
        return this.resultInfo;
    }

    public final Gyx10a copy(String str, O5Z56VT6 o5z56vt6) {
        return new Gyx10a(str, o5z56vt6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gyx10a)) {
            return false;
        }
        Gyx10a gyx10a = (Gyx10a) obj;
        return Intrinsics.areEqual(this.subscriptionStatus, gyx10a.subscriptionStatus) && Intrinsics.areEqual(this.resultInfo, gyx10a.resultInfo);
    }

    public final O5Z56VT6 getResultInfo() {
        return this.resultInfo;
    }

    public final String getSubscriptionStatus() {
        return this.subscriptionStatus;
    }

    public int hashCode() {
        String str = this.subscriptionStatus;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        O5Z56VT6 o5z56vt6 = this.resultInfo;
        return iHashCode + (o5z56vt6 != null ? o5z56vt6.hashCode() : 0);
    }

    public String toString() {
        return "AuthorisedEditSubscriptionResponseBody(subscriptionStatus=" + this.subscriptionStatus + ", resultInfo=" + this.resultInfo + ")";
    }

    public /* synthetic */ Gyx10a(String str, O5Z56VT6 o5z56vt6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : o5z56vt6);
    }

    public Gyx10a(String str, O5Z56VT6 o5z56vt6) {
        this.subscriptionStatus = str;
        this.resultInfo = o5z56vt6;
    }
}
