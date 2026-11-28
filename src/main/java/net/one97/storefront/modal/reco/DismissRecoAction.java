package net.one97.storefront.modal.reco;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006&"}, d2 = {"Lnet/one97/storefront/modal/reco/DismissRecoAction;", "Ljava/io/Serializable;", "label", "", "dismissType", "", "api", SDKConstants.ICON_URL, "url", "urltype", "textColor", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getDismissType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getApi", "getIconUrl", "getUrl", "getUrltype", "getTextColor", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/storefront/modal/reco/DismissRecoAction;", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DismissRecoAction implements Serializable {
    public static final int $stable = 0;

    @SerializedName("api")
    private final String api;

    @SerializedName("dismiss_type")
    private final Integer dismissType;

    @SerializedName("icon_url")
    private final String iconUrl;

    @SerializedName("label")
    private final String label;

    @SerializedName(Item.KEY_CTA_TEXT_COLOR)
    private final String textColor;

    @SerializedName("url")
    private final String url;

    @SerializedName("url_type")
    private final String urltype;

    public DismissRecoAction(String str, Integer num, String str2, String str3, String str4, String str5, String str6) {
        this.label = str;
        this.dismissType = num;
        this.api = str2;
        this.iconUrl = str3;
        this.url = str4;
        this.urltype = str5;
        this.textColor = str6;
    }

    public static /* synthetic */ DismissRecoAction copy$default(DismissRecoAction dismissRecoAction, String str, Integer num, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dismissRecoAction.label;
        }
        if ((i10 & 2) != 0) {
            num = dismissRecoAction.dismissType;
        }
        if ((i10 & 4) != 0) {
            str2 = dismissRecoAction.api;
        }
        if ((i10 & 8) != 0) {
            str3 = dismissRecoAction.iconUrl;
        }
        if ((i10 & 16) != 0) {
            str4 = dismissRecoAction.url;
        }
        if ((i10 & 32) != 0) {
            str5 = dismissRecoAction.urltype;
        }
        if ((i10 & 64) != 0) {
            str6 = dismissRecoAction.textColor;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return dismissRecoAction.copy(str, num, str10, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDismissType() {
        return this.dismissType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApi() {
        return this.api;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrltype() {
        return this.urltype;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public final DismissRecoAction copy(String label, Integer dismissType, String api, String iconUrl, String url, String urltype, String textColor) {
        return new DismissRecoAction(label, dismissType, api, iconUrl, url, urltype, textColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(DismissRecoAction.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type net.one97.storefront.modal.reco.DismissRecoAction");
        DismissRecoAction dismissRecoAction = (DismissRecoAction) other;
        return Intrinsics.areEqual(this.label, dismissRecoAction.label) && Intrinsics.areEqual(this.dismissType, dismissRecoAction.dismissType) && Intrinsics.areEqual(this.api, dismissRecoAction.api) && Intrinsics.areEqual(this.iconUrl, dismissRecoAction.iconUrl) && Intrinsics.areEqual(this.url, dismissRecoAction.url) && Intrinsics.areEqual(this.urltype, dismissRecoAction.urltype);
    }

    public final String getApi() {
        return this.api;
    }

    public final Integer getDismissType() {
        return this.dismissType;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrltype() {
        return this.urltype;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Integer num = this.dismissType;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        String str2 = this.api;
        int iHashCode2 = (iIntValue + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.iconUrl;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.url;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.urltype;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "DismissRecoAction(label=" + this.label + ", dismissType=" + this.dismissType + ", api=" + this.api + ", iconUrl=" + this.iconUrl + ", url=" + this.url + ", urltype=" + this.urltype + ", textColor=" + this.textColor + ")";
    }

    public /* synthetic */ DismissRecoAction(String str, Integer num, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, str2, str3, str4, str5, (i10 & 64) != 0 ? null : str6);
    }
}
