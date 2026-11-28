package net.one97.paytm.nativesdk.common.model.unifiedOffers;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u00102\u001a\u000203J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003J«\u0001\u0010A\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010B\u001a\u0002032\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020\u0006HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR \u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR \u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR \u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR \u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR \u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR \u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR \u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR \u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR \u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001b¨\u0006H"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/BankOfferDetail;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "gratifications", "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Gratification;", "offerDescription", "", SDKConstants.OFFER_ID, "offerText", "promocode", "tnc", "type", "validFrom", "validUpto", "prePromoText", "offerTitle", "gratificationText", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGratifications", "()Ljava/util/List;", "setGratifications", "(Ljava/util/List;)V", "getOfferDescription", "()Ljava/lang/String;", "setOfferDescription", "(Ljava/lang/String;)V", "getOfferId", "setOfferId", "getOfferText", "setOfferText", "getPromocode", "setPromocode", "getTnc", "setTnc", "getType", "setType", "getValidFrom", "setValidFrom", "getValidUpto", "setValidUpto", "getPrePromoText", "setPrePromoText", "getOfferTitle", "setOfferTitle", "getGratificationText", "setGratificationText", "getIcon", "setIcon", "isVoucherOffer", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankOfferDetail extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("gratificationText")
    private String gratificationText;

    @SerializedName("gratifications")
    private List<Gratification> gratifications;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private String icon;

    @SerializedName("offerDescription")
    private String offerDescription;

    @SerializedName(SDKConstants.OFFER_ID)
    private String offerId;

    @SerializedName("offerText")
    private String offerText;

    @SerializedName("offerTitle")
    private String offerTitle;

    @SerializedName("prePromoText")
    private String prePromoText;

    @SerializedName("promocode")
    private String promocode;

    @SerializedName("tnc")
    private String tnc;

    @SerializedName("type")
    private String type;

    @SerializedName("validFrom")
    private String validFrom;

    @SerializedName("validUpto")
    private String validUpto;

    public BankOfferDetail() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankOfferDetail copy$default(BankOfferDetail bankOfferDetail, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = bankOfferDetail.gratifications;
        }
        return bankOfferDetail.copy(list, (i10 & 2) != 0 ? bankOfferDetail.offerDescription : str, (i10 & 4) != 0 ? bankOfferDetail.offerId : str2, (i10 & 8) != 0 ? bankOfferDetail.offerText : str3, (i10 & 16) != 0 ? bankOfferDetail.promocode : str4, (i10 & 32) != 0 ? bankOfferDetail.tnc : str5, (i10 & 64) != 0 ? bankOfferDetail.type : str6, (i10 & 128) != 0 ? bankOfferDetail.validFrom : str7, (i10 & 256) != 0 ? bankOfferDetail.validUpto : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? bankOfferDetail.prePromoText : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? bankOfferDetail.offerTitle : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? bankOfferDetail.gratificationText : str11, (i10 & 4096) != 0 ? bankOfferDetail.icon : str12);
    }

    public final List<Gratification> component1() {
        return this.gratifications;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPrePromoText() {
        return this.prePromoText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOfferTitle() {
        return this.offerTitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getGratificationText() {
        return this.gratificationText;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferDescription() {
        return this.offerDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferText() {
        return this.offerText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPromocode() {
        return this.promocode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTnc() {
        return this.tnc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getValidFrom() {
        return this.validFrom;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getValidUpto() {
        return this.validUpto;
    }

    public final BankOfferDetail copy(List<Gratification> gratifications, String offerDescription, String offerId, String offerText, String promocode, String tnc, String type, String validFrom, String validUpto, String prePromoText, String offerTitle, String gratificationText, String icon) {
        return new BankOfferDetail(gratifications, offerDescription, offerId, offerText, promocode, tnc, type, validFrom, validUpto, prePromoText, offerTitle, gratificationText, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankOfferDetail)) {
            return false;
        }
        BankOfferDetail bankOfferDetail = (BankOfferDetail) other;
        return Intrinsics.areEqual(this.gratifications, bankOfferDetail.gratifications) && Intrinsics.areEqual(this.offerDescription, bankOfferDetail.offerDescription) && Intrinsics.areEqual(this.offerId, bankOfferDetail.offerId) && Intrinsics.areEqual(this.offerText, bankOfferDetail.offerText) && Intrinsics.areEqual(this.promocode, bankOfferDetail.promocode) && Intrinsics.areEqual(this.tnc, bankOfferDetail.tnc) && Intrinsics.areEqual(this.type, bankOfferDetail.type) && Intrinsics.areEqual(this.validFrom, bankOfferDetail.validFrom) && Intrinsics.areEqual(this.validUpto, bankOfferDetail.validUpto) && Intrinsics.areEqual(this.prePromoText, bankOfferDetail.prePromoText) && Intrinsics.areEqual(this.offerTitle, bankOfferDetail.offerTitle) && Intrinsics.areEqual(this.gratificationText, bankOfferDetail.gratificationText) && Intrinsics.areEqual(this.icon, bankOfferDetail.icon);
    }

    public final String getGratificationText() {
        return this.gratificationText;
    }

    public final List<Gratification> getGratifications() {
        return this.gratifications;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getOfferDescription() {
        return this.offerDescription;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final String getOfferTitle() {
        return this.offerTitle;
    }

    public final String getPrePromoText() {
        return this.prePromoText;
    }

    public final String getPromocode() {
        return this.promocode;
    }

    public final String getTnc() {
        return this.tnc;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValidFrom() {
        return this.validFrom;
    }

    public final String getValidUpto() {
        return this.validUpto;
    }

    public int hashCode() {
        List<Gratification> list = this.gratifications;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.offerDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.offerId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.offerText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.promocode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tnc;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.type;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.validFrom;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.validUpto;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.prePromoText;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.offerTitle;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.gratificationText;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.icon;
        return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
    }

    public final boolean isVoucherOffer() {
        Gratification gratification;
        List<Gratification> list = this.gratifications;
        return StringsKt.equals((list == null || (gratification = (Gratification) CollectionsKt.firstOrNull((List) list)) == null) ? null : gratification.getType(), "voucher", true);
    }

    public final void setGratificationText(String str) {
        this.gratificationText = str;
    }

    public final void setGratifications(List<Gratification> list) {
        this.gratifications = list;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setOfferDescription(String str) {
        this.offerDescription = str;
    }

    public final void setOfferId(String str) {
        this.offerId = str;
    }

    public final void setOfferText(String str) {
        this.offerText = str;
    }

    public final void setOfferTitle(String str) {
        this.offerTitle = str;
    }

    public final void setPrePromoText(String str) {
        this.prePromoText = str;
    }

    public final void setPromocode(String str) {
        this.promocode = str;
    }

    public final void setTnc(String str) {
        this.tnc = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setValidFrom(String str) {
        this.validFrom = str;
    }

    public final void setValidUpto(String str) {
        this.validUpto = str;
    }

    public String toString() {
        return "BankOfferDetail(gratifications=" + this.gratifications + ", offerDescription=" + this.offerDescription + ", offerId=" + this.offerId + ", offerText=" + this.offerText + ", promocode=" + this.promocode + ", tnc=" + this.tnc + ", type=" + this.type + ", validFrom=" + this.validFrom + ", validUpto=" + this.validUpto + ", prePromoText=" + this.prePromoText + ", offerTitle=" + this.offerTitle + ", gratificationText=" + this.gratificationText + ", icon=" + this.icon + ")";
    }

    public /* synthetic */ BankOfferDetail(List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12);
    }

    public BankOfferDetail(List<Gratification> list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.gratifications = list;
        this.offerDescription = str;
        this.offerId = str2;
        this.offerText = str3;
        this.promocode = str4;
        this.tnc = str5;
        this.type = str6;
        this.validFrom = str7;
        this.validUpto = str8;
        this.prePromoText = str9;
        this.offerTitle = str10;
        this.gratificationText = str11;
        this.icon = str12;
    }
}
