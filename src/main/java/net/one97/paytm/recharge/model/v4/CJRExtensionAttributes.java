package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u00109\u001a\u00020:J\u0006\u0010;\u001a\u00020:J\u0006\u0010<\u001a\u00020:J\u0006\u0010=\u001a\u00020:J\u0006\u0010>\u001a\u00020:J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010A\u001a\u00020\bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010&J\t\u0010E\u001a\u00020\nHÆ\u0003J\t\u0010F\u001a\u00020\nHÆ\u0003J\t\u0010G\u001a\u00020\nHÆ\u0003J\t\u0010H\u001a\u00020\nHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003J\t\u0010K\u001a\u00020\bHÆ\u0003J \u0001\u0010L\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020:2\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0003J\t\u0010Q\u001a\u00020\bHÖ\u0001J\t\u0010R\u001a\u00020\nHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\"\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010,R\u001e\u0010\u000e\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010#\"\u0004\b.\u0010,R\u001e\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010#\"\u0004\b0\u0010,R\u001e\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010#\"\u0004\b2\u0010,R\u001e\u0010\u0011\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010!R\u001e\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001f\"\u0004\b6\u0010!R\u001e\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u0010!¨\u0006S"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRExtensionAttributes;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "catServices", "Lnet/one97/paytm/recharge/model/v4/CJRExtraServices;", "catProperties", "", "Lnet/one97/paytm/recharge/model/v4/FooterMenu;", "convenienceFees", "", "errorType", "", "errorImage", "preFillFirstRecent", "browsePlansCategory", "recentTempType", "bbpsLogoLanding", "bbpsLogoUrl", "operatorGridColumnCount", "browsePlanForceAlphanumericKeyboard", "clpForceAlphanumericKeyboard", "<init>", "(Lnet/one97/paytm/recharge/model/v4/CJRExtraServices;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)V", "getCatServices", "()Lnet/one97/paytm/recharge/model/v4/CJRExtraServices;", "setCatServices", "(Lnet/one97/paytm/recharge/model/v4/CJRExtraServices;)V", "getCatProperties", "()Ljava/util/List;", "setCatProperties", "(Ljava/util/List;)V", "getConvenienceFees", "()I", "setConvenienceFees", "(I)V", "getErrorType", "()Ljava/lang/String;", "getErrorImage", "getPreFillFirstRecent", "()Ljava/lang/Integer;", "setPreFillFirstRecent", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBrowsePlansCategory", "setBrowsePlansCategory", "(Ljava/lang/String;)V", "getRecentTempType", "setRecentTempType", "getBbpsLogoLanding", "setBbpsLogoLanding", "getBbpsLogoUrl", "setBbpsLogoUrl", "getOperatorGridColumnCount", "setOperatorGridColumnCount", "getBrowsePlanForceAlphanumericKeyboard", "setBrowsePlanForceAlphanumericKeyboard", "getClpForceAlphanumericKeyboard", "setClpForceAlphanumericKeyboard", "isConvenienceFeeApplicable", "", "isPreFillFirstRecentEnabled", "isBBPSCategoryLogoEnabled", "shouldForceAlphaNumericKeyboardOnBrowsePlan", "shouldForceAlphaNumericKeyboardOnClp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lnet/one97/paytm/recharge/model/v4/CJRExtraServices;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)Lnet/one97/paytm/recharge/model/v4/CJRExtensionAttributes;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRExtensionAttributes implements IJRDataModel {

    @SerializedName("bbps_logo_landing")
    private String bbpsLogoLanding;

    @SerializedName(SFMiYa.INTENT_EXTRA_BBPS_LOGO_URL)
    private String bbpsLogoUrl;

    @SerializedName("browse_plan_alphakey")
    private int browsePlanForceAlphanumericKeyboard;

    @SerializedName("browsePlansCategory")
    private String browsePlansCategory;

    @SerializedName("catProperties")
    private List<FooterMenu> catProperties;

    @SerializedName("catServices")
    private CJRExtraServices catServices;

    @SerializedName("clp_alphakey")
    private int clpForceAlphanumericKeyboard;

    @SerializedName("conv_fee")
    private int convenienceFees;

    @SerializedName("errorImage")
    private final String errorImage;

    @SerializedName("errorDisplayType")
    private final String errorType;

    @SerializedName("operator_grid_column_count")
    private int operatorGridColumnCount;

    @SerializedName("prefillFirstRecent")
    private Integer preFillFirstRecent;

    @SerializedName("recentTempType")
    private String recentTempType;

    public CJRExtensionAttributes(CJRExtraServices cJRExtraServices, List<FooterMenu> list, int i10, String str, String str2, Integer num, String browsePlansCategory, String recentTempType, String bbpsLogoLanding, String bbpsLogoUrl, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(browsePlansCategory, "browsePlansCategory");
        Intrinsics.checkNotNullParameter(recentTempType, "recentTempType");
        Intrinsics.checkNotNullParameter(bbpsLogoLanding, "bbpsLogoLanding");
        Intrinsics.checkNotNullParameter(bbpsLogoUrl, "bbpsLogoUrl");
        this.catServices = cJRExtraServices;
        this.catProperties = list;
        this.convenienceFees = i10;
        this.errorType = str;
        this.errorImage = str2;
        this.preFillFirstRecent = num;
        this.browsePlansCategory = browsePlansCategory;
        this.recentTempType = recentTempType;
        this.bbpsLogoLanding = bbpsLogoLanding;
        this.bbpsLogoUrl = bbpsLogoUrl;
        this.operatorGridColumnCount = i11;
        this.browsePlanForceAlphanumericKeyboard = i12;
        this.clpForceAlphanumericKeyboard = i13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRExtensionAttributes copy$default(CJRExtensionAttributes cJRExtensionAttributes, CJRExtraServices cJRExtraServices, List list, int i10, String str, String str2, Integer num, String str3, String str4, String str5, String str6, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            cJRExtraServices = cJRExtensionAttributes.catServices;
        }
        return cJRExtensionAttributes.copy(cJRExtraServices, (i14 & 2) != 0 ? cJRExtensionAttributes.catProperties : list, (i14 & 4) != 0 ? cJRExtensionAttributes.convenienceFees : i10, (i14 & 8) != 0 ? cJRExtensionAttributes.errorType : str, (i14 & 16) != 0 ? cJRExtensionAttributes.errorImage : str2, (i14 & 32) != 0 ? cJRExtensionAttributes.preFillFirstRecent : num, (i14 & 64) != 0 ? cJRExtensionAttributes.browsePlansCategory : str3, (i14 & 128) != 0 ? cJRExtensionAttributes.recentTempType : str4, (i14 & 256) != 0 ? cJRExtensionAttributes.bbpsLogoLanding : str5, (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? cJRExtensionAttributes.bbpsLogoUrl : str6, (i14 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? cJRExtensionAttributes.operatorGridColumnCount : i11, (i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? cJRExtensionAttributes.browsePlanForceAlphanumericKeyboard : i12, (i14 & 4096) != 0 ? cJRExtensionAttributes.clpForceAlphanumericKeyboard : i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CJRExtraServices getCatServices() {
        return this.catServices;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBbpsLogoUrl() {
        return this.bbpsLogoUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getOperatorGridColumnCount() {
        return this.operatorGridColumnCount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getBrowsePlanForceAlphanumericKeyboard() {
        return this.browsePlanForceAlphanumericKeyboard;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getClpForceAlphanumericKeyboard() {
        return this.clpForceAlphanumericKeyboard;
    }

    public final List<FooterMenu> component2() {
        return this.catProperties;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getConvenienceFees() {
        return this.convenienceFees;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorImage() {
        return this.errorImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getPreFillFirstRecent() {
        return this.preFillFirstRecent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBrowsePlansCategory() {
        return this.browsePlansCategory;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRecentTempType() {
        return this.recentTempType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBbpsLogoLanding() {
        return this.bbpsLogoLanding;
    }

    public final CJRExtensionAttributes copy(CJRExtraServices catServices, List<FooterMenu> catProperties, int convenienceFees, String errorType, String errorImage, Integer preFillFirstRecent, String browsePlansCategory, String recentTempType, String bbpsLogoLanding, String bbpsLogoUrl, int operatorGridColumnCount, int browsePlanForceAlphanumericKeyboard, int clpForceAlphanumericKeyboard) {
        Intrinsics.checkNotNullParameter(browsePlansCategory, "browsePlansCategory");
        Intrinsics.checkNotNullParameter(recentTempType, "recentTempType");
        Intrinsics.checkNotNullParameter(bbpsLogoLanding, "bbpsLogoLanding");
        Intrinsics.checkNotNullParameter(bbpsLogoUrl, "bbpsLogoUrl");
        return new CJRExtensionAttributes(catServices, catProperties, convenienceFees, errorType, errorImage, preFillFirstRecent, browsePlansCategory, recentTempType, bbpsLogoLanding, bbpsLogoUrl, operatorGridColumnCount, browsePlanForceAlphanumericKeyboard, clpForceAlphanumericKeyboard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRExtensionAttributes)) {
            return false;
        }
        CJRExtensionAttributes cJRExtensionAttributes = (CJRExtensionAttributes) other;
        return Intrinsics.areEqual(this.catServices, cJRExtensionAttributes.catServices) && Intrinsics.areEqual(this.catProperties, cJRExtensionAttributes.catProperties) && this.convenienceFees == cJRExtensionAttributes.convenienceFees && Intrinsics.areEqual(this.errorType, cJRExtensionAttributes.errorType) && Intrinsics.areEqual(this.errorImage, cJRExtensionAttributes.errorImage) && Intrinsics.areEqual(this.preFillFirstRecent, cJRExtensionAttributes.preFillFirstRecent) && Intrinsics.areEqual(this.browsePlansCategory, cJRExtensionAttributes.browsePlansCategory) && Intrinsics.areEqual(this.recentTempType, cJRExtensionAttributes.recentTempType) && Intrinsics.areEqual(this.bbpsLogoLanding, cJRExtensionAttributes.bbpsLogoLanding) && Intrinsics.areEqual(this.bbpsLogoUrl, cJRExtensionAttributes.bbpsLogoUrl) && this.operatorGridColumnCount == cJRExtensionAttributes.operatorGridColumnCount && this.browsePlanForceAlphanumericKeyboard == cJRExtensionAttributes.browsePlanForceAlphanumericKeyboard && this.clpForceAlphanumericKeyboard == cJRExtensionAttributes.clpForceAlphanumericKeyboard;
    }

    public final String getBbpsLogoLanding() {
        return this.bbpsLogoLanding;
    }

    public final String getBbpsLogoUrl() {
        return this.bbpsLogoUrl;
    }

    public final int getBrowsePlanForceAlphanumericKeyboard() {
        return this.browsePlanForceAlphanumericKeyboard;
    }

    public final String getBrowsePlansCategory() {
        return this.browsePlansCategory;
    }

    public final List<FooterMenu> getCatProperties() {
        return this.catProperties;
    }

    public final CJRExtraServices getCatServices() {
        return this.catServices;
    }

    public final int getClpForceAlphanumericKeyboard() {
        return this.clpForceAlphanumericKeyboard;
    }

    public final int getConvenienceFees() {
        return this.convenienceFees;
    }

    public final String getErrorImage() {
        return this.errorImage;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final int getOperatorGridColumnCount() {
        return this.operatorGridColumnCount;
    }

    public final Integer getPreFillFirstRecent() {
        return this.preFillFirstRecent;
    }

    public final String getRecentTempType() {
        return this.recentTempType;
    }

    public int hashCode() {
        CJRExtraServices cJRExtraServices = this.catServices;
        int iHashCode = (cJRExtraServices == null ? 0 : cJRExtraServices.hashCode()) * 31;
        List<FooterMenu> list = this.catProperties;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.convenienceFees)) * 31;
        String str = this.errorType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorImage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.preFillFirstRecent;
        return ((((((((((((((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + this.browsePlansCategory.hashCode()) * 31) + this.recentTempType.hashCode()) * 31) + this.bbpsLogoLanding.hashCode()) * 31) + this.bbpsLogoUrl.hashCode()) * 31) + Integer.hashCode(this.operatorGridColumnCount)) * 31) + Integer.hashCode(this.browsePlanForceAlphanumericKeyboard)) * 31) + Integer.hashCode(this.clpForceAlphanumericKeyboard);
    }

    public final boolean isBBPSCategoryLogoEnabled() {
        return StringsKt.equals("1", this.bbpsLogoLanding, true);
    }

    public final boolean isConvenienceFeeApplicable() {
        return this.convenienceFees == 1;
    }

    public final boolean isPreFillFirstRecentEnabled() {
        Integer num = this.preFillFirstRecent;
        return num != null && num.intValue() == 1;
    }

    public final void setBbpsLogoLanding(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bbpsLogoLanding = str;
    }

    public final void setBbpsLogoUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bbpsLogoUrl = str;
    }

    public final void setBrowsePlanForceAlphanumericKeyboard(int i10) {
        this.browsePlanForceAlphanumericKeyboard = i10;
    }

    public final void setBrowsePlansCategory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.browsePlansCategory = str;
    }

    public final void setCatProperties(List<FooterMenu> list) {
        this.catProperties = list;
    }

    public final void setCatServices(CJRExtraServices cJRExtraServices) {
        this.catServices = cJRExtraServices;
    }

    public final void setClpForceAlphanumericKeyboard(int i10) {
        this.clpForceAlphanumericKeyboard = i10;
    }

    public final void setConvenienceFees(int i10) {
        this.convenienceFees = i10;
    }

    public final void setOperatorGridColumnCount(int i10) {
        this.operatorGridColumnCount = i10;
    }

    public final void setPreFillFirstRecent(Integer num) {
        this.preFillFirstRecent = num;
    }

    public final void setRecentTempType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recentTempType = str;
    }

    public final boolean shouldForceAlphaNumericKeyboardOnBrowsePlan() {
        return this.browsePlanForceAlphanumericKeyboard == 1;
    }

    public final boolean shouldForceAlphaNumericKeyboardOnClp() {
        return this.clpForceAlphanumericKeyboard == 1;
    }

    public String toString() {
        return "CJRExtensionAttributes(catServices=" + this.catServices + ", catProperties=" + this.catProperties + ", convenienceFees=" + this.convenienceFees + ", errorType=" + this.errorType + ", errorImage=" + this.errorImage + ", preFillFirstRecent=" + this.preFillFirstRecent + ", browsePlansCategory=" + this.browsePlansCategory + ", recentTempType=" + this.recentTempType + ", bbpsLogoLanding=" + this.bbpsLogoLanding + ", bbpsLogoUrl=" + this.bbpsLogoUrl + ", operatorGridColumnCount=" + this.operatorGridColumnCount + ", browsePlanForceAlphanumericKeyboard=" + this.browsePlanForceAlphanumericKeyboard + ", clpForceAlphanumericKeyboard=" + this.clpForceAlphanumericKeyboard + ")";
    }

    public /* synthetic */ CJRExtensionAttributes(CJRExtraServices cJRExtraServices, List list, int i10, String str, String str2, Integer num, String str3, String str4, String str5, String str6, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : cJRExtraServices, list, i10, (i14 & 8) != 0 ? null : str, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? 0 : num, str3, str4, str5, str6, i11, (i14 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : i12, (i14 & 4096) != 0 ? 0 : i13);
    }
}
