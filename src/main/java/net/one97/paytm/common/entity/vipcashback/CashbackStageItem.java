package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import p411nc.GU39Hcg;
import p411nc.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CashbackStageItem extends IJRPaytmDataModel {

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

    @SerializedName("redemption_status")
    private String redemptionStatus;

    @SerializedName("redemption_text")
    private String redemptionText;

    @SerializedName("redemption_type")
    private String redemptionType;

    @SerializedName("redemption_type_icon")
    private String redemptionTypeIcon;

    @SerializedName("stage_status")
    private String stageStatus;

    @SerializedName("surprise_stage")
    private boolean surpriseStage;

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

    public String getStageStatus() {
        return this.stageStatus;
    }

    public boolean isSurpriseStage() {
        return this.surpriseStage;
    }

    public void setBonusAmount(String str) {
        this.bonusAmount = str;
    }

    public void setCashbackDealData(GU39Hcg gU39Hcg) {
        this.cashbackDealData = gU39Hcg;
    }

    public void setRedemptionTypeIcon(String str) {
        this.redemptionTypeIcon = str;
    }
}
