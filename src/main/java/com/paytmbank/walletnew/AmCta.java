package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: renamed from: com.paytmbank.walletnew.ZIAa4n, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002Bs\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u0015R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b*\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b \u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b$\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\"\u00100¨\u00061"}, d2 = {"Lcom/paytmbank/walletnew/ZIAa4n;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "id", "ctCampaignId", "title", "titleKey", "", "image", "type", "deeplink", "Lcom/paytmbank/walletnew/J91M57db;", Item.KEY_TAG, ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "bannerId", "", "disableImpression", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/walletnew/J91M57db;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "f", "b", "c", "i", "d", "j", "e", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "setImage", "(Ljava/lang/Integer;)V", "getType", "h", "Lcom/paytmbank/walletnew/J91M57db;", "()Lcom/paytmbank/walletnew/J91M57db;", "k", "Z", "()Z", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AmCta extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("id")
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(GAUtil.CAMPAIGN_ID)
    private final String ctCampaignId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("title")
    private final String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("titleKey")
    private final String titleKey;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("image")
    private Integer image;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("deeplink")
    private final String deeplink;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(Item.KEY_TAG)
    private final Tag tag;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private final String icon;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("bannerId")
    private final String bannerId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("disable_impression")
    private final boolean disableImpression;

    public AmCta(String id2, String ctCampaignId, String str, String str2, Integer num, String str3, String str4, Tag tag, String str5, String bannerId, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(ctCampaignId, "ctCampaignId");
        Intrinsics.checkNotNullParameter(bannerId, "bannerId");
        this.id = id2;
        this.ctCampaignId = ctCampaignId;
        this.title = str;
        this.titleKey = str2;
        this.image = num;
        this.type = str3;
        this.deeplink = str4;
        this.tag = tag;
        this.icon = str5;
        this.bannerId = bannerId;
        this.disableImpression = z10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBannerId() {
        return this.bannerId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtCampaignId() {
        return this.ctCampaignId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getDisableImpression() {
        return this.disableImpression;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmCta)) {
            return false;
        }
        AmCta amCta = (AmCta) other;
        return Intrinsics.areEqual(this.id, amCta.id) && Intrinsics.areEqual(this.ctCampaignId, amCta.ctCampaignId) && Intrinsics.areEqual(this.title, amCta.title) && Intrinsics.areEqual(this.titleKey, amCta.titleKey) && Intrinsics.areEqual(this.image, amCta.image) && Intrinsics.areEqual(this.type, amCta.type) && Intrinsics.areEqual(this.deeplink, amCta.deeplink) && Intrinsics.areEqual(this.tag, amCta.tag) && Intrinsics.areEqual(this.icon, amCta.icon) && Intrinsics.areEqual(this.bannerId, amCta.bannerId) && this.disableImpression == amCta.disableImpression;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Tag getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.ctCampaignId.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.titleKey;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.image;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deeplink;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Tag tag = this.tag;
        int iHashCode7 = (iHashCode6 + (tag == null ? 0 : tag.hashCode())) * 31;
        String str5 = this.icon;
        return ((((iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.bannerId.hashCode()) * 31) + Boolean.hashCode(this.disableImpression);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    public String toString() {
        return "AmCta(id=" + this.id + ", ctCampaignId=" + this.ctCampaignId + ", title=" + this.title + ", titleKey=" + this.titleKey + ", image=" + this.image + ", type=" + this.type + ", deeplink=" + this.deeplink + ", tag=" + this.tag + ", icon=" + this.icon + ", bannerId=" + this.bannerId + ", disableImpression=" + this.disableImpression + ")";
    }
}
