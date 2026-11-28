package net.one97.paytm.recharge.model.utility;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p012a8.QSF.unxpZGuGQEiNMG;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRUtilityAttributesV2 implements IJRDataModel {

    @SerializedName("additional_info_1")
    private String additionalInfo1;

    @SerializedName("additional_info_2")
    private String additionalInfo2;

    @SerializedName("additional_info_3")
    private String additionalInfo3;

    @SerializedName("additional_info_4")
    private String additionalInfo4;

    @SerializedName("alert")
    private CJRUtilityAlertV2 alert;

    @SerializedName("amount")
    private String amount;

    @SerializedName("amount_buttons")
    private String amountButtonList;

    @SerializedName(SFMiYa.INTENT_EXTRA_BBPS_LOGO_URL)
    private String bbpsLogoURL;

    @SerializedName("cancellation_allowed")
    private String cancellation_allowed;

    @SerializedName("checkbox_display_type")
    private String checkboxDisplayType;

    @SerializedName("checkbox_flow_type")
    private String checkboxFlowType;

    @SerializedName("color_code")
    private String colorCode;

    @SerializedName("credit_card_length")
    private String creditCardLength;

    @SerializedName(SFMiYa.DEALS_MESSAGE)
    private String dealsMessage;

    @SerializedName("disable_auto_correct")
    private String disableAutoCorrect;

    @SerializedName("disclaimer")
    private String disclaimer;

    @SerializedName("disclaimer_html")
    private String disclaimerHtml;

    @SerializedName("dynamic_plan")
    private int dynamicPlan;

    @SerializedName("enable_bill_payment")
    private int enableBillPayment;

    @SerializedName("enable_visa_direct")
    private int enableVisaDirect;

    @SerializedName("fee_type_flow")
    private String feeTypeFlow;

    @SerializedName(SFMiYa.META_DATA_FEE_TYPE_KEY)
    private String feeTypeKey;

    @SerializedName("fee_type_visibility")
    private String feeTypeVisibility;

    @SerializedName("hideReadMore")
    private String hideReadMore;

    @SerializedName("mm_icon")
    private String icon;

    @SerializedName("image")
    private String image;

    @SerializedName("is_metro_ticket_flow")
    private boolean isMetroTicketFlow;

    @SerializedName("is_payfee_before_enabled")
    private boolean isPayFeeBeforeEnabled;

    @SerializedName("is_product_disabled")
    private boolean isProductDisabled;

    @SerializedName("is_bank_mandate_enabled")
    private String is_bank_mandate_enabled;

    @SerializedName("length")
    private String lengthyForm;

    @SerializedName(SFMiYa.META_DATA_KEY_FOR_LOCATION_KEY_FOR_UTILITY)
    private String locationKey;

    @SerializedName("min_bal")
    private String min_bal;

    @SerializedName("operator")
    private String operator;

    @SerializedName("operator_alert")
    private String operatorAlert;

    @SerializedName(SFMiYa.PAYTYPE_KEY_INSURANCE)
    private String paytype;

    @SerializedName(SFMiYa.POST_ORDER_VIEW_TYPE)
    private String postOrderViewType;

    @SerializedName("proceed_directly_to_PG")
    private String proceedDirectlyToPG;

    @SerializedName("prod_image")
    private String prodImageUrl;

    @SerializedName("reqType1")
    private String productRequestType;

    @SerializedName("remindable")
    private String remindable;

    @SerializedName("request_type")
    private String requestType;

    @SerializedName("return_Journey_Type")
    private String returnJourneyType;

    @SerializedName("reqType")
    private String selectedProductRequestType;

    @SerializedName("service")
    private String service;

    @SerializedName("bottomsheet_canceltext")
    private String sheetCancelText;

    @SerializedName("bottomsheet_checkboxtext")
    private String sheetCheckBokText;

    @SerializedName("bottomsheet_heading")
    private String sheetHeading;

    @SerializedName("bottomsheet_message")
    private String sheetMessage;

    @SerializedName("bottomsheet_oktext")
    private String sheetOkText;

    @SerializedName("show_display_values")
    private String show_display_values;

    @SerializedName("single_journey_type")
    private String singleJourneyType;

    @SerializedName("softblock")
    private Boolean softblock;

    @SerializedName("status")
    private Boolean status;

    @SerializedName("prefetch")
    private String prefetch = "0";

    @SerializedName("show_browse_plan")
    private String showBrowsePlan = "0";

    public String getAdditionalInfo1() {
        return this.additionalInfo1;
    }

    public String getAdditionalInfo2() {
        return this.additionalInfo2;
    }

    public String getAdditionalInfo3() {
        return this.additionalInfo3;
    }

    public String getAdditionalInfo4() {
        return this.additionalInfo4;
    }

    public CJRUtilityAlertV2 getAlert() {
        return this.alert;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getAmountButtonList() {
        return this.amountButtonList;
    }

    public String getBbpsLogoURL() {
        return this.bbpsLogoURL;
    }

    public String getCheckboxDisplayType() {
        return this.checkboxDisplayType;
    }

    public String getCheckboxFlowType() {
        return this.checkboxFlowType;
    }

    public String getColorCode() {
        return this.colorCode;
    }

    public String getCreditCardLength() {
        return this.creditCardLength;
    }

    public String getDealsMessage() {
        return this.dealsMessage;
    }

    public String getDisclaimer() {
        return this.disclaimer;
    }

    public String getDisclaimerHtml() {
        return this.disclaimerHtml;
    }

    public String getFeeTypeFlow() {
        return this.feeTypeFlow;
    }

    public String getFeeTypeKey() {
        return this.feeTypeKey;
    }

    public String getFeeTypeVisibility() {
        return this.feeTypeVisibility;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getImage() {
        return this.image;
    }

    public String getLocationKey() {
        return this.locationKey;
    }

    public String getMin_bal() {
        return this.min_bal;
    }

    public String getOperator() {
        return this.operator;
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

    public String getProdImageUrl() {
        return this.prodImageUrl;
    }

    public String getProductRequestType() {
        return this.productRequestType;
    }

    public String getRemindable() {
        return this.remindable;
    }

    public String getRequestType() {
        return this.requestType;
    }

    public String getReturnJourneyType() {
        return this.returnJourneyType;
    }

    public String getSelectedProductRequestType() {
        return this.selectedProductRequestType;
    }

    public String getService() {
        return this.service;
    }

    public String getSheetCancelText() {
        return this.sheetCancelText;
    }

    public String getSheetCheckBokText() {
        return this.sheetCheckBokText;
    }

    public String getSheetHeading() {
        return this.sheetHeading;
    }

    public String getSheetMessage() {
        return this.sheetMessage;
    }

    public String getSheetOkText() {
        return this.sheetOkText;
    }

    public String getShowBrowsePlan() {
        return this.showBrowsePlan;
    }

    public String getSingleJourneyType() {
        return this.singleJourneyType;
    }

    public Boolean getSoftblock() {
        return this.softblock;
    }

    public Boolean getStatus() {
        return this.status;
    }

    public boolean hideReadMore() {
        return "1".equalsIgnoreCase(this.hideReadMore);
    }

    public boolean isBankMandateEnable() {
        return "1".equalsIgnoreCase(this.is_bank_mandate_enabled);
    }

    public boolean isCancellable() {
        return "1".equalsIgnoreCase(this.cancellation_allowed);
    }

    public boolean isDynamicPlan() {
        return this.dynamicPlan == 1;
    }

    public boolean isEnableBillPayment() {
        return this.enableBillPayment == 1;
    }

    public boolean isEnableVisaDirect() {
        return this.enableVisaDirect == 1;
    }

    public boolean isLengthyForm() {
        String str = this.lengthyForm;
        if (str != null) {
            return "1".equalsIgnoreCase(str);
        }
        return false;
    }

    public boolean isMetroTicketFlow() {
        return this.isMetroTicketFlow;
    }

    public boolean isOperatorAlert() {
        return "1".equalsIgnoreCase(this.operatorAlert);
    }

    public boolean isPayFeeBeforeEnabled() {
        return this.isPayFeeBeforeEnabled;
    }

    public boolean isProceedDirectlyToPG() {
        return "1".equalsIgnoreCase(this.proceedDirectlyToPG);
    }

    public boolean isProductDisabled() {
        return this.isProductDisabled;
    }

    public boolean isShowBrowsePlan() {
        return !TextUtils.isEmpty(this.showBrowsePlan) && this.showBrowsePlan.equalsIgnoreCase("1");
    }

    public boolean isShowDisplayValuesEnabled() {
        return !TextUtils.isEmpty(this.show_display_values) && this.show_display_values.equalsIgnoreCase(SFMiYa.TOGGLE_ON);
    }

    public void setAdditionalInfo1(String str) {
        this.additionalInfo1 = str;
    }

    public void setAdditionalInfo2(String str) {
        this.additionalInfo2 = str;
    }

    public void setAdditionalInfo3(String str) {
        this.additionalInfo3 = str;
    }

    public void setAdditionalInfo4(String str) {
        this.additionalInfo4 = str;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setBbpsLogoURL(String str) {
        this.bbpsLogoURL = str;
    }

    public void setCheckboxDisplayType(String str) {
        this.checkboxDisplayType = str;
    }

    public void setCheckboxFlowType(String str) {
        this.checkboxFlowType = str;
    }

    public void setColorCode(String str) {
        this.colorCode = str;
    }

    public void setCreditCardLength(String str) {
        this.creditCardLength = str;
    }

    public void setDealsMessage(String str) {
        this.dealsMessage = str;
    }

    public void setDisclaimer(String str) {
        this.disclaimer = str;
    }

    public void setDisclaimerHtml(String str) {
        this.disclaimerHtml = str;
    }

    public void setFeeTypeFlow(String str) {
        this.feeTypeFlow = str;
    }

    public void setFeeTypeKey(String str) {
        this.feeTypeKey = str;
    }

    public void setFeeTypeVisibility(String str) {
        this.feeTypeVisibility = str;
    }

    public void setHideReadMore(boolean z10) {
        this.hideReadMore = z10 ? "1" : "0";
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setLengthyForm(String str) {
        this.lengthyForm = str;
    }

    public void setLocationKey(String str) {
        this.locationKey = str;
    }

    public void setOperator(String str) {
        this.operator = str;
    }

    public void setPayFeeBeforeEnabled(boolean z10) {
        this.isPayFeeBeforeEnabled = z10;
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

    public void setProdImageUrl(String str) {
        this.prodImageUrl = str;
    }

    public void setService(String str) {
        this.service = str;
    }

    public void setSheetCancelText(String str) {
        this.sheetCancelText = str;
    }

    public void setSheetCheckBokText(String str) {
        this.sheetCheckBokText = str;
    }

    public void setSheetHeading(String str) {
        this.sheetHeading = str;
    }

    public void setSheetMessage(String str) {
        this.sheetMessage = str;
    }

    public void setSheetOkText(String str) {
        this.sheetOkText = str;
    }

    public void setShowBrowsePlan(String str) {
        this.showBrowsePlan = str;
    }

    public void setSoftblock(Boolean bool) {
        this.softblock = bool;
    }

    public void setStatus(Boolean bool) {
        this.status = bool;
    }

    public boolean isDisableAutoCorrect() {
        return unxpZGuGQEiNMG.xCRAbHACpoJmfx.equalsIgnoreCase(this.disableAutoCorrect);
    }
}
