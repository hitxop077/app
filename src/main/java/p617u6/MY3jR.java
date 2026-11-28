package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import p497q7.SFMiYa;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends IJRPaytmDataModel {

    @AAnYcst("accountHolderName")
    private String accountHolderName;

    @AAnYcst("customerDetails")
    private W7Cnq5 customerDetails;

    @AAnYcst("frequency")
    private int frequency;

    @AAnYcst(SFMiYa.AUTOMATIC_FREQUENCY_UNIT)
    private String frequencyUnit;

    @AAnYcst("isAutoRenewal")
    private String isAutoRenewal;

    @AAnYcst("isAutoRetry")
    private String isAutoRetry;

    @AAnYcst("isCommunicationManager")
    private String isCommunicationManager;

    @AAnYcst("onusMerchant")
    private boolean isOnusMerchant;

    @AAnYcst("issuerBankAccNo")
    private String issuerBankAccNo;

    @AAnYcst("issuerBankIfsc")
    private String issuerBankIfsc;

    @AAnYcst("lastUpdatedDate")
    private String lastUpdatedDate;

    @AAnYcst(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @AAnYcst("merchantLogo")
    private String merchantLogo;

    @AAnYcst("merchantName")
    private String merchantName;

    @AAnYcst("nextRenewalDate")
    private String nextRenewalDate;

    @AAnYcst("paymentDetails")
    private JQAVH paymentDetails;

    @AAnYcst("renewalAmount")
    private String renewalAmount;

    @AAnYcst(SFMiYa.AUTOMATIC_SAVED_CARD_ID)
    private String savedCardId;

    @AAnYcst("subsCallbackUrl")
    private String subsCallbackUrl;

    @AAnYcst("subsHistoryDetails")
    private HicDZW subsHistoryDetails;

    @AAnYcst("subsPaymentInstDetails")
    private Lx1jI subsPaymentInstDetails;

    @AAnYcst("subscriptionAmount")
    private String subscriptionAmount;

    @AAnYcst("subscriptionAmountType")
    private String subscriptionAmountType;

    @AAnYcst("subscriptionEndDate")
    private String subscriptionEndDate;

    @AAnYcst(SFMiYa.SUBSCRIPTION_ID)
    private String subscriptionId;

    @AAnYcst("subscriptionStartDate")
    private String subscriptionStartDate;

    @AAnYcst("subscriptionType")
    private String subscriptionType;

    @AAnYcst("upfrontAmount")
    private String upfrontAmount;

    public MY3jR() {
        this(null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, 268435455, null);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, String str4, int i10, String str5, HicDZW hicDZW, String str6, String str7, String str8, String str9, JQAVH jqavh, W7Cnq5 w7Cnq5, String str10, String str11, String str12, String str13, String str14, String str15, boolean z10, String str16, String str17, String str18, String str19, Lx1jI lx1jI, String str20, String str21, String str22, int i11, Object obj) {
        String str23;
        String str24;
        String str25 = (i11 & 1) != 0 ? mY3jR.frequencyUnit : str;
        String str26 = (i11 & 2) != 0 ? mY3jR.subsCallbackUrl : str2;
        String str27 = (i11 & 4) != 0 ? mY3jR.accountHolderName : str3;
        String str28 = (i11 & 8) != 0 ? mY3jR.merchantName : str4;
        int i12 = (i11 & 16) != 0 ? mY3jR.frequency : i10;
        String str29 = (i11 & 32) != 0 ? mY3jR.isCommunicationManager : str5;
        HicDZW hicDZW2 = (i11 & 64) != 0 ? mY3jR.subsHistoryDetails : hicDZW;
        String str30 = (i11 & 128) != 0 ? mY3jR.merchantId : str6;
        String str31 = (i11 & 256) != 0 ? mY3jR.issuerBankAccNo : str7;
        String str32 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mY3jR.isAutoRenewal : str8;
        String str33 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mY3jR.subscriptionStartDate : str9;
        JQAVH jqavh2 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mY3jR.paymentDetails : jqavh;
        W7Cnq5 w7Cnq6 = (i11 & 4096) != 0 ? mY3jR.customerDetails : w7Cnq5;
        String str34 = (i11 & 8192) != 0 ? mY3jR.subscriptionEndDate : str10;
        String str35 = str25;
        String str36 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? mY3jR.merchantLogo : str11;
        String str37 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? mY3jR.subscriptionAmountType : str12;
        String str38 = (i11 & 65536) != 0 ? mY3jR.upfrontAmount : str13;
        String str39 = (i11 & 131072) != 0 ? mY3jR.isAutoRetry : str14;
        String str40 = (i11 & 262144) != 0 ? mY3jR.lastUpdatedDate : str15;
        boolean z11 = (i11 & 524288) != 0 ? mY3jR.isOnusMerchant : z10;
        String str41 = (i11 & 1048576) != 0 ? mY3jR.subscriptionType : str16;
        String str42 = (i11 & 2097152) != 0 ? mY3jR.subscriptionAmount : str17;
        String str43 = (i11 & 4194304) != 0 ? mY3jR.subscriptionId : str18;
        String str44 = (i11 & 8388608) != 0 ? mY3jR.issuerBankIfsc : str19;
        Lx1jI lx1jI2 = (i11 & 16777216) != 0 ? mY3jR.subsPaymentInstDetails : lx1jI;
        String str45 = (i11 & 33554432) != 0 ? mY3jR.renewalAmount : str20;
        String str46 = (i11 & 67108864) != 0 ? mY3jR.nextRenewalDate : str21;
        if ((i11 & 134217728) != 0) {
            str24 = str46;
            str23 = mY3jR.savedCardId;
        } else {
            str23 = str22;
            str24 = str46;
        }
        return mY3jR.copy(str35, str26, str27, str28, i12, str29, hicDZW2, str30, str31, str32, str33, jqavh2, w7Cnq6, str34, str36, str37, str38, str39, str40, z11, str41, str42, str43, str44, lx1jI2, str45, str24, str23);
    }

    public final String component1() {
        return this.frequencyUnit;
    }

    public final String component10() {
        return this.isAutoRenewal;
    }

    public final String component11() {
        return this.subscriptionStartDate;
    }

    public final JQAVH component12() {
        return this.paymentDetails;
    }

    public final W7Cnq5 component13() {
        return this.customerDetails;
    }

    public final String component14() {
        return this.subscriptionEndDate;
    }

    public final String component15() {
        return this.merchantLogo;
    }

    public final String component16() {
        return this.subscriptionAmountType;
    }

    public final String component17() {
        return this.upfrontAmount;
    }

    public final String component18() {
        return this.isAutoRetry;
    }

    public final String component19() {
        return this.lastUpdatedDate;
    }

    public final String component2() {
        return this.subsCallbackUrl;
    }

    public final boolean component20() {
        return this.isOnusMerchant;
    }

    public final String component21() {
        return this.subscriptionType;
    }

    public final String component22() {
        return this.subscriptionAmount;
    }

    public final String component23() {
        return this.subscriptionId;
    }

    public final String component24() {
        return this.issuerBankIfsc;
    }

    public final Lx1jI component25() {
        return this.subsPaymentInstDetails;
    }

    public final String component26() {
        return this.renewalAmount;
    }

    public final String component27() {
        return this.nextRenewalDate;
    }

    public final String component28() {
        return this.savedCardId;
    }

    public final String component3() {
        return this.accountHolderName;
    }

    public final String component4() {
        return this.merchantName;
    }

    public final int component5() {
        return this.frequency;
    }

    public final String component6() {
        return this.isCommunicationManager;
    }

    public final HicDZW component7() {
        return this.subsHistoryDetails;
    }

    public final String component8() {
        return this.merchantId;
    }

    public final String component9() {
        return this.issuerBankAccNo;
    }

    public final MY3jR copy(String str, String str2, String str3, String str4, int i10, String str5, HicDZW hicDZW, String str6, String str7, String str8, String str9, JQAVH jqavh, W7Cnq5 w7Cnq5, String str10, String str11, String str12, String str13, String str14, String str15, boolean z10, String str16, String str17, String str18, String str19, Lx1jI lx1jI, String str20, String str21, String str22) {
        return new MY3jR(str, str2, str3, str4, i10, str5, hicDZW, str6, str7, str8, str9, jqavh, w7Cnq5, str10, str11, str12, str13, str14, str15, z10, str16, str17, str18, str19, lx1jI, str20, str21, str22);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.frequencyUnit, mY3jR.frequencyUnit) && Intrinsics.areEqual(this.subsCallbackUrl, mY3jR.subsCallbackUrl) && Intrinsics.areEqual(this.accountHolderName, mY3jR.accountHolderName) && Intrinsics.areEqual(this.merchantName, mY3jR.merchantName) && this.frequency == mY3jR.frequency && Intrinsics.areEqual(this.isCommunicationManager, mY3jR.isCommunicationManager) && Intrinsics.areEqual(this.subsHistoryDetails, mY3jR.subsHistoryDetails) && Intrinsics.areEqual(this.merchantId, mY3jR.merchantId) && Intrinsics.areEqual(this.issuerBankAccNo, mY3jR.issuerBankAccNo) && Intrinsics.areEqual(this.isAutoRenewal, mY3jR.isAutoRenewal) && Intrinsics.areEqual(this.subscriptionStartDate, mY3jR.subscriptionStartDate) && Intrinsics.areEqual(this.paymentDetails, mY3jR.paymentDetails) && Intrinsics.areEqual(this.customerDetails, mY3jR.customerDetails) && Intrinsics.areEqual(this.subscriptionEndDate, mY3jR.subscriptionEndDate) && Intrinsics.areEqual(this.merchantLogo, mY3jR.merchantLogo) && Intrinsics.areEqual(this.subscriptionAmountType, mY3jR.subscriptionAmountType) && Intrinsics.areEqual(this.upfrontAmount, mY3jR.upfrontAmount) && Intrinsics.areEqual(this.isAutoRetry, mY3jR.isAutoRetry) && Intrinsics.areEqual(this.lastUpdatedDate, mY3jR.lastUpdatedDate) && this.isOnusMerchant == mY3jR.isOnusMerchant && Intrinsics.areEqual(this.subscriptionType, mY3jR.subscriptionType) && Intrinsics.areEqual(this.subscriptionAmount, mY3jR.subscriptionAmount) && Intrinsics.areEqual(this.subscriptionId, mY3jR.subscriptionId) && Intrinsics.areEqual(this.issuerBankIfsc, mY3jR.issuerBankIfsc) && Intrinsics.areEqual(this.subsPaymentInstDetails, mY3jR.subsPaymentInstDetails) && Intrinsics.areEqual(this.renewalAmount, mY3jR.renewalAmount) && Intrinsics.areEqual(this.nextRenewalDate, mY3jR.nextRenewalDate) && Intrinsics.areEqual(this.savedCardId, mY3jR.savedCardId);
    }

    public final String getAccountHolderName() {
        return this.accountHolderName;
    }

    public final W7Cnq5 getCustomerDetails() {
        return this.customerDetails;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final String getFrequencyUnit() {
        return this.frequencyUnit;
    }

    public final String getIssuerBankAccNo() {
        return this.issuerBankAccNo;
    }

    public final String getIssuerBankIfsc() {
        return this.issuerBankIfsc;
    }

    public final String getLastUpdatedDate() {
        return this.lastUpdatedDate;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getMerchantLogo() {
        return this.merchantLogo;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getNextRenewalDate() {
        return this.nextRenewalDate;
    }

    public final JQAVH getPaymentDetails() {
        return this.paymentDetails;
    }

    public final String getRenewalAmount() {
        return this.renewalAmount;
    }

    public final String getSavedCardId() {
        return this.savedCardId;
    }

    public final String getSubsCallbackUrl() {
        return this.subsCallbackUrl;
    }

    public final HicDZW getSubsHistoryDetails() {
        return this.subsHistoryDetails;
    }

    public final Lx1jI getSubsPaymentInstDetails() {
        return this.subsPaymentInstDetails;
    }

    public final String getSubscriptionAmount() {
        return this.subscriptionAmount;
    }

    public final String getSubscriptionAmountType() {
        return this.subscriptionAmountType;
    }

    public final String getSubscriptionEndDate() {
        return this.subscriptionEndDate;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public final String getSubscriptionStartDate() {
        return this.subscriptionStartDate;
    }

    public final String getSubscriptionType() {
        return this.subscriptionType;
    }

    public final String getUpfrontAmount() {
        return this.upfrontAmount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v53, types: [int] */
    /* JADX WARN: Type inference failed for: r2v83 */
    public int hashCode() {
        String str = this.frequencyUnit;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.subsCallbackUrl;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.accountHolderName;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.merchantName;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.frequency) * 31;
        String str5 = this.isCommunicationManager;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        HicDZW hicDZW = this.subsHistoryDetails;
        int iHashCode6 = (iHashCode5 + (hicDZW != null ? hicDZW.hashCode() : 0)) * 31;
        String str6 = this.merchantId;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.issuerBankAccNo;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.isAutoRenewal;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.subscriptionStartDate;
        int iHashCode10 = (iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        JQAVH jqavh = this.paymentDetails;
        int iHashCode11 = (iHashCode10 + (jqavh != null ? jqavh.hashCode() : 0)) * 31;
        W7Cnq5 w7Cnq5 = this.customerDetails;
        int iHashCode12 = (iHashCode11 + (w7Cnq5 != null ? w7Cnq5.hashCode() : 0)) * 31;
        String str10 = this.subscriptionEndDate;
        int iHashCode13 = (iHashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.merchantLogo;
        int iHashCode14 = (iHashCode13 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.subscriptionAmountType;
        int iHashCode15 = (iHashCode14 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.upfrontAmount;
        int iHashCode16 = (iHashCode15 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.isAutoRetry;
        int iHashCode17 = (iHashCode16 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.lastUpdatedDate;
        int iHashCode18 = (iHashCode17 + (str15 != null ? str15.hashCode() : 0)) * 31;
        boolean z10 = this.isOnusMerchant;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (iHashCode18 + r10) * 31;
        String str16 = this.subscriptionType;
        int iHashCode19 = (i10 + (str16 != null ? str16.hashCode() : 0)) * 31;
        String str17 = this.subscriptionAmount;
        int iHashCode20 = (iHashCode19 + (str17 != null ? str17.hashCode() : 0)) * 31;
        String str18 = this.subscriptionId;
        int iHashCode21 = (iHashCode20 + (str18 != null ? str18.hashCode() : 0)) * 31;
        String str19 = this.issuerBankIfsc;
        int iHashCode22 = (iHashCode21 + (str19 != null ? str19.hashCode() : 0)) * 31;
        Lx1jI lx1jI = this.subsPaymentInstDetails;
        int iHashCode23 = (iHashCode22 + (lx1jI != null ? lx1jI.hashCode() : 0)) * 31;
        String str20 = this.renewalAmount;
        int iHashCode24 = (iHashCode23 + (str20 != null ? str20.hashCode() : 0)) * 31;
        String str21 = this.nextRenewalDate;
        int iHashCode25 = (iHashCode24 + (str21 != null ? str21.hashCode() : 0)) * 31;
        String str22 = this.savedCardId;
        return iHashCode25 + (str22 != null ? str22.hashCode() : 0);
    }

    public final String isAutoRenewal() {
        return this.isAutoRenewal;
    }

    public final String isAutoRetry() {
        return this.isAutoRetry;
    }

    public final String isCommunicationManager() {
        return this.isCommunicationManager;
    }

    public final boolean isOnusMerchant() {
        return this.isOnusMerchant;
    }

    public final void setAccountHolderName(String str) {
        this.accountHolderName = str;
    }

    public final void setAutoRenewal(String str) {
        this.isAutoRenewal = str;
    }

    public final void setAutoRetry(String str) {
        this.isAutoRetry = str;
    }

    public final void setCommunicationManager(String str) {
        this.isCommunicationManager = str;
    }

    public final void setCustomerDetails(W7Cnq5 w7Cnq5) {
        this.customerDetails = w7Cnq5;
    }

    public final void setFrequency(int i10) {
        this.frequency = i10;
    }

    public final void setFrequencyUnit(String str) {
        this.frequencyUnit = str;
    }

    public final void setIssuerBankAccNo(String str) {
        this.issuerBankAccNo = str;
    }

    public final void setIssuerBankIfsc(String str) {
        this.issuerBankIfsc = str;
    }

    public final void setLastUpdatedDate(String str) {
        this.lastUpdatedDate = str;
    }

    public final void setMerchantId(String str) {
        this.merchantId = str;
    }

    public final void setMerchantLogo(String str) {
        this.merchantLogo = str;
    }

    public final void setMerchantName(String str) {
        this.merchantName = str;
    }

    public final void setNextRenewalDate(String str) {
        this.nextRenewalDate = str;
    }

    public final void setOnusMerchant(boolean z10) {
        this.isOnusMerchant = z10;
    }

    public final void setPaymentDetails(JQAVH jqavh) {
        this.paymentDetails = jqavh;
    }

    public final void setRenewalAmount(String str) {
        this.renewalAmount = str;
    }

    public final void setSavedCardId(String str) {
        this.savedCardId = str;
    }

    public final void setSubsCallbackUrl(String str) {
        this.subsCallbackUrl = str;
    }

    public final void setSubsHistoryDetails(HicDZW hicDZW) {
        this.subsHistoryDetails = hicDZW;
    }

    public final void setSubsPaymentInstDetails(Lx1jI lx1jI) {
        this.subsPaymentInstDetails = lx1jI;
    }

    public final void setSubscriptionAmount(String str) {
        this.subscriptionAmount = str;
    }

    public final void setSubscriptionAmountType(String str) {
        this.subscriptionAmountType = str;
    }

    public final void setSubscriptionEndDate(String str) {
        this.subscriptionEndDate = str;
    }

    public final void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }

    public final void setSubscriptionStartDate(String str) {
        this.subscriptionStartDate = str;
    }

    public final void setSubscriptionType(String str) {
        this.subscriptionType = str;
    }

    public final void setUpfrontAmount(String str) {
        this.upfrontAmount = str;
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, int i10, String str5, HicDZW hicDZW, String str6, String str7, String str8, String str9, JQAVH jqavh, W7Cnq5 w7Cnq5, String str10, String str11, String str12, String str13, String str14, String str15, boolean z10, String str16, String str17, String str18, String str19, Lx1jI lx1jI, String str20, String str21, String str22, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : hicDZW, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : jqavh, (i11 & 4096) != 0 ? null : w7Cnq5, (i11 & 8192) != 0 ? null : str10, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str11, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str12, (i11 & 65536) != 0 ? null : str13, (i11 & 131072) != 0 ? null : str14, (i11 & 262144) != 0 ? null : str15, (i11 & 524288) != 0 ? false : z10, (i11 & 1048576) != 0 ? null : str16, (i11 & 2097152) != 0 ? null : str17, (i11 & 4194304) != 0 ? null : str18, (i11 & 8388608) != 0 ? null : str19, (i11 & 16777216) != 0 ? null : lx1jI, (i11 & 33554432) != 0 ? null : str20, (i11 & 67108864) != 0 ? null : str21, (i11 & 134217728) != 0 ? null : str22);
    }

    public String toString() {
        return "ActiveSubscriptionDetailsItem(frequencyUnit=" + this.frequencyUnit + ", subsCallbackUrl=" + this.subsCallbackUrl + ", accountHolderName=" + this.accountHolderName + ", merchantName=" + this.merchantName + ", frequency=" + this.frequency + ", isCommunicationManager=" + this.isCommunicationManager + ", subsHistoryDetails=" + this.subsHistoryDetails + ", merchantId=" + this.merchantId + ", issuerBankAccNo=" + this.issuerBankAccNo + ", isAutoRenewal=" + this.isAutoRenewal + ", subscriptionStartDate=" + this.subscriptionStartDate + ", paymentDetails=" + this.paymentDetails + ", customerDetails=" + this.customerDetails + ", subscriptionEndDate=" + this.subscriptionEndDate + ", merchantLogo=" + this.merchantLogo + ", subscriptionAmountType=" + this.subscriptionAmountType + ", upfrontAmount=" + this.upfrontAmount + ", isAutoRetry=" + this.isAutoRetry + ", lastUpdatedDate=" + this.lastUpdatedDate + ", isOnusMerchant=" + this.isOnusMerchant + ", subscriptionType=" + this.subscriptionType + ", subscriptionAmount=" + this.subscriptionAmount + ", subscriptionId=" + this.subscriptionId + ", issuerBankIfsc=" + this.issuerBankIfsc + lkIInf.soMbSgL + this.subsPaymentInstDetails + ", renewalAmount=" + this.renewalAmount + ", nextRenewalDate=" + this.nextRenewalDate + ", savedCardId=" + this.savedCardId + ")";
    }

    public MY3jR(String str, String str2, String str3, String str4, int i10, String str5, HicDZW hicDZW, String str6, String str7, String str8, String str9, JQAVH jqavh, W7Cnq5 w7Cnq5, String str10, String str11, String str12, String str13, String str14, String str15, boolean z10, String str16, String str17, String str18, String str19, Lx1jI lx1jI, String str20, String str21, String str22) {
        this.frequencyUnit = str;
        this.subsCallbackUrl = str2;
        this.accountHolderName = str3;
        this.merchantName = str4;
        this.frequency = i10;
        this.isCommunicationManager = str5;
        this.subsHistoryDetails = hicDZW;
        this.merchantId = str6;
        this.issuerBankAccNo = str7;
        this.isAutoRenewal = str8;
        this.subscriptionStartDate = str9;
        this.paymentDetails = jqavh;
        this.customerDetails = w7Cnq5;
        this.subscriptionEndDate = str10;
        this.merchantLogo = str11;
        this.subscriptionAmountType = str12;
        this.upfrontAmount = str13;
        this.isAutoRetry = str14;
        this.lastUpdatedDate = str15;
        this.isOnusMerchant = z10;
        this.subscriptionType = str16;
        this.subscriptionAmount = str17;
        this.subscriptionId = str18;
        this.issuerBankIfsc = str19;
        this.subsPaymentInstDetails = lx1jI;
        this.renewalAmount = str20;
        this.nextRenewalDate = str21;
        this.savedCardId = str22;
    }
}
