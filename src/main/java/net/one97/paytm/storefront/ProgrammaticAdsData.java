package net.one97.paytm.storefront;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: renamed from: net.one97.paytm.storefront.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001Bý\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010\u001dJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0012\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b'\u0010\u001dJ\u0018\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b*\u0010\u001dJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b+\u0010\u001dJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b.\u0010)J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b/\u0010)J\u0012\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b0\u0010\u001dJ\u0012\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b1\u0010\u001dJ\u0012\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b2\u0010\u001dJ\u0012\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b3\u0010\u001dJ\u0012\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b4\u0010\u001dJ\u0086\u0002\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b7\u0010\u001dJ\u0010\u00108\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010:HÖ\u0003¢\u0006\u0004\b=\u0010>R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010?\u001a\u0004\bA\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\bB\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bD\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010C\u001a\u0004\bE\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010F\u001a\u0004\bG\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010C\u001a\u0004\bH\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010C\u001a\u0004\bI\u0010\u001dR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010J\u001a\u0004\bK\u0010)R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010C\u001a\u0004\bL\u0010\u001dR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010C\u001a\u0004\bM\u0010\u001dR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010N\u001a\u0004\bO\u0010-R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\bP\u0010)R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010J\u001a\u0004\bQ\u0010)R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010C\u001a\u0004\bR\u0010\u001dR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010C\u001a\u0004\bS\u0010\u001dR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010C\u001a\u0004\bT\u0010\u001dR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010C\u001a\u0004\bU\u0010\u001dR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010C\u001a\u0004\bV\u0010\u001d¨\u0006W"}, d2 = {"Lnet/one97/paytm/storefront/HicDZW;", "Ljava/io/Serializable;", "", "id", "viewId", "slotPosition", "", "adsSelectionId", "dealId", "", SFConstants.COST, "adType", "adSource", "", "noInterceptUrls", "dealType", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "Lnet/one97/paytm/storefront/MY3jR;", "adContent", "impressionTrackers", "clickTrackers", "retailerName", "advertiserName", "criteoCampaignId", "brandName", "criteoProductId", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/storefront/MY3jR;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDspData", "()Ljava/lang/String;", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Double;", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "component11", "component12", "()Lnet/one97/paytm/storefront/MY3jR;", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/storefront/MY3jR;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/storefront/HicDZW;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getId", "getViewId", "getSlotPosition", "Ljava/lang/String;", "getAdsSelectionId", "getDealId", "Ljava/lang/Double;", "getCost", "getAdType", "getAdSource", "Ljava/util/List;", "getNoInterceptUrls", "getDealType", "getUrlType", "Lnet/one97/paytm/storefront/MY3jR;", "getAdContent", "getImpressionTrackers", "getClickTrackers", "getRetailerName", "getAdvertiserName", "getCriteoCampaignId", "getBrandName", "getCriteoProductId", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProgrammaticAdsData implements Serializable {
    public static final int $stable = 8;

    @SerializedName("ad_content")
    private final AdContent adContent;

    @SerializedName("ad_source")
    private final String adSource;

    @SerializedName(AdRevenueScheme.AD_TYPE)
    private final String adType;

    @SerializedName("ads_selection_id")
    private final String adsSelectionId;

    @SerializedName("advertiser_name")
    private final String advertiserName;

    @SerializedName("brand_name")
    private final String brandName;

    @SerializedName(SFConstants.CLICK_TRACKERS)
    private final List<String> clickTrackers;

    @SerializedName(SFConstants.COST)
    private final Double cost;

    @SerializedName("criteo_campaign_id")
    private final String criteoCampaignId;

    @SerializedName("criteo_product_id")
    private final String criteoProductId;

    @SerializedName("deal_id")
    private final String dealId;

    @SerializedName("deal_type")
    private final String dealType;

    @SerializedName("id")
    private final Integer id;

    @SerializedName(SFConstants.IMPRESSION_TRACKERS)
    private final List<String> impressionTrackers;

    @SerializedName(SFConstants.NO_INTERCEPT_URLS)
    private final List<String> noInterceptUrls;

    @SerializedName("retailer_name")
    private final String retailerName;

    @SerializedName("slot_position")
    private final Integer slotPosition;

    @SerializedName("url_type")
    private final String urlType;

    @SerializedName("view_id")
    private final Integer viewId;

    public ProgrammaticAdsData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProgrammaticAdsData copy$default(ProgrammaticAdsData programmaticAdsData, Integer num, Integer num2, Integer num3, String str, String str2, Double d10, String str3, String str4, List list, String str5, String str6, AdContent adContent, List list2, List list3, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        String str12;
        String str13;
        Integer num4 = (i10 & 1) != 0 ? programmaticAdsData.id : num;
        Integer num5 = (i10 & 2) != 0 ? programmaticAdsData.viewId : num2;
        Integer num6 = (i10 & 4) != 0 ? programmaticAdsData.slotPosition : num3;
        String str14 = (i10 & 8) != 0 ? programmaticAdsData.adsSelectionId : str;
        String str15 = (i10 & 16) != 0 ? programmaticAdsData.dealId : str2;
        Double d11 = (i10 & 32) != 0 ? programmaticAdsData.cost : d10;
        String str16 = (i10 & 64) != 0 ? programmaticAdsData.adType : str3;
        String str17 = (i10 & 128) != 0 ? programmaticAdsData.adSource : str4;
        List list4 = (i10 & 256) != 0 ? programmaticAdsData.noInterceptUrls : list;
        String str18 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? programmaticAdsData.dealType : str5;
        String str19 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? programmaticAdsData.urlType : str6;
        AdContent adContent2 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? programmaticAdsData.adContent : adContent;
        List list5 = (i10 & 4096) != 0 ? programmaticAdsData.impressionTrackers : list2;
        List list6 = (i10 & 8192) != 0 ? programmaticAdsData.clickTrackers : list3;
        Integer num7 = num4;
        String str20 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? programmaticAdsData.retailerName : str7;
        String str21 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? programmaticAdsData.advertiserName : str8;
        String str22 = (i10 & 65536) != 0 ? programmaticAdsData.criteoCampaignId : str9;
        String str23 = (i10 & 131072) != 0 ? programmaticAdsData.brandName : str10;
        if ((i10 & 262144) != 0) {
            str13 = str23;
            str12 = programmaticAdsData.criteoProductId;
        } else {
            str12 = str11;
            str13 = str23;
        }
        return programmaticAdsData.copy(num7, num5, num6, str14, str15, d11, str16, str17, list4, str18, str19, adContent2, list5, list6, str20, str21, str22, str13, str12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getDspData$lambda$0(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDealType() {
        return this.dealType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUrlType() {
        return this.urlType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final AdContent getAdContent() {
        return this.adContent;
    }

    public final List<String> component13() {
        return this.impressionTrackers;
    }

    public final List<String> component14() {
        return this.clickTrackers;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRetailerName() {
        return this.retailerName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getCriteoCampaignId() {
        return this.criteoCampaignId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getCriteoProductId() {
        return this.criteoProductId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSlotPosition() {
        return this.slotPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAdsSelectionId() {
        return this.adsSelectionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDealId() {
        return this.dealId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getCost() {
        return this.cost;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdType() {
        return this.adType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAdSource() {
        return this.adSource;
    }

    public final List<String> component9() {
        return this.noInterceptUrls;
    }

    public final ProgrammaticAdsData copy(Integer id2, Integer viewId, Integer slotPosition, String adsSelectionId, String dealId, Double cost, String adType, String adSource, List<String> noInterceptUrls, String dealType, String urlType, AdContent adContent, List<String> impressionTrackers, List<String> clickTrackers, String retailerName, String advertiserName, String criteoCampaignId, String brandName, String criteoProductId) {
        return new ProgrammaticAdsData(id2, viewId, slotPosition, adsSelectionId, dealId, cost, adType, adSource, noInterceptUrls, dealType, urlType, adContent, impressionTrackers, clickTrackers, retailerName, advertiserName, criteoCampaignId, brandName, criteoProductId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgrammaticAdsData)) {
            return false;
        }
        ProgrammaticAdsData programmaticAdsData = (ProgrammaticAdsData) other;
        return Intrinsics.areEqual(this.id, programmaticAdsData.id) && Intrinsics.areEqual(this.viewId, programmaticAdsData.viewId) && Intrinsics.areEqual(this.slotPosition, programmaticAdsData.slotPosition) && Intrinsics.areEqual(this.adsSelectionId, programmaticAdsData.adsSelectionId) && Intrinsics.areEqual(this.dealId, programmaticAdsData.dealId) && Intrinsics.areEqual((Object) this.cost, (Object) programmaticAdsData.cost) && Intrinsics.areEqual(this.adType, programmaticAdsData.adType) && Intrinsics.areEqual(this.adSource, programmaticAdsData.adSource) && Intrinsics.areEqual(this.noInterceptUrls, programmaticAdsData.noInterceptUrls) && Intrinsics.areEqual(this.dealType, programmaticAdsData.dealType) && Intrinsics.areEqual(this.urlType, programmaticAdsData.urlType) && Intrinsics.areEqual(this.adContent, programmaticAdsData.adContent) && Intrinsics.areEqual(this.impressionTrackers, programmaticAdsData.impressionTrackers) && Intrinsics.areEqual(this.clickTrackers, programmaticAdsData.clickTrackers) && Intrinsics.areEqual(this.retailerName, programmaticAdsData.retailerName) && Intrinsics.areEqual(this.advertiserName, programmaticAdsData.advertiserName) && Intrinsics.areEqual(this.criteoCampaignId, programmaticAdsData.criteoCampaignId) && Intrinsics.areEqual(this.brandName, programmaticAdsData.brandName) && Intrinsics.areEqual(this.criteoProductId, programmaticAdsData.criteoProductId);
    }

    public final AdContent getAdContent() {
        return this.adContent;
    }

    public final String getAdSource() {
        return this.adSource;
    }

    public final String getAdType() {
        return this.adType;
    }

    public final String getAdsSelectionId() {
        return this.adsSelectionId;
    }

    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final List<String> getClickTrackers() {
        return this.clickTrackers;
    }

    public final Double getCost() {
        return this.cost;
    }

    public final String getCriteoCampaignId() {
        return this.criteoCampaignId;
    }

    public final String getCriteoProductId() {
        return this.criteoProductId;
    }

    public final String getDealId() {
        return this.dealId;
    }

    public final String getDealType() {
        return this.dealType;
    }

    public final String getDspData() {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{this.retailerName, this.advertiserName, this.brandName, this.criteoCampaignId, this.criteoProductId}), "|", null, null, 0, null, new Function1() { // from class: net.one97.paytm.storefront.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProgrammaticAdsData.getDspData$lambda$0((String) obj);
            }
        }, 30, null);
    }

    public final Integer getId() {
        return this.id;
    }

    public final List<String> getImpressionTrackers() {
        return this.impressionTrackers;
    }

    public final List<String> getNoInterceptUrls() {
        return this.noInterceptUrls;
    }

    public final String getRetailerName() {
        return this.retailerName;
    }

    public final Integer getSlotPosition() {
        return this.slotPosition;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public final Integer getViewId() {
        return this.viewId;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.viewId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.slotPosition;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.adsSelectionId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dealId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d10 = this.cost;
        int iHashCode6 = (iHashCode5 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str3 = this.adType;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.adSource;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.noInterceptUrls;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.dealType;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.urlType;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        AdContent adContent = this.adContent;
        int iHashCode12 = (iHashCode11 + (adContent == null ? 0 : adContent.hashCode())) * 31;
        List<String> list2 = this.impressionTrackers;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.clickTrackers;
        int iHashCode14 = (iHashCode13 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str7 = this.retailerName;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.advertiserName;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.criteoCampaignId;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.brandName;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.criteoProductId;
        return iHashCode18 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "ProgrammaticAdsData(id=" + this.id + ", viewId=" + this.viewId + ", slotPosition=" + this.slotPosition + ", adsSelectionId=" + this.adsSelectionId + ", dealId=" + this.dealId + ", cost=" + this.cost + ", adType=" + this.adType + ", adSource=" + this.adSource + ", noInterceptUrls=" + this.noInterceptUrls + ", dealType=" + this.dealType + ", urlType=" + this.urlType + ", adContent=" + this.adContent + ", impressionTrackers=" + this.impressionTrackers + ", clickTrackers=" + this.clickTrackers + ", retailerName=" + this.retailerName + ", advertiserName=" + this.advertiserName + ", criteoCampaignId=" + this.criteoCampaignId + ", brandName=" + this.brandName + ", criteoProductId=" + this.criteoProductId + ")";
    }

    public ProgrammaticAdsData(Integer num, Integer num2, Integer num3, String str, String str2, Double d10, String str3, String str4, List<String> list, String str5, String str6, AdContent adContent, List<String> list2, List<String> list3, String str7, String str8, String str9, String str10, String str11) {
        this.id = num;
        this.viewId = num2;
        this.slotPosition = num3;
        this.adsSelectionId = str;
        this.dealId = str2;
        this.cost = d10;
        this.adType = str3;
        this.adSource = str4;
        this.noInterceptUrls = list;
        this.dealType = str5;
        this.urlType = str6;
        this.adContent = adContent;
        this.impressionTrackers = list2;
        this.clickTrackers = list3;
        this.retailerName = str7;
        this.advertiserName = str8;
        this.criteoCampaignId = str9;
        this.brandName = str10;
        this.criteoProductId = str11;
    }

    public /* synthetic */ ProgrammaticAdsData(Integer num, Integer num2, Integer num3, String str, String str2, Double d10, String str3, String str4, List list, String str5, String str6, AdContent adContent, List list2, List list3, String str7, String str8, String str9, String str10, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : d10, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : list, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str6, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : adContent, (i10 & 4096) != 0 ? null : list2, (i10 & 8192) != 0 ? null : list3, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str7, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str8, (i10 & 65536) != 0 ? null : str9, (i10 & 131072) != 0 ? null : str10, (i10 & 262144) != 0 ? null : str11);
    }
}
