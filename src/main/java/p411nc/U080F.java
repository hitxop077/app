package p411nc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class U080F extends IJRPaytmDataModel {

    @SerializedName("bonus_amount")
    private String bonusAmount;

    @SerializedName("crosspromo_data")
    private W7Cnq5 cashbackCrossPromoData;

    @SerializedName("deal_data")
    private GU39Hcg cashbackDealData;

    @SerializedName("cashback_text")
    private String cashbackText;

    @SerializedName("earned_text")
    private String earnedText;

    @SerializedName("frontend_redemption_type")
    private String frontendRedemptionType;

    @SerializedName("supercashGameData")
    private VVpVRy gameGratification;

    @SerializedName("progress_text")
    private String progressText;

    @SerializedName("redemption_status")
    private String redemptionStatus;

    @SerializedName("redemption_text")
    private String redemptionText;

    @SerializedName("redemption_type")
    private String redemptionType;

    @SerializedName("redemption_type_icon")
    private String redemptionTypeIcon;

    @SerializedName("scratchCardData")
    private AXWzg4r scratchCardInfo;

    @SerializedName("winnning_title")
    private String winnningTitle;

    public String getBonusAmount() {
        return this.bonusAmount;
    }

    public W7Cnq5 getCashbackCrossPromoData() {
        return this.cashbackCrossPromoData;
    }

    public GU39Hcg getCashbackDealData() {
        return this.cashbackDealData;
    }

    public String getCashbackText() {
        return this.cashbackText;
    }

    public String getEarnedText() {
        return this.earnedText;
    }

    public String getFrontendRedemptionType() {
        return this.frontendRedemptionType;
    }

    public VVpVRy getGameGratification() {
        return this.gameGratification;
    }

    public String getProgressText() {
        return this.progressText;
    }

    public String getRedemptionStatus() {
        return this.redemptionStatus;
    }

    public String getRedemptionText() {
        return this.redemptionText;
    }

    public String getRedemptionType() {
        return this.redemptionType;
    }

    public String getRedemptionTypeIcon() {
        return this.redemptionTypeIcon;
    }

    public AXWzg4r getScratchCardInfo() {
        return this.scratchCardInfo;
    }

    public String getWinnningTitle() {
        return this.winnningTitle;
    }

    public void setCashbackCrossPromoData(W7Cnq5 w7Cnq5) {
        this.cashbackCrossPromoData = w7Cnq5;
    }

    public void setCashbackDealData(GU39Hcg gU39Hcg) {
        this.cashbackDealData = gU39Hcg;
    }

    public void setCashbackText(String str) {
        this.cashbackText = str;
    }

    public void setEarnedText(String str) {
        this.earnedText = str;
    }

    public void setFrontendRedemptionType(String str) {
        this.frontendRedemptionType = str;
    }

    public void setGameGratification(VVpVRy vVpVRy) {
        this.gameGratification = vVpVRy;
    }

    public void setRedemptionStatus(String str) {
        this.redemptionStatus = str;
    }

    public void setRedemptionText(String str) {
        this.redemptionText = str;
    }

    public void setRedemptionType(String str) {
        this.redemptionType = str;
    }

    public void setRedemptionTypeIcon(String str) {
        this.redemptionTypeIcon = str;
    }

    public void setScratchCardInfo(AXWzg4r aXWzg4r) {
        this.scratchCardInfo = aXWzg4r;
    }
}
