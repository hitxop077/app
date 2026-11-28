package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.LksRT6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u008b\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0094\u0001\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\u0013J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010,R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010)\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010,R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b/\u0010\u0013\"\u0004\b0\u0010,R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b1\u0010\u0013\"\u0004\b2\u0010,R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010)\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u0010,R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010)\u001a\u0004\b5\u0010\u0013\"\u0004\b6\u0010,R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u0010,R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b9\u0010\u0013\"\u0004\b:\u0010,R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010;\u001a\u0004\b\r\u0010\u001c\"\u0004\b<\u0010=R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010)\u001a\u0004\b>\u0010\u0013\"\u0004\b?\u0010,R$\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010;\u001a\u0004\b@\u0010\u001c\"\u0004\bA\u0010=¨\u0006B"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/LksRT6;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "name", p497q7.SFMiYa.KEY_PICTURE, "phoneNumber", p497q7.SFMiYa.KEY_KYC_STATE, "custId", "vpa", "profileStatus", "upiLinkedMobileNumber", "", "isSelfTransfer", "email", "kyc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Ljava/lang/Boolean;", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/pluginupi/common/model/transaction/LksRT6;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getPicture", "setPicture", "getPhoneNumber", "setPhoneNumber", "getKycState", "setKycState", "getCustId", "setCustId", "getVpa", "setVpa", "getProfileStatus", "setProfileStatus", "getUpiLinkedMobileNumber", "setUpiLinkedMobileNumber", "Ljava/lang/Boolean;", "setSelfTransfer", "(Ljava/lang/Boolean;)V", "getEmail", "setEmail", "getKyc", "setKyc", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SenderInfo extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName("custId")
    private String custId;

    @SerializedName("email")
    private String email;

    @SerializedName("isSelfTransfer")
    private Boolean isSelfTransfer;

    @SerializedName("kyc")
    private Boolean kyc;

    @SerializedName(p497q7.SFMiYa.KEY_KYC_STATE)
    private String kycState;

    @SerializedName("name")
    private String name;

    @SerializedName("phoneNumber")
    private String phoneNumber;

    @SerializedName(p497q7.SFMiYa.KEY_PICTURE)
    private String picture;

    @SerializedName("profileStatus")
    private String profileStatus;

    @SerializedName("upiLinkedMobileNumber")
    private String upiLinkedMobileNumber;

    @SerializedName("vpa")
    private String vpa;

    public SenderInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ SenderInfo copy$default(SenderInfo senderInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = senderInfo.name;
        }
        if ((i10 & 2) != 0) {
            str2 = senderInfo.picture;
        }
        if ((i10 & 4) != 0) {
            str3 = senderInfo.phoneNumber;
        }
        if ((i10 & 8) != 0) {
            str4 = senderInfo.kycState;
        }
        if ((i10 & 16) != 0) {
            str5 = senderInfo.custId;
        }
        if ((i10 & 32) != 0) {
            str6 = senderInfo.vpa;
        }
        if ((i10 & 64) != 0) {
            str7 = senderInfo.profileStatus;
        }
        if ((i10 & 128) != 0) {
            str8 = senderInfo.upiLinkedMobileNumber;
        }
        if ((i10 & 256) != 0) {
            bool = senderInfo.isSelfTransfer;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = senderInfo.email;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bool2 = senderInfo.kyc;
        }
        String str10 = str9;
        Boolean bool3 = bool2;
        String str11 = str8;
        Boolean bool4 = bool;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return senderInfo.copy(str, str2, str15, str4, str14, str12, str13, str11, bool4, str10, bool3);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getKyc() {
        return this.kyc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPicture() {
        return this.picture;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getKycState() {
        return this.kycState;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCustId() {
        return this.custId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProfileStatus() {
        return this.profileStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUpiLinkedMobileNumber() {
        return this.upiLinkedMobileNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final SenderInfo copy(String name, String picture, String phoneNumber, String kycState, String custId, String vpa, String profileStatus, String upiLinkedMobileNumber, Boolean isSelfTransfer, String email, Boolean kyc) {
        return new SenderInfo(name, picture, phoneNumber, kycState, custId, vpa, profileStatus, upiLinkedMobileNumber, isSelfTransfer, email, kyc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SenderInfo)) {
            return false;
        }
        SenderInfo senderInfo = (SenderInfo) other;
        return Intrinsics.areEqual(this.name, senderInfo.name) && Intrinsics.areEqual(this.picture, senderInfo.picture) && Intrinsics.areEqual(this.phoneNumber, senderInfo.phoneNumber) && Intrinsics.areEqual(this.kycState, senderInfo.kycState) && Intrinsics.areEqual(this.custId, senderInfo.custId) && Intrinsics.areEqual(this.vpa, senderInfo.vpa) && Intrinsics.areEqual(this.profileStatus, senderInfo.profileStatus) && Intrinsics.areEqual(this.upiLinkedMobileNumber, senderInfo.upiLinkedMobileNumber) && Intrinsics.areEqual(this.isSelfTransfer, senderInfo.isSelfTransfer) && Intrinsics.areEqual(this.email, senderInfo.email) && Intrinsics.areEqual(this.kyc, senderInfo.kyc);
    }

    public final String getCustId() {
        return this.custId;
    }

    public final String getEmail() {
        return this.email;
    }

    public final Boolean getKyc() {
        return this.kyc;
    }

    public final String getKycState() {
        return this.kycState;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getPicture() {
        return this.picture;
    }

    public final String getProfileStatus() {
        return this.profileStatus;
    }

    public final String getUpiLinkedMobileNumber() {
        return this.upiLinkedMobileNumber;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.picture;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.phoneNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.kycState;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.custId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vpa;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.profileStatus;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.upiLinkedMobileNumber;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.isSelfTransfer;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str9 = this.email;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool2 = this.kyc;
        return iHashCode10 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final void setCustId(String str) {
        this.custId = str;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setKyc(Boolean bool) {
        this.kyc = bool;
    }

    public final void setKycState(String str) {
        this.kycState = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final void setPicture(String str) {
        this.picture = str;
    }

    public final void setProfileStatus(String str) {
        this.profileStatus = str;
    }

    public final void setSelfTransfer(Boolean bool) {
        this.isSelfTransfer = bool;
    }

    public final void setUpiLinkedMobileNumber(String str) {
        this.upiLinkedMobileNumber = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "SenderInfo(name=" + this.name + ", picture=" + this.picture + ", phoneNumber=" + this.phoneNumber + ", kycState=" + this.kycState + ", custId=" + this.custId + ", vpa=" + this.vpa + ", profileStatus=" + this.profileStatus + ", upiLinkedMobileNumber=" + this.upiLinkedMobileNumber + ", isSelfTransfer=" + this.isSelfTransfer + ", email=" + this.email + ", kyc=" + this.kyc + ")";
    }

    public /* synthetic */ SenderInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? Boolean.FALSE : bool, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? Boolean.FALSE : bool2);
    }

    public SenderInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, Boolean bool2) {
        this.name = str;
        this.picture = str2;
        this.phoneNumber = str3;
        this.kycState = str4;
        this.custId = str5;
        this.vpa = str6;
        this.profileStatus = str7;
        this.upiLinkedMobileNumber = str8;
        this.isSelfTransfer = bool;
        this.email = str9;
        this.kyc = bool2;
    }
}
