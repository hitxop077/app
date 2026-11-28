package p553s3;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p219h4.RFQ3AA8;

/* JADX INFO: renamed from: s3.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015Jb\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b\u0005\u0010\u000e\"\u0004\b#\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010$R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010+\u001a\u0004\b\n\u0010\u0015\"\u0004\b,\u0010-R\u0011\u0010/\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b.\u0010\u000e¨\u00060"}, d2 = {"Ls3/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "name", "mcc", "isMerchant", "ifsc", "vpa", "npciRespCode", "", "isCreditFreezed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ls3/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getMcc", "setMerchant", "(Ljava/lang/String;)V", "getIfsc", "setIfsc", "getVpa", "setVpa", "getNpciRespCode", "setNpciRespCode", "Z", "setCreditFreezed", "(Z)V", "getType", "type", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ValidateVpaRespDetails extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("isCreditFreezed")
    private boolean isCreditFreezed;

    @SerializedName("isMerchant")
    private String isMerchant;

    @SerializedName("mcc")
    private final String mcc;

    @SerializedName("name")
    private final String name;

    @SerializedName("npciRespCode")
    private String npciRespCode;

    @SerializedName("vpa")
    private String vpa;

    public ValidateVpaRespDetails() {
        this(null, null, null, null, null, null, false, 127, null);
    }

    public static /* synthetic */ ValidateVpaRespDetails copy$default(ValidateVpaRespDetails validateVpaRespDetails, String str, String str2, String str3, String str4, String str5, String str6, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = validateVpaRespDetails.name;
        }
        if ((i10 & 2) != 0) {
            str2 = validateVpaRespDetails.mcc;
        }
        if ((i10 & 4) != 0) {
            str3 = validateVpaRespDetails.isMerchant;
        }
        if ((i10 & 8) != 0) {
            str4 = validateVpaRespDetails.ifsc;
        }
        if ((i10 & 16) != 0) {
            str5 = validateVpaRespDetails.vpa;
        }
        if ((i10 & 32) != 0) {
            str6 = validateVpaRespDetails.npciRespCode;
        }
        if ((i10 & 64) != 0) {
            z10 = validateVpaRespDetails.isCreditFreezed;
        }
        String str7 = str6;
        boolean z11 = z10;
        String str8 = str5;
        String str9 = str3;
        return validateVpaRespDetails.copy(str, str2, str9, str4, str8, str7, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMcc() {
        return this.mcc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIsMerchant() {
        return this.isMerchant;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNpciRespCode() {
        return this.npciRespCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsCreditFreezed() {
        return this.isCreditFreezed;
    }

    public final ValidateVpaRespDetails copy(String name, String mcc, String isMerchant, String ifsc, String vpa, String npciRespCode, boolean isCreditFreezed) {
        return new ValidateVpaRespDetails(name, mcc, isMerchant, ifsc, vpa, npciRespCode, isCreditFreezed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateVpaRespDetails)) {
            return false;
        }
        ValidateVpaRespDetails validateVpaRespDetails = (ValidateVpaRespDetails) other;
        return Intrinsics.areEqual(this.name, validateVpaRespDetails.name) && Intrinsics.areEqual(this.mcc, validateVpaRespDetails.mcc) && Intrinsics.areEqual(this.isMerchant, validateVpaRespDetails.isMerchant) && Intrinsics.areEqual(this.ifsc, validateVpaRespDetails.ifsc) && Intrinsics.areEqual(this.vpa, validateVpaRespDetails.vpa) && Intrinsics.areEqual(this.npciRespCode, validateVpaRespDetails.npciRespCode) && this.isCreditFreezed == validateVpaRespDetails.isCreditFreezed;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getMcc() {
        return this.mcc;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNpciRespCode() {
        return this.npciRespCode;
    }

    public final String getType() {
        return !Intrinsics.areEqual(this.mcc, "0000") ? "ENTITY" : RFQ3AA8.TYPE_PERSON;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mcc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.isMerchant;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ifsc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vpa;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.npciRespCode;
        return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.isCreditFreezed);
    }

    public final boolean isCreditFreezed() {
        return this.isCreditFreezed;
    }

    public final String isMerchant() {
        return this.isMerchant;
    }

    public final void setCreditFreezed(boolean z10) {
        this.isCreditFreezed = z10;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setMerchant(String str) {
        this.isMerchant = str;
    }

    public final void setNpciRespCode(String str) {
        this.npciRespCode = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "ValidateVpaRespDetails(name=" + this.name + ", mcc=" + this.mcc + ", isMerchant=" + this.isMerchant + ", ifsc=" + this.ifsc + ", vpa=" + this.vpa + ", npciRespCode=" + this.npciRespCode + ", isCreditFreezed=" + this.isCreditFreezed + ")";
    }

    public /* synthetic */ ValidateVpaRespDetails(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) != 0 ? false : z10);
    }

    public ValidateVpaRespDetails(String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        this.name = str;
        this.mcc = str2;
        this.isMerchant = str3;
        this.ifsc = str4;
        this.vpa = str5;
        this.npciRespCode = str6;
        this.isCreditFreezed = z10;
    }
}
