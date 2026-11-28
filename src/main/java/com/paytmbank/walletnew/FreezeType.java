package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.Hz9FyX6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0005R$\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0005\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0005R\u001c\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0005R\u001c\u0010#\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\"\u0010\u0005R\u001c\u0010$\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b\u000e\u0010\u0005R\u001c\u0010%\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b\u0013\u0010\u0005R\u001c\u0010&\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001c\u0010\u0005R\u001c\u0010'\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u001f\u0010\u0005R\u001c\u0010(\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0005¨\u0006)"}, d2 = {"Lcom/paytmbank/walletnew/Hz9FyX6;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", CJRWWalletKYCDetailsKeys.FREEZE_STATUS, "b", "Ljava/lang/String;", "j", "tagKey", "c", "k", "setTagText", "(Ljava/lang/String;)V", "tagText", "d", "i", "tagBg", "e", "g", "headerKey", "h", "headerText", "bodyKey", "bodyText", "ctaKey", "ctaText", "ctaDeeplink", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FreezeType extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_STATUS)
    private final Integer freezeStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("tag_key")
    private final String tagKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("tag_text")
    private String tagText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("tag_bg")
    private final String tagBg;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("header_key")
    private final String headerKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("header_text")
    private final String headerText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("body_key")
    private final String bodyKey;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("body_text")
    private final String bodyText;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("cta_key")
    private final String ctaKey;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("cta_text")
    private final String ctaText;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("cta_deeplink")
    private final String ctaDeeplink;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBodyKey() {
        return this.bodyKey;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBodyText() {
        return this.bodyText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCtaDeeplink() {
        return this.ctaDeeplink;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCtaKey() {
        return this.ctaKey;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreezeType)) {
            return false;
        }
        FreezeType freezeType = (FreezeType) other;
        return Intrinsics.areEqual(this.freezeStatus, freezeType.freezeStatus) && Intrinsics.areEqual(this.tagKey, freezeType.tagKey) && Intrinsics.areEqual(this.tagText, freezeType.tagText) && Intrinsics.areEqual(this.tagBg, freezeType.tagBg) && Intrinsics.areEqual(this.headerKey, freezeType.headerKey) && Intrinsics.areEqual(this.headerText, freezeType.headerText) && Intrinsics.areEqual(this.bodyKey, freezeType.bodyKey) && Intrinsics.areEqual(this.bodyText, freezeType.bodyText) && Intrinsics.areEqual(this.ctaKey, freezeType.ctaKey) && Intrinsics.areEqual(this.ctaText, freezeType.ctaText) && Intrinsics.areEqual(this.ctaDeeplink, freezeType.ctaDeeplink);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getFreezeStatus() {
        return this.freezeStatus;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHeaderKey() {
        return this.headerKey;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    public int hashCode() {
        Integer num = this.freezeStatus;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tagKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tagText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tagBg;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.headerKey;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.headerText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bodyKey;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bodyText;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ctaKey;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.ctaText;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.ctaDeeplink;
        return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTagBg() {
        return this.tagBg;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTagKey() {
        return this.tagKey;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTagText() {
        return this.tagText;
    }

    public String toString() {
        return "FreezeType(freezeStatus=" + this.freezeStatus + ", tagKey=" + this.tagKey + ", tagText=" + this.tagText + ", tagBg=" + this.tagBg + ", headerKey=" + this.headerKey + ", headerText=" + this.headerText + ", bodyKey=" + this.bodyKey + ", bodyText=" + this.bodyText + ", ctaKey=" + this.ctaKey + ", ctaText=" + this.ctaText + ", ctaDeeplink=" + this.ctaDeeplink + ")";
    }
}
