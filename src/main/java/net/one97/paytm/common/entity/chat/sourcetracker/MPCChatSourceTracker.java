package net.one97.paytm.common.entity.chat.sourcetracker;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003JK\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006!"}, d2 = {"Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "name", "", "verticalID", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "anLabels", "", "extraInfo", "<init>", "(Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/util/Map;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "getVerticalID", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "getAnLabels", "()Ljava/util/Map;", "getExtraInfo", "getPulseFlow", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCPulseFlow;", "defaultCategory", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MPCChatSourceTracker implements IJRDataModel {
    private final Map<String, String> anLabels;
    private final Map<String, String> extraInfo;
    private final String name;
    private final CJRCommonNetworkCall.VerticalId verticalID;

    public MPCChatSourceTracker(String str, CJRCommonNetworkCall.VerticalId verticalID, Map<String, String> anLabels, Map<String, String> extraInfo) {
        Intrinsics.checkNotNullParameter(verticalID, "verticalID");
        Intrinsics.checkNotNullParameter(anLabels, "anLabels");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.name = str;
        this.verticalID = verticalID;
        this.anLabels = anLabels;
        this.extraInfo = extraInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MPCChatSourceTracker copy$default(MPCChatSourceTracker mPCChatSourceTracker, String str, CJRCommonNetworkCall.VerticalId verticalId, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mPCChatSourceTracker.name;
        }
        if ((i10 & 2) != 0) {
            verticalId = mPCChatSourceTracker.verticalID;
        }
        if ((i10 & 4) != 0) {
            map = mPCChatSourceTracker.anLabels;
        }
        if ((i10 & 8) != 0) {
            map2 = mPCChatSourceTracker.extraInfo;
        }
        return mPCChatSourceTracker.copy(str, verticalId, map, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CJRCommonNetworkCall.VerticalId getVerticalID() {
        return this.verticalID;
    }

    public final Map<String, String> component3() {
        return this.anLabels;
    }

    public final Map<String, String> component4() {
        return this.extraInfo;
    }

    public final MPCChatSourceTracker copy(String name, CJRCommonNetworkCall.VerticalId verticalID, Map<String, String> anLabels, Map<String, String> extraInfo) {
        Intrinsics.checkNotNullParameter(verticalID, "verticalID");
        Intrinsics.checkNotNullParameter(anLabels, "anLabels");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        return new MPCChatSourceTracker(name, verticalID, anLabels, extraInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPCChatSourceTracker)) {
            return false;
        }
        MPCChatSourceTracker mPCChatSourceTracker = (MPCChatSourceTracker) other;
        return Intrinsics.areEqual(this.name, mPCChatSourceTracker.name) && this.verticalID == mPCChatSourceTracker.verticalID && Intrinsics.areEqual(this.anLabels, mPCChatSourceTracker.anLabels) && Intrinsics.areEqual(this.extraInfo, mPCChatSourceTracker.extraInfo);
    }

    public final Map<String, String> getAnLabels() {
        return this.anLabels;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final String getName() {
        return this.name;
    }

    public final MPCPulseFlow getPulseFlow(String defaultCategory) {
        Intrinsics.checkNotNullParameter(defaultCategory, "defaultCategory");
        String str = this.anLabels.get("event_category");
        return new MPCPulseFlow(str == null ? defaultCategory : str, this.anLabels.get("event_label"), this.anLabels.get("event_label2"), this.anLabels.get("event_label3"), this.anLabels.get("event_label4"), this.anLabels.get("event_label5"), this.anLabels.get("event_label6"), this.anLabels.get("event_label7"), this.anLabels.get("event_label8"));
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalID() {
        return this.verticalID;
    }

    public int hashCode() {
        String str = this.name;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.verticalID.hashCode()) * 31) + this.anLabels.hashCode()) * 31) + this.extraInfo.hashCode();
    }

    public String toString() {
        return "MPCChatSourceTracker(name=" + this.name + ", verticalID=" + this.verticalID + ", anLabels=" + this.anLabels + ", extraInfo=" + this.extraInfo + ")";
    }

    public /* synthetic */ MPCChatSourceTracker(String str, CJRCommonNetworkCall.VerticalId verticalId, Map map, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, verticalId, (i10 & 4) != 0 ? MapsKt.emptyMap() : map, (i10 & 8) != 0 ? MapsKt.emptyMap() : map2);
    }
}
