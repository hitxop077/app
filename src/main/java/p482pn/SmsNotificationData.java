package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: pn.U080F, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJD\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\u000b¨\u0006!"}, d2 = {"Lpn/U080F;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "uniqueId", "title", SFMiYa.UTILITY_KEY_DESCRIPTION, "deeplink", "largeIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpn/U080F;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUniqueId", "getTitle", "getDescription", "getDeeplink", "getLargeIcon", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmsNotificationData extends IJRPaytmDataModel {

    @SerializedName("deeplink")
    private final String deeplink;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private final String description;

    @SerializedName("largeIcon")
    private final String largeIcon;

    @SerializedName("title")
    private final String title;

    @SerializedName("uniqueId")
    private final String uniqueId;

    public /* synthetic */ SmsNotificationData(String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, str3, str4, str5);
    }

    public static /* synthetic */ SmsNotificationData copy$default(SmsNotificationData smsNotificationData, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = smsNotificationData.uniqueId;
        }
        if ((i10 & 2) != 0) {
            str2 = smsNotificationData.title;
        }
        if ((i10 & 4) != 0) {
            str3 = smsNotificationData.description;
        }
        if ((i10 & 8) != 0) {
            str4 = smsNotificationData.deeplink;
        }
        if ((i10 & 16) != 0) {
            str5 = smsNotificationData.largeIcon;
        }
        String str6 = str5;
        String str7 = str3;
        return smsNotificationData.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLargeIcon() {
        return this.largeIcon;
    }

    public final SmsNotificationData copy(String uniqueId, String title, String description, String deeplink, String largeIcon) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return new SmsNotificationData(uniqueId, title, description, deeplink, largeIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmsNotificationData)) {
            return false;
        }
        SmsNotificationData smsNotificationData = (SmsNotificationData) other;
        return Intrinsics.areEqual(this.uniqueId, smsNotificationData.uniqueId) && Intrinsics.areEqual(this.title, smsNotificationData.title) && Intrinsics.areEqual(this.description, smsNotificationData.description) && Intrinsics.areEqual(this.deeplink, smsNotificationData.deeplink) && Intrinsics.areEqual(this.largeIcon, smsNotificationData.largeIcon);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLargeIcon() {
        return this.largeIcon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.uniqueId.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.deeplink.hashCode()) * 31;
        String str = this.largeIcon;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SmsNotificationData(uniqueId=" + this.uniqueId + ", title=" + this.title + ", description=" + this.description + ", deeplink=" + this.deeplink + ", largeIcon=" + this.largeIcon + ")";
    }

    public SmsNotificationData(String uniqueId, String title, String description, String deeplink, String str) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.uniqueId = uniqueId;
        this.title = title;
        this.description = description;
        this.deeplink = deeplink;
        this.largeIcon = str;
    }
}
