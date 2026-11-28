package p452on;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: on.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b \u0010\u000eR\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b!\u0010\u000e¨\u0006\""}, d2 = {"Lon/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "uniqueId", "", "title", SFMiYa.UTILITY_KEY_DESCRIPTION, "deeplink", "largeIcon", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lon/AAnYcst;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getUniqueId", "Ljava/lang/String;", "getTitle", "getDescription", "getDeeplink", "getLargeIcon", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FraudSmsNotification extends IJRPaytmDataModel {

    @SerializedName("deeplink")
    private final String deeplink;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private final String description;

    @SerializedName("largeIcon")
    private final String largeIcon;

    @SerializedName("title")
    private final String title;

    @SerializedName("uniqueId")
    private final int uniqueId;

    public /* synthetic */ FraudSmsNotification(int i10, String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 53738987 : i10, str, str2, str3, str4);
    }

    public static /* synthetic */ FraudSmsNotification copy$default(FraudSmsNotification fraudSmsNotification, int i10, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = fraudSmsNotification.uniqueId;
        }
        if ((i11 & 2) != 0) {
            str = fraudSmsNotification.title;
        }
        if ((i11 & 4) != 0) {
            str2 = fraudSmsNotification.description;
        }
        if ((i11 & 8) != 0) {
            str3 = fraudSmsNotification.deeplink;
        }
        if ((i11 & 16) != 0) {
            str4 = fraudSmsNotification.largeIcon;
        }
        String str5 = str4;
        String str6 = str2;
        return fraudSmsNotification.copy(i10, str, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUniqueId() {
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

    public final FraudSmsNotification copy(int uniqueId, String title, String description, String deeplink, String largeIcon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(largeIcon, "largeIcon");
        return new FraudSmsNotification(uniqueId, title, description, deeplink, largeIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FraudSmsNotification)) {
            return false;
        }
        FraudSmsNotification fraudSmsNotification = (FraudSmsNotification) other;
        return this.uniqueId == fraudSmsNotification.uniqueId && Intrinsics.areEqual(this.title, fraudSmsNotification.title) && Intrinsics.areEqual(this.description, fraudSmsNotification.description) && Intrinsics.areEqual(this.deeplink, fraudSmsNotification.deeplink) && Intrinsics.areEqual(this.largeIcon, fraudSmsNotification.largeIcon);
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

    public final int getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.uniqueId) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.deeplink.hashCode()) * 31) + this.largeIcon.hashCode();
    }

    public String toString() {
        return "FraudSmsNotification(uniqueId=" + this.uniqueId + ", title=" + this.title + ", description=" + this.description + ", deeplink=" + this.deeplink + ", largeIcon=" + this.largeIcon + ")";
    }

    public FraudSmsNotification(int i10, String title, String description, String deeplink, String largeIcon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(largeIcon, "largeIcon");
        this.uniqueId = i10;
        this.title = title;
        this.description = description;
        this.deeplink = deeplink;
        this.largeIcon = largeIcon;
    }
}
