package p248i2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: i2.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Li2/LNd998w;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "", "senderEvents", "receiverEvents", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Li2/LNd998w;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSenderEvents", "getReceiverEvents", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WhiteListConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("1")
    private final List<String> receiverEvents;

    @SerializedName("0")
    private final List<String> senderEvents;

    public WhiteListConfig(List<String> senderEvents, List<String> receiverEvents) {
        Intrinsics.checkNotNullParameter(senderEvents, "senderEvents");
        Intrinsics.checkNotNullParameter(receiverEvents, "receiverEvents");
        this.senderEvents = senderEvents;
        this.receiverEvents = receiverEvents;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WhiteListConfig copy$default(WhiteListConfig whiteListConfig, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = whiteListConfig.senderEvents;
        }
        if ((i10 & 2) != 0) {
            list2 = whiteListConfig.receiverEvents;
        }
        return whiteListConfig.copy(list, list2);
    }

    public final List<String> component1() {
        return this.senderEvents;
    }

    public final List<String> component2() {
        return this.receiverEvents;
    }

    public final WhiteListConfig copy(List<String> senderEvents, List<String> receiverEvents) {
        Intrinsics.checkNotNullParameter(senderEvents, "senderEvents");
        Intrinsics.checkNotNullParameter(receiverEvents, "receiverEvents");
        return new WhiteListConfig(senderEvents, receiverEvents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhiteListConfig)) {
            return false;
        }
        WhiteListConfig whiteListConfig = (WhiteListConfig) other;
        return Intrinsics.areEqual(this.senderEvents, whiteListConfig.senderEvents) && Intrinsics.areEqual(this.receiverEvents, whiteListConfig.receiverEvents);
    }

    public final List<String> getReceiverEvents() {
        return this.receiverEvents;
    }

    public final List<String> getSenderEvents() {
        return this.senderEvents;
    }

    public int hashCode() {
        return (this.senderEvents.hashCode() * 31) + this.receiverEvents.hashCode();
    }

    public String toString() {
        return "WhiteListConfig(senderEvents=" + this.senderEvents + ", receiverEvents=" + this.receiverEvents + ")";
    }
}
