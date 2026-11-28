package p557s7;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: s7.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÇ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003H×\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H×\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H×\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Ls7/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "", "endPoints", "Ls7/W7Cnq5;", "timeouts", "<init>", "(Ljava/util/List;Ls7/W7Cnq5;)V", "component1", "()Ljava/util/List;", "component2", "()Ls7/W7Cnq5;", "copy", "(Ljava/util/List;Ls7/W7Cnq5;)Ls7/AAnYcst;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEndPoints", "Ls7/W7Cnq5;", "getTimeouts", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EndPointTimeoutsItem extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("urls")
    private final List<String> endPoints;

    @SerializedName("config")
    private final Timeouts timeouts;

    public EndPointTimeoutsItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EndPointTimeoutsItem copy$default(EndPointTimeoutsItem endPointTimeoutsItem, List list, Timeouts timeouts, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = endPointTimeoutsItem.endPoints;
        }
        if ((i10 & 2) != 0) {
            timeouts = endPointTimeoutsItem.timeouts;
        }
        return endPointTimeoutsItem.copy(list, timeouts);
    }

    public final List<String> component1() {
        return this.endPoints;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Timeouts getTimeouts() {
        return this.timeouts;
    }

    public final EndPointTimeoutsItem copy(List<String> endPoints, Timeouts timeouts) {
        return new EndPointTimeoutsItem(endPoints, timeouts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndPointTimeoutsItem)) {
            return false;
        }
        EndPointTimeoutsItem endPointTimeoutsItem = (EndPointTimeoutsItem) other;
        return Intrinsics.areEqual(this.endPoints, endPointTimeoutsItem.endPoints) && Intrinsics.areEqual(this.timeouts, endPointTimeoutsItem.timeouts);
    }

    public final List<String> getEndPoints() {
        return this.endPoints;
    }

    public final Timeouts getTimeouts() {
        return this.timeouts;
    }

    public int hashCode() {
        List<String> list = this.endPoints;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Timeouts timeouts = this.timeouts;
        return iHashCode + (timeouts != null ? timeouts.hashCode() : 0);
    }

    public String toString() {
        return "EndPointTimeoutsItem(endPoints=" + this.endPoints + ", timeouts=" + this.timeouts + ")";
    }

    public /* synthetic */ EndPointTimeoutsItem(List list, Timeouts timeouts, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : timeouts);
    }

    public EndPointTimeoutsItem(List<String> list, Timeouts timeouts) {
        this.endPoints = list;
        this.timeouts = timeouts;
    }
}
