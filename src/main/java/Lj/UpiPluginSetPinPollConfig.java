package Lj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Lj.VVpVRy, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"LLj/VVpVRy;", "Lnet/one97/paytm/pluginupi/common/model/MY3jR;", "LLj/LNd998w;", "pollConfig", "", "", "pollIntervalList", "<init>", "(LLj/LNd998w;Ljava/util/List;)V", "component1", "()LLj/LNd998w;", "component2", "()Ljava/util/List;", "copy", "(LLj/LNd998w;Ljava/util/List;)LLj/VVpVRy;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LLj/LNd998w;", "getPollConfig", "Ljava/util/List;", "getPollIntervalList", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginSetPinPollConfig extends net.one97.paytm.pluginupi.common.model.MY3jR {
    public static final int $stable = 8;

    @SerializedName("pollConfig")
    private final SetPinAsyncV2ResponseDetails pollConfig;

    @SerializedName("pollIntervalList")
    private final List<Integer> pollIntervalList;

    public UpiPluginSetPinPollConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiPluginSetPinPollConfig copy$default(UpiPluginSetPinPollConfig upiPluginSetPinPollConfig, SetPinAsyncV2ResponseDetails setPinAsyncV2ResponseDetails, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            setPinAsyncV2ResponseDetails = upiPluginSetPinPollConfig.pollConfig;
        }
        if ((i10 & 2) != 0) {
            list = upiPluginSetPinPollConfig.pollIntervalList;
        }
        return upiPluginSetPinPollConfig.copy(setPinAsyncV2ResponseDetails, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SetPinAsyncV2ResponseDetails getPollConfig() {
        return this.pollConfig;
    }

    public final List<Integer> component2() {
        return this.pollIntervalList;
    }

    public final UpiPluginSetPinPollConfig copy(SetPinAsyncV2ResponseDetails pollConfig, List<Integer> pollIntervalList) {
        return new UpiPluginSetPinPollConfig(pollConfig, pollIntervalList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginSetPinPollConfig)) {
            return false;
        }
        UpiPluginSetPinPollConfig upiPluginSetPinPollConfig = (UpiPluginSetPinPollConfig) other;
        return Intrinsics.areEqual(this.pollConfig, upiPluginSetPinPollConfig.pollConfig) && Intrinsics.areEqual(this.pollIntervalList, upiPluginSetPinPollConfig.pollIntervalList);
    }

    public final SetPinAsyncV2ResponseDetails getPollConfig() {
        return this.pollConfig;
    }

    public final List<Integer> getPollIntervalList() {
        return this.pollIntervalList;
    }

    public int hashCode() {
        SetPinAsyncV2ResponseDetails setPinAsyncV2ResponseDetails = this.pollConfig;
        int iHashCode = (setPinAsyncV2ResponseDetails == null ? 0 : setPinAsyncV2ResponseDetails.hashCode()) * 31;
        List<Integer> list = this.pollIntervalList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "UpiPluginSetPinPollConfig(pollConfig=" + this.pollConfig + ", pollIntervalList=" + this.pollIntervalList + ")";
    }

    public /* synthetic */ UpiPluginSetPinPollConfig(SetPinAsyncV2ResponseDetails setPinAsyncV2ResponseDetails, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : setPinAsyncV2ResponseDetails, (i10 & 2) != 0 ? null : list);
    }

    public UpiPluginSetPinPollConfig(SetPinAsyncV2ResponseDetails setPinAsyncV2ResponseDetails, List<Integer> list) {
        this.pollConfig = setPinAsyncV2ResponseDetails;
        this.pollIntervalList = list;
    }
}
