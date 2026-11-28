package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006+"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/FooterMenu;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "title", "", "image", "deeplink", "gaKey", "newUser", "exisistingUser", "androidDeeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getImage", "setImage", "getDeeplink", "setDeeplink", "getGaKey", "setGaKey", "getNewUser", "setNewUser", "getExisistingUser", "setExisistingUser", "getAndroidDeeplink", "setAndroidDeeplink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FooterMenu implements IJRDataModel {

    @SerializedName("deeplink_android")
    private String androidDeeplink;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("exisisting_user")
    private String exisistingUser;

    @SerializedName("gaKey")
    private String gaKey;

    @SerializedName("image")
    private String image;

    @SerializedName("newUser")
    private String newUser;

    @SerializedName("title")
    private String title;

    public FooterMenu(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.title = str;
        this.image = str2;
        this.deeplink = str3;
        this.gaKey = str4;
        this.newUser = str5;
        this.exisistingUser = str6;
        this.androidDeeplink = str7;
    }

    public static /* synthetic */ FooterMenu copy$default(FooterMenu footerMenu, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = footerMenu.title;
        }
        if ((i10 & 2) != 0) {
            str2 = footerMenu.image;
        }
        if ((i10 & 4) != 0) {
            str3 = footerMenu.deeplink;
        }
        if ((i10 & 8) != 0) {
            str4 = footerMenu.gaKey;
        }
        if ((i10 & 16) != 0) {
            str5 = footerMenu.newUser;
        }
        if ((i10 & 32) != 0) {
            str6 = footerMenu.exisistingUser;
        }
        if ((i10 & 64) != 0) {
            str7 = footerMenu.androidDeeplink;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return footerMenu.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGaKey() {
        return this.gaKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNewUser() {
        return this.newUser;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExisistingUser() {
        return this.exisistingUser;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAndroidDeeplink() {
        return this.androidDeeplink;
    }

    public final FooterMenu copy(String title, String image, String deeplink, String gaKey, String newUser, String exisistingUser, String androidDeeplink) {
        return new FooterMenu(title, image, deeplink, gaKey, newUser, exisistingUser, androidDeeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FooterMenu)) {
            return false;
        }
        FooterMenu footerMenu = (FooterMenu) other;
        return Intrinsics.areEqual(this.title, footerMenu.title) && Intrinsics.areEqual(this.image, footerMenu.image) && Intrinsics.areEqual(this.deeplink, footerMenu.deeplink) && Intrinsics.areEqual(this.gaKey, footerMenu.gaKey) && Intrinsics.areEqual(this.newUser, footerMenu.newUser) && Intrinsics.areEqual(this.exisistingUser, footerMenu.exisistingUser) && Intrinsics.areEqual(this.androidDeeplink, footerMenu.androidDeeplink);
    }

    public final String getAndroidDeeplink() {
        return this.androidDeeplink;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getExisistingUser() {
        return this.exisistingUser;
    }

    public final String getGaKey() {
        return this.gaKey;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getNewUser() {
        return this.newUser;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.image;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deeplink;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.gaKey;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.newUser;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.exisistingUser;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.androidDeeplink;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setAndroidDeeplink(String str) {
        this.androidDeeplink = str;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setExisistingUser(String str) {
        this.exisistingUser = str;
    }

    public final void setGaKey(String str) {
        this.gaKey = str;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setNewUser(String str) {
        this.newUser = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "FooterMenu(title=" + this.title + ", image=" + this.image + ", deeplink=" + this.deeplink + ", gaKey=" + this.gaKey + ", newUser=" + this.newUser + ", exisistingUser=" + this.exisistingUser + ", androidDeeplink=" + this.androidDeeplink + ")";
    }
}
