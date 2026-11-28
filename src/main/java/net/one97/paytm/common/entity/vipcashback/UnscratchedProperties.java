package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class UnscratchedProperties extends IJRPaytmDataModel {

    @SerializedName("bgLockedSkinImgUrl")
    private String bgLockedSkinImgUrl;

    @SerializedName("bgSkinImgUrl")
    private String bgSkinImgUrl;

    @SerializedName("rewardImageUrl")
    public String rewardImageUrl;

    @SerializedName("rewardInfo")
    public String rewardInfo;

    @SerializedName("rewardTitle")
    public String rewardTitle;

    @SerializedName("showExpiryTimer")
    private Boolean showExpiryTimer = Boolean.FALSE;

    public String getBgLockedSkinImgUrl() {
        return this.bgLockedSkinImgUrl;
    }

    public String getBgSkinImgUrl() {
        return this.bgSkinImgUrl;
    }

    public Boolean getShowExpiryTimer() {
        return this.showExpiryTimer;
    }

    public void setBgLockedSkinImgUrl(String str) {
        this.bgLockedSkinImgUrl = str;
    }

    public void setBgSkinImgUrl(String str) {
        this.bgSkinImgUrl = str;
    }

    public void setShowExpiryTimer(Boolean bool) {
        this.showExpiryTimer = bool;
    }
}
