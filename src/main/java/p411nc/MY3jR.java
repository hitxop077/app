package p411nc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends IJRPaytmDataModel {

    @SerializedName("auto_activate")
    private boolean autoActivate;

    @SerializedName("background_image_url")
    private String backgroundImageUrl;

    @SerializedName("background_overlay")
    private Boolean backgroundOverlay;

    @SerializedName("campaign")
    private String campaign;

    @SerializedName("campaign_detail_deeplink")
    private String campaignDetailDeeplink;

    @SerializedName("deeplink_url")
    private String deeplinkUrl;

    @SerializedName(GAUtil.EVENT)
    private String event;

    @SerializedName("first_transaction_cta")
    private String firstTransactionCta;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private int f3868id;

    @SerializedName("important_terms")
    private String importantTerms;

    @SerializedName("isDeeplink")
    private Boolean isDeepLink;

    @SerializedName("is_offus_transaction")
    private Boolean isOffusTransaction;

    @SerializedName("multi_stage_campaign")
    private Boolean multiStageCampaign;

    @SerializedName("multi_stage_icon")
    private String multiStageIcon;
    private int myOffersListPosition;

    @SerializedName("new_offers_image_url")
    private String newOffersImageUrl;
    private int newOffersListPosition;

    @SerializedName("off_us_transaction_text")
    private String offUsTransactionText;

    @SerializedName("offer_image_url")
    private String offerImageUrl;

    @SerializedName("offer_keyword")
    private String offerKeyword;

    @SerializedName("offer_summary")
    private String offerSummary;

    @SerializedName("offer_text_override")
    private String offerTextOverride;

    @SerializedName("offer_type_id")
    private Integer offerTypeId;

    @SerializedName("offer_type_text")
    private String offerTypeText;

    @SerializedName("opted_in")
    private boolean optedIn;

    @SerializedName("progress_screen_cta")
    private String progressScreenCta;

    @SerializedName("redemption_type")
    private String redemptionType;

    @SerializedName("short_description")
    private String shortDescription;

    @SerializedName("show_game_progress")
    private boolean showGameProgress;

    @SerializedName("surprise_text")
    private String surpriseText;

    @SerializedName("surprise_text_title")
    private String surpriseTextTitle;

    @SerializedName("tnc")
    private String tnc;

    @SerializedName("tnc_url")
    private String tncUrl;

    @SerializedName("total_cashback_earned")
    private int totalCashbackEarned;

    @SerializedName("valid_upto")
    private String validUpto;

    public String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public Boolean getBackgroundOverlay() {
        Boolean bool = this.backgroundOverlay;
        return Boolean.valueOf(bool != null && bool.booleanValue());
    }

    public String getCampaign() {
        return this.campaign;
    }

    public String getCampaignDetailDeeplink() {
        return this.campaignDetailDeeplink;
    }

    public Boolean getDeepLink() {
        return this.isDeepLink;
    }

    public String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public String getEvent() {
        return this.event;
    }

    public String getFirstTransactionCta() {
        return this.firstTransactionCta;
    }

    public int getId() {
        return this.f3868id;
    }

    public String getImportantTerms() {
        return this.importantTerms;
    }

    public Boolean getMultiStageCampaign() {
        return this.multiStageCampaign;
    }

    public String getMultiStageIcon() {
        return this.multiStageIcon;
    }

    public int getMyOffersListPosition() {
        return this.myOffersListPosition;
    }

    public String getNewOffersImageUrl() {
        return this.newOffersImageUrl;
    }

    public int getNewOffersListPosition() {
        return this.newOffersListPosition;
    }

    public String getOffUsTransactionText() {
        return this.offUsTransactionText;
    }

    public String getOfferImageUrl() {
        return this.offerImageUrl;
    }

    public String getOfferKeyword() {
        return this.offerKeyword;
    }

    public String getOfferSummary() {
        return this.offerSummary;
    }

    public String getOfferTextOverride() {
        return this.offerTextOverride;
    }

    public Integer getOfferTypeId() {
        return this.offerTypeId;
    }

    public String getOfferTypeText() {
        return this.offerTypeText;
    }

    public Boolean getOffusTransaction() {
        return this.isOffusTransaction;
    }

    public String getProgressScreenCta() {
        return this.progressScreenCta;
    }

    public String getRedemptionType() {
        return this.redemptionType;
    }

    public String getShortDescription() {
        return this.shortDescription;
    }

    public String getSurpriseText() {
        return this.surpriseText;
    }

    public String getSurpriseTextTitle() {
        return this.surpriseTextTitle;
    }

    public String getTnc() {
        return this.tnc;
    }

    public String getTncUrl() {
        return this.tncUrl;
    }

    public int getTotalCashbackEarned() {
        return this.totalCashbackEarned;
    }

    public String getValidUpto() {
        return this.validUpto;
    }

    public boolean isAutoActivate() {
        return this.autoActivate;
    }

    public boolean isOptedIn() {
        return this.optedIn;
    }

    public boolean isShowGameProgress() {
        return this.showGameProgress;
    }

    public void setAutoActivate(boolean z10) {
        this.autoActivate = z10;
    }

    public void setCampaign(String str) {
        this.campaign = str;
    }

    public void setCampaignDetailDeeplink(String str) {
        this.campaignDetailDeeplink = str;
    }

    public void setDeepLink(Boolean bool) {
        this.isDeepLink = bool;
    }

    public void setDeeplinkUrl(String str) {
        this.deeplinkUrl = str;
    }

    public void setMyOffersListPosition(int i10) {
        this.myOffersListPosition = i10;
    }

    public void setNewOffersListPosition(int i10) {
        this.newOffersListPosition = i10;
    }

    public void setOfferImageUrl(String str) {
        this.offerImageUrl = str;
    }

    public void setOfferKeyword(String str) {
        this.offerKeyword = str;
    }

    public void setOfferTextOverride(String str) {
        this.offerTextOverride = str;
    }

    public void setTnc(String str) {
        this.tnc = str;
    }
}
