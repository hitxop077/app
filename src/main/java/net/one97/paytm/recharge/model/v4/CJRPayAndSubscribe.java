package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010!Jz\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\u000b\u0010!\"\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRPayAndSubscribe;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "title", "", "knowMoreLabel", "knowMoreUrl", "tncLabel", "tncUrl", "maxAmount", "errorMaxAmount", "errorPromoApply", "isSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getKnowMoreLabel", "setKnowMoreLabel", "getKnowMoreUrl", "setKnowMoreUrl", "getTncLabel", "setTncLabel", "getTncUrl", "setTncUrl", "getMaxAmount", "setMaxAmount", "getErrorMaxAmount", "setErrorMaxAmount", "getErrorPromoApply", "setErrorPromoApply", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/recharge/model/v4/CJRPayAndSubscribe;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRPayAndSubscribe implements IJRDataModel {

    @SerializedName("error_max_amount")
    private String errorMaxAmount;

    @SerializedName("error_promo_apply")
    private String errorPromoApply;

    @SerializedName("is_selected")
    private Boolean isSelected;

    @SerializedName("know_more_label")
    private String knowMoreLabel;

    @SerializedName("know_more_url")
    private String knowMoreUrl;

    @SerializedName("max_amount")
    private String maxAmount;

    @SerializedName("title")
    private String title;

    @SerializedName("tnc_label")
    private String tncLabel;

    @SerializedName("tnc_url")
    private String tncUrl;

    public CJRPayAndSubscribe() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ CJRPayAndSubscribe copy$default(CJRPayAndSubscribe cJRPayAndSubscribe, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRPayAndSubscribe.title;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRPayAndSubscribe.knowMoreLabel;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRPayAndSubscribe.knowMoreUrl;
        }
        if ((i10 & 8) != 0) {
            str4 = cJRPayAndSubscribe.tncLabel;
        }
        if ((i10 & 16) != 0) {
            str5 = cJRPayAndSubscribe.tncUrl;
        }
        if ((i10 & 32) != 0) {
            str6 = cJRPayAndSubscribe.maxAmount;
        }
        if ((i10 & 64) != 0) {
            str7 = cJRPayAndSubscribe.errorMaxAmount;
        }
        if ((i10 & 128) != 0) {
            str8 = cJRPayAndSubscribe.errorPromoApply;
        }
        if ((i10 & 256) != 0) {
            bool = cJRPayAndSubscribe.isSelected;
        }
        String str9 = str8;
        Boolean bool2 = bool;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return cJRPayAndSubscribe.copy(str, str2, str13, str4, str12, str10, str11, str9, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKnowMoreLabel() {
        return this.knowMoreLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKnowMoreUrl() {
        return this.knowMoreUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTncLabel() {
        return this.tncLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTncUrl() {
        return this.tncUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMaxAmount() {
        return this.maxAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getErrorMaxAmount() {
        return this.errorMaxAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getErrorPromoApply() {
        return this.errorPromoApply;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsSelected() {
        return this.isSelected;
    }

    public final CJRPayAndSubscribe copy(String title, String knowMoreLabel, String knowMoreUrl, String tncLabel, String tncUrl, String maxAmount, String errorMaxAmount, String errorPromoApply, Boolean isSelected) {
        return new CJRPayAndSubscribe(title, knowMoreLabel, knowMoreUrl, tncLabel, tncUrl, maxAmount, errorMaxAmount, errorPromoApply, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRPayAndSubscribe)) {
            return false;
        }
        CJRPayAndSubscribe cJRPayAndSubscribe = (CJRPayAndSubscribe) other;
        return Intrinsics.areEqual(this.title, cJRPayAndSubscribe.title) && Intrinsics.areEqual(this.knowMoreLabel, cJRPayAndSubscribe.knowMoreLabel) && Intrinsics.areEqual(this.knowMoreUrl, cJRPayAndSubscribe.knowMoreUrl) && Intrinsics.areEqual(this.tncLabel, cJRPayAndSubscribe.tncLabel) && Intrinsics.areEqual(this.tncUrl, cJRPayAndSubscribe.tncUrl) && Intrinsics.areEqual(this.maxAmount, cJRPayAndSubscribe.maxAmount) && Intrinsics.areEqual(this.errorMaxAmount, cJRPayAndSubscribe.errorMaxAmount) && Intrinsics.areEqual(this.errorPromoApply, cJRPayAndSubscribe.errorPromoApply) && Intrinsics.areEqual(this.isSelected, cJRPayAndSubscribe.isSelected);
    }

    public final String getErrorMaxAmount() {
        return this.errorMaxAmount;
    }

    public final String getErrorPromoApply() {
        return this.errorPromoApply;
    }

    public final String getKnowMoreLabel() {
        return this.knowMoreLabel;
    }

    public final String getKnowMoreUrl() {
        return this.knowMoreUrl;
    }

    public final String getMaxAmount() {
        return this.maxAmount;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTncLabel() {
        return this.tncLabel;
    }

    public final String getTncUrl() {
        return this.tncUrl;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.knowMoreLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.knowMoreUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tncLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tncUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.maxAmount;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.errorMaxAmount;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.errorPromoApply;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.isSelected;
        return iHashCode8 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isSelected() {
        return this.isSelected;
    }

    public final void setErrorMaxAmount(String str) {
        this.errorMaxAmount = str;
    }

    public final void setErrorPromoApply(String str) {
        this.errorPromoApply = str;
    }

    public final void setKnowMoreLabel(String str) {
        this.knowMoreLabel = str;
    }

    public final void setKnowMoreUrl(String str) {
        this.knowMoreUrl = str;
    }

    public final void setMaxAmount(String str) {
        this.maxAmount = str;
    }

    public final void setSelected(Boolean bool) {
        this.isSelected = bool;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTncLabel(String str) {
        this.tncLabel = str;
    }

    public final void setTncUrl(String str) {
        this.tncUrl = str;
    }

    public String toString() {
        return "CJRPayAndSubscribe(title=" + this.title + ", knowMoreLabel=" + this.knowMoreLabel + ", knowMoreUrl=" + this.knowMoreUrl + ", tncLabel=" + this.tncLabel + ", tncUrl=" + this.tncUrl + ", maxAmount=" + this.maxAmount + ", errorMaxAmount=" + this.errorMaxAmount + ", errorPromoApply=" + this.errorPromoApply + ", isSelected=" + this.isSelected + ")";
    }

    public CJRPayAndSubscribe(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool) {
        this.title = str;
        this.knowMoreLabel = str2;
        this.knowMoreUrl = str3;
        this.tncLabel = str4;
        this.tncUrl = str5;
        this.maxAmount = str6;
        this.errorMaxAmount = str7;
        this.errorPromoApply = str8;
        this.isSelected = bool;
    }

    public /* synthetic */ CJRPayAndSubscribe(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : bool);
    }
}
