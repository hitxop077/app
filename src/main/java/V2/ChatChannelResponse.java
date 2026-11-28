package V2;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: V2.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"LV2/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "status", "LV2/RFQ3AA8;", "data", "<init>", "(Ljava/lang/String;LV2/RFQ3AA8;)V", "component1", "()Ljava/lang/String;", "component2", "()LV2/RFQ3AA8;", "copy", "(Ljava/lang/String;LV2/RFQ3AA8;)LV2/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "LV2/RFQ3AA8;", "getData", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatChannelResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("data")
    private final ChannelData data;

    @SerializedName("status")
    private final String status;

    public ChatChannelResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ChatChannelResponse copy$default(ChatChannelResponse chatChannelResponse, String str, ChannelData channelData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatChannelResponse.status;
        }
        if ((i10 & 2) != 0) {
            channelData = chatChannelResponse.data;
        }
        return chatChannelResponse.copy(str, channelData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChannelData getData() {
        return this.data;
    }

    public final ChatChannelResponse copy(String status, ChannelData data) {
        return new ChatChannelResponse(status, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatChannelResponse)) {
            return false;
        }
        ChatChannelResponse chatChannelResponse = (ChatChannelResponse) other;
        return Intrinsics.areEqual(this.status, chatChannelResponse.status) && Intrinsics.areEqual(this.data, chatChannelResponse.data);
    }

    public final ChannelData getData() {
        return this.data;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ChannelData channelData = this.data;
        return iHashCode + (channelData != null ? channelData.hashCode() : 0);
    }

    public String toString() {
        return "ChatChannelResponse(status=" + this.status + ", data=" + this.data + ")";
    }

    public /* synthetic */ ChatChannelResponse(String str, ChannelData channelData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : channelData);
    }

    public ChatChannelResponse(String str, ChannelData channelData) {
        this.status = str;
        this.data = channelData;
    }
}
