package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ScratchCard extends IJRPaytmDataModel {

    @SerializedName("assured")
    private String assured;

    @SerializedName("backgroundImage")
    private String backgroundImage;

    @SerializedName("cardHeadline")
    private String cardHeadline;

    @SerializedName("status")
    private String cardStatus;

    @SerializedName("cashbackDestinationIconUrl")
    private String cashbackDestinationIconUrl;

    @SerializedName(PayUtility.CREATED_AT)
    private Long createdAt;

    @SerializedName("displayType")
    private String displayType;

    @SerializedName("earnedForText")
    private String earnedFor;

    @SerializedName("earnedText")
    private String earnedText;

    @SerializedName("expireAt")
    private String expireAt;

    @SerializedName("expiryText")
    private String expiryText;

    @SerializedName("extraInfo")
    private ScratchCardExtraInfo extraInfo;

    @SerializedName("flipCtaText")
    private String flipCtaText;

    @SerializedName("flipText")
    private String flipText;

    @SerializedName("frontendRedemptionType")
    private String frontendRedemptionType;

    @SerializedName("headerStrip")
    private String headerStrip;

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3926id;

    @SerializedName("initializationText")
    private String initializationText;

    @SerializedName("luckyDraw")
    private Boolean luckyDraw;

    @SerializedName("noneRedemption")
    private String noneRedemption;

    @SerializedName("redemptionCtaDeeplink")
    private String redemptionCtaDeeplink;

    @SerializedName("redemptionCtaText")
    private String redemptionCtaText;

    @SerializedName("redemptionMaxAmount")
    private String redemptionMaxAmount;

    @SerializedName("redemptionMetaData")
    private RedemptionMetaData redemptionMetaData;

    @SerializedName("redemptionText")
    private String redemptionText;

    @SerializedName("redemptionType")
    private String redemptionType;

    @SerializedName(SDKConstants.KEY_REFERENCE_ID)
    private String referenceId;

    @SerializedName("sourceMetaData")
    private SourceMetaData sourceMetaData;

    @SerializedName("statusText")
    private String statusText;

    @SerializedName("subRedemptionType")
    private String subRedemptionType;

    @SerializedName("unlockText")
    private String unlockText;

    @SerializedName("unlocksAt")
    private Long unlocksAt;

    @SerializedName("unscratchProperties")
    private UnscratchedProperties unscratchedProperties;

    @SerializedName("winningSubText")
    private String winningSubText;

    @SerializedName("winningText")
    private String winningText;

    @SerializedName("winningText2")
    private String winningText2;

    @SerializedName("winningTitle")
    private String winningTitle;

    @SerializedName("isDummyCard")
    private Boolean isDummyCard = Boolean.FALSE;

    @SerializedName("childItem")
    private ScratchCard childItem = null;

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof ScratchCard) || (str = ((ScratchCard) obj).f3926id) == null) {
            return false;
        }
        return str.equals(this.f3926id);
    }

    public String getAssured() {
        return this.assured;
    }

    public String getBackgroundImage() {
        return this.backgroundImage;
    }

    public String getCardHeadline() {
        return this.cardHeadline;
    }

    public String getCashbackDestinationIconUrl() {
        return this.cashbackDestinationIconUrl;
    }

    public ScratchCard getChildItem() {
        return this.childItem;
    }

    public Long getCreatedAt() {
        return this.createdAt;
    }

    public String getDisplayType() {
        return this.displayType;
    }

    public Boolean getDummyCard() {
        return this.isDummyCard;
    }

    public String getEarnedFor() {
        return this.earnedFor;
    }

    public String getEarnedText() {
        return this.earnedText;
    }

    public String getExpireAt() {
        return this.expireAt;
    }

    public String getExpiryText() {
        return this.expiryText;
    }

    public ScratchCardExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public String getFlipCtaText() {
        return this.flipCtaText;
    }

    public String getFlipText() {
        return this.flipText;
    }

    public String getFrontendRedemptionType() {
        return this.frontendRedemptionType;
    }

    public String getHeaderStrip() {
        return this.headerStrip;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getId() {
        return this.f3926id;
    }

    public String getInitializationText() {
        return this.initializationText;
    }

    public Boolean getLuckyDraw() {
        return this.luckyDraw;
    }

    public String getNoneRedemption() {
        return this.noneRedemption;
    }

    public String getRedemptionCtaDeeplink() {
        return this.redemptionCtaDeeplink;
    }

    public String getRedemptionCtaText() {
        return this.redemptionCtaText;
    }

    public String getRedemptionMaxAmount() {
        String str = this.redemptionMaxAmount;
        if (str == null || str.isEmpty()) {
            return this.redemptionMaxAmount;
        }
        return "₹" + this.redemptionMaxAmount;
    }

    public RedemptionMetaData getRedemptionMetaData() {
        return this.redemptionMetaData;
    }

    public String getRedemptionText() {
        return this.redemptionText;
    }

    public String getRedemptionType() {
        return this.redemptionType;
    }

    public String getReferenceId() {
        return this.referenceId;
    }

    public String getScratchCardStatus() {
        return this.cardStatus;
    }

    public SourceMetaData getSourceMetaData() {
        return this.sourceMetaData;
    }

    public String getStatusText() {
        return this.statusText;
    }

    public String getSubRedemptionType() {
        return this.subRedemptionType;
    }

    public String getUnlockText() {
        return this.unlockText;
    }

    public Long getUnlocksAt() {
        return this.unlocksAt;
    }

    public UnscratchedProperties getUnscratchedProperties() {
        return this.unscratchedProperties;
    }

    public String getWinningSubText() {
        return this.winningSubText;
    }

    public String getWinningText() {
        return this.winningText;
    }

    public String getWinningText2() {
        return this.winningText2;
    }

    public String getWinningTitle() {
        return this.winningTitle;
    }

    public int hashCode() {
        return Objects.hash(this.redemptionType, this.frontendRedemptionType, this.displayType, this.sourceMetaData, this.winningText, this.redemptionMetaData, this.unlockText, this.assured, this.expiryText, this.redemptionText, this.redemptionCtaText, this.redemptionCtaDeeplink, this.earnedText, this.subRedemptionType, this.f3926id, this.winningTitle, this.noneRedemption, this.initializationText, this.cardStatus, this.extraInfo, this.statusText, this.iconUrl, this.backgroundImage, this.referenceId, this.flipText, this.flipCtaText, this.expireAt, this.redemptionMaxAmount, this.cardHeadline, this.luckyDraw, this.earnedFor, this.cashbackDestinationIconUrl, this.createdAt, this.unscratchedProperties);
    }

    public void setAssured(String str) {
        this.assured = str;
    }

    public void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public void setCardHeadline(String str) {
        this.cardHeadline = str;
    }

    public void setChildItem(ScratchCard scratchCard) {
        this.childItem = scratchCard;
    }

    public void setCreatedAt(Long l10) {
        this.createdAt = l10;
    }

    public void setDisplayType(String str) {
        this.displayType = str;
    }

    public void setDummyCard(Boolean bool) {
        this.isDummyCard = bool;
    }

    public void setEarnedFor(String str) {
        this.earnedFor = str;
    }

    public void setEarnedText(String str) {
        this.earnedText = str;
    }

    public void setExpireAt(String str) {
        this.expireAt = str;
    }

    public void setExpiryText(String str) {
        this.expiryText = str;
    }

    public void setExtraInfo(ScratchCardExtraInfo scratchCardExtraInfo) {
        this.extraInfo = scratchCardExtraInfo;
    }

    public void setFlipCtaText(String str) {
        this.flipCtaText = str;
    }

    public void setFlipText(String str) {
        this.flipText = str;
    }

    public void setFrontendRedemptionType(String str) {
        this.frontendRedemptionType = str;
    }

    public void setHeaderStrip(String str) {
        this.headerStrip = str;
    }

    public void setId(String str) {
        this.f3926id = str;
    }

    public void setInitializationText(String str) {
        this.initializationText = str;
    }

    public void setLuckyDraw(Boolean bool) {
        this.luckyDraw = bool;
    }

    public void setNoneRedemption(String str) {
        this.noneRedemption = str;
    }

    public void setRedemptionCtaDeeplink(String str) {
        this.redemptionCtaDeeplink = str;
    }

    public void setRedemptionMaxAmount(String str) {
        this.redemptionMaxAmount = str;
    }

    public void setRedemptionMetaData(RedemptionMetaData redemptionMetaData) {
        this.redemptionMetaData = redemptionMetaData;
    }

    public void setRedemptionText(String str) {
        this.redemptionText = str;
    }

    public void setRedemptionType(String str) {
        this.redemptionType = str;
    }

    public void setReferenceId(String str) {
        this.referenceId = str;
    }

    public void setScratchCardStatus(String str) {
        this.cardStatus = str;
    }

    public void setSourceMetaData(SourceMetaData sourceMetaData) {
        this.sourceMetaData = sourceMetaData;
    }

    public void setSubRedemptionType(String str) {
        this.subRedemptionType = str;
    }

    public void setUnlockText(String str) {
        this.unlockText = str;
    }

    public void setUnlocksAt(Long l10) {
        this.unlocksAt = l10;
    }

    public void setUnscratchedProperties(UnscratchedProperties unscratchedProperties) {
        this.unscratchedProperties = unscratchedProperties;
    }

    public void setWinningSubText(String str) {
        this.winningSubText = str;
    }

    public void setWinningText(String str) {
        this.winningText = str;
    }

    public void setWinningText2(String str) {
        this.winningText2 = str;
    }

    public void setWinningTitle(String str) {
        this.winningTitle = str;
    }
}
