package net.one97.paytm.common.entity.upgradeKyc;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\u001d\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0003Jc\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR2\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lnet/one97/paytm/common/entity/upgradeKyc/CersaiDetails;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "maritalStatus", "", "professionCategory", "profession", "annualIncome", "address", "Lnet/one97/paytm/common/entity/upgradeKyc/Address;", "relationships", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/upgradeKyc/RelationShipDetails;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/upgradeKyc/Address;Ljava/util/ArrayList;)V", "getMaritalStatus", "()Ljava/lang/String;", "setMaritalStatus", "(Ljava/lang/String;)V", "getProfessionCategory", "setProfessionCategory", "getProfession", "setProfession", "getAnnualIncome", "setAnnualIncome", "getAddress", "()Lnet/one97/paytm/common/entity/upgradeKyc/Address;", "setAddress", "(Lnet/one97/paytm/common/entity/upgradeKyc/Address;)V", "getRelationships", "()Ljava/util/ArrayList;", "setRelationships", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CersaiDetails implements IJRDataModel {

    @SerializedName("address")
    private Address address;

    @SerializedName("annualIncome")
    private String annualIncome;

    @SerializedName("maritalStatus")
    private String maritalStatus;

    @SerializedName("profession")
    private String profession;

    @SerializedName("professionCategory")
    private String professionCategory;

    @SerializedName("relationships")
    private ArrayList<RelationShipDetails> relationships;

    public CersaiDetails() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CersaiDetails copy$default(CersaiDetails cersaiDetails, String str, String str2, String str3, String str4, Address address, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cersaiDetails.maritalStatus;
        }
        if ((i10 & 2) != 0) {
            str2 = cersaiDetails.professionCategory;
        }
        if ((i10 & 4) != 0) {
            str3 = cersaiDetails.profession;
        }
        if ((i10 & 8) != 0) {
            str4 = cersaiDetails.annualIncome;
        }
        if ((i10 & 16) != 0) {
            address = cersaiDetails.address;
        }
        if ((i10 & 32) != 0) {
            arrayList = cersaiDetails.relationships;
        }
        Address address2 = address;
        ArrayList arrayList2 = arrayList;
        return cersaiDetails.copy(str, str2, str3, str4, address2, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMaritalStatus() {
        return this.maritalStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProfessionCategory() {
        return this.professionCategory;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProfession() {
        return this.profession;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnnualIncome() {
        return this.annualIncome;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    public final ArrayList<RelationShipDetails> component6() {
        return this.relationships;
    }

    public final CersaiDetails copy(String maritalStatus, String professionCategory, String profession, String annualIncome, Address address, ArrayList<RelationShipDetails> relationships) {
        return new CersaiDetails(maritalStatus, professionCategory, profession, annualIncome, address, relationships);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CersaiDetails)) {
            return false;
        }
        CersaiDetails cersaiDetails = (CersaiDetails) other;
        return Intrinsics.areEqual(this.maritalStatus, cersaiDetails.maritalStatus) && Intrinsics.areEqual(this.professionCategory, cersaiDetails.professionCategory) && Intrinsics.areEqual(this.profession, cersaiDetails.profession) && Intrinsics.areEqual(this.annualIncome, cersaiDetails.annualIncome) && Intrinsics.areEqual(this.address, cersaiDetails.address) && Intrinsics.areEqual(this.relationships, cersaiDetails.relationships);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getAnnualIncome() {
        return this.annualIncome;
    }

    public final String getMaritalStatus() {
        return this.maritalStatus;
    }

    public final String getProfession() {
        return this.profession;
    }

    public final String getProfessionCategory() {
        return this.professionCategory;
    }

    public final ArrayList<RelationShipDetails> getRelationships() {
        return this.relationships;
    }

    public int hashCode() {
        String str = this.maritalStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.professionCategory;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.profession;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.annualIncome;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Address address = this.address;
        int iHashCode5 = (iHashCode4 + (address == null ? 0 : address.hashCode())) * 31;
        ArrayList<RelationShipDetails> arrayList = this.relationships;
        return iHashCode5 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setAddress(Address address) {
        this.address = address;
    }

    public final void setAnnualIncome(String str) {
        this.annualIncome = str;
    }

    public final void setMaritalStatus(String str) {
        this.maritalStatus = str;
    }

    public final void setProfession(String str) {
        this.profession = str;
    }

    public final void setProfessionCategory(String str) {
        this.professionCategory = str;
    }

    public final void setRelationships(ArrayList<RelationShipDetails> arrayList) {
        this.relationships = arrayList;
    }

    public String toString() {
        return "CersaiDetails(maritalStatus=" + this.maritalStatus + ", professionCategory=" + this.professionCategory + ", profession=" + this.profession + ", annualIncome=" + this.annualIncome + ", address=" + this.address + ", relationships=" + this.relationships + ")";
    }

    public CersaiDetails(String str, String str2, String str3, String str4, Address address, ArrayList<RelationShipDetails> arrayList) {
        this.maritalStatus = str;
        this.professionCategory = str2;
        this.profession = str3;
        this.annualIncome = str4;
        this.address = address;
        this.relationships = arrayList;
    }

    public /* synthetic */ CersaiDetails(String str, String str2, String str3, String str4, Address address, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : address, (i10 & 32) != 0 ? null : arrayList);
    }
}
