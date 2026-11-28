package Id;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: Id.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0016J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0016JÄ\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0016J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00101\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u00105R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b6\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b7\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b:\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b;\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b<\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b=\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b>\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b?\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b@\u0010\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\bA\u0010\u0016R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00101\u001a\u0004\bB\u0010\u0016R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\bC\u0010\u0016¨\u0006D"}, d2 = {"LId/AAnYcst;", "Ljava/io/Serializable;", "", "name", "copyType", "savingText", "userId", "LId/MY3jR;", "codeInfo", SFMiYa.FAV_PRODUCT_ID, "categoryName", "landingPageUrl", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "term_condition", "term_condition_heading", "how_to_redeem", "how_to_redeem_v2", "how_to_redeem_heading", "productName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LId/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()LId/MY3jR;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LId/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LId/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getCopyType", "setCopyType", "(Ljava/lang/String;)V", "getSavingText", "getUserId", "LId/MY3jR;", "getCodeInfo", "getProductId", "getCategoryName", "getLandingPageUrl", "getIcon", "getTerm_condition", "getTerm_condition_heading", "getHow_to_redeem", "getHow_to_redeem_v2", "getHow_to_redeem_heading", "getProductName", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DealData implements Serializable {
    public static final int $stable = 8;

    @SerializedName("categoryName")
    private final String categoryName;

    @SerializedName("codeInfo")
    private final CodeInfo codeInfo;

    @SerializedName(SFMiYa.CODE_TYPE)
    private String copyType;

    @SerializedName("how_to_redeem")
    private final String how_to_redeem;

    @SerializedName("how_to_redeem_heading")
    private final String how_to_redeem_heading;

    @SerializedName("how_to_redeem_v2")
    private final String how_to_redeem_v2;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private final String icon;

    @SerializedName("landingPageUrl")
    private final String landingPageUrl;

    @SerializedName("name")
    private final String name;

    @SerializedName(SFMiYa.FAV_PRODUCT_ID)
    private final String productId;

    @SerializedName("productName")
    private final String productName;

    @SerializedName("savingText")
    private final String savingText;

    @SerializedName("term_condition")
    private final String term_condition;

    @SerializedName("term_condition_heading")
    private final String term_condition_heading;

    @SerializedName("userId")
    private final String userId;

    public DealData(String str, String str2, String str3, String str4, CodeInfo mY3jR, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.name = str;
        this.copyType = str2;
        this.savingText = str3;
        this.userId = str4;
        this.codeInfo = mY3jR;
        this.productId = str5;
        this.categoryName = str6;
        this.landingPageUrl = str7;
        this.icon = str8;
        this.term_condition = str9;
        this.term_condition_heading = str10;
        this.how_to_redeem = str11;
        this.how_to_redeem_v2 = str12;
        this.how_to_redeem_heading = str13;
        this.productName = str14;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTerm_condition() {
        return this.term_condition;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTerm_condition_heading() {
        return this.term_condition_heading;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getHow_to_redeem() {
        return this.how_to_redeem;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getHow_to_redeem_v2() {
        return this.how_to_redeem_v2;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getHow_to_redeem_heading() {
        return this.how_to_redeem_heading;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCopyType() {
        return this.copyType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSavingText() {
        return this.savingText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CodeInfo getCodeInfo() {
        return this.codeInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLandingPageUrl() {
        return this.landingPageUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public final DealData copy(String name, String copyType, String savingText, String userId, CodeInfo codeInfo, String productId, String categoryName, String landingPageUrl, String icon, String term_condition, String term_condition_heading, String how_to_redeem, String how_to_redeem_v2, String how_to_redeem_heading, String productName) {
        return new DealData(name, copyType, savingText, userId, codeInfo, productId, categoryName, landingPageUrl, icon, term_condition, term_condition_heading, how_to_redeem, how_to_redeem_v2, how_to_redeem_heading, productName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealData)) {
            return false;
        }
        DealData dealData = (DealData) other;
        return Intrinsics.areEqual(this.name, dealData.name) && Intrinsics.areEqual(this.copyType, dealData.copyType) && Intrinsics.areEqual(this.savingText, dealData.savingText) && Intrinsics.areEqual(this.userId, dealData.userId) && Intrinsics.areEqual(this.codeInfo, dealData.codeInfo) && Intrinsics.areEqual(this.productId, dealData.productId) && Intrinsics.areEqual(this.categoryName, dealData.categoryName) && Intrinsics.areEqual(this.landingPageUrl, dealData.landingPageUrl) && Intrinsics.areEqual(this.icon, dealData.icon) && Intrinsics.areEqual(this.term_condition, dealData.term_condition) && Intrinsics.areEqual(this.term_condition_heading, dealData.term_condition_heading) && Intrinsics.areEqual(this.how_to_redeem, dealData.how_to_redeem) && Intrinsics.areEqual(this.how_to_redeem_v2, dealData.how_to_redeem_v2) && Intrinsics.areEqual(this.how_to_redeem_heading, dealData.how_to_redeem_heading) && Intrinsics.areEqual(this.productName, dealData.productName);
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final CodeInfo getCodeInfo() {
        return this.codeInfo;
    }

    public final String getCopyType() {
        return this.copyType;
    }

    public final String getHow_to_redeem() {
        return this.how_to_redeem;
    }

    public final String getHow_to_redeem_heading() {
        return this.how_to_redeem_heading;
    }

    public final String getHow_to_redeem_v2() {
        return this.how_to_redeem_v2;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLandingPageUrl() {
        return this.landingPageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getSavingText() {
        return this.savingText;
    }

    public final String getTerm_condition() {
        return this.term_condition;
    }

    public final String getTerm_condition_heading() {
        return this.term_condition_heading;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.copyType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.savingText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CodeInfo mY3jR = this.codeInfo;
        int iHashCode5 = (iHashCode4 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        String str5 = this.productId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.categoryName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.landingPageUrl;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.icon;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.term_condition;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.term_condition_heading;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.how_to_redeem;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.how_to_redeem_v2;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.how_to_redeem_heading;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.productName;
        return iHashCode14 + (str14 != null ? str14.hashCode() : 0);
    }

    public final void setCopyType(String str) {
        this.copyType = str;
    }

    public String toString() {
        return "DealData(name=" + this.name + ", copyType=" + this.copyType + ", savingText=" + this.savingText + ", userId=" + this.userId + ", codeInfo=" + this.codeInfo + ", productId=" + this.productId + ", categoryName=" + this.categoryName + ", landingPageUrl=" + this.landingPageUrl + ", icon=" + this.icon + ", term_condition=" + this.term_condition + ", term_condition_heading=" + this.term_condition_heading + ", how_to_redeem=" + this.how_to_redeem + ", how_to_redeem_v2=" + this.how_to_redeem_v2 + ", how_to_redeem_heading=" + this.how_to_redeem_heading + ", productName=" + this.productName + ")";
    }
}
