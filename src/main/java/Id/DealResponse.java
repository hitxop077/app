package Id;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Id.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"LId/RFQ3AA8;", "Ljava/io/Serializable;", "LId/AAnYcst;", "res", "<init>", "(LId/AAnYcst;)V", "component1", "()LId/AAnYcst;", "copy", "(LId/AAnYcst;)LId/RFQ3AA8;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LId/AAnYcst;", "getRes", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DealResponse implements Serializable {
    public static final int $stable = 8;

    @SerializedName("res")
    private final DealData res;

    public DealResponse(DealData dealData) {
        this.res = dealData;
    }

    public static /* synthetic */ DealResponse copy$default(DealResponse dealResponse, DealData dealData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dealData = dealResponse.res;
        }
        return dealResponse.copy(dealData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DealData getRes() {
        return this.res;
    }

    public final DealResponse copy(DealData res) {
        return new DealResponse(res);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DealResponse) && Intrinsics.areEqual(this.res, ((DealResponse) other).res);
    }

    public final DealData getRes() {
        return this.res;
    }

    public int hashCode() {
        DealData dealData = this.res;
        if (dealData == null) {
            return 0;
        }
        return dealData.hashCode();
    }

    public String toString() {
        return "DealResponse(res=" + this.res + ")";
    }
}
