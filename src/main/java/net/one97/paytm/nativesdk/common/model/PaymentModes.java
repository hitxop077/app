package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaymentModes extends BaseDataModel implements Cloneable {

    @SerializedName("disabledSubPaymentOptions")
    private List<String> disabledSubPaymentOptions;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("displayNameRegional")
    private String displayNameRegional;
    private Integer groupPriority;

    @SerializedName("hybridMode")
    private String hybridMode;

    @SerializedName("hybridPaymentOffer")
    private ApplyPromoResponse.PaymentOffer hybridPaymentOffer;

    @SerializedName("isActive")
    private IsActive isActive;

    @SerializedName("isDisabled")
    private IsDisabled isDisabled;

    @SerializedName("isEmiHybridDisabled")
    private boolean isEmiHybridDisabled;

    @SerializedName("isHybridDisabled")
    private boolean isHybridDisabled;

    @SerializedName("lrnDetails")
    private LRNDetail lrnDetails;

    @SerializedName("onboarding")
    private boolean onboarding;

    @SerializedName("oneClickSupported")
    private boolean oneClickSupported;

    @SerializedName("payChannelOptions")
    private ArrayList<PayChannelOptions> payChannelOptions;

    @SerializedName("payOptionRemainingLimits")
    private ArrayList<PayOptionRemainingLimit> payOptionRemainingLimits;

    @SerializedName("paymentMode")
    private String paymentMode;

    @SerializedName("paymentOffer")
    private ApplyPromoResponse.PaymentOffer paymentOffer;

    @SerializedName("paymentOfferDetails")
    private PaymentOfferDetails paymentOfferDetails;

    @SerializedName("paymentText")
    private String paymentText;

    @SerializedName("ppLenderName")
    private String ppLenderName;

    @SerializedName("ppLendingText")
    private String ppLendingText;

    @SerializedName("preferredFlow")
    private String preferredFlow;

    @SerializedName("priority")
    private String priority;

    @SerializedName("remainingLimit")
    private String remainingLimit;

    @SerializedName("sortingWeight")
    private int sortingWeight = 0;

    @SerializedName("standAloneSupported")
    private boolean standAloneSupported;

    @SerializedName("subPayModeRemainingLimits")
    private ArrayList<PayOptionRemainingLimit> subPayModeRemainingLimits;

    @SerializedName("userErrorMessage")
    private String userErrorMessage;

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public List<String> getDisabledSubPaymentOptions() {
        return this.disabledSubPaymentOptions;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getDisplayNameRegional() {
        return TextUtils.isEmpty(this.displayNameRegional) ? this.displayName : this.displayNameRegional;
    }

    public Integer getGroupPriority() {
        return this.groupPriority;
    }

    public String getHybridMode() {
        return this.hybridMode;
    }

    public ApplyPromoResponse.PaymentOffer getHybridPaymentOffer() {
        return this.hybridPaymentOffer;
    }

    public IsActive getIsActive() {
        return this.isActive;
    }

    public IsDisabled getIsDisabled() {
        return this.isDisabled;
    }

    public LRNDetail getLrnDetails() {
        return this.lrnDetails;
    }

    public boolean getOnboarding() {
        return this.onboarding;
    }

    public ArrayList<PayChannelOptions> getPayChannelOptions() {
        return this.payChannelOptions;
    }

    public ArrayList<PayOptionRemainingLimit> getPayOptionRemainingLimits() {
        return this.payOptionRemainingLimits;
    }

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public ApplyPromoResponse.PaymentOffer getPaymentOffer() {
        return this.paymentOffer;
    }

    public PaymentOfferDetails getPaymentOfferDetails() {
        return this.paymentOfferDetails;
    }

    public String getPaymentText() {
        return this.paymentText;
    }

    public String getPpLenderName() {
        return this.ppLenderName;
    }

    public String getPpLendingText() {
        return this.ppLendingText;
    }

    public String getPreferredFlow() {
        return this.preferredFlow;
    }

    public String getPriority() {
        return this.priority;
    }

    public String getRemainingLimit() {
        return this.remainingLimit;
    }

    public int getSortingWeight() {
        return this.sortingWeight;
    }

    public ArrayList<PayOptionRemainingLimit> getSubPayModeRemainingLimits() {
        return this.subPayModeRemainingLimits;
    }

    public String getUserErrorMessage() {
        return this.userErrorMessage;
    }

    public boolean isEmiHybridDisabled() {
        return this.isEmiHybridDisabled;
    }

    public boolean isHybridDisabled() {
        return this.isHybridDisabled;
    }

    public boolean isOnboarding() {
        return this.onboarding;
    }

    public boolean isOneClickSupported() {
        return this.oneClickSupported;
    }

    public boolean isStandAloneSupported() {
        return this.standAloneSupported;
    }

    public void setDisabledSubPaymentOptions(List<String> list) {
        this.disabledSubPaymentOptions = list;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setDisplayNameRegional(String str) {
        this.displayNameRegional = str;
    }

    public void setGroupPriority(Integer num) {
        this.groupPriority = num;
    }

    public void setHybridMode(String str) {
        this.hybridMode = str;
    }

    public void setHybridPaymentOffer(ApplyPromoResponse.PaymentOffer paymentOffer) {
        this.hybridPaymentOffer = paymentOffer;
    }

    public void setIsDisabled(IsDisabled isDisabled) {
        this.isDisabled = isDisabled;
    }

    public void setLrnDetails(LRNDetail lRNDetail) {
        this.lrnDetails = lRNDetail;
    }

    public void setOnboarding(boolean z10) {
        this.onboarding = z10;
    }

    public void setPayChannelOptions(ArrayList<PayChannelOptions> arrayList) {
        this.payChannelOptions = arrayList;
    }

    public void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public void setPaymentOffer(ApplyPromoResponse.PaymentOffer paymentOffer) {
        this.paymentOffer = paymentOffer;
    }

    public void setPaymentOfferDetails(PaymentOfferDetails paymentOfferDetails) {
        this.paymentOfferDetails = paymentOfferDetails;
    }

    public void setPaymentText(String str) {
        this.paymentText = str;
    }

    public void setPpLenderName(String str) {
        this.ppLenderName = str;
    }

    public void setPpLendingText(String str) {
        this.ppLendingText = str;
    }

    public void setPreferredFlow(String str) {
        this.preferredFlow = str;
    }

    public void setPriority(String str) {
        this.priority = str;
    }

    public void setSortingWeight(int i10) {
        this.sortingWeight = i10;
    }

    public void setStandAloneSupported(boolean z10) {
        this.standAloneSupported = z10;
    }

    public String setUserErrorMessage(String str) {
        this.userErrorMessage = str;
        return str;
    }

    public String toString() {
        return "ClassPojo [isDisabled = " + this.isDisabled + ", paymentMode = " + this.paymentMode + ", payChannelOptions = " + this.payChannelOptions + ", displayName = " + this.displayName + "]";
    }
}
