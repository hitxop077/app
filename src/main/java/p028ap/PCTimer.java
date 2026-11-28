package p028ap;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: ap.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lap/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lap/LNd998w;", "timer", "<init>", "(Lap/LNd998w;)V", "component1", "()Lap/LNd998w;", "copy", "(Lap/LNd998w;)Lap/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lap/LNd998w;", "getTimer", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PCTimer extends IJRPaytmDataModel {

    @SerializedName("timer")
    private final Timer timer;

    public PCTimer(Timer timer) {
        Intrinsics.checkNotNullParameter(timer, "timer");
        this.timer = timer;
    }

    public static /* synthetic */ PCTimer copy$default(PCTimer pCTimer, Timer timer, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            timer = pCTimer.timer;
        }
        return pCTimer.copy(timer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Timer getTimer() {
        return this.timer;
    }

    public final PCTimer copy(Timer timer) {
        Intrinsics.checkNotNullParameter(timer, "timer");
        return new PCTimer(timer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PCTimer) && Intrinsics.areEqual(this.timer, ((PCTimer) other).timer);
    }

    public final Timer getTimer() {
        return this.timer;
    }

    public int hashCode() {
        return this.timer.hashCode();
    }

    public String toString() {
        return "PCTimer(timer=" + this.timer + ")";
    }
}
