package Hf;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hf.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\u000b¨\u0006\""}, d2 = {"LHf/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "sendPreApprovedEvent", "sendCheckStatusEvent", "sendCommonPayEvent", "sendAppPayEvent", "sendCollectAuthEvent", "<init>", "(ZZZZZ)V", "component1", "()Z", "component2", "component3", "component4", "component5", "copy", "(ZZZZZ)LHf/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getSendPreApprovedEvent", "getSendCheckStatusEvent", "getSendCommonPayEvent", "getSendAppPayEvent", "getSendCollectAuthEvent", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfflineDebitApiGtmResponse implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("sendAppPayEvent")
    private final boolean sendAppPayEvent;

    @SerializedName("sendCheckStatusEvent")
    private final boolean sendCheckStatusEvent;

    @SerializedName("sendCollectAuthEvent")
    private final boolean sendCollectAuthEvent;

    @SerializedName("sendCommonPayEvent")
    private final boolean sendCommonPayEvent;

    @SerializedName("sendPreApprovedEvent")
    private final boolean sendPreApprovedEvent;

    public OfflineDebitApiGtmResponse() {
        this(false, false, false, false, false, 31, null);
    }

    public static /* synthetic */ OfflineDebitApiGtmResponse copy$default(OfflineDebitApiGtmResponse offlineDebitApiGtmResponse, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = offlineDebitApiGtmResponse.sendPreApprovedEvent;
        }
        if ((i10 & 2) != 0) {
            z11 = offlineDebitApiGtmResponse.sendCheckStatusEvent;
        }
        if ((i10 & 4) != 0) {
            z12 = offlineDebitApiGtmResponse.sendCommonPayEvent;
        }
        if ((i10 & 8) != 0) {
            z13 = offlineDebitApiGtmResponse.sendAppPayEvent;
        }
        if ((i10 & 16) != 0) {
            z14 = offlineDebitApiGtmResponse.sendCollectAuthEvent;
        }
        boolean z15 = z14;
        boolean z16 = z12;
        return offlineDebitApiGtmResponse.copy(z10, z11, z16, z13, z15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSendPreApprovedEvent() {
        return this.sendPreApprovedEvent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSendCheckStatusEvent() {
        return this.sendCheckStatusEvent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSendCommonPayEvent() {
        return this.sendCommonPayEvent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSendAppPayEvent() {
        return this.sendAppPayEvent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSendCollectAuthEvent() {
        return this.sendCollectAuthEvent;
    }

    public final OfflineDebitApiGtmResponse copy(boolean sendPreApprovedEvent, boolean sendCheckStatusEvent, boolean sendCommonPayEvent, boolean sendAppPayEvent, boolean sendCollectAuthEvent) {
        return new OfflineDebitApiGtmResponse(sendPreApprovedEvent, sendCheckStatusEvent, sendCommonPayEvent, sendAppPayEvent, sendCollectAuthEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineDebitApiGtmResponse)) {
            return false;
        }
        OfflineDebitApiGtmResponse offlineDebitApiGtmResponse = (OfflineDebitApiGtmResponse) other;
        return this.sendPreApprovedEvent == offlineDebitApiGtmResponse.sendPreApprovedEvent && this.sendCheckStatusEvent == offlineDebitApiGtmResponse.sendCheckStatusEvent && this.sendCommonPayEvent == offlineDebitApiGtmResponse.sendCommonPayEvent && this.sendAppPayEvent == offlineDebitApiGtmResponse.sendAppPayEvent && this.sendCollectAuthEvent == offlineDebitApiGtmResponse.sendCollectAuthEvent;
    }

    public final boolean getSendAppPayEvent() {
        return this.sendAppPayEvent;
    }

    public final boolean getSendCheckStatusEvent() {
        return this.sendCheckStatusEvent;
    }

    public final boolean getSendCollectAuthEvent() {
        return this.sendCollectAuthEvent;
    }

    public final boolean getSendCommonPayEvent() {
        return this.sendCommonPayEvent;
    }

    public final boolean getSendPreApprovedEvent() {
        return this.sendPreApprovedEvent;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.sendPreApprovedEvent) * 31) + Boolean.hashCode(this.sendCheckStatusEvent)) * 31) + Boolean.hashCode(this.sendCommonPayEvent)) * 31) + Boolean.hashCode(this.sendAppPayEvent)) * 31) + Boolean.hashCode(this.sendCollectAuthEvent);
    }

    public String toString() {
        return "OfflineDebitApiGtmResponse(sendPreApprovedEvent=" + this.sendPreApprovedEvent + ", sendCheckStatusEvent=" + this.sendCheckStatusEvent + ", sendCommonPayEvent=" + this.sendCommonPayEvent + ", sendAppPayEvent=" + this.sendAppPayEvent + ", sendCollectAuthEvent=" + this.sendCollectAuthEvent + ")";
    }

    public OfflineDebitApiGtmResponse(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.sendPreApprovedEvent = z10;
        this.sendCheckStatusEvent = z11;
        this.sendCommonPayEvent = z12;
        this.sendAppPayEvent = z13;
        this.sendCollectAuthEvent = z14;
    }

    public /* synthetic */ OfflineDebitApiGtmResponse(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14);
    }
}
