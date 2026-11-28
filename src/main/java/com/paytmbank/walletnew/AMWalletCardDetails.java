package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: com.paytmbank.walletnew.THffL, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B£\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\"R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001f\u001a\u0004\b!\u0010\u0015\"\u0004\b#\u0010\"R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b%\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001f\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\"R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\"R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u0010\u0015\"\u0004\b\u001e\u0010\"R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\"R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001f\u001a\u0004\b@\u0010\u0015\"\u0004\bA\u0010\"R$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\u001f\u001a\u0004\b$\u0010\u0015\"\u0004\bC\u0010\"¨\u0006D"}, d2 = {"Lcom/paytmbank/walletnew/THffL;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "status", "maskedCardNumber", "cardAlias", "cardStatus", "cardType", "channel", "custId", "image", "instrumentId", "", "dateOfIssuance", "statusChangeDate", "instrumentVendor", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "d", "b", "(Ljava/lang/String;)V", "setMaskedCardNumber", "c", "setCardAlias", "getCardStatus", "setCardStatus", "e", "getCardType", "setCardType", "f", "getChannel", "setChannel", "g", "getCustId", "setCustId", "h", "getImage", "i", "getInstrumentId", "setInstrumentId", "j", "Ljava/lang/Long;", "getDateOfIssuance", "()Ljava/lang/Long;", "setDateOfIssuance", "(Ljava/lang/Long;)V", "k", "getStatusChangeDate", "setStatusChangeDate", "l", "getInstrumentVendor", "setInstrumentVendor", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "setName", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AMWalletCardDetails extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("status")
    private String status;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("maskedCardNumber")
    private String maskedCardNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("cardAlias")
    private String cardAlias;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("cardStatus")
    private String cardStatus;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("cardType")
    private String cardType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("channel")
    private String channel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("custId")
    private String custId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("image")
    private String image;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("instrumentId")
    private String instrumentId;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("dateOfIssuance")
    private Long dateOfIssuance;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("statusChangeDate")
    private Long statusChangeDate;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("instrumentVendor")
    private String instrumentVendor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("name")
    private String name;

    public AMWalletCardDetails() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCardAlias() {
        return this.cardAlias;
    }

    public final void b(String str) {
        this.status = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AMWalletCardDetails)) {
            return false;
        }
        AMWalletCardDetails aMWalletCardDetails = (AMWalletCardDetails) other;
        return Intrinsics.areEqual(this.status, aMWalletCardDetails.status) && Intrinsics.areEqual(this.maskedCardNumber, aMWalletCardDetails.maskedCardNumber) && Intrinsics.areEqual(this.cardAlias, aMWalletCardDetails.cardAlias) && Intrinsics.areEqual(this.cardStatus, aMWalletCardDetails.cardStatus) && Intrinsics.areEqual(this.cardType, aMWalletCardDetails.cardType) && Intrinsics.areEqual(this.channel, aMWalletCardDetails.channel) && Intrinsics.areEqual(this.custId, aMWalletCardDetails.custId) && Intrinsics.areEqual(this.image, aMWalletCardDetails.image) && Intrinsics.areEqual(this.instrumentId, aMWalletCardDetails.instrumentId) && Intrinsics.areEqual(this.dateOfIssuance, aMWalletCardDetails.dateOfIssuance) && Intrinsics.areEqual(this.statusChangeDate, aMWalletCardDetails.statusChangeDate) && Intrinsics.areEqual(this.instrumentVendor, aMWalletCardDetails.instrumentVendor) && Intrinsics.areEqual(this.name, aMWalletCardDetails.name);
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.maskedCardNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardAlias;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardStatus;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cardType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.channel;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.custId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.image;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.instrumentId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l10 = this.dateOfIssuance;
        int iHashCode10 = (iHashCode9 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.statusChangeDate;
        int iHashCode11 = (iHashCode10 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str10 = this.instrumentVendor;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.name;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "AMWalletCardDetails(status=" + this.status + ", maskedCardNumber=" + this.maskedCardNumber + ", cardAlias=" + this.cardAlias + ", cardStatus=" + this.cardStatus + ", cardType=" + this.cardType + ", channel=" + this.channel + ", custId=" + this.custId + ", image=" + this.image + ", instrumentId=" + this.instrumentId + ", dateOfIssuance=" + this.dateOfIssuance + ", statusChangeDate=" + this.statusChangeDate + ", instrumentVendor=" + this.instrumentVendor + ", name=" + this.name + ")";
    }

    public /* synthetic */ AMWalletCardDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Long l10, Long l11, String str10, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : l10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? null : str11);
    }

    public final void a(String str) {
        this.image = str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    public AMWalletCardDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Long l10, Long l11, String str10, String str11) {
        this.status = str;
        this.maskedCardNumber = str2;
        this.cardAlias = str3;
        this.cardStatus = str4;
        this.cardType = str5;
        this.channel = str6;
        this.custId = str7;
        this.image = str8;
        this.instrumentId = str9;
        this.dateOfIssuance = l10;
        this.statusChangeDate = l11;
        this.instrumentVendor = str10;
        this.name = str11;
    }
}
