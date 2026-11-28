package net.one97.paytm.nativesdk.common.model.unifiedOffers;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010>\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J¼\u0001\u0010G\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u0010HJ\u0013\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010LHÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\"\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\"\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R\"\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b)\u0010!\"\u0004\b*\u0010#R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010\u0019R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010\u0019R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0017\"\u0004\b0\u0010\u0019R \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u0010\u0019R \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R&\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006P"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/EmiOfferDetails;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "type", "", "emiType", "subventionType", SDKConstants.OFFER_ID, ScanNPayPaymentsConstants.EMI, "", "interest", "minPrice", "max", "tnc", "offerDescription", "validUpto", "validFrom", "offerText", "gratifications", "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Gratification;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getEmiType", "setEmiType", "getSubventionType", "setSubventionType", "getOfferId", "setOfferId", "getEmi", "()Ljava/lang/Double;", "setEmi", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getInterest", "setInterest", "getMinPrice", "setMinPrice", "getMax", "setMax", "getTnc", "setTnc", "getOfferDescription", "setOfferDescription", "getValidUpto", "setValidUpto", "getValidFrom", "setValidFrom", "getOfferText", "setOfferText", "getGratifications", "()Ljava/util/List;", "setGratifications", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/EmiOfferDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmiOfferDetails extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(ScanNPayPaymentsConstants.EMI)
    private Double emi;

    @SerializedName("emiType")
    private String emiType;

    @SerializedName("gratifications")
    private List<Gratification> gratifications;

    @SerializedName("interest")
    private Double interest;

    @SerializedName("maxPrice")
    private Double max;

    @SerializedName("minPrice")
    private Double minPrice;

    @SerializedName("offerDescription")
    private String offerDescription;

    @SerializedName(SDKConstants.OFFER_ID)
    private String offerId;

    @SerializedName("offerText")
    private String offerText;

    @SerializedName("subventionType")
    private String subventionType;

    @SerializedName("tnc")
    private String tnc;

    @SerializedName("type")
    private String type;

    @SerializedName("validFrom")
    private String validFrom;

    @SerializedName("validUpto")
    private String validUpto;

    public EmiOfferDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOfferDescription() {
        return this.offerDescription;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getValidUpto() {
        return this.validUpto;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getValidFrom() {
        return this.validFrom;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOfferText() {
        return this.offerText;
    }

    public final List<Gratification> component14() {
        return this.gratifications;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmiType() {
        return this.emiType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubventionType() {
        return this.subventionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getEmi() {
        return this.emi;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getInterest() {
        return this.interest;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getMinPrice() {
        return this.minPrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTnc() {
        return this.tnc;
    }

    public final EmiOfferDetails copy(String type, String emiType, String subventionType, String offerId, Double emi, Double interest, Double minPrice, Double max, String tnc, String offerDescription, String validUpto, String validFrom, String offerText, List<Gratification> gratifications) {
        return new EmiOfferDetails(type, emiType, subventionType, offerId, emi, interest, minPrice, max, tnc, offerDescription, validUpto, validFrom, offerText, gratifications);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmiOfferDetails)) {
            return false;
        }
        EmiOfferDetails emiOfferDetails = (EmiOfferDetails) other;
        return Intrinsics.areEqual(this.type, emiOfferDetails.type) && Intrinsics.areEqual(this.emiType, emiOfferDetails.emiType) && Intrinsics.areEqual(this.subventionType, emiOfferDetails.subventionType) && Intrinsics.areEqual(this.offerId, emiOfferDetails.offerId) && Intrinsics.areEqual((Object) this.emi, (Object) emiOfferDetails.emi) && Intrinsics.areEqual((Object) this.interest, (Object) emiOfferDetails.interest) && Intrinsics.areEqual((Object) this.minPrice, (Object) emiOfferDetails.minPrice) && Intrinsics.areEqual((Object) this.max, (Object) emiOfferDetails.max) && Intrinsics.areEqual(this.tnc, emiOfferDetails.tnc) && Intrinsics.areEqual(this.offerDescription, emiOfferDetails.offerDescription) && Intrinsics.areEqual(this.validUpto, emiOfferDetails.validUpto) && Intrinsics.areEqual(this.validFrom, emiOfferDetails.validFrom) && Intrinsics.areEqual(this.offerText, emiOfferDetails.offerText) && Intrinsics.areEqual(this.gratifications, emiOfferDetails.gratifications);
    }

    public final Double getEmi() {
        return this.emi;
    }

    public final String getEmiType() {
        return this.emiType;
    }

    public final List<Gratification> getGratifications() {
        return this.gratifications;
    }

    public final Double getInterest() {
        return this.interest;
    }

    public final Double getMax() {
        return this.max;
    }

    public final Double getMinPrice() {
        return this.minPrice;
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

    public final String getSubventionType() {
        return this.subventionType;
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
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.emiType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subventionType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.offerId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d10 = this.emi;
        int iHashCode5 = (iHashCode4 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.interest;
        int iHashCode6 = (iHashCode5 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.minPrice;
        int iHashCode7 = (iHashCode6 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.max;
        int iHashCode8 = (iHashCode7 + (d13 == null ? 0 : d13.hashCode())) * 31;
        String str5 = this.tnc;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.offerDescription;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.validUpto;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.validFrom;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.offerText;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<Gratification> list = this.gratifications;
        return iHashCode13 + (list != null ? list.hashCode() : 0);
    }

    public final void setEmi(Double d10) {
        this.emi = d10;
    }

    public final void setEmiType(String str) {
        this.emiType = str;
    }

    public final void setGratifications(List<Gratification> list) {
        this.gratifications = list;
    }

    public final void setInterest(Double d10) {
        this.interest = d10;
    }

    public final void setMax(Double d10) {
        this.max = d10;
    }

    public final void setMinPrice(Double d10) {
        this.minPrice = d10;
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

    public final void setSubventionType(String str) {
        this.subventionType = str;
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
        return "EmiOfferDetails(type=" + this.type + ", emiType=" + this.emiType + ", subventionType=" + this.subventionType + ", offerId=" + this.offerId + ", emi=" + this.emi + ", interest=" + this.interest + ", minPrice=" + this.minPrice + ", max=" + this.max + ", tnc=" + this.tnc + ", offerDescription=" + this.offerDescription + ", validUpto=" + this.validUpto + ", validFrom=" + this.validFrom + ", offerText=" + this.offerText + ", gratifications=" + this.gratifications + ")";
    }

    public /* synthetic */ EmiOfferDetails(String str, String str2, String str3, String str4, Double d10, Double d11, Double d12, Double d13, String str5, String str6, String str7, String str8, String str9, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : d10, (i10 & 32) != 0 ? null : d11, (i10 & 64) != 0 ? null : d12, (i10 & 128) != 0 ? null : d13, (i10 & 256) != 0 ? null : str5, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str7, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str8, (i10 & 4096) != 0 ? null : str9, (i10 & 8192) != 0 ? null : list);
    }

    public EmiOfferDetails(String str, String str2, String str3, String str4, Double d10, Double d11, Double d12, Double d13, String str5, String str6, String str7, String str8, String str9, List<Gratification> list) {
        this.type = str;
        this.emiType = str2;
        this.subventionType = str3;
        this.offerId = str4;
        this.emi = d10;
        this.interest = d11;
        this.minPrice = d12;
        this.max = d13;
        this.tnc = str5;
        this.offerDescription = str6;
        this.validUpto = str7;
        this.validFrom = str8;
        this.offerText = str9;
        this.gratifications = list;
    }
}
