package net.one97.paytm.recharge.model.utility.v2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeProductAttributesV2 implements IJRDataModel {

    @SerializedName("One2OneOfferDisclaimer")
    private String One2OneOfferDisclaimer;

    @SerializedName("One2OneOfferText")
    private String One2OneOfferText;

    @SerializedName("alertV2")
    private CJRRechargeProductAttributesAlertV2 alertV2;

    @SerializedName("circleDisplay")
    private String circleDisplay;

    @SerializedName("circleFilter")
    private String circleFilter;

    @SerializedName(SFMiYa.DEALS_MESSAGE)
    private String dealsMessage;

    @SerializedName("dynamicPlanCategoryLabel")
    private String dynamicPlanCategoryLabel;

    @SerializedName("errorV2")
    private CJRRechargeProductAttributesErrorV2 errorV2;

    @SerializedName("fetch_amount")
    private String fetch_amount;

    @SerializedName("isDynamicPlan")
    private int isDynamicPlan = 0;

    @SerializedName("isOne2OneOfferEnabled")
    private String isOne2OneOfferEnabled;

    @SerializedName("isOperatorAlert")
    private String isOperatorAlert;

    @SerializedName("isSpecialRecharge")
    private boolean isSpecialRecharge;

    @SerializedName("isTalktimeTopup")
    private boolean isTalktimeTopup;

    @SerializedName("max_amount")
    private String max_amount;

    @SerializedName("min_android_version")
    private String minAndroidVersion;

    @SerializedName(SFMiYa.MIN_AMOUNT)
    private String min_amount;

    @SerializedName("operatorDisplay")
    private String operatorDisplay;

    @SerializedName("operatorFilter")
    private String operatorFilter;

    @SerializedName(SFMiYa.PAYTYPE_KEY_INSURANCE)
    private String paytype;

    @SerializedName(SFMiYa.POST_ORDER_VIEW_TYPE)
    private String postOrderViewType;

    @SerializedName("prefetch")
    private String prefetch;

    @SerializedName("rechargeTypeDisplayName")
    private String rechargeTypeDisplayName;

    @SerializedName("rechargeTypeFilterName")
    private String rechargeTypeFilterName;

    @SerializedName("regEx")
    private String regEx;

    @SerializedName("remindable")
    private String remindable;

    @SerializedName("schedulable")
    private String schedulable;

    @SerializedName("service")
    private String service;

    @SerializedName("status")
    private String status;

    @SerializedName("voda_fetchbill")
    private String vodaFetchbill;

    public CJRRechargeProductAttributesAlertV2 getAlertV2() {
        return this.alertV2;
    }

    public String getCircleDisplay() {
        return this.circleDisplay;
    }

    public String getCircleFilter() {
        return this.circleFilter;
    }

    public String getDealsMessage() {
        return this.dealsMessage;
    }

    public String getDynamicPlanCategoryLabel() {
        return this.dynamicPlanCategoryLabel;
    }

    public CJRRechargeProductAttributesErrorV2 getErrorV2() {
        return this.errorV2;
    }

    public String getFetch_amount() {
        return this.fetch_amount;
    }

    public boolean getIsOperatorAlert() {
        return "1".equalsIgnoreCase(this.isOperatorAlert);
    }

    public String getMax_amount() {
        return this.max_amount;
    }

    public String getMinAndroidVersion() {
        return this.minAndroidVersion;
    }

    public String getMin_amount() {
        return this.min_amount;
    }

    public String getOne2OneOfferDisclaimer() {
        return this.One2OneOfferDisclaimer;
    }

    public String getOne2OneOfferText() {
        return this.One2OneOfferText;
    }

    public String getOperatorDisplay() {
        return this.operatorDisplay;
    }

    public String getOperatorFilter() {
        return this.operatorFilter;
    }

    public String getPaytype() {
        return this.paytype;
    }

    public String getPostOrderViewType() {
        return this.postOrderViewType;
    }

    public String getPrefetch() {
        return this.prefetch;
    }

    public String getRechargeTypeDisplayName() {
        return this.rechargeTypeDisplayName;
    }

    public String getRechargeTypeFilterName() {
        return this.rechargeTypeFilterName;
    }

    public String getRegEx() {
        return this.regEx;
    }

    public String getRemindable() {
        return this.remindable;
    }

    public String getSchedulable() {
        return this.schedulable;
    }

    public String getService() {
        return this.service;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isDynamicPlan() {
        return this.isDynamicPlan == 1;
    }

    public boolean isOne2OneOfferEnabled() {
        return "TRUE".equalsIgnoreCase(this.isOne2OneOfferEnabled);
    }

    public boolean isSpecialRecharge() {
        return this.isSpecialRecharge;
    }

    public boolean isTalktimeTopup() {
        return this.isTalktimeTopup;
    }

    public boolean isVodaFetchbill() {
        return "TRUE".equalsIgnoreCase(this.vodaFetchbill);
    }

    public void setAlertV2(CJRRechargeProductAttributesAlertV2 cJRRechargeProductAttributesAlertV2) {
        this.alertV2 = cJRRechargeProductAttributesAlertV2;
    }

    public void setCircleDisplay(String str) {
        this.circleDisplay = str;
    }

    public void setCircleFilter(String str) {
        this.circleFilter = str;
    }

    public void setDealsMessage(String str) {
        this.dealsMessage = str;
    }

    public void setDynamicPlanCategoryLabel(String str) {
        this.dynamicPlanCategoryLabel = str;
    }

    public void setErrorV2(CJRRechargeProductAttributesErrorV2 cJRRechargeProductAttributesErrorV2) {
        this.errorV2 = cJRRechargeProductAttributesErrorV2;
    }

    public void setFetch_amount(String str) {
        this.fetch_amount = str;
    }

    public void setIsDynamicPlan(int i10) {
        this.isDynamicPlan = i10;
    }

    public void setIsOperatorAlert(String str) {
        this.isOperatorAlert = str;
    }

    public void setMax_amount(String str) {
        this.max_amount = str;
    }

    public void setMinAndroidVersion(String str) {
        this.minAndroidVersion = str;
    }

    public void setMin_amount(String str) {
        this.min_amount = str;
    }

    public void setOne2OneOfferDisclaimer(String str) {
        this.One2OneOfferDisclaimer = str;
    }

    public void setOne2OneOfferEnabled(String str) {
        this.isOne2OneOfferEnabled = str;
    }

    public void setOne2OneOfferText(String str) {
        this.One2OneOfferText = str;
    }

    public void setOperatorDisplay(String str) {
        this.operatorDisplay = str;
    }

    public void setOperatorFilter(String str) {
        this.operatorFilter = str;
    }

    public void setPaytype(String str) {
        this.paytype = str;
    }

    public void setPostOrderViewType(String str) {
        this.postOrderViewType = str;
    }

    public void setPrefetch(String str) {
        this.prefetch = str;
    }

    public void setRechargeTypeDisplayName(String str) {
        this.rechargeTypeDisplayName = str;
    }

    public void setRechargeTypeFilterName(String str) {
        this.rechargeTypeFilterName = str;
    }

    public void setRegEx(String str) {
        this.regEx = str;
    }

    public void setRemindable(String str) {
        this.remindable = str;
    }

    public void setSchedulable(String str) {
        this.schedulable = str;
    }

    public void setService(String str) {
        this.service = str;
    }

    public void setSpecialRecharge(boolean z10) {
        this.isSpecialRecharge = z10;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTalktimeTopup(boolean z10) {
        this.isTalktimeTopup = z10;
    }

    public void setVodaFetchbill(String str) {
        this.vodaFetchbill = str;
    }
}
