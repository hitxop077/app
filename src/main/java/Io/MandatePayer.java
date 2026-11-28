package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Io.Bv3FS, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ|\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010#\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b-\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b.\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b/\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b0\u0010\u000f¨\u00061"}, d2 = {"LIo/Bv3FS;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "userId", "userName", "bankAccount", "bankIfsc", Constants.EVENTS_BANK_NAME, "vpa", "mcc", "bankLogoUrl", "mobile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LIo/Bv3FS;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserId", "getUserName", "getBankAccount", "setBankAccount", "(Ljava/lang/String;)V", "getBankIfsc", "setBankIfsc", "getBankName", "setBankName", "getVpa", "getMcc", "getBankLogoUrl", "getMobile", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandatePayer extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("bankAccount")
    private String bankAccount;

    @SerializedName("ifsc")
    private String bankIfsc;

    @SerializedName("bankLogoUrl")
    private final String bankLogoUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("mcc")
    private final String mcc;

    @SerializedName("mobile")
    private final String mobile;

    @SerializedName("userId")
    private final String userId;

    @SerializedName("name")
    private final String userName;

    @SerializedName("vpa")
    private final String vpa;

    public MandatePayer(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.userId = str;
        this.userName = str2;
        this.bankAccount = str3;
        this.bankIfsc = str4;
        this.bankName = str5;
        this.vpa = str6;
        this.mcc = str7;
        this.bankLogoUrl = str8;
        this.mobile = str9;
    }

    public static /* synthetic */ MandatePayer copy$default(MandatePayer mandatePayer, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mandatePayer.userId;
        }
        if ((i10 & 2) != 0) {
            str2 = mandatePayer.userName;
        }
        if ((i10 & 4) != 0) {
            str3 = mandatePayer.bankAccount;
        }
        if ((i10 & 8) != 0) {
            str4 = mandatePayer.bankIfsc;
        }
        if ((i10 & 16) != 0) {
            str5 = mandatePayer.bankName;
        }
        if ((i10 & 32) != 0) {
            str6 = mandatePayer.vpa;
        }
        if ((i10 & 64) != 0) {
            str7 = mandatePayer.mcc;
        }
        if ((i10 & 128) != 0) {
            str8 = mandatePayer.bankLogoUrl;
        }
        if ((i10 & 256) != 0) {
            str9 = mandatePayer.mobile;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return mandatePayer.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBankAccount() {
        return this.bankAccount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBankIfsc() {
        return this.bankIfsc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMcc() {
        return this.mcc;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    public final MandatePayer copy(String userId, String userName, String bankAccount, String bankIfsc, String bankName, String vpa, String mcc, String bankLogoUrl, String mobile) {
        return new MandatePayer(userId, userName, bankAccount, bankIfsc, bankName, vpa, mcc, bankLogoUrl, mobile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandatePayer)) {
            return false;
        }
        MandatePayer mandatePayer = (MandatePayer) other;
        return Intrinsics.areEqual(this.userId, mandatePayer.userId) && Intrinsics.areEqual(this.userName, mandatePayer.userName) && Intrinsics.areEqual(this.bankAccount, mandatePayer.bankAccount) && Intrinsics.areEqual(this.bankIfsc, mandatePayer.bankIfsc) && Intrinsics.areEqual(this.bankName, mandatePayer.bankName) && Intrinsics.areEqual(this.vpa, mandatePayer.vpa) && Intrinsics.areEqual(this.mcc, mandatePayer.mcc) && Intrinsics.areEqual(this.bankLogoUrl, mandatePayer.bankLogoUrl) && Intrinsics.areEqual(this.mobile, mandatePayer.mobile);
    }

    public final String getBankAccount() {
        return this.bankAccount;
    }

    public final String getBankIfsc() {
        return this.bankIfsc;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getMcc() {
        return this.mcc;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bankAccount;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bankIfsc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bankName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vpa;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mcc;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bankLogoUrl;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mobile;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final void setBankAccount(String str) {
        this.bankAccount = str;
    }

    public final void setBankIfsc(String str) {
        this.bankIfsc = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public String toString() {
        return "MandatePayer(userId=" + this.userId + ", userName=" + this.userName + ", bankAccount=" + this.bankAccount + ", bankIfsc=" + this.bankIfsc + ", bankName=" + this.bankName + ", vpa=" + this.vpa + ", mcc=" + this.mcc + ", bankLogoUrl=" + this.bankLogoUrl + ", mobile=" + this.mobile + ")";
    }
}
