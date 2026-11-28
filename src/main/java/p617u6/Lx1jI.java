package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Lx1jI extends IJRPaytmDataModel {

    @AAnYcst("bin")
    private String bin;

    @AAnYcst(Constants.EXTRA_BANK_SCHEME)
    private String cardScheme;

    @AAnYcst("cardSchemeLogo")
    private String cardSchemeLogo;

    @AAnYcst(SFMiYa.AUTOMATIC_EXPIRY_DATE)
    private String expiryDate;

    @AAnYcst("ifsc")
    private String ifsc;

    @AAnYcst("instrumentStatus")
    private String instrumentStatus;

    @AAnYcst(Constants.EVENTS_BANK_NAME)
    private String issuingBank;

    @AAnYcst("bankLogo")
    private String issuingBankLogo;

    @AAnYcst("lastFourDigits")
    private String lastFourDigits;

    @AAnYcst("maskedAccountNumber")
    private String maskedAccountNumber;

    @AAnYcst("maskedCardNumber")
    private String maskedCardNumber;

    @AAnYcst("maskedMobileNumber")
    private String maskedMobileNumber;

    @AAnYcst("maskedVpa")
    private String maskedVpa;

    @AAnYcst("paymentMode")
    private String paymode;

    public Lx1jI() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public final String component1() {
        return this.expiryDate;
    }

    public final String component10() {
        return this.maskedCardNumber;
    }

    public final String component11() {
        return this.maskedAccountNumber;
    }

    public final String component12() {
        return this.lastFourDigits;
    }

    public final String component13() {
        return this.bin;
    }

    public final String component14() {
        return this.maskedVpa;
    }

    public final String component2() {
        return this.instrumentStatus;
    }

    public final String component3() {
        return this.issuingBank;
    }

    public final String component4() {
        return this.issuingBankLogo;
    }

    public final String component5() {
        return this.cardSchemeLogo;
    }

    public final String component6() {
        return this.cardScheme;
    }

    public final String component7() {
        return this.paymode;
    }

    public final String component8() {
        return this.maskedMobileNumber;
    }

    public final String component9() {
        return this.ifsc;
    }

    public final Lx1jI copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        return new Lx1jI(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.expiryDate, lx1jI.expiryDate) && Intrinsics.areEqual(this.instrumentStatus, lx1jI.instrumentStatus) && Intrinsics.areEqual(this.issuingBank, lx1jI.issuingBank) && Intrinsics.areEqual(this.issuingBankLogo, lx1jI.issuingBankLogo) && Intrinsics.areEqual(this.cardSchemeLogo, lx1jI.cardSchemeLogo) && Intrinsics.areEqual(this.cardScheme, lx1jI.cardScheme) && Intrinsics.areEqual(this.paymode, lx1jI.paymode) && Intrinsics.areEqual(this.maskedMobileNumber, lx1jI.maskedMobileNumber) && Intrinsics.areEqual(this.ifsc, lx1jI.ifsc) && Intrinsics.areEqual(this.maskedCardNumber, lx1jI.maskedCardNumber) && Intrinsics.areEqual(this.maskedAccountNumber, lx1jI.maskedAccountNumber) && Intrinsics.areEqual(this.lastFourDigits, lx1jI.lastFourDigits) && Intrinsics.areEqual(this.bin, lx1jI.bin) && Intrinsics.areEqual(this.maskedVpa, lx1jI.maskedVpa);
    }

    public final String getBin() {
        return this.bin;
    }

    public final String getCardScheme() {
        return this.cardScheme;
    }

    public final String getCardSchemeLogo() {
        return this.cardSchemeLogo;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getInstrumentStatus() {
        return this.instrumentStatus;
    }

    public final String getIssuingBank() {
        return this.issuingBank;
    }

    public final String getIssuingBankLogo() {
        return this.issuingBankLogo;
    }

    public final String getLastFourDigits() {
        return this.lastFourDigits;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    public final String getMaskedMobileNumber() {
        return this.maskedMobileNumber;
    }

    public final String getMaskedVpa() {
        return this.maskedVpa;
    }

    public final String getPaymode() {
        return this.paymode;
    }

    public int hashCode() {
        String str = this.expiryDate;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.instrumentStatus;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.issuingBank;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.issuingBankLogo;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.cardSchemeLogo;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.cardScheme;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.paymode;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.maskedMobileNumber;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.ifsc;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.maskedCardNumber;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.maskedAccountNumber;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.lastFourDigits;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.bin;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.maskedVpa;
        return iHashCode13 + (str14 != null ? str14.hashCode() : 0);
    }

    public final void setBin(String str) {
        this.bin = str;
    }

    public final void setCardScheme(String str) {
        this.cardScheme = str;
    }

    public final void setCardSchemeLogo(String str) {
        this.cardSchemeLogo = str;
    }

    public final void setExpiryDate(String str) {
        this.expiryDate = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setInstrumentStatus(String str) {
        this.instrumentStatus = str;
    }

    public final void setIssuingBank(String str) {
        this.issuingBank = str;
    }

    public final void setIssuingBankLogo(String str) {
        this.issuingBankLogo = str;
    }

    public final void setLastFourDigits(String str) {
        this.lastFourDigits = str;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setMaskedCardNumber(String str) {
        this.maskedCardNumber = str;
    }

    public final void setMaskedMobileNumber(String str) {
        this.maskedMobileNumber = str;
    }

    public final void setMaskedVpa(String str) {
        this.maskedVpa = str;
    }

    public final void setPaymode(String str) {
        this.paymode = str;
    }

    public String toString() {
        return "ActiveSubscriptionsPaymentInstrumentDetails(expiryDate=" + this.expiryDate + ", instrumentStatus=" + this.instrumentStatus + ", issuingBank=" + this.issuingBank + ", issuingBankLogo=" + this.issuingBankLogo + ", cardSchemeLogo=" + this.cardSchemeLogo + ", cardScheme=" + this.cardScheme + ", paymode=" + this.paymode + ", maskedMobileNumber=" + this.maskedMobileNumber + ", ifsc=" + this.ifsc + ", maskedCardNumber=" + this.maskedCardNumber + ", maskedAccountNumber=" + this.maskedAccountNumber + ", lastFourDigits=" + this.lastFourDigits + ", bin=" + this.bin + ", maskedVpa=" + this.maskedVpa + ")";
    }

    public /* synthetic */ Lx1jI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14);
    }

    public Lx1jI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.expiryDate = str;
        this.instrumentStatus = str2;
        this.issuingBank = str3;
        this.issuingBankLogo = str4;
        this.cardSchemeLogo = str5;
        this.cardScheme = str6;
        this.paymode = str7;
        this.maskedMobileNumber = str8;
        this.ifsc = str9;
        this.maskedCardNumber = str10;
        this.maskedAccountNumber = str11;
        this.lastFourDigits = str12;
        this.bin = str13;
        this.maskedVpa = str14;
    }
}
