package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class H8UuVVi extends IJRPaytmDataModel {

    @AAnYcst(SDKConstants.GA_KEY_RESULT_INFO)
    private final RkdvoZ resultInfo;

    @AAnYcst("state")
    private final String state;

    public H8UuVVi() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ H8UuVVi copy$default(H8UuVVi h8UuVVi, String str, RkdvoZ rkdvoZ, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = h8UuVVi.state;
        }
        if ((i10 & 2) != 0) {
            rkdvoZ = h8UuVVi.resultInfo;
        }
        return h8UuVVi.copy(str, rkdvoZ);
    }

    public final String component1() {
        return this.state;
    }

    public final RkdvoZ component2() {
        return this.resultInfo;
    }

    public final H8UuVVi copy(String str, RkdvoZ rkdvoZ) {
        return new H8UuVVi(str, rkdvoZ);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H8UuVVi)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        return Intrinsics.areEqual(this.state, h8UuVVi.state) && Intrinsics.areEqual(this.resultInfo, h8UuVVi.resultInfo);
    }

    public final RkdvoZ getResultInfo() {
        return this.resultInfo;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.state;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        RkdvoZ rkdvoZ = this.resultInfo;
        return iHashCode + (rkdvoZ != null ? rkdvoZ.hashCode() : 0);
    }

    public String toString() {
        return "EditSubscriptionResponseBody(state=" + this.state + ", resultInfo=" + this.resultInfo + ")";
    }

    public /* synthetic */ H8UuVVi(String str, RkdvoZ rkdvoZ, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : rkdvoZ);
    }

    public H8UuVVi(String str, RkdvoZ rkdvoZ) {
        this.state = str;
        this.resultInfo = rkdvoZ;
    }
}
