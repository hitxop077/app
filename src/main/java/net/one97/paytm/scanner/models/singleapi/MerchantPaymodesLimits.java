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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/MerchantPaymodesLimits;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "msg", "", "payMode", "limit", "showPopUp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "getPayMode", "setPayMode", "getLimit", "setLimit", "getShowPopUp", "()Z", "setShowPopUp", "(Z)V", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MerchantPaymodesLimits extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("limit")
    private String limit;

    @SerializedName("msg")
    private String msg;

    @SerializedName("payMode")
    private String payMode;

    @SerializedName("showPopUp")
    private boolean showPopUp;

    public MerchantPaymodesLimits() {
        this(null, null, null, false, 15, null);
    }

    public static /* synthetic */ MerchantPaymodesLimits copy$default(MerchantPaymodesLimits merchantPaymodesLimits, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = merchantPaymodesLimits.msg;
        }
        if ((i10 & 2) != 0) {
            str2 = merchantPaymodesLimits.payMode;
        }
        if ((i10 & 4) != 0) {
            str3 = merchantPaymodesLimits.limit;
        }
        if ((i10 & 8) != 0) {
            z10 = merchantPaymodesLimits.showPopUp;
        }
        return merchantPaymodesLimits.copy(str, str2, str3, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowPopUp() {
        return this.showPopUp;
    }

    public final MerchantPaymodesLimits copy(String msg, String payMode, String limit, boolean showPopUp) {
        return new MerchantPaymodesLimits(msg, payMode, limit, showPopUp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchantPaymodesLimits)) {
            return false;
        }
        MerchantPaymodesLimits merchantPaymodesLimits = (MerchantPaymodesLimits) other;
        return Intrinsics.areEqual(this.msg, merchantPaymodesLimits.msg) && Intrinsics.areEqual(this.payMode, merchantPaymodesLimits.payMode) && Intrinsics.areEqual(this.limit, merchantPaymodesLimits.limit) && this.showPopUp == merchantPaymodesLimits.showPopUp;
    }

    public final String getLimit() {
        return this.limit;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getPayMode() {
        return this.payMode;
    }

    public final boolean getShowPopUp() {
        return this.showPopUp;
    }

    public int hashCode() {
        String str = this.msg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payMode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.limit;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.showPopUp);
    }

    public final void setLimit(String str) {
        this.limit = str;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setPayMode(String str) {
        this.payMode = str;
    }

    public final void setShowPopUp(boolean z10) {
        this.showPopUp = z10;
    }

    public String toString() {
        return "MerchantPaymodesLimits(msg=" + this.msg + ", payMode=" + this.payMode + ", limit=" + this.limit + ", showPopUp=" + this.showPopUp + ")";
    }

    public /* synthetic */ MerchantPaymodesLimits(String str, String str2, String str3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10);
    }

    public MerchantPaymodesLimits(String str, String str2, String str3, boolean z10) {
        this.msg = str;
        this.payMode = str2;
        this.limit = str3;
        this.showPopUp = z10;
    }
}
