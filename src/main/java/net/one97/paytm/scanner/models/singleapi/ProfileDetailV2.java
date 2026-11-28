package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Be\u0012\u001c\b\u0002\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010,\u001a\u00020\u000fHÆ\u0003Jl\u0010-\u001a\u00020\u00002\u001c\b\u0002\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020\u000fHÖ\u0001J\t\u00103\u001a\u00020\nHÖ\u0001R2\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R&\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00064"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/ProfileDetailV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "vpaDetails", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/VpaDetailsV2;", "Lkotlin/collections/ArrayList;", "bankAccounts", "Lnet/one97/paytm/scanner/models/singleapi/BankAccountsV2;", "profileStatus", "", "upiLinkedMobileNumber", "deviceBinded", "", "shouldNudgeUser", "", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)V", "getVpaDetails", "()Ljava/util/ArrayList;", "setVpaDetails", "(Ljava/util/ArrayList;)V", "getBankAccounts", "setBankAccounts", "getProfileStatus", "()Ljava/lang/String;", "setProfileStatus", "(Ljava/lang/String;)V", "getUpiLinkedMobileNumber", "setUpiLinkedMobileNumber", "getDeviceBinded", "()Ljava/lang/Boolean;", "setDeviceBinded", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getShouldNudgeUser", "()I", "setShouldNudgeUser", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)Lnet/one97/paytm/scanner/models/singleapi/ProfileDetailV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProfileDetailV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("bankAccounts")
    private ArrayList<BankAccountsV2> bankAccounts;

    @SerializedName("deviceBinded")
    private Boolean deviceBinded;

    @SerializedName("profileStatus")
    private String profileStatus;

    @SerializedName("shouldNudgeUserToOnboardOnOtherPsp")
    private int shouldNudgeUser;

    @SerializedName("upiLinkedMobileNumber")
    private String upiLinkedMobileNumber;

    @SerializedName("vpaDetails")
    private ArrayList<VpaDetailsV2> vpaDetails;

    public ProfileDetailV2() {
        this(null, null, null, null, null, 0, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileDetailV2 copy$default(ProfileDetailV2 profileDetailV2, ArrayList arrayList, ArrayList arrayList2, String str, String str2, Boolean bool, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = profileDetailV2.vpaDetails;
        }
        if ((i11 & 2) != 0) {
            arrayList2 = profileDetailV2.bankAccounts;
        }
        if ((i11 & 4) != 0) {
            str = profileDetailV2.profileStatus;
        }
        if ((i11 & 8) != 0) {
            str2 = profileDetailV2.upiLinkedMobileNumber;
        }
        if ((i11 & 16) != 0) {
            bool = profileDetailV2.deviceBinded;
        }
        if ((i11 & 32) != 0) {
            i10 = profileDetailV2.shouldNudgeUser;
        }
        Boolean bool2 = bool;
        int i12 = i10;
        return profileDetailV2.copy(arrayList, arrayList2, str, str2, bool2, i12);
    }

    public final ArrayList<VpaDetailsV2> component1() {
        return this.vpaDetails;
    }

    public final ArrayList<BankAccountsV2> component2() {
        return this.bankAccounts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProfileStatus() {
        return this.profileStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUpiLinkedMobileNumber() {
        return this.upiLinkedMobileNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getDeviceBinded() {
        return this.deviceBinded;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getShouldNudgeUser() {
        return this.shouldNudgeUser;
    }

    public final ProfileDetailV2 copy(ArrayList<VpaDetailsV2> vpaDetails, ArrayList<BankAccountsV2> bankAccounts, String profileStatus, String upiLinkedMobileNumber, Boolean deviceBinded, int shouldNudgeUser) {
        return new ProfileDetailV2(vpaDetails, bankAccounts, profileStatus, upiLinkedMobileNumber, deviceBinded, shouldNudgeUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileDetailV2)) {
            return false;
        }
        ProfileDetailV2 profileDetailV2 = (ProfileDetailV2) other;
        return Intrinsics.areEqual(this.vpaDetails, profileDetailV2.vpaDetails) && Intrinsics.areEqual(this.bankAccounts, profileDetailV2.bankAccounts) && Intrinsics.areEqual(this.profileStatus, profileDetailV2.profileStatus) && Intrinsics.areEqual(this.upiLinkedMobileNumber, profileDetailV2.upiLinkedMobileNumber) && Intrinsics.areEqual(this.deviceBinded, profileDetailV2.deviceBinded) && this.shouldNudgeUser == profileDetailV2.shouldNudgeUser;
    }

    public final ArrayList<BankAccountsV2> getBankAccounts() {
        return this.bankAccounts;
    }

    public final Boolean getDeviceBinded() {
        return this.deviceBinded;
    }

    public final String getProfileStatus() {
        return this.profileStatus;
    }

    public final int getShouldNudgeUser() {
        return this.shouldNudgeUser;
    }

    public final String getUpiLinkedMobileNumber() {
        return this.upiLinkedMobileNumber;
    }

    public final ArrayList<VpaDetailsV2> getVpaDetails() {
        return this.vpaDetails;
    }

    public int hashCode() {
        ArrayList<VpaDetailsV2> arrayList = this.vpaDetails;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<BankAccountsV2> arrayList2 = this.bankAccounts;
        int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str = this.profileStatus;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.upiLinkedMobileNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.deviceBinded;
        return ((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31) + Integer.hashCode(this.shouldNudgeUser);
    }

    public final void setBankAccounts(ArrayList<BankAccountsV2> arrayList) {
        this.bankAccounts = arrayList;
    }

    public final void setDeviceBinded(Boolean bool) {
        this.deviceBinded = bool;
    }

    public final void setProfileStatus(String str) {
        this.profileStatus = str;
    }

    public final void setShouldNudgeUser(int i10) {
        this.shouldNudgeUser = i10;
    }

    public final void setUpiLinkedMobileNumber(String str) {
        this.upiLinkedMobileNumber = str;
    }

    public final void setVpaDetails(ArrayList<VpaDetailsV2> arrayList) {
        this.vpaDetails = arrayList;
    }

    public String toString() {
        return "ProfileDetailV2(vpaDetails=" + this.vpaDetails + ", bankAccounts=" + this.bankAccounts + ", profileStatus=" + this.profileStatus + ", upiLinkedMobileNumber=" + this.upiLinkedMobileNumber + ", deviceBinded=" + this.deviceBinded + ", shouldNudgeUser=" + this.shouldNudgeUser + ")";
    }

    public /* synthetic */ ProfileDetailV2(ArrayList arrayList, ArrayList arrayList2, String str, String str2, Boolean bool, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : arrayList, (i11 & 2) != 0 ? null : arrayList2, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? Boolean.FALSE : bool, (i11 & 32) != 0 ? -1 : i10);
    }

    public ProfileDetailV2(ArrayList<VpaDetailsV2> arrayList, ArrayList<BankAccountsV2> arrayList2, String str, String str2, Boolean bool, int i10) {
        this.vpaDetails = arrayList;
        this.bankAccounts = arrayList2;
        this.profileStatus = str;
        this.upiLinkedMobileNumber = str2;
        this.deviceBinded = bool;
        this.shouldNudgeUser = i10;
    }
}
