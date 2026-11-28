package V2;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: V2.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b$\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r¨\u0006&"}, d2 = {"LV2/HicDZW;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "channelVersion", "", "type", "channelPayStatus", "coverUrl", "name", "namingBehaviour", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)LV2/HicDZW;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getChannelVersion", "Ljava/lang/String;", "getType", "getChannelPayStatus", "getCoverUrl", "getName", "getNamingBehaviour", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Metadata extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("channelPayStatus")
    private final Integer channelPayStatus;

    @SerializedName("channelVersion")
    private final Integer channelVersion;

    @SerializedName("coverUrl")
    private final String coverUrl;

    @SerializedName("name")
    private final String name;

    @SerializedName("namingBehavior")
    private final Integer namingBehaviour;

    @SerializedName("type")
    private final String type;

    public Metadata(Integer num, String str, Integer num2, String str2, String str3, Integer num3) {
        this.channelVersion = num;
        this.type = str;
        this.channelPayStatus = num2;
        this.coverUrl = str2;
        this.name = str3;
        this.namingBehaviour = num3;
    }

    public static /* synthetic */ Metadata copy$default(Metadata metadata, Integer num, String str, Integer num2, String str2, String str3, Integer num3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = metadata.channelVersion;
        }
        if ((i10 & 2) != 0) {
            str = metadata.type;
        }
        if ((i10 & 4) != 0) {
            num2 = metadata.channelPayStatus;
        }
        if ((i10 & 8) != 0) {
            str2 = metadata.coverUrl;
        }
        if ((i10 & 16) != 0) {
            str3 = metadata.name;
        }
        if ((i10 & 32) != 0) {
            num3 = metadata.namingBehaviour;
        }
        String str4 = str3;
        Integer num4 = num3;
        return metadata.copy(num, str, num2, str2, str4, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getChannelVersion() {
        return this.channelVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getChannelPayStatus() {
        return this.channelPayStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getNamingBehaviour() {
        return this.namingBehaviour;
    }

    public final Metadata copy(Integer channelVersion, String type, Integer channelPayStatus, String coverUrl, String name, Integer namingBehaviour) {
        return new Metadata(channelVersion, type, channelPayStatus, coverUrl, name, namingBehaviour);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Metadata)) {
            return false;
        }
        Metadata metadata = (Metadata) other;
        return Intrinsics.areEqual(this.channelVersion, metadata.channelVersion) && Intrinsics.areEqual(this.type, metadata.type) && Intrinsics.areEqual(this.channelPayStatus, metadata.channelPayStatus) && Intrinsics.areEqual(this.coverUrl, metadata.coverUrl) && Intrinsics.areEqual(this.name, metadata.name) && Intrinsics.areEqual(this.namingBehaviour, metadata.namingBehaviour);
    }

    public final Integer getChannelPayStatus() {
        return this.channelPayStatus;
    }

    public final Integer getChannelVersion() {
        return this.channelVersion;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getNamingBehaviour() {
        return this.namingBehaviour;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.channelVersion;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.channelPayStatus;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.coverUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.namingBehaviour;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "Metadata(channelVersion=" + this.channelVersion + ", type=" + this.type + ", channelPayStatus=" + this.channelPayStatus + ", coverUrl=" + this.coverUrl + ", name=" + this.name + ", namingBehaviour=" + this.namingBehaviour + ")";
    }
}
