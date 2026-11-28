package Hg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Hg.IMpOqqn, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010J|\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010(R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b-\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b.\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b/\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b0\u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u0018R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b3\u0010\u0010\"\u0004\b4\u0010(¨\u00065"}, d2 = {"LHg/IMpOqqn;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "logoUrl", "fallbackLogoUrl", "name", "identifier", "reportedCustId", "mobileNumber", "countryCode", "LHg/RkdvoZ;", "bankDetail", "vpa", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LHg/RkdvoZ;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()LHg/RkdvoZ;", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LHg/RkdvoZ;Ljava/lang/String;)LHg/IMpOqqn;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLogoUrl", "setLogoUrl", "(Ljava/lang/String;)V", "getFallbackLogoUrl", "setFallbackLogoUrl", "getName", "setName", "getIdentifier", "getReportedCustId", "getMobileNumber", "getCountryCode", "LHg/RkdvoZ;", "getBankDetail", "getVpa", "setVpa", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SecondPartyInfo extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("bankDetail")
    private final SecondPartyBankDetail bankDetail;

    @SerializedName("countryCode")
    private final String countryCode;

    @SerializedName("fallbackLogoUrl")
    private String fallbackLogoUrl;

    @SerializedName("identifier")
    private final String identifier;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("mobileNumber")
    private final String mobileNumber;

    @SerializedName("name")
    private String name;

    @SerializedName("reportedCustId")
    private final String reportedCustId;
    private String vpa;

    public SecondPartyInfo() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ SecondPartyInfo copy$default(SecondPartyInfo secondPartyInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, SecondPartyBankDetail secondPartyBankDetail, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = secondPartyInfo.logoUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = secondPartyInfo.fallbackLogoUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = secondPartyInfo.name;
        }
        if ((i10 & 8) != 0) {
            str4 = secondPartyInfo.identifier;
        }
        if ((i10 & 16) != 0) {
            str5 = secondPartyInfo.reportedCustId;
        }
        if ((i10 & 32) != 0) {
            str6 = secondPartyInfo.mobileNumber;
        }
        if ((i10 & 64) != 0) {
            str7 = secondPartyInfo.countryCode;
        }
        if ((i10 & 128) != 0) {
            secondPartyBankDetail = secondPartyInfo.bankDetail;
        }
        if ((i10 & 256) != 0) {
            str8 = secondPartyInfo.vpa;
        }
        SecondPartyBankDetail secondPartyBankDetail2 = secondPartyBankDetail;
        String str9 = str8;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return secondPartyInfo.copy(str, str2, str13, str4, str12, str10, str11, secondPartyBankDetail2, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFallbackLogoUrl() {
        return this.fallbackLogoUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReportedCustId() {
        return this.reportedCustId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SecondPartyBankDetail getBankDetail() {
        return this.bankDetail;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    public final SecondPartyInfo copy(String logoUrl, String fallbackLogoUrl, String name, String identifier, String reportedCustId, String mobileNumber, String countryCode, SecondPartyBankDetail bankDetail, String vpa) {
        return new SecondPartyInfo(logoUrl, fallbackLogoUrl, name, identifier, reportedCustId, mobileNumber, countryCode, bankDetail, vpa);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecondPartyInfo)) {
            return false;
        }
        SecondPartyInfo secondPartyInfo = (SecondPartyInfo) other;
        return Intrinsics.areEqual(this.logoUrl, secondPartyInfo.logoUrl) && Intrinsics.areEqual(this.fallbackLogoUrl, secondPartyInfo.fallbackLogoUrl) && Intrinsics.areEqual(this.name, secondPartyInfo.name) && Intrinsics.areEqual(this.identifier, secondPartyInfo.identifier) && Intrinsics.areEqual(this.reportedCustId, secondPartyInfo.reportedCustId) && Intrinsics.areEqual(this.mobileNumber, secondPartyInfo.mobileNumber) && Intrinsics.areEqual(this.countryCode, secondPartyInfo.countryCode) && Intrinsics.areEqual(this.bankDetail, secondPartyInfo.bankDetail) && Intrinsics.areEqual(this.vpa, secondPartyInfo.vpa);
    }

    public final SecondPartyBankDetail getBankDetail() {
        return this.bankDetail;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getFallbackLogoUrl() {
        return this.fallbackLogoUrl;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    public final String getName() {
        return this.name;
    }

    public final String getReportedCustId() {
        return this.reportedCustId;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.logoUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fallbackLogoUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.identifier;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.reportedCustId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mobileNumber;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.countryCode;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        SecondPartyBankDetail secondPartyBankDetail = this.bankDetail;
        int iHashCode8 = (iHashCode7 + (secondPartyBankDetail == null ? 0 : secondPartyBankDetail.hashCode())) * 31;
        String str8 = this.vpa;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setFallbackLogoUrl(String str) {
        this.fallbackLogoUrl = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "SecondPartyInfo(logoUrl=" + this.logoUrl + ", fallbackLogoUrl=" + this.fallbackLogoUrl + ", name=" + this.name + ", identifier=" + this.identifier + ", reportedCustId=" + this.reportedCustId + ", mobileNumber=" + this.mobileNumber + ", countryCode=" + this.countryCode + ", bankDetail=" + this.bankDetail + ", vpa=" + this.vpa + ")";
    }

    public /* synthetic */ SecondPartyInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, SecondPartyBankDetail secondPartyBankDetail, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : secondPartyBankDetail, (i10 & 256) != 0 ? null : str8);
    }

    public SecondPartyInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, SecondPartyBankDetail secondPartyBankDetail, String str8) {
        this.logoUrl = str;
        this.fallbackLogoUrl = str2;
        this.name = str3;
        this.identifier = str4;
        this.reportedCustId = str5;
        this.mobileNumber = str6;
        this.countryCode = str7;
        this.bankDetail = secondPartyBankDetail;
        this.vpa = str8;
    }
}
