package com.paytmbank.ppssdk.model;

import M8.IN53Wicu;
import M8.KOcix7AQ;
import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001(B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b%\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b&\u0010\u0013¨\u0006)"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSUserModel;", "Landroid/os/Parcelable;", "", "name", HicDZW.KEY_PHONE, "profile", "profileBgColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytmbank/ppssdk/model/BankPPSUserModel;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getPhone", "setPhone", "(Ljava/lang/String;)V", "getProfile", "getProfileBgColor", "Companion", "com/paytmbank/ppssdk/k3", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankPPSUserModel implements Parcelable {
    public static final int $stable = 8;
    private final String name;
    private String phone;
    private final String profile;
    private final String profileBgColor;
    public static final IN53Wicu Companion = new IN53Wicu();
    public static final Parcelable.Creator<BankPPSUserModel> CREATOR = new KOcix7AQ();

    public BankPPSUserModel(String str, String phone, String str2, String str3) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.name = str;
        this.phone = phone;
        this.profile = str2;
        this.profileBgColor = str3;
        if (phone.length() >= 10) {
            String str4 = this.phone;
            String strSubstring = str4.substring(str4.length() - 10, this.phone.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.phone = strSubstring;
        }
    }

    public static /* synthetic */ BankPPSUserModel copy$default(BankPPSUserModel bankPPSUserModel, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankPPSUserModel.name;
        }
        if ((i10 & 2) != 0) {
            str2 = bankPPSUserModel.phone;
        }
        if ((i10 & 4) != 0) {
            str3 = bankPPSUserModel.profile;
        }
        if ((i10 & 8) != 0) {
            str4 = bankPPSUserModel.profileBgColor;
        }
        return bankPPSUserModel.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProfileBgColor() {
        return this.profileBgColor;
    }

    public final BankPPSUserModel copy(String name, String phone, String profile, String profileBgColor) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        return new BankPPSUserModel(name, phone, profile, profileBgColor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankPPSUserModel)) {
            return false;
        }
        BankPPSUserModel bankPPSUserModel = (BankPPSUserModel) other;
        return Intrinsics.areEqual(this.name, bankPPSUserModel.name) && Intrinsics.areEqual(this.phone, bankPPSUserModel.phone) && Intrinsics.areEqual(this.profile, bankPPSUserModel.profile) && Intrinsics.areEqual(this.profileBgColor, bankPPSUserModel.profileBgColor);
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getProfile() {
        return this.profile;
    }

    public final String getProfileBgColor() {
        return this.profileBgColor;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (this.phone.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.profile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.profileBgColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setPhone(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phone = str;
    }

    public String toString() {
        return "BankPPSUserModel(name=" + this.name + ", phone=" + this.phone + ", profile=" + this.profile + ", profileBgColor=" + this.profileBgColor + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeString(this.phone);
        dest.writeString(this.profile);
        dest.writeString(this.profileBgColor);
    }
}
