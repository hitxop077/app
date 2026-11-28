package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010H\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0015HÆ\u0003J¼\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010OHÖ\u0003J\t\u0010P\u001a\u00020\tHÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010\u001bR \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010\u001bR \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bR \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001bR \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0019\"\u0004\b4\u0010\u001bR2\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R \u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006R"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRPromoCode;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "code", "", "offerText", "terms", "offer", "Lnet/one97/paytm/recharge/model/CJRPromoOffer;", "totalSaving", "", "campaignType", "visibleFrom", "visibleUpto", "validFrom", "validUpto", "termsTitle", "gratifications", "Ljava/util/ArrayList;", "Lnet/one97/paytm/recharge/model/CJRPromoGratification;", "Lkotlin/collections/ArrayList;", "paymentFilters", "Lnet/one97/paytm/recharge/model/CJRPaymentFilters;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/recharge/model/CJRPromoOffer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lnet/one97/paytm/recharge/model/CJRPaymentFilters;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getOfferText", "setOfferText", "getTerms", "setTerms", "getOffer", "()Lnet/one97/paytm/recharge/model/CJRPromoOffer;", "setOffer", "(Lnet/one97/paytm/recharge/model/CJRPromoOffer;)V", "getTotalSaving", "()Ljava/lang/Integer;", "setTotalSaving", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCampaignType", "setCampaignType", "getVisibleFrom", "setVisibleFrom", "getVisibleUpto", "setVisibleUpto", "getValidFrom", "setValidFrom", "getValidUpto", "setValidUpto", "getTermsTitle", "setTermsTitle", "getGratifications", "()Ljava/util/ArrayList;", "setGratifications", "(Ljava/util/ArrayList;)V", "getPaymentFilters", "()Lnet/one97/paytm/recharge/model/CJRPaymentFilters;", "setPaymentFilters", "(Lnet/one97/paytm/recharge/model/CJRPaymentFilters;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/recharge/model/CJRPromoOffer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lnet/one97/paytm/recharge/model/CJRPaymentFilters;)Lnet/one97/paytm/recharge/model/CJRPromoCode;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRPromoCode extends IJRPaytmDataModel {

    @SerializedName("campaignType")
    private String campaignType;

    @SerializedName("code")
    private String code;

    @SerializedName("gratifications")
    private ArrayList<CJRPromoGratification> gratifications;

    @SerializedName("offer")
    private CJRPromoOffer offer;

    @SerializedName("offerText")
    private String offerText;

    @SerializedName("paymentFilters")
    private CJRPaymentFilters paymentFilters;

    @SerializedName("terms")
    private String terms;

    @SerializedName("terms_title")
    private String termsTitle;

    @SerializedName("totalSaving")
    private Integer totalSaving;

    @SerializedName("valid_from")
    private String validFrom;

    @SerializedName("valid_upto")
    private String validUpto;

    @SerializedName("visible_from")
    private String visibleFrom;

    @SerializedName("visible_upto")
    private String visibleUpto;

    public CJRPromoCode() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRPromoCode copy$default(CJRPromoCode cJRPromoCode, String str, String str2, String str3, CJRPromoOffer cJRPromoOffer, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, ArrayList arrayList, CJRPaymentFilters cJRPaymentFilters, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRPromoCode.code;
        }
        return cJRPromoCode.copy(str, (i10 & 2) != 0 ? cJRPromoCode.offerText : str2, (i10 & 4) != 0 ? cJRPromoCode.terms : str3, (i10 & 8) != 0 ? cJRPromoCode.offer : cJRPromoOffer, (i10 & 16) != 0 ? cJRPromoCode.totalSaving : num, (i10 & 32) != 0 ? cJRPromoCode.campaignType : str4, (i10 & 64) != 0 ? cJRPromoCode.visibleFrom : str5, (i10 & 128) != 0 ? cJRPromoCode.visibleUpto : str6, (i10 & 256) != 0 ? cJRPromoCode.validFrom : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? cJRPromoCode.validUpto : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? cJRPromoCode.termsTitle : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? cJRPromoCode.gratifications : arrayList, (i10 & 4096) != 0 ? cJRPromoCode.paymentFilters : cJRPaymentFilters);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getValidUpto() {
        return this.validUpto;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTermsTitle() {
        return this.termsTitle;
    }

    public final ArrayList<CJRPromoGratification> component12() {
        return this.gratifications;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CJRPaymentFilters getPaymentFilters() {
        return this.paymentFilters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferText() {
        return this.offerText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTerms() {
        return this.terms;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CJRPromoOffer getOffer() {
        return this.offer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTotalSaving() {
        return this.totalSaving;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCampaignType() {
        return this.campaignType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVisibleFrom() {
        return this.visibleFrom;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVisibleUpto() {
        return this.visibleUpto;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getValidFrom() {
        return this.validFrom;
    }

    public final CJRPromoCode copy(String code, String offerText, String terms, CJRPromoOffer offer, Integer totalSaving, String campaignType, String visibleFrom, String visibleUpto, String validFrom, String validUpto, String termsTitle, ArrayList<CJRPromoGratification> gratifications, CJRPaymentFilters paymentFilters) {
        return new CJRPromoCode(code, offerText, terms, offer, totalSaving, campaignType, visibleFrom, visibleUpto, validFrom, validUpto, termsTitle, gratifications, paymentFilters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRPromoCode)) {
            return false;
        }
        CJRPromoCode cJRPromoCode = (CJRPromoCode) other;
        return Intrinsics.areEqual(this.code, cJRPromoCode.code) && Intrinsics.areEqual(this.offerText, cJRPromoCode.offerText) && Intrinsics.areEqual(this.terms, cJRPromoCode.terms) && Intrinsics.areEqual(this.offer, cJRPromoCode.offer) && Intrinsics.areEqual(this.totalSaving, cJRPromoCode.totalSaving) && Intrinsics.areEqual(this.campaignType, cJRPromoCode.campaignType) && Intrinsics.areEqual(this.visibleFrom, cJRPromoCode.visibleFrom) && Intrinsics.areEqual(this.visibleUpto, cJRPromoCode.visibleUpto) && Intrinsics.areEqual(this.validFrom, cJRPromoCode.validFrom) && Intrinsics.areEqual(this.validUpto, cJRPromoCode.validUpto) && Intrinsics.areEqual(this.termsTitle, cJRPromoCode.termsTitle) && Intrinsics.areEqual(this.gratifications, cJRPromoCode.gratifications) && Intrinsics.areEqual(this.paymentFilters, cJRPromoCode.paymentFilters);
    }

    public final String getCampaignType() {
        return this.campaignType;
    }

    public final String getCode() {
        return this.code;
    }

    public final ArrayList<CJRPromoGratification> getGratifications() {
        return this.gratifications;
    }

    public final CJRPromoOffer getOffer() {
        return this.offer;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final CJRPaymentFilters getPaymentFilters() {
        return this.paymentFilters;
    }

    public final String getTerms() {
        return this.terms;
    }

    public final String getTermsTitle() {
        return this.termsTitle;
    }

    public final Integer getTotalSaving() {
        return this.totalSaving;
    }

    public final String getValidFrom() {
        return this.validFrom;
    }

    public final String getValidUpto() {
        return this.validUpto;
    }

    public final String getVisibleFrom() {
        return this.visibleFrom;
    }

    public final String getVisibleUpto() {
        return this.visibleUpto;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offerText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.terms;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CJRPromoOffer cJRPromoOffer = this.offer;
        int iHashCode4 = (iHashCode3 + (cJRPromoOffer == null ? 0 : cJRPromoOffer.hashCode())) * 31;
        Integer num = this.totalSaving;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.campaignType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.visibleFrom;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.visibleUpto;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.validFrom;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.validUpto;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.termsTitle;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ArrayList<CJRPromoGratification> arrayList = this.gratifications;
        int iHashCode12 = (iHashCode11 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        CJRPaymentFilters cJRPaymentFilters = this.paymentFilters;
        return iHashCode12 + (cJRPaymentFilters != null ? cJRPaymentFilters.hashCode() : 0);
    }

    public final void setCampaignType(String str) {
        this.campaignType = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setGratifications(ArrayList<CJRPromoGratification> arrayList) {
        this.gratifications = arrayList;
    }

    public final void setOffer(CJRPromoOffer cJRPromoOffer) {
        this.offer = cJRPromoOffer;
    }

    public final void setOfferText(String str) {
        this.offerText = str;
    }

    public final void setPaymentFilters(CJRPaymentFilters cJRPaymentFilters) {
        this.paymentFilters = cJRPaymentFilters;
    }

    public final void setTerms(String str) {
        this.terms = str;
    }

    public final void setTermsTitle(String str) {
        this.termsTitle = str;
    }

    public final void setTotalSaving(Integer num) {
        this.totalSaving = num;
    }

    public final void setValidFrom(String str) {
        this.validFrom = str;
    }

    public final void setValidUpto(String str) {
        this.validUpto = str;
    }

    public final void setVisibleFrom(String str) {
        this.visibleFrom = str;
    }

    public final void setVisibleUpto(String str) {
        this.visibleUpto = str;
    }

    public String toString() {
        return "CJRPromoCode(code=" + this.code + ", offerText=" + this.offerText + ", terms=" + this.terms + ", offer=" + this.offer + ", totalSaving=" + this.totalSaving + ", campaignType=" + this.campaignType + ", visibleFrom=" + this.visibleFrom + ", visibleUpto=" + this.visibleUpto + ", validFrom=" + this.validFrom + ", validUpto=" + this.validUpto + ", termsTitle=" + this.termsTitle + ", gratifications=" + this.gratifications + ", paymentFilters=" + this.paymentFilters + ")";
    }

    public /* synthetic */ CJRPromoCode(String str, String str2, String str3, CJRPromoOffer cJRPromoOffer, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, ArrayList arrayList, CJRPaymentFilters cJRPaymentFilters, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : cJRPromoOffer, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : arrayList, (i10 & 4096) != 0 ? null : cJRPaymentFilters);
    }

    public CJRPromoCode(String str, String str2, String str3, CJRPromoOffer cJRPromoOffer, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, ArrayList<CJRPromoGratification> arrayList, CJRPaymentFilters cJRPaymentFilters) {
        this.code = str;
        this.offerText = str2;
        this.terms = str3;
        this.offer = cJRPromoOffer;
        this.totalSaving = num;
        this.campaignType = str4;
        this.visibleFrom = str5;
        this.visibleUpto = str6;
        this.validFrom = str7;
        this.validUpto = str8;
        this.termsTitle = str9;
        this.gratifications = arrayList;
        this.paymentFilters = cJRPaymentFilters;
    }
}
