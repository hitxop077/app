package net.one97.paytm.nativesdk.transactionsummary.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006("}, d2 = {"Lnet/one97/paytm/nativesdk/transactionsummary/model/SubsPaymentInstDetails;", "", Constants.EXTRA_BANK_SCHEME, "", "cardSchemeLogo", SFMiYa.AUTOMATIC_EXPIRY_DATE, "instrumentStatus", "issuingBank", "issuingBankLogo", "maskedCardNumber", "maskedMobileNumber", "paymentMode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardScheme", "()Ljava/lang/String;", "getCardSchemeLogo", "getExpiryDate", "getInstrumentStatus", "getIssuingBank", "getIssuingBankLogo", "getMaskedCardNumber", "getMaskedMobileNumber", "getPaymentMode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubsPaymentInstDetails {
    public static final int $stable = 0;
    private final String cardScheme;
    private final String cardSchemeLogo;
    private final String expiryDate;
    private final String instrumentStatus;
    private final String issuingBank;
    private final String issuingBankLogo;
    private final String maskedCardNumber;
    private final String maskedMobileNumber;
    private final String paymentMode;

    public SubsPaymentInstDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.cardScheme = str;
        this.cardSchemeLogo = str2;
        this.expiryDate = str3;
        this.instrumentStatus = str4;
        this.issuingBank = str5;
        this.issuingBankLogo = str6;
        this.maskedCardNumber = str7;
        this.maskedMobileNumber = str8;
        this.paymentMode = str9;
    }

    public static /* synthetic */ SubsPaymentInstDetails copy$default(SubsPaymentInstDetails subsPaymentInstDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = subsPaymentInstDetails.cardScheme;
        }
        if ((i10 & 2) != 0) {
            str2 = subsPaymentInstDetails.cardSchemeLogo;
        }
        if ((i10 & 4) != 0) {
            str3 = subsPaymentInstDetails.expiryDate;
        }
        if ((i10 & 8) != 0) {
            str4 = subsPaymentInstDetails.instrumentStatus;
        }
        if ((i10 & 16) != 0) {
            str5 = subsPaymentInstDetails.issuingBank;
        }
        if ((i10 & 32) != 0) {
            str6 = subsPaymentInstDetails.issuingBankLogo;
        }
        if ((i10 & 64) != 0) {
            str7 = subsPaymentInstDetails.maskedCardNumber;
        }
        if ((i10 & 128) != 0) {
            str8 = subsPaymentInstDetails.maskedMobileNumber;
        }
        if ((i10 & 256) != 0) {
            str9 = subsPaymentInstDetails.paymentMode;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return subsPaymentInstDetails.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardScheme() {
        return this.cardScheme;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardSchemeLogo() {
        return this.cardSchemeLogo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpiryDate() {
        return this.expiryDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInstrumentStatus() {
        return this.instrumentStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIssuingBank() {
        return this.issuingBank;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIssuingBankLogo() {
        return this.issuingBankLogo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMaskedMobileNumber() {
        return this.maskedMobileNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final SubsPaymentInstDetails copy(String cardScheme, String cardSchemeLogo, String expiryDate, String instrumentStatus, String issuingBank, String issuingBankLogo, String maskedCardNumber, String maskedMobileNumber, String paymentMode) {
        return new SubsPaymentInstDetails(cardScheme, cardSchemeLogo, expiryDate, instrumentStatus, issuingBank, issuingBankLogo, maskedCardNumber, maskedMobileNumber, paymentMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubsPaymentInstDetails)) {
            return false;
        }
        SubsPaymentInstDetails subsPaymentInstDetails = (SubsPaymentInstDetails) other;
        return Intrinsics.areEqual(this.cardScheme, subsPaymentInstDetails.cardScheme) && Intrinsics.areEqual(this.cardSchemeLogo, subsPaymentInstDetails.cardSchemeLogo) && Intrinsics.areEqual(this.expiryDate, subsPaymentInstDetails.expiryDate) && Intrinsics.areEqual(this.instrumentStatus, subsPaymentInstDetails.instrumentStatus) && Intrinsics.areEqual(this.issuingBank, subsPaymentInstDetails.issuingBank) && Intrinsics.areEqual(this.issuingBankLogo, subsPaymentInstDetails.issuingBankLogo) && Intrinsics.areEqual(this.maskedCardNumber, subsPaymentInstDetails.maskedCardNumber) && Intrinsics.areEqual(this.maskedMobileNumber, subsPaymentInstDetails.maskedMobileNumber) && Intrinsics.areEqual(this.paymentMode, subsPaymentInstDetails.paymentMode);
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

    public final String getInstrumentStatus() {
        return this.instrumentStatus;
    }

    public final String getIssuingBank() {
        return this.issuingBank;
    }

    public final String getIssuingBankLogo() {
        return this.issuingBankLogo;
    }

    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    public final String getMaskedMobileNumber() {
        return this.maskedMobileNumber;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public int hashCode() {
        String str = this.cardScheme;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cardSchemeLogo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.expiryDate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.instrumentStatus;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.issuingBank;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.issuingBankLogo;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.maskedCardNumber;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.maskedMobileNumber;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.paymentMode;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "SubsPaymentInstDetails(cardScheme=" + this.cardScheme + ", cardSchemeLogo=" + this.cardSchemeLogo + ", expiryDate=" + this.expiryDate + ", instrumentStatus=" + this.instrumentStatus + ", issuingBank=" + this.issuingBank + ", issuingBankLogo=" + this.issuingBankLogo + ", maskedCardNumber=" + this.maskedCardNumber + ", maskedMobileNumber=" + this.maskedMobileNumber + ", paymentMode=" + this.paymentMode + ")";
    }
}
