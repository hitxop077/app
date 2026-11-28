package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0003\b°\u0001\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010½\u0001\u001a\u00020\u0005H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR \u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR \u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR \u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR \u0010\"\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR \u0010%\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR \u0010(\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR \u0010+\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR \u0010.\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR \u00101\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR \u00104\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR \u00107\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR \u0010:\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR \u0010=\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR \u0010@\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR \u0010C\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR \u0010F\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR \u0010I\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR \u0010L\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR \u0010O\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR \u0010R\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR \u0010U\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR \u0010X\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR \u0010[\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR \u0010^\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR \u0010a\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR \u0010d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR \u0010g\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\tR \u0010j\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR \u0010m\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\tR \u0010p\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\tR \u0010s\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\tR \u0010v\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0007\"\u0004\bx\u0010\tR \u0010y\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0007\"\u0004\b{\u0010\tR \u0010|\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u0007\"\u0004\b~\u0010\tR\"\u0010\u007f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0007\"\u0005\b\u0081\u0001\u0010\tR#\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007\"\u0005\b\u0084\u0001\u0010\tR#\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u0007\"\u0005\b\u0087\u0001\u0010\tR#\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u0007\"\u0005\b\u008a\u0001\u0010\tR#\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u0007\"\u0005\b\u008d\u0001\u0010\tR#\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u0007\"\u0005\b\u0090\u0001\u0010\tR#\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010\u0007\"\u0005\b\u0093\u0001\u0010\tR#\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0007\"\u0005\b\u0096\u0001\u0010\tR#\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010\u0007\"\u0005\b\u0099\u0001\u0010\tR#\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010\u0007\"\u0005\b\u009c\u0001\u0010\tR#\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0001\u0010\u0007\"\u0005\b\u009f\u0001\u0010\tR#\u0010 \u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¡\u0001\u0010\u0007\"\u0005\b¢\u0001\u0010\tR#\u0010£\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0001\u0010\u0007\"\u0005\b¥\u0001\u0010\tR#\u0010¦\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b§\u0001\u0010\u0007\"\u0005\b¨\u0001\u0010\tR#\u0010©\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bª\u0001\u0010\u0007\"\u0005\b«\u0001\u0010\tR#\u0010¬\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010\u0007\"\u0005\b®\u0001\u0010\tR#\u0010¯\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0001\u0010\u0007\"\u0005\b±\u0001\u0010\tR#\u0010²\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b³\u0001\u0010\u0007\"\u0005\b´\u0001\u0010\tR#\u0010µ\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0001\u0010\u0007\"\u0005\b·\u0001\u0010\tR%\u0010¸\u0001\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001¨\u0006¾\u0001"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/GratificationDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "redemptionType", "", "getRedemptionType", "()Ljava/lang/String;", "setRedemptionType", "(Ljava/lang/String;)V", "source", "getSource", "setSource", "scratchCardData", "Lnet/one97/paytm/common/entity/vipcashback/GratificationScratchCardData;", "getScratchCardData", "()Lnet/one97/paytm/common/entity/vipcashback/GratificationScratchCardData;", "setScratchCardData", "(Lnet/one97/paytm/common/entity/vipcashback/GratificationScratchCardData;)V", "frontendRedemptionType", "getFrontendRedemptionType", "setFrontendRedemptionType", "redemptionText", "getRedemptionText", "setRedemptionText", "earnedForText", "getEarnedForText", "setEarnedForText", "bonusAmount", "getBonusAmount", "setBonusAmount", "redemptionIconUrl", "getRedemptionIconUrl", "setRedemptionIconUrl", "redemptionCtaDeeplink", "getRedemptionCtaDeeplink", "setRedemptionCtaDeeplink", "redemptionCtaText", "getRedemptionCtaText", "setRedemptionCtaText", "winningTitle", "getWinningTitle", "setWinningTitle", "progressText", "getProgressText", "setProgressText", "collectibleDisplayType", "getCollectibleDisplayType", "setCollectibleDisplayType", "sgBackgroundImageUrl", "getSgBackgroundImageUrl", "setSgBackgroundImageUrl", "sgBackgroundOverlay", "getSgBackgroundOverlay", "setSgBackgroundOverlay", "sgOfferTitle", "getSgOfferTitle", "setSgOfferTitle", "sgUnlockText", "getSgUnlockText", "setSgUnlockText", "groupId", "getGroupId", "setGroupId", "dealValue", "getDealValue", "setDealValue", "dealBrand", "getDealBrand", "setDealBrand", "earnedText", "getEarnedText", "setEarnedText", "loyaltyTier", "getLoyaltyTier", "setLoyaltyTier", "type", "getType", "setType", "txnId", "getTxnId", "setTxnId", "txnSource", "getTxnSource", "setTxnSource", SDKConstants.KEY_REFERENCE_ID, "getReferenceId", "setReferenceId", "brandDesc", "getBrandDesc", "setBrandDesc", "brandDescImg", "getBrandDescImg", "setBrandDescImg", "bgImageUrl", "getBgImageUrl", "setBgImageUrl", "dealId", "getDealId", "setDealId", "validityText", "getValidityText", "setValidityText", "wbMinOrderAmount", "getWbMinOrderAmount", "setWbMinOrderAmount", "wbMinOrderAmountImg", "getWbMinOrderAmountImg", "setWbMinOrderAmountImg", "wbSaleAcceptance", "getWbSaleAcceptance", "setWbSaleAcceptance", "wbSaleAcceptanceImg", "getWbSaleAcceptanceImg", "setWbSaleAcceptanceImg", "wbApplicability", "getWbApplicability", "setWbApplicability", "wbApplicabilityImg", "getWbApplicabilityImg", "setWbApplicabilityImg", "wbUsageCondition", "getWbUsageCondition", "setWbUsageCondition", "wbUsageConditionImg", "getWbUsageConditionImg", "setWbUsageConditionImg", "clientId", "getClientId", "setClientId", "clientReferenceId", "getClientReferenceId", "setClientReferenceId", "bgColorCode", "getBgColorCode", "setBgColorCode", "crossPromoText", "getCrossPromoText", "setCrossPromoText", "crossPromoUsageText", "getCrossPromoUsageText", "setCrossPromoUsageText", "crossPromoSiteId", "getCrossPromoSiteId", "setCrossPromoSiteId", "crossPromocodeIcon", "getCrossPromocodeIcon", "setCrossPromocodeIcon", "backgroundImage", "getBackgroundImage", "setBackgroundImage", "voucherName", "getVoucherName", "setVoucherName", SDKConstants.OFFER_ID, "getOfferId", "setOfferId", "logo", "getLogo", "setLogo", "winningText", "getWinningText", "setWinningText", "winningSubText", "getWinningSubText", "setWinningSubText", "descriptiveImageUrl", "getDescriptiveImageUrl", "setDescriptiveImageUrl", "deeplink", "getDeeplink", "setDeeplink", "ctaText", "getCtaText", "setCtaText", SFMiYa.FAV_PRODUCT_ID, "getProductId", "setProductId", "sgCTAText", "getSgCTAText", "setSgCTAText", "sgCTADeeplink", "getSgCTADeeplink", "setSgCTADeeplink", "childItem", "getChildItem", "()Lnet/one97/paytm/common/entity/vipcashback/GratificationDataModel;", "setChildItem", "(Lnet/one97/paytm/common/entity/vipcashback/GratificationDataModel;)V", "toString", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GratificationDataModel extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("backgroundImage")
    private String backgroundImage;

    @SerializedName("bgColorCode")
    private String bgColorCode;

    @SerializedName("bgImageUrl")
    private String bgImageUrl;

    @SerializedName("bonusAmount")
    private String bonusAmount;

    @SerializedName("brandDesc")
    private String brandDesc;

    @SerializedName("brandDescImg")
    private String brandDescImg;

    @SerializedName("childItem")
    private GratificationDataModel childItem;

    @SerializedName("clientId")
    private String clientId;

    @SerializedName("clientReferenceId")
    private String clientReferenceId;

    @SerializedName("collectibleDisplayType")
    private String collectibleDisplayType;

    @SerializedName("crossPromoSiteId")
    private String crossPromoSiteId;

    @SerializedName("crossPromoText")
    private String crossPromoText;

    @SerializedName("crossPromoUsageText")
    private String crossPromoUsageText;

    @SerializedName("crossPromocodeIcon")
    private String crossPromocodeIcon;

    @SerializedName("ctaText")
    private String ctaText;

    @SerializedName("dealBrand")
    private String dealBrand;

    @SerializedName("dealId")
    private String dealId;

    @SerializedName("dealValue")
    private String dealValue;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("descriptiveImageUrl")
    private String descriptiveImageUrl;

    @SerializedName("earnedForText")
    private String earnedForText;

    @SerializedName("earnedText")
    private String earnedText;

    @SerializedName("frontendRedemptionType")
    private String frontendRedemptionType;

    @SerializedName("groupId")
    private String groupId;

    @SerializedName("logo")
    private String logo;

    @SerializedName("loyaltyTier")
    private String loyaltyTier;

    @SerializedName(SDKConstants.OFFER_ID)
    private String offerId;

    @SerializedName(SFMiYa.FAV_PRODUCT_ID)
    private String productId;

    @SerializedName("progressText")
    private String progressText;

    @SerializedName("redemptionCtaDeeplink")
    private String redemptionCtaDeeplink;

    @SerializedName("redemptionCtaText")
    private String redemptionCtaText;

    @SerializedName("redemptionIconUrl")
    private String redemptionIconUrl;

    @SerializedName("redemptionText")
    private String redemptionText;

    @SerializedName("redemptionType")
    private String redemptionType;

    @SerializedName(SDKConstants.KEY_REFERENCE_ID)
    private String referenceId;

    @SerializedName("scratchCardData")
    private GratificationScratchCardData scratchCardData;

    @SerializedName("sgBackgroundImageUrl")
    private String sgBackgroundImageUrl;

    @SerializedName("sgBackgroundOverlay")
    private String sgBackgroundOverlay;

    @SerializedName("sgCTADeeplink")
    private String sgCTADeeplink;

    @SerializedName("sgCTAText")
    private String sgCTAText;

    @SerializedName("sgOfferTitle")
    private String sgOfferTitle;

    @SerializedName("sgUnlockText")
    private String sgUnlockText;

    @SerializedName("source")
    private String source;

    @SerializedName("txnId")
    private String txnId;

    @SerializedName("txnSource")
    private String txnSource;

    @SerializedName("type")
    private String type;

    @SerializedName("validityText")
    private String validityText;

    @SerializedName("voucherName")
    private String voucherName;

    @SerializedName("wbApplicability")
    private String wbApplicability;

    @SerializedName("wbApplicabilityImg")
    private String wbApplicabilityImg;

    @SerializedName("wbMinOrderAmount")
    private String wbMinOrderAmount;

    @SerializedName("wbMinOrderAmountImg")
    private String wbMinOrderAmountImg;

    @SerializedName("wbSaleAcceptance")
    private String wbSaleAcceptance;

    @SerializedName("wbSaleAcceptanceImg")
    private String wbSaleAcceptanceImg;

    @SerializedName("wbUsageCondition")
    private String wbUsageCondition;

    @SerializedName("wbUsageConditionImg")
    private String wbUsageConditionImg;

    @SerializedName("winningSubText")
    private String winningSubText;

    @SerializedName("winningText")
    private String winningText;

    @SerializedName("winningTitle")
    private String winningTitle;

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getBgColorCode() {
        return this.bgColorCode;
    }

    public final String getBgImageUrl() {
        return this.bgImageUrl;
    }

    public final String getBonusAmount() {
        return this.bonusAmount;
    }

    public final String getBrandDesc() {
        return this.brandDesc;
    }

    public final String getBrandDescImg() {
        return this.brandDescImg;
    }

    public final GratificationDataModel getChildItem() {
        return this.childItem;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getClientReferenceId() {
        return this.clientReferenceId;
    }

    public final String getCollectibleDisplayType() {
        return this.collectibleDisplayType;
    }

    public final String getCrossPromoSiteId() {
        return this.crossPromoSiteId;
    }

    public final String getCrossPromoText() {
        return this.crossPromoText;
    }

    public final String getCrossPromoUsageText() {
        return this.crossPromoUsageText;
    }

    public final String getCrossPromocodeIcon() {
        return this.crossPromocodeIcon;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getDealBrand() {
        return this.dealBrand;
    }

    public final String getDealId() {
        return this.dealId;
    }

    public final String getDealValue() {
        return this.dealValue;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDescriptiveImageUrl() {
        return this.descriptiveImageUrl;
    }

    public final String getEarnedForText() {
        return this.earnedForText;
    }

    public final String getEarnedText() {
        return this.earnedText;
    }

    public final String getFrontendRedemptionType() {
        return this.frontendRedemptionType;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getLoyaltyTier() {
        return this.loyaltyTier;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProgressText() {
        return this.progressText;
    }

    public final String getRedemptionCtaDeeplink() {
        return this.redemptionCtaDeeplink;
    }

    public final String getRedemptionCtaText() {
        return this.redemptionCtaText;
    }

    public final String getRedemptionIconUrl() {
        return this.redemptionIconUrl;
    }

    public final String getRedemptionText() {
        return this.redemptionText;
    }

    public final String getRedemptionType() {
        return this.redemptionType;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final GratificationScratchCardData getScratchCardData() {
        return this.scratchCardData;
    }

    public final String getSgBackgroundImageUrl() {
        return this.sgBackgroundImageUrl;
    }

    public final String getSgBackgroundOverlay() {
        return this.sgBackgroundOverlay;
    }

    public final String getSgCTADeeplink() {
        return this.sgCTADeeplink;
    }

    public final String getSgCTAText() {
        return this.sgCTAText;
    }

    public final String getSgOfferTitle() {
        return this.sgOfferTitle;
    }

    public final String getSgUnlockText() {
        return this.sgUnlockText;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getTxnSource() {
        return this.txnSource;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValidityText() {
        return this.validityText;
    }

    public final String getVoucherName() {
        return this.voucherName;
    }

    public final String getWbApplicability() {
        return this.wbApplicability;
    }

    public final String getWbApplicabilityImg() {
        return this.wbApplicabilityImg;
    }

    public final String getWbMinOrderAmount() {
        return this.wbMinOrderAmount;
    }

    public final String getWbMinOrderAmountImg() {
        return this.wbMinOrderAmountImg;
    }

    public final String getWbSaleAcceptance() {
        return this.wbSaleAcceptance;
    }

    public final String getWbSaleAcceptanceImg() {
        return this.wbSaleAcceptanceImg;
    }

    public final String getWbUsageCondition() {
        return this.wbUsageCondition;
    }

    public final String getWbUsageConditionImg() {
        return this.wbUsageConditionImg;
    }

    public final String getWinningSubText() {
        return this.winningSubText;
    }

    public final String getWinningText() {
        return this.winningText;
    }

    public final String getWinningTitle() {
        return this.winningTitle;
    }

    public final void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public final void setBgColorCode(String str) {
        this.bgColorCode = str;
    }

    public final void setBgImageUrl(String str) {
        this.bgImageUrl = str;
    }

    public final void setBonusAmount(String str) {
        this.bonusAmount = str;
    }

    public final void setBrandDesc(String str) {
        this.brandDesc = str;
    }

    public final void setBrandDescImg(String str) {
        this.brandDescImg = str;
    }

    public final void setChildItem(GratificationDataModel gratificationDataModel) {
        this.childItem = gratificationDataModel;
    }

    public final void setClientId(String str) {
        this.clientId = str;
    }

    public final void setClientReferenceId(String str) {
        this.clientReferenceId = str;
    }

    public final void setCollectibleDisplayType(String str) {
        this.collectibleDisplayType = str;
    }

    public final void setCrossPromoSiteId(String str) {
        this.crossPromoSiteId = str;
    }

    public final void setCrossPromoText(String str) {
        this.crossPromoText = str;
    }

    public final void setCrossPromoUsageText(String str) {
        this.crossPromoUsageText = str;
    }

    public final void setCrossPromocodeIcon(String str) {
        this.crossPromocodeIcon = str;
    }

    public final void setCtaText(String str) {
        this.ctaText = str;
    }

    public final void setDealBrand(String str) {
        this.dealBrand = str;
    }

    public final void setDealId(String str) {
        this.dealId = str;
    }

    public final void setDealValue(String str) {
        this.dealValue = str;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setDescriptiveImageUrl(String str) {
        this.descriptiveImageUrl = str;
    }

    public final void setEarnedForText(String str) {
        this.earnedForText = str;
    }

    public final void setEarnedText(String str) {
        this.earnedText = str;
    }

    public final void setFrontendRedemptionType(String str) {
        this.frontendRedemptionType = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setLogo(String str) {
        this.logo = str;
    }

    public final void setLoyaltyTier(String str) {
        this.loyaltyTier = str;
    }

    public final void setOfferId(String str) {
        this.offerId = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setProgressText(String str) {
        this.progressText = str;
    }

    public final void setRedemptionCtaDeeplink(String str) {
        this.redemptionCtaDeeplink = str;
    }

    public final void setRedemptionCtaText(String str) {
        this.redemptionCtaText = str;
    }

    public final void setRedemptionIconUrl(String str) {
        this.redemptionIconUrl = str;
    }

    public final void setRedemptionText(String str) {
        this.redemptionText = str;
    }

    public final void setRedemptionType(String str) {
        this.redemptionType = str;
    }

    public final void setReferenceId(String str) {
        this.referenceId = str;
    }

    public final void setScratchCardData(GratificationScratchCardData gratificationScratchCardData) {
        this.scratchCardData = gratificationScratchCardData;
    }

    public final void setSgBackgroundImageUrl(String str) {
        this.sgBackgroundImageUrl = str;
    }

    public final void setSgBackgroundOverlay(String str) {
        this.sgBackgroundOverlay = str;
    }

    public final void setSgCTADeeplink(String str) {
        this.sgCTADeeplink = str;
    }

    public final void setSgCTAText(String str) {
        this.sgCTAText = str;
    }

    public final void setSgOfferTitle(String str) {
        this.sgOfferTitle = str;
    }

    public final void setSgUnlockText(String str) {
        this.sgUnlockText = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTxnId(String str) {
        this.txnId = str;
    }

    public final void setTxnSource(String str) {
        this.txnSource = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setValidityText(String str) {
        this.validityText = str;
    }

    public final void setVoucherName(String str) {
        this.voucherName = str;
    }

    public final void setWbApplicability(String str) {
        this.wbApplicability = str;
    }

    public final void setWbApplicabilityImg(String str) {
        this.wbApplicabilityImg = str;
    }

    public final void setWbMinOrderAmount(String str) {
        this.wbMinOrderAmount = str;
    }

    public final void setWbMinOrderAmountImg(String str) {
        this.wbMinOrderAmountImg = str;
    }

    public final void setWbSaleAcceptance(String str) {
        this.wbSaleAcceptance = str;
    }

    public final void setWbSaleAcceptanceImg(String str) {
        this.wbSaleAcceptanceImg = str;
    }

    public final void setWbUsageCondition(String str) {
        this.wbUsageCondition = str;
    }

    public final void setWbUsageConditionImg(String str) {
        this.wbUsageConditionImg = str;
    }

    public final void setWinningSubText(String str) {
        this.winningSubText = str;
    }

    public final void setWinningText(String str) {
        this.winningText = str;
    }

    public final void setWinningTitle(String str) {
        this.winningTitle = str;
    }

    public String toString() {
        return "GratificationDataModel(redemptionType=" + this.redemptionType + ", source=" + this.source + ", scratchCardData=" + this.scratchCardData + ", frontendRedemptionType=" + this.frontendRedemptionType + ", redemptionText=" + this.redemptionText + ", earnedForText=" + this.earnedForText + ", bonusAmount=" + this.bonusAmount + ", redemptionIconUrl=" + this.redemptionIconUrl + ", redemptionCtaDeeplink=" + this.redemptionCtaDeeplink + ", redemptionCtaText=" + this.redemptionCtaText + ", winningTitle=" + this.winningTitle + ", progressText=" + this.progressText + ", collectibleDisplayType=" + this.collectibleDisplayType + ", sgBackgroundImageUrl=" + this.sgBackgroundImageUrl + ", sgBackgroundOverlay=" + this.sgBackgroundOverlay + ", sgOfferTitle=" + this.sgOfferTitle + ", sgUnlockText=" + this.sgUnlockText + ", groupId=" + this.groupId + ", dealValue=" + this.dealValue + ", dealBrand=" + this.dealBrand + ", earnedText=" + this.earnedText + ", loyaltyTier=" + this.loyaltyTier + ", type=" + this.type + ", txnId=" + this.txnId + ", txnSource=" + this.txnSource + ", referenceId=" + this.referenceId + ", brandDesc=" + this.brandDesc + ", brandDescImg=" + this.brandDescImg + ", bgImageUrl=" + this.bgImageUrl + ", dealId=" + this.dealId + ", validityText=" + this.validityText + ", wbMinOrderAmount=" + this.wbMinOrderAmount + ", wbMinOrderAmountImg=" + this.wbMinOrderAmountImg + ", wbSaleAcceptance=" + this.wbSaleAcceptance + ", wbSaleAcceptanceImg=" + this.wbSaleAcceptanceImg + ", wbApplicability=" + this.wbApplicability + ", wbApplicabilityImg=" + this.wbApplicabilityImg + ", wbUsageCondition=" + this.wbUsageCondition + ", wbUsageConditionImg=" + this.wbUsageConditionImg + ", clientId=" + this.clientId + ", clientReferenceId=" + this.clientReferenceId + ", bgColorCode=" + this.bgColorCode + ", childItem=" + this.childItem + ")";
    }
}
