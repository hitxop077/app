package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003JX\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/CashBackOfferInfo;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "id", "", "displayText", "", "shortDescription", "tncUrl", "campaign", "mov", "", "dynamicContext", "Lnet/one97/paytm/scanner/models/singleapi/DynamicContext;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lnet/one97/paytm/scanner/models/singleapi/DynamicContext;)V", "getId", "()I", "getDisplayText", "()Ljava/lang/String;", "getShortDescription", "getTncUrl", "getCampaign", "getMov", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDynamicContext", "()Lnet/one97/paytm/scanner/models/singleapi/DynamicContext;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lnet/one97/paytm/scanner/models/singleapi/DynamicContext;)Lnet/one97/paytm/scanner/models/singleapi/CashBackOfferInfo;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CashBackOfferInfo implements IJRDataModel {

    @SerializedName("campaign")
    private final String campaign;

    @SerializedName("display_text")
    private final String displayText;

    @SerializedName("dynamic_context")
    private final DynamicContext dynamicContext;

    @SerializedName("id")
    private final int id;

    @SerializedName("mov")
    private final Double mov;

    @SerializedName("short_description")
    private final String shortDescription;

    @SerializedName("tnc")
    private final String tncUrl;

    public CashBackOfferInfo(int i10, String displayText, String shortDescription, String tncUrl, String campaign, Double d10, DynamicContext dynamicContext) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
        Intrinsics.checkNotNullParameter(tncUrl, "tncUrl");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        this.id = i10;
        this.displayText = displayText;
        this.shortDescription = shortDescription;
        this.tncUrl = tncUrl;
        this.campaign = campaign;
        this.mov = d10;
        this.dynamicContext = dynamicContext;
    }

    public static /* synthetic */ CashBackOfferInfo copy$default(CashBackOfferInfo cashBackOfferInfo, int i10, String str, String str2, String str3, String str4, Double d10, DynamicContext dynamicContext, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = cashBackOfferInfo.id;
        }
        if ((i11 & 2) != 0) {
            str = cashBackOfferInfo.displayText;
        }
        if ((i11 & 4) != 0) {
            str2 = cashBackOfferInfo.shortDescription;
        }
        if ((i11 & 8) != 0) {
            str3 = cashBackOfferInfo.tncUrl;
        }
        if ((i11 & 16) != 0) {
            str4 = cashBackOfferInfo.campaign;
        }
        if ((i11 & 32) != 0) {
            d10 = cashBackOfferInfo.mov;
        }
        if ((i11 & 64) != 0) {
            dynamicContext = cashBackOfferInfo.dynamicContext;
        }
        Double d11 = d10;
        DynamicContext dynamicContext2 = dynamicContext;
        String str5 = str4;
        String str6 = str2;
        return cashBackOfferInfo.copy(i10, str, str6, str3, str5, d11, dynamicContext2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShortDescription() {
        return this.shortDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTncUrl() {
        return this.tncUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCampaign() {
        return this.campaign;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getMov() {
        return this.mov;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DynamicContext getDynamicContext() {
        return this.dynamicContext;
    }

    public final CashBackOfferInfo copy(int id2, String displayText, String shortDescription, String tncUrl, String campaign, Double mov, DynamicContext dynamicContext) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
        Intrinsics.checkNotNullParameter(tncUrl, "tncUrl");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        return new CashBackOfferInfo(id2, displayText, shortDescription, tncUrl, campaign, mov, dynamicContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashBackOfferInfo)) {
            return false;
        }
        CashBackOfferInfo cashBackOfferInfo = (CashBackOfferInfo) other;
        return this.id == cashBackOfferInfo.id && Intrinsics.areEqual(this.displayText, cashBackOfferInfo.displayText) && Intrinsics.areEqual(this.shortDescription, cashBackOfferInfo.shortDescription) && Intrinsics.areEqual(this.tncUrl, cashBackOfferInfo.tncUrl) && Intrinsics.areEqual(this.campaign, cashBackOfferInfo.campaign) && Intrinsics.areEqual((Object) this.mov, (Object) cashBackOfferInfo.mov) && Intrinsics.areEqual(this.dynamicContext, cashBackOfferInfo.dynamicContext);
    }

    public final String getCampaign() {
        return this.campaign;
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final DynamicContext getDynamicContext() {
        return this.dynamicContext;
    }

    public final int getId() {
        return this.id;
    }

    public final Double getMov() {
        return this.mov;
    }

    public final String getShortDescription() {
        return this.shortDescription;
    }

    public final String getTncUrl() {
        return this.tncUrl;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.id) * 31) + this.displayText.hashCode()) * 31) + this.shortDescription.hashCode()) * 31) + this.tncUrl.hashCode()) * 31) + this.campaign.hashCode()) * 31;
        Double d10 = this.mov;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        DynamicContext dynamicContext = this.dynamicContext;
        return iHashCode2 + (dynamicContext != null ? dynamicContext.hashCode() : 0);
    }

    public String toString() {
        return "CashBackOfferInfo(id=" + this.id + ", displayText=" + this.displayText + ", shortDescription=" + this.shortDescription + ", tncUrl=" + this.tncUrl + ", campaign=" + this.campaign + ", mov=" + this.mov + ", dynamicContext=" + this.dynamicContext + ")";
    }

    public /* synthetic */ CashBackOfferInfo(int i10, String str, String str2, String str3, String str4, Double d10, DynamicContext dynamicContext, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, str3, str4, (i11 & 32) != 0 ? null : d10, dynamicContext);
    }
}
