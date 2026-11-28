package net.one97.storefront.modal.sfcommon;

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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010,\u001a\u00020\u0005J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÈ\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020\u0003HÖ\u0001J\t\u0010B\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001b¨\u0006C"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/InlineAdDetails;", "Ljava/io/Serializable;", "id", "", "adsSelectionId", "", SFConstants.COST, "", "adPartner", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "noInterceptUrls", "", "impressionTrackers", "clickTrackers", "adContent", "Lnet/one97/storefront/modal/sfcommon/InlineAdContent;", "retailerName", "advertiserName", "brandName", "criteoCampaignId", "criteoProductId", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/InlineAdContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAdsSelectionId", "()Ljava/lang/String;", "getCost", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAdPartner", "getUrlType", "getNoInterceptUrls", "()Ljava/util/List;", "getImpressionTrackers", "getClickTrackers", "getAdContent", "()Lnet/one97/storefront/modal/sfcommon/InlineAdContent;", "getRetailerName", "getAdvertiserName", "getBrandName", "getCriteoCampaignId", "getCriteoProductId", "getDspData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/InlineAdContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/storefront/modal/sfcommon/InlineAdDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InlineAdDetails implements Serializable {
    public static final int $stable = 8;

    @SerializedName("ad_content")
    private final InlineAdContent adContent;

    @SerializedName("ad_partner")
    private final String adPartner;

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

    @SerializedName("id")
    private final Integer id;

    @SerializedName(SFConstants.IMPRESSION_TRACKERS)
    private final List<String> impressionTrackers;

    @SerializedName(SFConstants.NO_INTERCEPT_URLS)
    private final List<String> noInterceptUrls;

    @SerializedName("retailer_name")
    private final String retailerName;

    @SerializedName("url_type")
    private final String urlType;

    public InlineAdDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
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
    public final String getRetailerName() {
        return this.retailerName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCriteoCampaignId() {
        return this.criteoCampaignId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCriteoProductId() {
        return this.criteoProductId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdsSelectionId() {
        return this.adsSelectionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getCost() {
        return this.cost;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAdPartner() {
        return this.adPartner;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrlType() {
        return this.urlType;
    }

    public final List<String> component6() {
        return this.noInterceptUrls;
    }

    public final List<String> component7() {
        return this.impressionTrackers;
    }

    public final List<String> component8() {
        return this.clickTrackers;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final InlineAdContent getAdContent() {
        return this.adContent;
    }

    public final InlineAdDetails copy(Integer id2, String adsSelectionId, Double cost, String adPartner, String urlType, List<String> noInterceptUrls, List<String> impressionTrackers, List<String> clickTrackers, InlineAdContent adContent, String retailerName, String advertiserName, String brandName, String criteoCampaignId, String criteoProductId) {
        return new InlineAdDetails(id2, adsSelectionId, cost, adPartner, urlType, noInterceptUrls, impressionTrackers, clickTrackers, adContent, retailerName, advertiserName, brandName, criteoCampaignId, criteoProductId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InlineAdDetails)) {
            return false;
        }
        InlineAdDetails inlineAdDetails = (InlineAdDetails) other;
        return Intrinsics.areEqual(this.id, inlineAdDetails.id) && Intrinsics.areEqual(this.adsSelectionId, inlineAdDetails.adsSelectionId) && Intrinsics.areEqual((Object) this.cost, (Object) inlineAdDetails.cost) && Intrinsics.areEqual(this.adPartner, inlineAdDetails.adPartner) && Intrinsics.areEqual(this.urlType, inlineAdDetails.urlType) && Intrinsics.areEqual(this.noInterceptUrls, inlineAdDetails.noInterceptUrls) && Intrinsics.areEqual(this.impressionTrackers, inlineAdDetails.impressionTrackers) && Intrinsics.areEqual(this.clickTrackers, inlineAdDetails.clickTrackers) && Intrinsics.areEqual(this.adContent, inlineAdDetails.adContent) && Intrinsics.areEqual(this.retailerName, inlineAdDetails.retailerName) && Intrinsics.areEqual(this.advertiserName, inlineAdDetails.advertiserName) && Intrinsics.areEqual(this.brandName, inlineAdDetails.brandName) && Intrinsics.areEqual(this.criteoCampaignId, inlineAdDetails.criteoCampaignId) && Intrinsics.areEqual(this.criteoProductId, inlineAdDetails.criteoProductId);
    }

    public final InlineAdContent getAdContent() {
        return this.adContent;
    }

    public final String getAdPartner() {
        return this.adPartner;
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

    public final String getDspData() {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{this.retailerName, this.advertiserName, this.brandName, this.criteoCampaignId, this.criteoProductId}), "|", null, null, 0, null, new Function1() { // from class: net.one97.storefront.modal.sfcommon.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InlineAdDetails.getDspData$lambda$0((String) obj);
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

    public final String getUrlType() {
        return this.urlType;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.adsSelectionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d10 = this.cost;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.adPartner;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.urlType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.noInterceptUrls;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.impressionTrackers;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.clickTrackers;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        InlineAdContent inlineAdContent = this.adContent;
        int iHashCode9 = (iHashCode8 + (inlineAdContent == null ? 0 : inlineAdContent.hashCode())) * 31;
        String str4 = this.retailerName;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.advertiserName;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.brandName;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.criteoCampaignId;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.criteoProductId;
        return iHashCode13 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "InlineAdDetails(id=" + this.id + ", adsSelectionId=" + this.adsSelectionId + ", cost=" + this.cost + ", adPartner=" + this.adPartner + ", urlType=" + this.urlType + ", noInterceptUrls=" + this.noInterceptUrls + ", impressionTrackers=" + this.impressionTrackers + ", clickTrackers=" + this.clickTrackers + ", adContent=" + this.adContent + ", retailerName=" + this.retailerName + ", advertiserName=" + this.advertiserName + ", brandName=" + this.brandName + ", criteoCampaignId=" + this.criteoCampaignId + ", criteoProductId=" + this.criteoProductId + ")";
    }

    public InlineAdDetails(Integer num, String str, Double d10, String str2, String str3, List<String> list, List<String> list2, List<String> list3, InlineAdContent inlineAdContent, String str4, String str5, String str6, String str7, String str8) {
        this.id = num;
        this.adsSelectionId = str;
        this.cost = d10;
        this.adPartner = str2;
        this.urlType = str3;
        this.noInterceptUrls = list;
        this.impressionTrackers = list2;
        this.clickTrackers = list3;
        this.adContent = inlineAdContent;
        this.retailerName = str4;
        this.advertiserName = str5;
        this.brandName = str6;
        this.criteoCampaignId = str7;
        this.criteoProductId = str8;
    }

    public /* synthetic */ InlineAdDetails(Integer num, String str, Double d10, String str2, String str3, List list, List list2, List list3, InlineAdContent inlineAdContent, String str4, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : d10, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : list, (i10 & 64) != 0 ? null : list2, (i10 & 128) != 0 ? null : list3, (i10 & 256) != 0 ? null : inlineAdContent, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str4, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str5, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8);
    }
}
