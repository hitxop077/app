package p452on;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: on.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014JP\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000eR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010&R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0014R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b)\u0010\u0014¨\u0006*"}, d2 = {"Lon/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "msgFrom", "", "msgTimestamp", "msgBody", "flow", "", SFMiYa.SUBSCRIPTION_ID, "slot", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;II)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "component4", "component5", "()I", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;II)Lon/LNd998w;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMsgFrom", "Ljava/lang/Long;", "getMsgTimestamp", "getMsgBody", "getFlow", "setFlow", "(Ljava/lang/String;)V", "I", "getSubscriptionId", "getSlot", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmsReceiverPayload extends IJRPaytmDataModel {

    @SerializedName("flow")
    private String flow;

    @SerializedName("msgBody")
    private final String msgBody;

    @SerializedName("msgFrom")
    private final String msgFrom;

    @SerializedName("msgTimestamp")
    private final Long msgTimestamp;

    @SerializedName("slot")
    private final int slot;

    @SerializedName(SFMiYa.SUBSCRIPTION_ID)
    private final int subscriptionId;

    public /* synthetic */ SmsReceiverPayload(String str, Long l10, String str2, String str3, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, l10, str2, (i12 & 8) != 0 ? "" : str3, (i12 & 16) != 0 ? -1 : i10, (i12 & 32) != 0 ? -1 : i11);
    }

    public static /* synthetic */ SmsReceiverPayload copy$default(SmsReceiverPayload smsReceiverPayload, String str, Long l10, String str2, String str3, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = smsReceiverPayload.msgFrom;
        }
        if ((i12 & 2) != 0) {
            l10 = smsReceiverPayload.msgTimestamp;
        }
        if ((i12 & 4) != 0) {
            str2 = smsReceiverPayload.msgBody;
        }
        if ((i12 & 8) != 0) {
            str3 = smsReceiverPayload.flow;
        }
        if ((i12 & 16) != 0) {
            i10 = smsReceiverPayload.subscriptionId;
        }
        if ((i12 & 32) != 0) {
            i11 = smsReceiverPayload.slot;
        }
        int i13 = i10;
        int i14 = i11;
        return smsReceiverPayload.copy(str, l10, str2, str3, i13, i14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsgFrom() {
        return this.msgFrom;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getMsgTimestamp() {
        return this.msgTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMsgBody() {
        return this.msgBody;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFlow() {
        return this.flow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSubscriptionId() {
        return this.subscriptionId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSlot() {
        return this.slot;
    }

    public final SmsReceiverPayload copy(String msgFrom, Long msgTimestamp, String msgBody, String flow, int subscriptionId, int slot) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Intrinsics.checkNotNullParameter(flow, "flow");
        return new SmsReceiverPayload(msgFrom, msgTimestamp, msgBody, flow, subscriptionId, slot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmsReceiverPayload)) {
            return false;
        }
        SmsReceiverPayload smsReceiverPayload = (SmsReceiverPayload) other;
        return Intrinsics.areEqual(this.msgFrom, smsReceiverPayload.msgFrom) && Intrinsics.areEqual(this.msgTimestamp, smsReceiverPayload.msgTimestamp) && Intrinsics.areEqual(this.msgBody, smsReceiverPayload.msgBody) && Intrinsics.areEqual(this.flow, smsReceiverPayload.flow) && this.subscriptionId == smsReceiverPayload.subscriptionId && this.slot == smsReceiverPayload.slot;
    }

    public final String getFlow() {
        return this.flow;
    }

    public final String getMsgBody() {
        return this.msgBody;
    }

    public final String getMsgFrom() {
        return this.msgFrom;
    }

    public final Long getMsgTimestamp() {
        return this.msgTimestamp;
    }

    public final int getSlot() {
        return this.slot;
    }

    public final int getSubscriptionId() {
        return this.subscriptionId;
    }

    public int hashCode() {
        String str = this.msgFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.msgTimestamp;
        return ((((((((iHashCode + (l10 != null ? l10.hashCode() : 0)) * 31) + this.msgBody.hashCode()) * 31) + this.flow.hashCode()) * 31) + Integer.hashCode(this.subscriptionId)) * 31) + Integer.hashCode(this.slot);
    }

    public final void setFlow(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.flow = str;
    }

    public String toString() {
        return "SmsReceiverPayload(msgFrom=" + this.msgFrom + ", msgTimestamp=" + this.msgTimestamp + ", msgBody=" + this.msgBody + ", flow=" + this.flow + ", subscriptionId=" + this.subscriptionId + ", slot=" + this.slot + ")";
    }

    public SmsReceiverPayload(String str, Long l10, String msgBody, String flow, int i10, int i11) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.msgFrom = str;
        this.msgTimestamp = l10;
        this.msgBody = msgBody;
        this.flow = flow;
        this.subscriptionId = i10;
        this.slot = i11;
    }
}
