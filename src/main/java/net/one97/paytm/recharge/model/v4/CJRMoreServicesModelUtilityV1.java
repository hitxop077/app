package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006/"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRMoreServicesModelUtilityV1;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "title", "", SFMiYa.KEY_CONTACT_IMAGEURL, "subtitle", "deeplink", "gaKey", "exisistingUser", "newUser", "deeplinkAndroid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getImageUrl", "setImageUrl", "getSubtitle", "setSubtitle", "getDeeplink", "setDeeplink", "getGaKey", "setGaKey", "getExisistingUser", "setExisistingUser", "getNewUser", "setNewUser", "getDeeplinkAndroid", "setDeeplinkAndroid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRMoreServicesModelUtilityV1 implements IJRDataModel {

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("deeplink_android")
    private String deeplinkAndroid;

    @SerializedName("exisisting_user")
    private String exisistingUser;

    @SerializedName("gaKey")
    private String gaKey;

    @SerializedName("image")
    private String imageUrl;

    @SerializedName("newUser")
    private String newUser;

    @SerializedName("subtitle")
    private String subtitle;

    @SerializedName("title")
    private String title;

    public CJRMoreServicesModelUtilityV1() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CJRMoreServicesModelUtilityV1 copy$default(CJRMoreServicesModelUtilityV1 cJRMoreServicesModelUtilityV1, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRMoreServicesModelUtilityV1.title;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRMoreServicesModelUtilityV1.imageUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRMoreServicesModelUtilityV1.subtitle;
        }
        if ((i10 & 8) != 0) {
            str4 = cJRMoreServicesModelUtilityV1.deeplink;
        }
        if ((i10 & 16) != 0) {
            str5 = cJRMoreServicesModelUtilityV1.gaKey;
        }
        if ((i10 & 32) != 0) {
            str6 = cJRMoreServicesModelUtilityV1.exisistingUser;
        }
        if ((i10 & 64) != 0) {
            str7 = cJRMoreServicesModelUtilityV1.newUser;
        }
        if ((i10 & 128) != 0) {
            str8 = cJRMoreServicesModelUtilityV1.deeplinkAndroid;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return cJRMoreServicesModelUtilityV1.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGaKey() {
        return this.gaKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExisistingUser() {
        return this.exisistingUser;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNewUser() {
        return this.newUser;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeeplinkAndroid() {
        return this.deeplinkAndroid;
    }

    public final CJRMoreServicesModelUtilityV1 copy(String title, String imageUrl, String subtitle, String deeplink, String gaKey, String exisistingUser, String newUser, String deeplinkAndroid) {
        return new CJRMoreServicesModelUtilityV1(title, imageUrl, subtitle, deeplink, gaKey, exisistingUser, newUser, deeplinkAndroid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRMoreServicesModelUtilityV1)) {
            return false;
        }
        CJRMoreServicesModelUtilityV1 cJRMoreServicesModelUtilityV1 = (CJRMoreServicesModelUtilityV1) other;
        return Intrinsics.areEqual(this.title, cJRMoreServicesModelUtilityV1.title) && Intrinsics.areEqual(this.imageUrl, cJRMoreServicesModelUtilityV1.imageUrl) && Intrinsics.areEqual(this.subtitle, cJRMoreServicesModelUtilityV1.subtitle) && Intrinsics.areEqual(this.deeplink, cJRMoreServicesModelUtilityV1.deeplink) && Intrinsics.areEqual(this.gaKey, cJRMoreServicesModelUtilityV1.gaKey) && Intrinsics.areEqual(this.exisistingUser, cJRMoreServicesModelUtilityV1.exisistingUser) && Intrinsics.areEqual(this.newUser, cJRMoreServicesModelUtilityV1.newUser) && Intrinsics.areEqual(this.deeplinkAndroid, cJRMoreServicesModelUtilityV1.deeplinkAndroid);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDeeplinkAndroid() {
        return this.deeplinkAndroid;
    }

    public final String getExisistingUser() {
        return this.exisistingUser;
    }

    public final String getGaKey() {
        return this.gaKey;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getNewUser() {
        return this.newUser;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deeplink;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gaKey;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.exisistingUser;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.newUser;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deeplinkAndroid;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setDeeplinkAndroid(String str) {
        this.deeplinkAndroid = str;
    }

    public final void setExisistingUser(String str) {
        this.exisistingUser = str;
    }

    public final void setGaKey(String str) {
        this.gaKey = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setNewUser(String str) {
        this.newUser = str;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "CJRMoreServicesModelUtilityV1(title=" + this.title + ", imageUrl=" + this.imageUrl + ", subtitle=" + this.subtitle + ", deeplink=" + this.deeplink + ", gaKey=" + this.gaKey + ", exisistingUser=" + this.exisistingUser + ", newUser=" + this.newUser + ", deeplinkAndroid=" + this.deeplinkAndroid + ")";
    }

    public CJRMoreServicesModelUtilityV1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.title = str;
        this.imageUrl = str2;
        this.subtitle = str3;
        this.deeplink = str4;
        this.gaKey = str5;
        this.exisistingUser = str6;
        this.newUser = str7;
        this.deeplinkAndroid = str8;
    }

    public /* synthetic */ CJRMoreServicesModelUtilityV1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8);
    }
}
