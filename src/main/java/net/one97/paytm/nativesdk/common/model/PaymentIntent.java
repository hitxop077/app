package net.one97.paytm.nativesdk.common.model;

import android.text.SpannableString;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaymentIntent extends BaseDataModel implements Cloneable {

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;
    private boolean applyBankOffer;
    private boolean applySubvention;

    @SerializedName("banks")
    private ArrayList<String> banks;

    @SerializedName("bin6")
    private String bin6;

    @SerializedName("bin8")
    private String bin8;
    private transient String bin9;

    @SerializedName("cardHash")
    private String cardHash;

    @SerializedName("channels")
    private ArrayList<String> channels;

    @SerializedName("convFee")
    private double convFee;

    @SerializedName("convenienceFeeLabel")
    private String convenienceFeeLabel;

    @SerializedName("convenienceFeeText")
    private String convenienceFeeText;

    @SerializedName(SDKConstants.FEE_RATE_CORPORATE_CARD_CHECK)
    private boolean corporateCard;

    @SerializedName("feePercent")
    private String feePercent;
    private boolean isUpiCreditLine;

    @SerializedName("mode")
    private String mode;

    @SerializedName("mode_type")
    private String mode_type;

    @SerializedName("nativeConvFeeText")
    private String nativeConvFeeText;

    @SerializedName("offerMsg")
    private String offerMsg;
    private String payOption;

    @SerializedName("platFormFeeText")
    public String platFormFeeText;

    @SerializedName("platformFee")
    private double platformFee;

    @SerializedName(SDKConstants.FEE_RATE_PREPAID_CARD_CHECK)
    private boolean prepaidCard;

    @SerializedName(alternate = {SFMiYa.AUTOMATIC_SAVED_CARD_ID}, value = SDKConstants.KEY_SAVED_INSTRUMENT_ID)
    private transient String savedInstrumentId;

    @SerializedName("spannableConvFeeText")
    private SpannableString spannableConvFeeText;

    @SerializedName("subMode")
    private ArrayList<String> subMode;

    @SerializedName(SDKConstants.KEY_TENURE)
    private CheckoutTenure tenure;
    private List<Tenure> tenures;

    @SerializedName("txnAmount")
    private double txnAmount;
    public UPISubPayModeConvFee upiSubPayModeConvFee;

    @SerializedName("vpa")
    private String vpa;

    /* JADX INFO: compiled from: Obfuscated */
    public class CheckoutTenure extends BaseDataModel {

        @SerializedName("value")
        private String value;

        public CheckoutTenure(String str) {
            this.value = str;
        }
    }

    public String getAccountType() {
        return this.accountType;
    }

    public ArrayList<String> getBanks() {
        return this.banks;
    }

    public String getBin6() {
        return this.bin6;
    }

    public String getBin8() {
        return this.bin8;
    }

    public String getBin9() {
        return this.bin9;
    }

    public String getCardHash() {
        return this.cardHash;
    }

    public ArrayList<String> getChannels() {
        return this.channels;
    }

    public double getConvFee() {
        return this.convFee;
    }

    public String getConvFeeText() {
        return this.nativeConvFeeText;
    }

    public String getConvenienceFeeLabel() {
        return this.convenienceFeeLabel;
    }

    public String getConvenienceFeeText() {
        return this.convenienceFeeText;
    }

    public String getFeePercent() {
        return this.feePercent;
    }

    public String getMode() {
        return this.mode;
    }

    public String getMode_type() {
        return this.mode_type;
    }

    public String getOfferMsg() {
        return this.offerMsg;
    }

    public String getPayOption() {
        return this.payOption;
    }

    public double getPlatformFee() {
        return this.platformFee;
    }

    public String getSavedInstrumentId() {
        return this.savedInstrumentId;
    }

    public SpannableString getSpannableConvFeeText() {
        return this.spannableConvFeeText;
    }

    public ArrayList<String> getSubMode() {
        return this.subMode;
    }

    public CheckoutTenure getTenure() {
        return this.tenure;
    }

    public List<Tenure> getTenures() {
        return this.tenures;
    }

    public double getTxnAmount() {
        return this.txnAmount;
    }

    public String getVpa() {
        return this.vpa;
    }

    public boolean isApplyBankOffer() {
        return this.applyBankOffer;
    }

    public boolean isApplySubvention() {
        return this.applySubvention;
    }

    public boolean isCorporateCard() {
        return this.corporateCard;
    }

    public boolean isPrepaidCard() {
        return this.prepaidCard;
    }

    public boolean isUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public void setApplyBankOffer(boolean z10) {
        this.applyBankOffer = z10;
    }

    public void setApplySubvention(boolean z10) {
        this.applySubvention = z10;
    }

    public void setBanks(ArrayList<String> arrayList) {
        this.banks = arrayList;
    }

    public void setBin6(String str) {
        this.bin6 = str;
    }

    public void setBin8(String str) {
        this.bin8 = str;
    }

    public void setBin9(String str) {
        this.bin9 = str;
    }

    public void setCardHash(String str) {
        this.cardHash = str;
    }

    public void setChannels(ArrayList<String> arrayList) {
        this.channels = arrayList;
    }

    public void setConvFee(double d10) {
        this.convFee = d10;
    }

    public void setConvenienceFeeLabel(String str) {
        this.convenienceFeeLabel = str;
    }

    public void setConvenienceFeeText(String str) {
        this.convenienceFeeText = str;
    }

    public void setCorporateCard(boolean z10) {
        this.corporateCard = z10;
    }

    public void setFeePercent(String str) {
        this.feePercent = str;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setMode_type(String str) {
        this.mode_type = str;
    }

    public void setNativeConvFeeText(String str) {
        this.nativeConvFeeText = str;
    }

    public void setOfferMsg(String str) {
        this.offerMsg = str;
    }

    public void setPayOption(String str) {
        this.payOption = str;
    }

    public void setPlatformFee(double d10) {
        this.platformFee = d10;
    }

    public void setPrepaidCard(boolean z10) {
        this.prepaidCard = z10;
    }

    public void setSavedInstrumentId(String str) {
        this.savedInstrumentId = str;
    }

    public void setSpannableConvFeeText(SpannableString spannableString) {
        this.spannableConvFeeText = spannableString;
    }

    public void setSubMode(ArrayList<String> arrayList) {
        this.subMode = arrayList;
    }

    public void setTenure(String str) {
        this.tenure = new CheckoutTenure(str);
    }

    public void setTenures(List<Tenure> list) {
        this.tenures = list;
    }

    public void setTxnAmount(double d10) {
        this.txnAmount = d10;
    }

    public void setUpiCreditLine(boolean z10) {
        this.isUpiCreditLine = z10;
    }

    public void setVpa(String str) {
        this.vpa = str;
    }

    public PaymentIntent clone() {
        try {
            return (PaymentIntent) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public void setTenures(Tenure... tenureArr) {
        this.tenures = new ArrayList(Arrays.asList(tenureArr));
    }
}
