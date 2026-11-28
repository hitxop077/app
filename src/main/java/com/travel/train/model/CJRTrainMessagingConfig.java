package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainMessagingConfig extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("ac_classes_text")
    private String acClassesText;

    @SerializedName("ac_non_ac_text")
    private String acNonAcText;

    @SerializedName("adult_traveller_message")
    private String adultTravellerMessage;

    @SerializedName("alternative_dates")
    private String alternativeDates;

    @SerializedName("availability_alert")
    private String availabilityAlertText;

    @SerializedName("bedrollText")
    private String bedrollText;

    @SerializedName("bedroll_title")
    private String bedrollTitle;

    @SerializedName("berth_allotment_message")
    private String berthAllotmentMessage;

    @SerializedName("new_berth_disclaimer")
    private String berthDisclaimer;

    @SerializedName("new_berth_message")
    private String berthMsg;

    @SerializedName("berthPreferenceText")
    private String berthPreferenceText;

    @SerializedName("berth_required_title")
    private String berthRequiredTitle;

    @SerializedName("new_berth_title")
    private String berthTitle;

    @SerializedName("coach_number_message")
    private String coachNumberMessage;

    @SerializedName("contact_info_text")
    private String contactInfoText;

    @SerializedName("create_irctc_account_webpage_url")
    private String createIrctcAccountWebpageUrl;

    @SerializedName("create_new_account")
    private boolean createNewAccount;

    @SerializedName("filter_title")
    private String filterTitle;

    @SerializedName("forgot_irctc_password")
    private boolean forgotIrctcPassword;

    @SerializedName("forgot_password")
    private String forgotPassword;

    @SerializedName("forgot_user_ID")
    private boolean forgotUserID;

    @SerializedName("forgot_user_id")
    private String forgotUserId;

    @SerializedName("future_availability")
    private String futureAvailability;

    @SerializedName("hidden_ac")
    private String hiddenAc;

    @SerializedName("hidden_non_ac")
    private String hiddenNonAc;

    @SerializedName("infant_message")
    private String infantMessage;

    @SerializedName("irctc_authorised_partner_icon")
    private String irctcAuthorisedPartnerIcon;

    @SerializedName("irctc_authorised_partner_text")
    private String irctcAuthorisedPartnerText;

    @SerializedName("booking_instructions_repeat_users")
    private boolean isBookingInstructionEnable;

    @SerializedName("no_account")
    private String noAccount;

    @SerializedName("no_offers")
    private String noOffers;

    @SerializedName("non_ac_classes_text")
    private String nonAcClassesText;

    @SerializedName("only_ac_trains")
    private String onlyAcTrains;

    @SerializedName("only_non_ac_trains")
    private String onlyNonAcTrains;

    @SerializedName("promo_code_visible")
    private boolean promoCodeVisible;

    @SerializedName("remember_password")
    private String rememberPassword;

    @SerializedName("reset_irctc_password_flow")
    private String resetIRCTCPasswordFlow;

    @SerializedName("reset_password_label")
    private String resetIRCTCPasswordLabel;

    @SerializedName("reset_irctc_password_url")
    private String resetIRCTCPasswordUrl;

    @SerializedName("senior_citizen_discount_title")
    private String seniorCitizenDiscountTitle;

    @SerializedName("senior_citizen_no_discount_message")
    private String seniorCitizenNoDiscountMessage;

    @SerializedName("show_different_station_alert")
    private boolean showDifferentStationAlert;

    @SerializedName("show_dynamic_pricing_alert")
    private boolean showDynamicPricingAlert;

    @SerializedName("smart_icons")
    private ArrayList<CJRTrainSmartIcons> smartIconList;

    @SerializedName("sort_title")
    private String sortTitle;

    @SerializedName("test_id")
    private Object testId;

    @SerializedName("irctc_page_reload_config")
    private CJRTrainIrctcPageReloadConfig trainIrctcPageReloadConfig;

    @SerializedName("trainTravellerDetailsDialogInfoText")
    private String trainTravellerDetailsDialogInfoText;

    @SerializedName("train_type_checkbox")
    private CJRTrainTypeConfig trainTypeConfig;

    @SerializedName("new_traveller_berth")
    private String travellerBerthMsg;

    @SerializedName("user_details")
    private String userDetails;

    @SerializedName("verify_payment_train")
    private String verifyPaymentTrainMessage;

    @SerializedName("viewing_ac")
    private String viewingAc;

    @SerializedName("viewing_non_ac")
    private String viewingNonAc;

    @SerializedName("zero_trains_filter")
    private String zeroTrainsFilter;

    @SerializedName("nearby_stations")
    private boolean isNearByStationEnable = false;

    @SerializedName("transgender_enabled")
    private boolean isTransgenderEnabled = false;

    @SerializedName("enable_old_fare_det")
    private boolean isOldFareBreakupEnabled = true;

    @SerializedName("search_by_train_feature")
    private boolean searchByTrainFeature = true;

    @SerializedName("search_widget_on_home_page")
    private boolean isSearchWidgetOnHomePage = true;

    @SerializedName("train_type_checkbox_visible")
    private boolean trainTypeCheckboxVisible = false;

    public String getAcClassesText() {
        return this.acClassesText;
    }

    public String getAcNonAcText() {
        return this.acNonAcText;
    }

    public String getAdultTravellerMessage() {
        return this.adultTravellerMessage;
    }

    public String getAlternativeDates() {
        return this.alternativeDates;
    }

    public String getAvailabilityAlertText() {
        return this.availabilityAlertText;
    }

    public String getBedrollText() {
        return this.bedrollText;
    }

    public String getBedrollTitle() {
        return this.bedrollTitle;
    }

    public String getBerthAllotmentMessage() {
        return this.berthAllotmentMessage;
    }

    public String getBerthDisclaimer() {
        return this.berthDisclaimer;
    }

    public String getBerthMsg() {
        return this.berthMsg;
    }

    public String getBerthPreferenceText() {
        return this.berthPreferenceText;
    }

    public String getBerthRequiredTitle() {
        return this.berthRequiredTitle;
    }

    public String getBerthTitle() {
        return this.berthTitle;
    }

    public String getCoachNumberMessage() {
        return this.coachNumberMessage;
    }

    public String getContactInfoText() {
        return this.contactInfoText;
    }

    public String getCreateIrctcAccountWebpageUrl() {
        return this.createIrctcAccountWebpageUrl;
    }

    public boolean getCreateNewAccount() {
        return this.createNewAccount;
    }

    public String getFilterTitle() {
        return this.filterTitle;
    }

    public boolean getForgotIrctcPassword() {
        return this.forgotIrctcPassword;
    }

    public String getForgotPassword() {
        return this.forgotPassword;
    }

    public boolean getForgotUserID() {
        return this.forgotUserID;
    }

    public String getForgotUserId() {
        return this.forgotUserId;
    }

    public String getFutureAvailability() {
        return this.futureAvailability;
    }

    public String getHiddenAc() {
        return this.hiddenAc;
    }

    public String getHiddenNonAc() {
        return this.hiddenNonAc;
    }

    public String getInfantMessage() {
        return this.infantMessage;
    }

    public String getIrctcAuthorisedPartnerIcon() {
        return this.irctcAuthorisedPartnerIcon;
    }

    public String getIrctcAuthorisedPartnerText() {
        return this.irctcAuthorisedPartnerText;
    }

    public String getNoAccount() {
        return this.noAccount;
    }

    public String getNoOffers() {
        return this.noOffers;
    }

    public String getNonAcClassesText() {
        return this.nonAcClassesText;
    }

    public String getOnlyAcTrains() {
        return this.onlyAcTrains;
    }

    public String getOnlyNonAcTrains() {
        return this.onlyNonAcTrains;
    }

    public boolean getPromoCodeVisible() {
        return this.promoCodeVisible;
    }

    public String getRememberPassword() {
        return this.rememberPassword;
    }

    public String getResetIRCTCPasswordFlow() {
        return this.resetIRCTCPasswordFlow;
    }

    public String getResetIRCTCPasswordLabel() {
        return this.resetIRCTCPasswordLabel;
    }

    public String getResetIRCTCPasswordUrl() {
        return this.resetIRCTCPasswordUrl;
    }

    public String getSeniorCitizenDiscountTitle() {
        return this.seniorCitizenDiscountTitle;
    }

    public String getSeniorCitizenNoDiscountMessage() {
        return this.seniorCitizenNoDiscountMessage;
    }

    public boolean getShowDifferentStationAlert() {
        return this.showDifferentStationAlert;
    }

    public boolean getShowDynamicPricingAlert() {
        return this.showDynamicPricingAlert;
    }

    public ArrayList<CJRTrainSmartIcons> getSmartIconList() {
        return this.smartIconList;
    }

    public String getSortTitle() {
        return this.sortTitle;
    }

    public Object getTestId() {
        return this.testId;
    }

    public CJRTrainIrctcPageReloadConfig getTrainIrctcPageReloadConfig() {
        return this.trainIrctcPageReloadConfig;
    }

    public String getTrainTravellerDetailsDialogInfoText() {
        return this.trainTravellerDetailsDialogInfoText;
    }

    public boolean getTrainTypeCheckboxVisible() {
        return this.trainTypeCheckboxVisible;
    }

    public CJRTrainTypeConfig getTrainTypeConfig() {
        return this.trainTypeConfig;
    }

    public String getTravellerBerthMsg() {
        return this.travellerBerthMsg;
    }

    public String getUserDetails() {
        return this.userDetails;
    }

    public String getVerifyPaymentTrainMessage() {
        return this.verifyPaymentTrainMessage;
    }

    public String getViewingAc() {
        return this.viewingAc;
    }

    public String getViewingNonAc() {
        return this.viewingNonAc;
    }

    public String getZeroTrainsFilter() {
        return this.zeroTrainsFilter;
    }

    public boolean isBookingInstructionEnable() {
        return this.isBookingInstructionEnable;
    }

    public boolean isNearByStationEnable() {
        return this.isNearByStationEnable;
    }

    public boolean isOldFareBreakupEnabled() {
        return this.isOldFareBreakupEnabled;
    }

    public boolean isSearchByTrainFeature() {
        return this.searchByTrainFeature;
    }

    public boolean isSearchWidgetOnHomePage() {
        return this.isSearchWidgetOnHomePage;
    }

    public boolean isTransgenderEnabled() {
        return this.isTransgenderEnabled;
    }
}
