package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00106\u001a\u00020\u0005H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR \u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR \u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\"\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010!\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\tR\"\u0010$\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u000fR \u0010'\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\tR\"\u0010*\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u000fR \u0010-\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR \u00100\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\tR \u00103\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0007\"\u0004\b5\u0010\t¨\u00067"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/GratificationScratchCardData;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "scratched", "", "getScratched", "()Ljava/lang/Boolean;", "setScratched", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "status", "getStatus", "setStatus", "displayType", "getDisplayType", "setDisplayType", "unlockText", "getUnlockText", "setUnlockText", "unlockTime", "", "getUnlockTime", "()Ljava/lang/Long;", "setUnlockTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "maxBonusAmount", "getMaxBonusAmount", "setMaxBonusAmount", "luckyDraw", "getLuckyDraw", "setLuckyDraw", "cardHeadline", "getCardHeadline", "setCardHeadline", "showExpiryTimer", "getShowExpiryTimer", "setShowExpiryTimer", "bgSkinImgUrl", "getBgSkinImgUrl", "setBgSkinImgUrl", "bgLockedSkinImgUrl", "getBgLockedSkinImgUrl", "setBgLockedSkinImgUrl", "headerStrip", "getHeaderStrip", "setHeaderStrip", "toString", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GratificationScratchCardData {
    public static final int $stable = 8;

    @SerializedName("bgLockedSkinImgUrl")
    private String bgLockedSkinImgUrl;

    @SerializedName("bgSkinImgUrl")
    private String bgSkinImgUrl;

    @SerializedName("cardHeadline")
    private String cardHeadline;

    @SerializedName("displayType")
    private String displayType;

    @SerializedName("headerStrip")
    private String headerStrip;

    @SerializedName("id")
    private String id;

    @SerializedName("luckyDraw")
    private Boolean luckyDraw;

    @SerializedName("maxBonusAmount")
    private String maxBonusAmount;

    @SerializedName("scratched")
    private Boolean scratched;

    @SerializedName("showExpiryTimer")
    private Boolean showExpiryTimer = Boolean.FALSE;

    @SerializedName("status")
    private String status;

    @SerializedName("unlockText")
    private String unlockText;

    @SerializedName("unlockTime")
    private Long unlockTime;

    public final String getBgLockedSkinImgUrl() {
        return this.bgLockedSkinImgUrl;
    }

    public final String getBgSkinImgUrl() {
        return this.bgSkinImgUrl;
    }

    public final String getCardHeadline() {
        return this.cardHeadline;
    }

    public final String getDisplayType() {
        return this.displayType;
    }

    public final String getHeaderStrip() {
        return this.headerStrip;
    }

    public final String getId() {
        return this.id;
    }

    public final Boolean getLuckyDraw() {
        return this.luckyDraw;
    }

    public final String getMaxBonusAmount() {
        return this.maxBonusAmount;
    }

    public final Boolean getScratched() {
        return this.scratched;
    }

    public final Boolean getShowExpiryTimer() {
        return this.showExpiryTimer;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getUnlockText() {
        return this.unlockText;
    }

    public final Long getUnlockTime() {
        return this.unlockTime;
    }

    public final void setBgLockedSkinImgUrl(String str) {
        this.bgLockedSkinImgUrl = str;
    }

    public final void setBgSkinImgUrl(String str) {
        this.bgSkinImgUrl = str;
    }

    public final void setCardHeadline(String str) {
        this.cardHeadline = str;
    }

    public final void setDisplayType(String str) {
        this.displayType = str;
    }

    public final void setHeaderStrip(String str) {
        this.headerStrip = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLuckyDraw(Boolean bool) {
        this.luckyDraw = bool;
    }

    public final void setMaxBonusAmount(String str) {
        this.maxBonusAmount = str;
    }

    public final void setScratched(Boolean bool) {
        this.scratched = bool;
    }

    public final void setShowExpiryTimer(Boolean bool) {
        this.showExpiryTimer = bool;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setUnlockText(String str) {
        this.unlockText = str;
    }

    public final void setUnlockTime(Long l10) {
        this.unlockTime = l10;
    }

    public String toString() {
        return "GratificationScratchCardData(id=" + this.id + ", scratched=" + this.scratched + ", status=" + this.status + ", displayType=" + this.displayType + ", unlockText=" + this.unlockText + ", unlockTime=" + this.unlockTime + ", maxBonusAmount=" + this.maxBonusAmount + ", luckyDraw=" + this.luckyDraw + ", cardHeadline=" + this.cardHeadline + ", showExpiryTimer=" + this.showExpiryTimer + ", bgSkinImgUrl=" + this.bgSkinImgUrl + ", bgLockedSkinImgUrl=" + this.bgLockedSkinImgUrl + ")";
    }
}
