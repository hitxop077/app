package V2;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: V2.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b#\u0010$J\u008e\u0001\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b'\u0010\u001cJ\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0016R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b7\u0010\u001cR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b9\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b;\u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\b<\u0010!R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\b\u0012\u0010$¨\u0006>"}, d2 = {"LV2/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LV2/HicDZW;", "metadata", "", "", "LV2/JQAVH;", "participantProfiles", "LV2/GU39Hcg;", "lastMessage", "channelId", "customType", "", "participants", "", PayUtility.CREATED_AT, "updatedAt", "", "isVirtualChannel", "<init>", "(LV2/HicDZW;Ljava/util/Map;LV2/GU39Hcg;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "component1", "()LV2/HicDZW;", "component2", "()Ljava/util/Map;", "component3", "()LV2/GU39Hcg;", "component4", "()Ljava/lang/String;", "component5", "component6", "()Ljava/util/List;", "component7", "()Ljava/lang/Long;", "component8", "component9", "()Ljava/lang/Boolean;", "copy", "(LV2/HicDZW;Ljava/util/Map;LV2/GU39Hcg;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)LV2/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LV2/HicDZW;", "getMetadata", "Ljava/util/Map;", "getParticipantProfiles", "LV2/GU39Hcg;", "getLastMessage", "Ljava/lang/String;", "getChannelId", "getCustomType", "Ljava/util/List;", "getParticipants", "Ljava/lang/Long;", "getCreatedAt", "getUpdatedAt", "Ljava/lang/Boolean;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatChannelData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("channelId")
    private final String channelId;

    @SerializedName(PayUtility.CREATED_AT)
    private final Long createdAt;

    @SerializedName("customType")
    private final String customType;

    @SerializedName("isVirtualChannel")
    private final Boolean isVirtualChannel;

    @SerializedName("lastMessage")
    private final LastMessage lastMessage;

    @SerializedName("metadata")
    private final Metadata metadata;

    @SerializedName("participantProfiles")
    private final Map<String, ParticipantProfile> participantProfiles;

    @SerializedName("participants")
    private final List<String> participants;

    @SerializedName("updatedAt")
    private final Long updatedAt;

    public ChatChannelData(Metadata hicDZW, Map<String, ParticipantProfile> map, LastMessage lastMessage, String str, String str2, List<String> list, Long l10, Long l11, Boolean bool) {
        this.metadata = hicDZW;
        this.participantProfiles = map;
        this.lastMessage = lastMessage;
        this.channelId = str;
        this.customType = str2;
        this.participants = list;
        this.createdAt = l10;
        this.updatedAt = l11;
        this.isVirtualChannel = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatChannelData copy$default(ChatChannelData chatChannelData, Metadata hicDZW, Map map, LastMessage lastMessage, String str, String str2, List list, Long l10, Long l11, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hicDZW = chatChannelData.metadata;
        }
        if ((i10 & 2) != 0) {
            map = chatChannelData.participantProfiles;
        }
        if ((i10 & 4) != 0) {
            lastMessage = chatChannelData.lastMessage;
        }
        if ((i10 & 8) != 0) {
            str = chatChannelData.channelId;
        }
        if ((i10 & 16) != 0) {
            str2 = chatChannelData.customType;
        }
        if ((i10 & 32) != 0) {
            list = chatChannelData.participants;
        }
        if ((i10 & 64) != 0) {
            l10 = chatChannelData.createdAt;
        }
        if ((i10 & 128) != 0) {
            l11 = chatChannelData.updatedAt;
        }
        if ((i10 & 256) != 0) {
            bool = chatChannelData.isVirtualChannel;
        }
        Long l12 = l11;
        Boolean bool2 = bool;
        List list2 = list;
        Long l13 = l10;
        String str3 = str2;
        LastMessage lastMessage2 = lastMessage;
        return chatChannelData.copy(hicDZW, map, lastMessage2, str, str3, list2, l13, l12, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final Map<String, ParticipantProfile> component2() {
        return this.participantProfiles;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LastMessage getLastMessage() {
        return this.lastMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCustomType() {
        return this.customType;
    }

    public final List<String> component6() {
        return this.participants;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsVirtualChannel() {
        return this.isVirtualChannel;
    }

    public final ChatChannelData copy(Metadata metadata, Map<String, ParticipantProfile> participantProfiles, LastMessage lastMessage, String channelId, String customType, List<String> participants, Long createdAt, Long updatedAt, Boolean isVirtualChannel) {
        return new ChatChannelData(metadata, participantProfiles, lastMessage, channelId, customType, participants, createdAt, updatedAt, isVirtualChannel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatChannelData)) {
            return false;
        }
        ChatChannelData chatChannelData = (ChatChannelData) other;
        return Intrinsics.areEqual(this.metadata, chatChannelData.metadata) && Intrinsics.areEqual(this.participantProfiles, chatChannelData.participantProfiles) && Intrinsics.areEqual(this.lastMessage, chatChannelData.lastMessage) && Intrinsics.areEqual(this.channelId, chatChannelData.channelId) && Intrinsics.areEqual(this.customType, chatChannelData.customType) && Intrinsics.areEqual(this.participants, chatChannelData.participants) && Intrinsics.areEqual(this.createdAt, chatChannelData.createdAt) && Intrinsics.areEqual(this.updatedAt, chatChannelData.updatedAt) && Intrinsics.areEqual(this.isVirtualChannel, chatChannelData.isVirtualChannel);
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final String getCustomType() {
        return this.customType;
    }

    public final LastMessage getLastMessage() {
        return this.lastMessage;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final Map<String, ParticipantProfile> getParticipantProfiles() {
        return this.participantProfiles;
    }

    public final List<String> getParticipants() {
        return this.participants;
    }

    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        Metadata hicDZW = this.metadata;
        int iHashCode = (hicDZW == null ? 0 : hicDZW.hashCode()) * 31;
        Map<String, ParticipantProfile> map = this.participantProfiles;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        LastMessage lastMessage = this.lastMessage;
        int iHashCode3 = (iHashCode2 + (lastMessage == null ? 0 : lastMessage.hashCode())) * 31;
        String str = this.channelId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.participants;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Long l10 = this.createdAt;
        int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.updatedAt;
        int iHashCode8 = (iHashCode7 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Boolean bool = this.isVirtualChannel;
        return iHashCode8 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isVirtualChannel() {
        return this.isVirtualChannel;
    }

    public String toString() {
        return "ChatChannelData(metadata=" + this.metadata + ", participantProfiles=" + this.participantProfiles + ", lastMessage=" + this.lastMessage + ", channelId=" + this.channelId + ", customType=" + this.customType + ", participants=" + this.participants + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", isVirtualChannel=" + this.isVirtualChannel + ")";
    }
}
