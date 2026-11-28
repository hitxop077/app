package net.one97.paytm.common.entity.upgradeKyc;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010$J\u0086\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\"\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b\f\u0010$\"\u0004\b%\u0010&¨\u0006:"}, d2 = {"Lnet/one97/paytm/common/entity/upgradeKyc/CorrespondenceAddress;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "city", "", "addressOne", "addressTwo", "addressThree", AdRevenueScheme.COUNTRY, "action", "addressType", "state", "postalCode", "isSameAsPermanent", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "getAddressOne", "setAddressOne", "getAddressTwo", "setAddressTwo", "getAddressThree", "setAddressThree", "getCountry", "setCountry", "getAction", "setAction", "getAddressType", "setAddressType", "getState", "setState", "getPostalCode", "setPostalCode", "()Ljava/lang/Boolean;", "setSameAsPermanent", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/common/entity/upgradeKyc/CorrespondenceAddress;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CorrespondenceAddress implements IJRDataModel {

    @SerializedName("action")
    private String action;

    @SerializedName("street_1")
    private String addressOne;

    @SerializedName("locality")
    private String addressThree;

    @SerializedName("street_2")
    private String addressTwo;

    @SerializedName("addressType")
    private String addressType;

    @SerializedName("city")
    private String city;

    @SerializedName(AdRevenueScheme.COUNTRY)
    private String country;

    @SerializedName("sameAsPermanent")
    private Boolean isSameAsPermanent;

    @SerializedName("postal_code")
    private String postalCode;

    @SerializedName("state")
    private String state;

    public CorrespondenceAddress() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ CorrespondenceAddress copy$default(CorrespondenceAddress correspondenceAddress, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = correspondenceAddress.city;
        }
        if ((i10 & 2) != 0) {
            str2 = correspondenceAddress.addressOne;
        }
        if ((i10 & 4) != 0) {
            str3 = correspondenceAddress.addressTwo;
        }
        if ((i10 & 8) != 0) {
            str4 = correspondenceAddress.addressThree;
        }
        if ((i10 & 16) != 0) {
            str5 = correspondenceAddress.country;
        }
        if ((i10 & 32) != 0) {
            str6 = correspondenceAddress.action;
        }
        if ((i10 & 64) != 0) {
            str7 = correspondenceAddress.addressType;
        }
        if ((i10 & 128) != 0) {
            str8 = correspondenceAddress.state;
        }
        if ((i10 & 256) != 0) {
            str9 = correspondenceAddress.postalCode;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            bool = correspondenceAddress.isSameAsPermanent;
        }
        String str10 = str9;
        Boolean bool2 = bool;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        return correspondenceAddress.copy(str, str2, str3, str4, str13, str14, str11, str12, str10, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsSameAsPermanent() {
        return this.isSameAsPermanent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressOne() {
        return this.addressOne;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressTwo() {
        return this.addressTwo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddressThree() {
        return this.addressThree;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAddressType() {
        return this.addressType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    public final CorrespondenceAddress copy(String city, String addressOne, String addressTwo, String addressThree, String country, String action, String addressType, String state, String postalCode, Boolean isSameAsPermanent) {
        return new CorrespondenceAddress(city, addressOne, addressTwo, addressThree, country, action, addressType, state, postalCode, isSameAsPermanent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CorrespondenceAddress)) {
            return false;
        }
        CorrespondenceAddress correspondenceAddress = (CorrespondenceAddress) other;
        return Intrinsics.areEqual(this.city, correspondenceAddress.city) && Intrinsics.areEqual(this.addressOne, correspondenceAddress.addressOne) && Intrinsics.areEqual(this.addressTwo, correspondenceAddress.addressTwo) && Intrinsics.areEqual(this.addressThree, correspondenceAddress.addressThree) && Intrinsics.areEqual(this.country, correspondenceAddress.country) && Intrinsics.areEqual(this.action, correspondenceAddress.action) && Intrinsics.areEqual(this.addressType, correspondenceAddress.addressType) && Intrinsics.areEqual(this.state, correspondenceAddress.state) && Intrinsics.areEqual(this.postalCode, correspondenceAddress.postalCode) && Intrinsics.areEqual(this.isSameAsPermanent, correspondenceAddress.isSameAsPermanent);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getAddressOne() {
        return this.addressOne;
    }

    public final String getAddressThree() {
        return this.addressThree;
    }

    public final String getAddressTwo() {
        return this.addressTwo;
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.city;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.addressOne;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressTwo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addressThree;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.country;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.action;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.addressType;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.state;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.postalCode;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.isSameAsPermanent;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isSameAsPermanent() {
        return this.isSameAsPermanent;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setAddressOne(String str) {
        this.addressOne = str;
    }

    public final void setAddressThree(String str) {
        this.addressThree = str;
    }

    public final void setAddressTwo(String str) {
        this.addressTwo = str;
    }

    public final void setAddressType(String str) {
        this.addressType = str;
    }

    public final void setCity(String str) {
        this.city = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setPostalCode(String str) {
        this.postalCode = str;
    }

    public final void setSameAsPermanent(Boolean bool) {
        this.isSameAsPermanent = bool;
    }

    public final void setState(String str) {
        this.state = str;
    }

    public String toString() {
        return "CorrespondenceAddress(city=" + this.city + ", addressOne=" + this.addressOne + ", addressTwo=" + this.addressTwo + ", addressThree=" + this.addressThree + ", country=" + this.country + ", action=" + this.action + ", addressType=" + this.addressType + ", state=" + this.state + ", postalCode=" + this.postalCode + ", isSameAsPermanent=" + this.isSameAsPermanent + ")";
    }

    public CorrespondenceAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool) {
        this.city = str;
        this.addressOne = str2;
        this.addressTwo = str3;
        this.addressThree = str4;
        this.country = str5;
        this.action = str6;
        this.addressType = str7;
        this.state = str8;
        this.postalCode = str9;
        this.isSameAsPermanent = bool;
    }

    public /* synthetic */ CorrespondenceAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? "India" : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? "residential" : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? Boolean.FALSE : bool);
    }
}
