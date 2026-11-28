package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b2\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR \u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR \u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR \u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR \u0010\"\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\"\u0010%\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)R \u0010+\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR \u0010.\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR \u00101\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR \u00104\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR \u00107\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR \u0010:\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR \u0010=\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR \u0010@\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR \u0010C\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR \u0010F\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR \u0010I\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR \u0010L\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR \u0010O\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR \u0010R\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR \u0010U\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\t¨\u0006X"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/MyVoucherDetailsResData;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "cta", "", "getCta", "()Ljava/lang/String;", "setCta", "(Ljava/lang/String;)V", "deeplink", "getDeeplink", "setDeeplink", "descriptionText", "getDescriptionText", "setDescriptionText", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "getIcon", "setIcon", "promocode", "getPromocode", "setPromocode", "savingsText", "getSavingsText", "setSavingsText", "status", "getStatus", "setStatus", "termsUrl", "getTermsUrl", "setTermsUrl", "usageText", "getUsageText", "setUsageText", "validity", "getValidity", "setValidity", "isExpireSoon", "", "()Ljava/lang/Boolean;", "setExpireSoon", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "bgImage", "getBgImage", "setBgImage", "earnedForText", "getEarnedForText", "setEarnedForText", "title", "getTitle", "setTitle", "redemptionType", "getRedemptionType", "setRedemptionType", "validFrom", "getValidFrom", "setValidFrom", "validUpto", "getValidUpto", "setValidUpto", SFMiYa.KEY_SECRET, "getSecret", "setSecret", "termsText", "getTermsText", "setTermsText", "redemptionTermsText", "getRedemptionTermsText", "setRedemptionTermsText", "winningText", "getWinningText", "setWinningText", "dealId", "getDealId", "setDealId", "product_id", "getProduct_id", "setProduct_id", "code", "getCode", "setCode", "clientId", "getClientId", "setClientId", "clientReferenceId", "getClientReferenceId", "setClientReferenceId", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyVoucherDetailsResData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("bgImage")
    private String bgImage;

    @SerializedName("clientId")
    private String clientId;

    @SerializedName("clientReferenceId")
    private String clientReferenceId;

    @SerializedName("code")
    private String code;

    @SerializedName("cta")
    private String cta;

    @SerializedName("dealId")
    private String dealId;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("descriptionText")
    private String descriptionText;

    @SerializedName("earnedForText")
    private String earnedForText;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private String icon;

    @SerializedName("isExpireSoon")
    private Boolean isExpireSoon;

    @SerializedName("product_id")
    private String product_id;

    @SerializedName("promocode")
    private String promocode;

    @SerializedName("redemptionTermsText")
    private String redemptionTermsText;

    @SerializedName("redemptionType")
    private String redemptionType;

    @SerializedName("savingsText")
    private String savingsText;

    @SerializedName(SFMiYa.KEY_SECRET)
    private String secret;

    @SerializedName("status")
    private String status;

    @SerializedName("termsText")
    private String termsText;

    @SerializedName("termsUrl")
    private String termsUrl;

    @SerializedName("title")
    private String title;

    @SerializedName("usageText")
    private String usageText;

    @SerializedName("validFrom")
    private String validFrom;

    @SerializedName("validUpto")
    private String validUpto;

    @SerializedName("validity")
    private String validity;

    @SerializedName("winningText")
    private String winningText;

    public final String getBgImage() {
        return this.bgImage;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientReferenceId() {
        return this.clientReferenceId;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getCta() {
        return this.cta;
    }

    public final String getDealId() {
        return this.dealId;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final String getEarnedForText() {
        return this.earnedForText;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getProduct_id() {
        return this.product_id;
    }

    public final String getPromocode() {
        return this.promocode;
    }

    public final String getRedemptionTermsText() {
        return this.redemptionTermsText;
    }

    public final String getRedemptionType() {
        return this.redemptionType;
    }

    public final String getSavingsText() {
        return this.savingsText;
    }

    public final String getSecret() {
        return this.secret;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTermsText() {
        return this.termsText;
    }

    public final String getTermsUrl() {
        return this.termsUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUsageText() {
        return this.usageText;
    }

    public final String getValidFrom() {
        return this.validFrom;
    }

    public final String getValidUpto() {
        return this.validUpto;
    }

    public final String getValidity() {
        return this.validity;
    }

    public final String getWinningText() {
        return this.winningText;
    }

    /* JADX INFO: renamed from: isExpireSoon, reason: from getter */
    public final Boolean getIsExpireSoon() {
        return this.isExpireSoon;
    }

    public final void setBgImage(String str) {
        this.bgImage = str;
    }

    public final void setClientId(String str) {
        this.clientId = str;
    }

    public final void setClientReferenceId(String str) {
        this.clientReferenceId = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setCta(String str) {
        this.cta = str;
    }

    public final void setDealId(String str) {
        this.dealId = str;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setDescriptionText(String str) {
        this.descriptionText = str;
    }

    public final void setEarnedForText(String str) {
        this.earnedForText = str;
    }

    public final void setExpireSoon(Boolean bool) {
        this.isExpireSoon = bool;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setProduct_id(String str) {
        this.product_id = str;
    }

    public final void setPromocode(String str) {
        this.promocode = str;
    }

    public final void setRedemptionTermsText(String str) {
        this.redemptionTermsText = str;
    }

    public final void setRedemptionType(String str) {
        this.redemptionType = str;
    }

    public final void setSavingsText(String str) {
        this.savingsText = str;
    }

    public final void setSecret(String str) {
        this.secret = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setTermsText(String str) {
        this.termsText = str;
    }

    public final void setTermsUrl(String str) {
        this.termsUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUsageText(String str) {
        this.usageText = str;
    }

    public final void setValidFrom(String str) {
        this.validFrom = str;
    }

    public final void setValidUpto(String str) {
        this.validUpto = str;
    }

    public final void setValidity(String str) {
        this.validity = str;
    }

    public final void setWinningText(String str) {
        this.winningText = str;
    }
}
