package net.one97.storefront.modal;

import com.google.gson.annotations.SerializedName;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFDateUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Promotion {

    @SerializedName("ads_selection_id")
    String adsSelectionId;

    @SerializedName("bid_request_cpm")
    String bidRequestCpm;

    @SerializedName("bid_response_cpm")
    String bidResponseCpm;

    @SerializedName("campaign_served")
    String campaignServed;

    @SerializedName(SFConstants.COST)
    String cost;

    @SerializedName(GAUtil.CREATIVE)
    private String creative;

    @SerializedName(GAUtil.CAMPAIGN_ID)
    private String ctCampaignId;

    @SerializedName(GAUtil.KEY_CT_VARIANT_ID)
    private String ctVariantId;

    @SerializedName("dimension40")
    private String dimension40;

    @SerializedName("dimension52")
    private String dimension52;

    @SerializedName("event_label2")
    private String eventLabel2Override;

    @SerializedName("event_lable3")
    private String eventLabel3;

    @SerializedName("event_label4")
    private String eventLabel4;

    @SerializedName("event_label5")
    private String eventLabel5;

    @SerializedName("event_label")
    private String eventLabelOverride;

    @SerializedName("ga_category")
    private String gaCategory;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f4087id;

    @SerializedName(GAUtil.IMPRESSION_TIME)
    private String impressionTime;

    @SerializedName("is_dark")
    boolean isDark;

    @SerializedName(GAUtil.ITEM_COUNT)
    private String itemCount;

    @SerializedName(GAUtil.KEY_ITEM_EXP)
    private SFJsonObject itemExp;

    @SerializedName("item_pos")
    private String itemPos;

    @SerializedName("item_type")
    private String itemType;

    @SerializedName("name")
    private String name;

    @SerializedName(GAUtil.KEY_PAGE_EXP)
    private SFJsonObject pageExp;

    @SerializedName("pview_pos")
    private String parentViewPos;

    @SerializedName("paytm_campaign_lost")
    String paytmCampaignLost;

    @SerializedName("position")
    private String position;

    @SerializedName("priority")
    private String priority;

    @SerializedName("product_id")
    String productId;

    @SerializedName("reason")
    private String reason;

    @SerializedName("request_id")
    private String requestId;

    @SerializedName("sanitize_time")
    private String sanitizeTime;

    @SerializedName("search_term")
    private String searchTerm;

    @SerializedName("segmentation_source")
    private String segmentationSource;

    @SerializedName(GAUtil.SERVER_TIME)
    private String serverTime;

    @SerializedName("source")
    private String source;

    @SerializedName(GAUtil.STOREFRONT_ID)
    private String storefrontId;

    @SerializedName("storefront_ui_type")
    private String storefrontUiType;

    @SerializedName("title")
    private String title;

    @SerializedName("type")
    private String type;

    @SerializedName("variantInstanceId")
    private String variantInstanceID;

    @SerializedName(GAUtil.KEY_VIEW_EXP)
    private SFJsonObject viewExp;

    @SerializedName("view_id")
    private String viewId;

    @SerializedName("viewItems_type")
    private String viewItemType;

    @SerializedName("view_pos")
    private String viewPos;

    @SerializedName("view_tag")
    private String viewTag;

    public String getAdsSelectionId() {
        return this.adsSelectionId;
    }

    public String getBidRequestCpm() {
        return this.bidRequestCpm;
    }

    public String getBidResponseCpm() {
        return this.bidResponseCpm;
    }

    public String getCampaignServed() {
        return this.campaignServed;
    }

    public String getCost() {
        return this.cost;
    }

    public String getCreative() {
        return this.creative;
    }

    public String getCtCampaignId() {
        return this.ctCampaignId;
    }

    public String getCtVariantId() {
        return this.ctVariantId;
    }

    public String getDimension40() {
        return this.dimension40;
    }

    public String getDimension52() {
        return this.dimension52;
    }

    public String getEventLabel3() {
        return this.eventLabel3;
    }

    public String getEventLabel5() {
        return this.eventLabel5;
    }

    public String getGaCategory() {
        return this.gaCategory;
    }

    public String getId() {
        return this.f4087id;
    }

    public String getImpressionTime() {
        return this.impressionTime;
    }

    public boolean getIsDark() {
        return this.isDark;
    }

    public String getItemCount() {
        return this.itemCount;
    }

    public SFJsonObject getItemExp() {
        return this.itemExp;
    }

    public String getItemPos() {
        return this.itemPos;
    }

    public String getItemType() {
        return this.itemType;
    }

    public String getName() {
        return this.name;
    }

    public SFJsonObject getPageExp() {
        return this.pageExp;
    }

    public String getPaytmCampaignLost() {
        return this.paytmCampaignLost;
    }

    public String getPosition() {
        return this.position;
    }

    public String getPriority() {
        return this.priority;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getReason() {
        return this.reason;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getSanitizeTime() {
        return this.sanitizeTime;
    }

    public String getSearchTerm() {
        return this.searchTerm;
    }

    public String getSegmentationSource() {
        return this.segmentationSource;
    }

    public String getServerTime() {
        return this.serverTime;
    }

    public String getSource() {
        return this.source;
    }

    public String getStorefrontId() {
        return this.storefrontId;
    }

    public String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public String getVariantInstanceID() {
        return this.variantInstanceID;
    }

    public SFJsonObject getViewExp() {
        return this.viewExp;
    }

    public String getViewId() {
        return this.viewId;
    }

    public String getViewPos() {
        return this.viewPos;
    }

    public String getViewTag() {
        return this.viewTag;
    }

    public void setAdsSelectionId(String str) {
        this.adsSelectionId = str;
    }

    public void setBidRequestCpm(String str) {
        this.bidRequestCpm = str;
    }

    public void setBidResponseCpm(String str) {
        this.bidResponseCpm = str;
    }

    public void setCampaignServed(String str) {
        this.campaignServed = str;
    }

    public void setCost(String str) {
        this.cost = str;
    }

    public void setCreative(String str) {
        this.creative = str;
    }

    public void setCtCampaignId(String str) {
        this.ctCampaignId = str;
    }

    public void setCtVariantId(String str) {
        this.ctVariantId = str;
    }

    public void setDimension40(String str) {
        this.dimension40 = str;
    }

    public void setDimension52(String str) {
        this.dimension52 = str;
    }

    public void setEventLabel2Override(String str) {
        this.eventLabel2Override = str;
    }

    public void setEventLabel3(String str) {
        this.eventLabel3 = str;
    }

    public void setEventLabel4(String str) {
        this.eventLabel4 = str;
    }

    public void setEventLabel5(String str) {
        this.eventLabel5 = str;
    }

    public void setEventLabelOverride(String str) {
        this.eventLabelOverride = str;
    }

    public void setGaCategory(String str) {
        this.gaCategory = str;
    }

    public void setId(String str) {
        this.f4087id = str;
    }

    public void setImpressionTime() {
        this.impressionTime = SFDateUtils.localFormat(SFDateUtils.getTimeFromEddMMMyyyyHHmmsszDateFormat());
    }

    public void setIsDark(boolean z10) {
        this.isDark = z10;
    }

    public void setItemCount(String str) {
        this.itemCount = str;
    }

    public void setItemExp(SFJsonObject sFJsonObject) {
        this.itemExp = sFJsonObject;
    }

    public void setItemPos(String str) {
        this.itemPos = str;
    }

    public void setItemType(String str) {
        this.itemType = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPageExp(SFJsonObject sFJsonObject) {
        this.pageExp = sFJsonObject;
    }

    public void setParentViewPos(String str) {
        this.parentViewPos = str;
    }

    public void setPaytmCampaignLost(String str) {
        this.paytmCampaignLost = str;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public void setPriority(String str) {
        this.priority = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setSanitizeTime(String str) {
        this.sanitizeTime = str;
    }

    public void setSearchTerm(String str) {
        this.searchTerm = str;
    }

    public void setSegmentationSource(String str) {
        this.segmentationSource = str;
    }

    public void setServerTime(String str) {
        this.serverTime = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setStorefrontId(String str) {
        this.storefrontId = str;
    }

    public void setStorefrontUiType(String str) {
        this.storefrontUiType = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVariantInstanceID(String str) {
        this.variantInstanceID = str;
    }

    public void setViewExp(SFJsonObject sFJsonObject) {
        this.viewExp = sFJsonObject;
    }

    public void setViewId(String str) {
        this.viewId = str;
    }

    public void setViewItemType(String str) {
        this.viewItemType = str;
    }

    public void setViewPos(String str) {
        this.viewPos = str;
    }

    public void setViewTag(String str) {
        this.viewTag = str;
    }
}
