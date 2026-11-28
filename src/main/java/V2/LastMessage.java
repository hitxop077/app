package V2;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: V2.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J|\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0018R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b1\u0010\u0015R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b2\u0010\u0015¨\u00063"}, d2 = {"LV2/GU39Hcg;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "messageId", "customType", "", "msgTimeStamp", "message", "LV2/SFMiYa;", "sender", "", "", "data", PayUtility.CREATED_AT, "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;LV2/SFMiYa;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Long;", "component4", "component5", "()LV2/SFMiYa;", "component6", "()Ljava/util/Map;", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;LV2/SFMiYa;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;)LV2/GU39Hcg;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessageId", "getCustomType", "Ljava/lang/Long;", "getMsgTimeStamp", "getMessage", "LV2/SFMiYa;", "getSender", "Ljava/util/Map;", "getData", "getCreatedAt", "getUpdatedAt", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LastMessage extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(PayUtility.CREATED_AT)
    private final Long createdAt;

    @SerializedName("customType")
    private final String customType;

    @SerializedName("data")
    private final Map<String, Object> data;

    @SerializedName("message")
    private final String message;

    @SerializedName("messageId")
    private final String messageId;

    @SerializedName("messageTimeStamp")
    private final Long msgTimeStamp;

    @SerializedName("sender")
    private final Sender sender;

    @SerializedName("updatedAt")
    private final Long updatedAt;

    public LastMessage(String str, String str2, Long l10, String str3, Sender sFMiYa, Map<String, ? extends Object> map, Long l11, Long l12) {
        this.messageId = str;
        this.customType = str2;
        this.msgTimeStamp = l10;
        this.message = str3;
        this.sender = sFMiYa;
        this.data = map;
        this.createdAt = l11;
        this.updatedAt = l12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LastMessage copy$default(LastMessage lastMessage, String str, String str2, Long l10, String str3, Sender sFMiYa, Map map, Long l11, Long l12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lastMessage.messageId;
        }
        if ((i10 & 2) != 0) {
            str2 = lastMessage.customType;
        }
        if ((i10 & 4) != 0) {
            l10 = lastMessage.msgTimeStamp;
        }
        if ((i10 & 8) != 0) {
            str3 = lastMessage.message;
        }
        if ((i10 & 16) != 0) {
            sFMiYa = lastMessage.sender;
        }
        if ((i10 & 32) != 0) {
            map = lastMessage.data;
        }
        if ((i10 & 64) != 0) {
            l11 = lastMessage.createdAt;
        }
        if ((i10 & 128) != 0) {
            l12 = lastMessage.updatedAt;
        }
        Long l13 = l11;
        Long l14 = l12;
        Sender sFMiYa2 = sFMiYa;
        Map map2 = map;
        return lastMessage.copy(str, str2, l10, str3, sFMiYa2, map2, l13, l14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomType() {
        return this.customType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getMsgTimeStamp() {
        return this.msgTimeStamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Sender getSender() {
        return this.sender;
    }

    public final Map<String, Object> component6() {
        return this.data;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final LastMessage copy(String messageId, String customType, Long msgTimeStamp, String message, Sender sender, Map<String, ? extends Object> data, Long createdAt, Long updatedAt) {
        return new LastMessage(messageId, customType, msgTimeStamp, message, sender, data, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastMessage)) {
            return false;
        }
        LastMessage lastMessage = (LastMessage) other;
        return Intrinsics.areEqual(this.messageId, lastMessage.messageId) && Intrinsics.areEqual(this.customType, lastMessage.customType) && Intrinsics.areEqual(this.msgTimeStamp, lastMessage.msgTimeStamp) && Intrinsics.areEqual(this.message, lastMessage.message) && Intrinsics.areEqual(this.sender, lastMessage.sender) && Intrinsics.areEqual(this.data, lastMessage.data) && Intrinsics.areEqual(this.createdAt, lastMessage.createdAt) && Intrinsics.areEqual(this.updatedAt, lastMessage.updatedAt);
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final String getCustomType() {
        return this.customType;
    }

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final Long getMsgTimeStamp() {
        return this.msgTimeStamp;
    }

    public final Sender getSender() {
        return this.sender;
    }

    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        String str = this.messageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.customType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.msgTimeStamp;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.message;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Sender sFMiYa = this.sender;
        int iHashCode5 = (iHashCode4 + (sFMiYa == null ? 0 : sFMiYa.hashCode())) * 31;
        Map<String, Object> map = this.data;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        Long l11 = this.createdAt;
        int iHashCode7 = (iHashCode6 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.updatedAt;
        return iHashCode7 + (l12 != null ? l12.hashCode() : 0);
    }

    public String toString() {
        return "LastMessage(messageId=" + this.messageId + ", customType=" + this.customType + ", msgTimeStamp=" + this.msgTimeStamp + ", message=" + this.message + ", sender=" + this.sender + ", data=" + this.data + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }
}
