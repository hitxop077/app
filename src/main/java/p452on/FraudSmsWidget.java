package p452on;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: on.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b$\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b%\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\u0010R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b'\u0010\u000e¨\u0006("}, d2 = {"Lon/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "uniqueId", "", "title", SFMiYa.UTILITY_KEY_DESCRIPTION, "ctaText", "ctaDeeplinkUrl", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "expiryInMinutes", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lon/RFQ3AA8;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getUniqueId", "Ljava/lang/String;", "getTitle", "getDescription", "getCtaText", "getCtaDeeplinkUrl", "getIcon", "getExpiryInMinutes", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FraudSmsWidget extends IJRPaytmDataModel {

    @SerializedName("ctaDeeplinkUrl")
    private final String ctaDeeplinkUrl;

    @SerializedName("ctaText")
    private final String ctaText;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    private final String description;

    @SerializedName("expiryInMinutes")
    private final int expiryInMinutes;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private final String icon;

    @SerializedName("title")
    private final String title;

    @SerializedName("uniqueId")
    private final int uniqueId;

    public /* synthetic */ FraudSmsWidget(int i10, String str, String str2, String str3, String str4, String str5, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 64352879 : i10, str, str2, str3, str4, (i12 & 32) != 0 ? "https://webappsstatic.paytm.com/oclassets/sms/phishing/icons/sms_fraud.webp" : str5, i11);
    }

    public static /* synthetic */ FraudSmsWidget copy$default(FraudSmsWidget fraudSmsWidget, int i10, String str, String str2, String str3, String str4, String str5, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = fraudSmsWidget.uniqueId;
        }
        if ((i12 & 2) != 0) {
            str = fraudSmsWidget.title;
        }
        if ((i12 & 4) != 0) {
            str2 = fraudSmsWidget.description;
        }
        if ((i12 & 8) != 0) {
            str3 = fraudSmsWidget.ctaText;
        }
        if ((i12 & 16) != 0) {
            str4 = fraudSmsWidget.ctaDeeplinkUrl;
        }
        if ((i12 & 32) != 0) {
            str5 = fraudSmsWidget.icon;
        }
        if ((i12 & 64) != 0) {
            i11 = fraudSmsWidget.expiryInMinutes;
        }
        String str6 = str5;
        int i13 = i11;
        String str7 = str4;
        String str8 = str2;
        return fraudSmsWidget.copy(i10, str, str8, str3, str7, str6, i13);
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
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaDeeplinkUrl() {
        return this.ctaDeeplinkUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getExpiryInMinutes() {
        return this.expiryInMinutes;
    }

    public final FraudSmsWidget copy(int uniqueId, String title, String description, String ctaText, String ctaDeeplinkUrl, String icon, int expiryInMinutes) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(ctaDeeplinkUrl, "ctaDeeplinkUrl");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new FraudSmsWidget(uniqueId, title, description, ctaText, ctaDeeplinkUrl, icon, expiryInMinutes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FraudSmsWidget)) {
            return false;
        }
        FraudSmsWidget fraudSmsWidget = (FraudSmsWidget) other;
        return this.uniqueId == fraudSmsWidget.uniqueId && Intrinsics.areEqual(this.title, fraudSmsWidget.title) && Intrinsics.areEqual(this.description, fraudSmsWidget.description) && Intrinsics.areEqual(this.ctaText, fraudSmsWidget.ctaText) && Intrinsics.areEqual(this.ctaDeeplinkUrl, fraudSmsWidget.ctaDeeplinkUrl) && Intrinsics.areEqual(this.icon, fraudSmsWidget.icon) && this.expiryInMinutes == fraudSmsWidget.expiryInMinutes;
    }

    public final String getCtaDeeplinkUrl() {
        return this.ctaDeeplinkUrl;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getExpiryInMinutes() {
        return this.expiryInMinutes;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.uniqueId) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.ctaText.hashCode()) * 31) + this.ctaDeeplinkUrl.hashCode()) * 31) + this.icon.hashCode()) * 31) + Integer.hashCode(this.expiryInMinutes);
    }

    public String toString() {
        return "FraudSmsWidget(uniqueId=" + this.uniqueId + ", title=" + this.title + ", description=" + this.description + ", ctaText=" + this.ctaText + ", ctaDeeplinkUrl=" + this.ctaDeeplinkUrl + ", icon=" + this.icon + ", expiryInMinutes=" + this.expiryInMinutes + ")";
    }

    public FraudSmsWidget(int i10, String title, String description, String ctaText, String ctaDeeplinkUrl, String icon, int i11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(ctaDeeplinkUrl, "ctaDeeplinkUrl");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.uniqueId = i10;
        this.title = title;
        this.description = description;
        this.ctaText = ctaText;
        this.ctaDeeplinkUrl = ctaDeeplinkUrl;
        this.icon = icon;
        this.expiryInMinutes = i11;
    }
}
