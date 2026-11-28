package net.one97.paytm.upi.transaction.common.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.upi.transaction.common.models.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\u001eR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b%\u0010\u000b\"\u0004\b&\u0010\u001e¨\u0006'"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/HicDZW;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "displayText", p497q7.SFMiYa.EXTRA_INTENT_ORDER_ID, "deepLink", "logoUrl", "category", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/upi/transaction/common/models/HicDZW;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayText", "setDisplayText", "(Ljava/lang/String;)V", "getOrderID", "setOrderID", "getDeepLink", "setDeepLink", "getLogoUrl", "setLogoUrl", "getCategory", "setCategory", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MTSFAccountDetail extends IJRPaytmDataModel {

    @SerializedName("category")
    private String category;

    @SerializedName("deepLink")
    private String deepLink;

    @SerializedName("displayText")
    private String displayText;

    @SerializedName("logoUrl")
    private String logoUrl;

    @SerializedName("order")
    private String orderID;

    public MTSFAccountDetail(String displayText, String orderID, String deepLink, String logoUrl, String category) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(logoUrl, "logoUrl");
        Intrinsics.checkNotNullParameter(category, "category");
        this.displayText = displayText;
        this.orderID = orderID;
        this.deepLink = deepLink;
        this.logoUrl = logoUrl;
        this.category = category;
    }

    public static /* synthetic */ MTSFAccountDetail copy$default(MTSFAccountDetail mTSFAccountDetail, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mTSFAccountDetail.displayText;
        }
        if ((i10 & 2) != 0) {
            str2 = mTSFAccountDetail.orderID;
        }
        if ((i10 & 4) != 0) {
            str3 = mTSFAccountDetail.deepLink;
        }
        if ((i10 & 8) != 0) {
            str4 = mTSFAccountDetail.logoUrl;
        }
        if ((i10 & 16) != 0) {
            str5 = mTSFAccountDetail.category;
        }
        String str6 = str5;
        String str7 = str3;
        return mTSFAccountDetail.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderID() {
        return this.orderID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    public final MTSFAccountDetail copy(String displayText, String orderID, String deepLink, String logoUrl, String category) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(logoUrl, "logoUrl");
        Intrinsics.checkNotNullParameter(category, "category");
        return new MTSFAccountDetail(displayText, orderID, deepLink, logoUrl, category);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MTSFAccountDetail)) {
            return false;
        }
        MTSFAccountDetail mTSFAccountDetail = (MTSFAccountDetail) other;
        return Intrinsics.areEqual(this.displayText, mTSFAccountDetail.displayText) && Intrinsics.areEqual(this.orderID, mTSFAccountDetail.orderID) && Intrinsics.areEqual(this.deepLink, mTSFAccountDetail.deepLink) && Intrinsics.areEqual(this.logoUrl, mTSFAccountDetail.logoUrl) && Intrinsics.areEqual(this.category, mTSFAccountDetail.category);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getOrderID() {
        return this.orderID;
    }

    public int hashCode() {
        return (((((((this.displayText.hashCode() * 31) + this.orderID.hashCode()) * 31) + this.deepLink.hashCode()) * 31) + this.logoUrl.hashCode()) * 31) + this.category.hashCode();
    }

    public final void setCategory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.category = str;
    }

    public final void setDeepLink(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deepLink = str;
    }

    public final void setDisplayText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayText = str;
    }

    public final void setLogoUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logoUrl = str;
    }

    public final void setOrderID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.orderID = str;
    }

    public String toString() {
        return "MTSFAccountDetail(displayText=" + this.displayText + ", orderID=" + this.orderID + ", deepLink=" + this.deepLink + ", logoUrl=" + this.logoUrl + ", category=" + this.category + ")";
    }
}
