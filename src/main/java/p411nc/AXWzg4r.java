package p411nc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AXWzg4r extends IJRPaytmDataModel {

    @SerializedName("bgLockedSkinImgUrl")
    private String bgLockedSkinImgUrl;

    @SerializedName("bgSkinImgUrl")
    private String bgSkinImgUrl;

    @SerializedName("displayType")
    private String displayType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f3865id;

    @SerializedName("randomIndex")
    private String randomIndex;

    @SerializedName("scratched")
    private String scratched;

    @SerializedName("showExpiryTimer")
    private Boolean showExpiryTimer;

    @SerializedName("status")
    private String status;

    @SerializedName("unlockText")
    private String unlockText;

    public String getBgLockedSkinImgUrl() {
        return this.bgLockedSkinImgUrl;
    }

    public String getBgSkinImgUrl() {
        return this.bgSkinImgUrl;
    }

    public String getDisplayType() {
        return this.displayType;
    }

    public String getId() {
        return this.f3865id;
    }

    public String getRandomIndex() {
        return this.randomIndex;
    }

    public String getScratched() {
        return this.scratched;
    }

    public Boolean getShowExpiryTimer() {
        return this.showExpiryTimer;
    }

    public String getStatus() {
        return this.status;
    }

    public String getUnlockText() {
        return this.unlockText;
    }

    public void setBgLockedSkinImgUrl(String str) {
        this.bgLockedSkinImgUrl = str;
    }

    public void setBgSkinImgUrl(String str) {
        this.bgSkinImgUrl = str;
    }

    public void setDisplayType(String str) {
        this.displayType = str;
    }

    public void setId(String str) {
        this.f3865id = str;
    }

    public void setRandomIndex(String str) {
        this.randomIndex = str;
    }

    public void setScratched(String str) {
        this.scratched = str;
    }

    public void setShowExpiryTimer(Boolean bool) {
        this.showExpiryTimer = bool;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setUnlockText(String str) {
        this.unlockText = str;
    }
}
