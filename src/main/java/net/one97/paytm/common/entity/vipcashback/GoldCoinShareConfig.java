package net.one97.paytm.common.entity.vipcashback;

import Zp.RFQ3AA8;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00011BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0005J\u0010\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003J\u0016\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003J\u0016\u0010 \u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003J\u001c\u0010!\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003H\u0002J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003JO\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00062"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/GoldCoinShareConfig;", "", "ctaText", "", "thresholdCashbackValue", "", "thresholdGoldCoinValue", "referralShareMsgGoldcoin", "referralShareMsgCashback", "referralShareImage", "shareChannel", "Lnet/one97/paytm/common/entity/vipcashback/ShareChannel;", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/vipcashback/ShareChannel;)V", "getCtaText", "()Ljava/lang/String;", "getThresholdCashbackValue", "()I", "getThresholdGoldCoinValue", "getReferralShareMsgGoldcoin", "getReferralShareMsgCashback", "getReferralShareImage", "getShareChannel", "()Lnet/one97/paytm/common/entity/vipcashback/ShareChannel;", "referralShareImageUrl", "goldCoinShareThreshold", "cashbackShareThreshold", "shareThresholdFor", "redemptionType", "buildGoldCoinShareMessage", "amount", "referralLink", "buildCashbackShareMessage", "replacePlaceholder", "key", "value", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "Companion", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GoldCoinShareConfig {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEFAULT_MSG_CASHBACK = "Not gonna lie, I'm shocked won ₹{TOTAL_WINNING} on Paytm, way more than usual amount! Try your luck on Paytm {referral_link}";
    private static final String DEFAULT_MSG_GOLDCOIN = "Just got {TOTAL_WINNING} Gold Coins. That's 10x more than usual, kya scene hai! Try your luck on Paytm: {REFERRAL_LINK}";
    private static final int DEFAULT_THRESHOLD_CASHBACK = 1;
    private static final int DEFAULT_THRESHOLD_GOLD_COIN = 1;
    public static final String SF_CUSTOM_TYPE_SC_REFERRAL_SHARE = "sc_referral_share";
    private static final String TAG = "GoldCoinShareConfig";

    @SerializedName("cta_text")
    private final String ctaText;

    @SerializedName("referral_share_image")
    private final String referralShareImage;

    @SerializedName("referral_share_msg_cashback")
    private final String referralShareMsgCashback;

    @SerializedName("referral_share_msg_goldcoin")
    private final String referralShareMsgGoldcoin;
    private final ShareChannel shareChannel;

    @SerializedName("thresholdCashbackValue")
    private final int thresholdCashbackValue;

    @SerializedName("thresholdGoldCoinValue")
    private final int thresholdGoldCoinValue;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0015\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0016H\u0002J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u001d\u001a\u00020\u001b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fJ\u0018\u0010!\u001a\u0004\u0018\u00010\r2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/GoldCoinShareConfig$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "SF_CUSTOM_TYPE_SC_REFERRAL_SHARE", "DEFAULT_THRESHOLD_CASHBACK", "", "DEFAULT_THRESHOLD_GOLD_COIN", "DEFAULT_MSG_GOLDCOIN", "DEFAULT_MSG_CASHBACK", "default", "Lnet/one97/paytm/common/entity/vipcashback/GoldCoinShareConfig;", "fromReferralData", "value", "fromReferralDataJson", "json", "fromWidgetProperties", "propertiesMap", "fromReferralDataMap", Item.CTA_URL_TYPE_MAP, "", "readProperty", "key", "readStringProperty", "parseShareChannelName", "Lnet/one97/paytm/common/entity/vipcashback/ShareChannel;", "name", "parseShareChannelFromItems", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "fromStorefrontWidgets", "widgets", "", "Lnet/one97/storefront/modal/sfcommon/View;", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final GoldCoinShareConfig fromReferralDataMap(Map<?, ?> map) {
            try {
                return (GoldCoinShareConfig) new Gson().fromJson(new Gson().toJson(map), GoldCoinShareConfig.class);
            } catch (Exception unused) {
                return null;
            }
        }

        private final Object readProperty(Object propertiesMap, String key) {
            try {
                return propertiesMap.getClass().getMethod(CJRConstants.KEY_ACTION_GET, String.class).invoke(propertiesMap, key);
            } catch (Exception unused) {
                return null;
            }
        }

        private final String readStringProperty(Object propertiesMap, String key) {
            try {
                Object objInvoke = propertiesMap.getClass().getMethod("getString", String.class).invoke(propertiesMap, key);
                if (objInvoke instanceof String) {
                    return (String) objInvoke;
                }
                return null;
            } catch (Exception unused) {
                Object property = readProperty(propertiesMap, key);
                if (property instanceof String) {
                    return (String) property;
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final GoldCoinShareConfig m1959default() {
            return new GoldCoinShareConfig(null, 0, 0, null, null, null, null, 127, null);
        }

        public final GoldCoinShareConfig fromReferralData(Object value) {
            if (value == null) {
                return null;
            }
            if (value instanceof GoldCoinShareConfig) {
                return (GoldCoinShareConfig) value;
            }
            if (value instanceof String) {
                return fromReferralDataJson((String) value);
            }
            return value instanceof Map ? fromReferralDataMap((Map) value) : fromReferralDataJson(new Gson().toJson(value));
        }

        public final GoldCoinShareConfig fromReferralDataJson(String json) {
            if (json != null && !StringsKt.isBlank(json)) {
                try {
                    return (GoldCoinShareConfig) new Gson().fromJson(json, GoldCoinShareConfig.class);
                } catch (Exception unused) {
                }
            }
            return null;
        }

        public final GoldCoinShareConfig fromStorefrontWidgets(Iterable<? extends View> widgets) {
            if (widgets != null) {
                for (View view : widgets) {
                    if (Intrinsics.areEqual(view.getType(), "custom")) {
                        SFJsonObject propertiesMap = view.getPropertiesMap();
                        if (Intrinsics.areEqual(propertiesMap != null ? propertiesMap.getOrDefault((Object) "custom_type", (Object) "") : null, GoldCoinShareConfig.SF_CUSTOM_TYPE_SC_REFERRAL_SHARE)) {
                            Companion companion = GoldCoinShareConfig.INSTANCE;
                            GoldCoinShareConfig goldCoinShareConfigFromWidgetProperties = companion.fromWidgetProperties(view.getPropertiesMap());
                            if (goldCoinShareConfigFromWidgetProperties == null) {
                                return null;
                            }
                            return GoldCoinShareConfig.copy$default(goldCoinShareConfigFromWidgetProperties, null, 0, 0, null, null, null, companion.parseShareChannelFromItems(view.getItems()), 63, null);
                        }
                    }
                }
            }
            return null;
        }

        public final GoldCoinShareConfig fromWidgetProperties(Object propertiesMap) {
            if (propertiesMap == null) {
                return null;
            }
            GoldCoinShareConfig goldCoinShareConfigFromReferralData = fromReferralData(propertiesMap instanceof Map ? ((Map) propertiesMap).get("referralData") : readProperty(propertiesMap, "referralData"));
            return goldCoinShareConfigFromReferralData == null ? fromReferralDataJson(readStringProperty(propertiesMap, "referralData")) : goldCoinShareConfigFromReferralData;
        }

        public final ShareChannel parseShareChannelFromItems(List<? extends Item> items) {
            Item item;
            return parseShareChannelName((items == null || (item = (Item) CollectionsKt.firstOrNull((List) items)) == null) ? null : item.getmName());
        }

        public final ShareChannel parseShareChannelName(String name) {
            String string = name != null ? StringsKt.trim((CharSequence) name).toString() : null;
            if (Intrinsics.areEqual(string, "1")) {
                return ShareChannel.WHATSAPP;
            }
            return Intrinsics.areEqual(string, "2") ? ShareChannel.OS_SHEET : ShareChannel.DEFAULT;
        }

        private Companion() {
        }
    }

    public GoldCoinShareConfig() {
        this(null, 0, 0, null, null, null, null, 127, null);
    }

    public static /* synthetic */ GoldCoinShareConfig copy$default(GoldCoinShareConfig goldCoinShareConfig, String str, int i10, int i11, String str2, String str3, String str4, ShareChannel shareChannel, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = goldCoinShareConfig.ctaText;
        }
        if ((i12 & 2) != 0) {
            i10 = goldCoinShareConfig.thresholdCashbackValue;
        }
        if ((i12 & 4) != 0) {
            i11 = goldCoinShareConfig.thresholdGoldCoinValue;
        }
        if ((i12 & 8) != 0) {
            str2 = goldCoinShareConfig.referralShareMsgGoldcoin;
        }
        if ((i12 & 16) != 0) {
            str3 = goldCoinShareConfig.referralShareMsgCashback;
        }
        if ((i12 & 32) != 0) {
            str4 = goldCoinShareConfig.referralShareImage;
        }
        if ((i12 & 64) != 0) {
            shareChannel = goldCoinShareConfig.shareChannel;
        }
        String str5 = str4;
        ShareChannel shareChannel2 = shareChannel;
        String str6 = str3;
        int i13 = i11;
        return goldCoinShareConfig.copy(str, i10, i13, str2, str6, str5, shareChannel2);
    }

    private final String replacePlaceholder(String str, String str2, String str3) {
        return StringsKt.replace(str, "{" + str2 + "}", str3, true);
    }

    public final String buildCashbackShareMessage(String amount, String referralLink) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(referralLink, "referralLink");
        return replacePlaceholder(replacePlaceholder(replacePlaceholder(this.referralShareMsgCashback, "TOTAL_WINNING", amount), "REFERRAL_LINK", referralLink), "referral_link", referralLink);
    }

    public final String buildGoldCoinShareMessage(String amount, String referralLink) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(referralLink, "referralLink");
        return replacePlaceholder(replacePlaceholder(replacePlaceholder(replacePlaceholder(this.referralShareMsgGoldcoin, "GOLD_COIN_WON", amount), "TOTAL_WINNING", amount), "REFERRAL_LINK", referralLink), "referral_link", referralLink);
    }

    /* JADX INFO: renamed from: cashbackShareThreshold, reason: from getter */
    public final int getThresholdCashbackValue() {
        return this.thresholdCashbackValue;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    public final int component2() {
        return this.thresholdCashbackValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getThresholdGoldCoinValue() {
        return this.thresholdGoldCoinValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReferralShareMsgGoldcoin() {
        return this.referralShareMsgGoldcoin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReferralShareMsgCashback() {
        return this.referralShareMsgCashback;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReferralShareImage() {
        return this.referralShareImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ShareChannel getShareChannel() {
        return this.shareChannel;
    }

    public final GoldCoinShareConfig copy(String ctaText, int thresholdCashbackValue, int thresholdGoldCoinValue, String referralShareMsgGoldcoin, String referralShareMsgCashback, String referralShareImage, ShareChannel shareChannel) {
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(referralShareMsgGoldcoin, "referralShareMsgGoldcoin");
        Intrinsics.checkNotNullParameter(referralShareMsgCashback, "referralShareMsgCashback");
        Intrinsics.checkNotNullParameter(referralShareImage, "referralShareImage");
        Intrinsics.checkNotNullParameter(shareChannel, "shareChannel");
        return new GoldCoinShareConfig(ctaText, thresholdCashbackValue, thresholdGoldCoinValue, referralShareMsgGoldcoin, referralShareMsgCashback, referralShareImage, shareChannel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoldCoinShareConfig)) {
            return false;
        }
        GoldCoinShareConfig goldCoinShareConfig = (GoldCoinShareConfig) other;
        return Intrinsics.areEqual(this.ctaText, goldCoinShareConfig.ctaText) && this.thresholdCashbackValue == goldCoinShareConfig.thresholdCashbackValue && this.thresholdGoldCoinValue == goldCoinShareConfig.thresholdGoldCoinValue && Intrinsics.areEqual(this.referralShareMsgGoldcoin, goldCoinShareConfig.referralShareMsgGoldcoin) && Intrinsics.areEqual(this.referralShareMsgCashback, goldCoinShareConfig.referralShareMsgCashback) && Intrinsics.areEqual(this.referralShareImage, goldCoinShareConfig.referralShareImage) && this.shareChannel == goldCoinShareConfig.shareChannel;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getReferralShareImage() {
        return this.referralShareImage;
    }

    public final String getReferralShareMsgCashback() {
        return this.referralShareMsgCashback;
    }

    public final String getReferralShareMsgGoldcoin() {
        return this.referralShareMsgGoldcoin;
    }

    public final ShareChannel getShareChannel() {
        return this.shareChannel;
    }

    public final int getThresholdCashbackValue() {
        return this.thresholdCashbackValue;
    }

    public final int getThresholdGoldCoinValue() {
        return this.thresholdGoldCoinValue;
    }

    public final int goldCoinShareThreshold() {
        return this.thresholdGoldCoinValue;
    }

    public int hashCode() {
        return (((((((((((this.ctaText.hashCode() * 31) + Integer.hashCode(this.thresholdCashbackValue)) * 31) + Integer.hashCode(this.thresholdGoldCoinValue)) * 31) + this.referralShareMsgGoldcoin.hashCode()) * 31) + this.referralShareMsgCashback.hashCode()) * 31) + this.referralShareImage.hashCode()) * 31) + this.shareChannel.hashCode();
    }

    public final String referralShareImageUrl() {
        String str = this.referralShareImage;
        if (StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final int shareThresholdFor(String redemptionType) {
        if (Intrinsics.areEqual(redemptionType, "GOLDCOINS")) {
            return this.thresholdGoldCoinValue;
        }
        RFQ3AA8.N1vNRFSd.MY3jR mY3jR = RFQ3AA8.N1vNRFSd.eszJ2B0a;
        return (Intrinsics.areEqual(redemptionType, mY3jR.eszJ2B0a()) || Intrinsics.areEqual(redemptionType, mY3jR.osx7Pl0E()) || Intrinsics.areEqual(redemptionType, "UPI") || Intrinsics.areEqual(redemptionType, "PPBL") || Intrinsics.areEqual(redemptionType, "GV_CASHBACK") || Intrinsics.areEqual(redemptionType, "PG_CASHBACK")) ? this.thresholdCashbackValue : IntCompanionObject.MAX_VALUE;
    }

    public GoldCoinShareConfig(String ctaText, int i10, int i11, String referralShareMsgGoldcoin, String referralShareMsgCashback, String referralShareImage, ShareChannel shareChannel) {
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(referralShareMsgGoldcoin, "referralShareMsgGoldcoin");
        Intrinsics.checkNotNullParameter(referralShareMsgCashback, "referralShareMsgCashback");
        Intrinsics.checkNotNullParameter(referralShareImage, "referralShareImage");
        Intrinsics.checkNotNullParameter(shareChannel, "shareChannel");
        this.ctaText = ctaText;
        this.thresholdCashbackValue = i10;
        this.thresholdGoldCoinValue = i11;
        this.referralShareMsgGoldcoin = referralShareMsgGoldcoin;
        this.referralShareMsgCashback = referralShareMsgCashback;
        this.referralShareImage = referralShareImage;
        this.shareChannel = shareChannel;
    }

    public String toString() {
        return "GoldCoinShareConfig(ctaText=" + this.ctaText + ", thresholdCashbackValue=" + this.thresholdCashbackValue + ", thresholdGoldCoinValue=" + this.thresholdGoldCoinValue + ", referralShareMsgGoldcoin=" + this.referralShareMsgGoldcoin + ", referralShareMsgCashback=" + this.referralShareMsgCashback + ", referralShareImage=" + this.referralShareImage + ", shareChannel=" + this.shareChannel + tqdchUKWAvwgVj.sxLYRoEu;
    }

    public /* synthetic */ GoldCoinShareConfig(String str, int i10, int i11, String str2, String str3, String str4, ShareChannel shareChannel, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? 1 : i10, (i12 & 4) != 0 ? 1 : i11, (i12 & 8) != 0 ? DEFAULT_MSG_GOLDCOIN : str2, (i12 & 16) != 0 ? DEFAULT_MSG_CASHBACK : str3, (i12 & 32) != 0 ? "" : str4, (i12 & 64) != 0 ? ShareChannel.DEFAULT : shareChannel);
    }
}
