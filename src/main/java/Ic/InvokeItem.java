package Ic;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Ic.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"LIc/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "deeplink", "", "id", "", "maxVer", "minVer", "<init>", "(Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Ljava/lang/Long;", "component4", "copy", "(Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;)LIc/RFQ3AA8;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeeplink", "I", "getId", "Ljava/lang/Long;", "getMaxVer", "getMinVer", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InvokeItem extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("deeplink")
    private final String deeplink;

    @SerializedName("id")
    private final int id;

    @SerializedName("maxVer")
    private final Long maxVer;

    @SerializedName("minVer")
    private final Long minVer;

    public /* synthetic */ InvokeItem(String str, int i10, Long l10, Long l11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, (i11 & 4) != 0 ? null : l10, (i11 & 8) != 0 ? null : l11);
    }

    public static /* synthetic */ InvokeItem copy$default(InvokeItem invokeItem, String str, int i10, Long l10, Long l11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = invokeItem.deeplink;
        }
        if ((i11 & 2) != 0) {
            i10 = invokeItem.id;
        }
        if ((i11 & 4) != 0) {
            l10 = invokeItem.maxVer;
        }
        if ((i11 & 8) != 0) {
            l11 = invokeItem.minVer;
        }
        return invokeItem.copy(str, i10, l10, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getMaxVer() {
        return this.maxVer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getMinVer() {
        return this.minVer;
    }

    public final InvokeItem copy(String deeplink, int id2, Long maxVer, Long minVer) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return new InvokeItem(deeplink, id2, maxVer, minVer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvokeItem)) {
            return false;
        }
        InvokeItem invokeItem = (InvokeItem) other;
        return Intrinsics.areEqual(this.deeplink, invokeItem.deeplink) && this.id == invokeItem.id && Intrinsics.areEqual(this.maxVer, invokeItem.maxVer) && Intrinsics.areEqual(this.minVer, invokeItem.minVer);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final int getId() {
        return this.id;
    }

    public final Long getMaxVer() {
        return this.maxVer;
    }

    public final Long getMinVer() {
        return this.minVer;
    }

    public int hashCode() {
        int iHashCode = ((this.deeplink.hashCode() * 31) + Integer.hashCode(this.id)) * 31;
        Long l10 = this.maxVer;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.minVer;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "InvokeItem(deeplink=" + this.deeplink + ", id=" + this.id + ", maxVer=" + this.maxVer + ", minVer=" + this.minVer + ")";
    }

    public InvokeItem(String deeplink, int i10, Long l10, Long l11) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.deeplink = deeplink;
        this.id = i10;
        this.maxVer = l10;
        this.minVer = l11;
    }
}
