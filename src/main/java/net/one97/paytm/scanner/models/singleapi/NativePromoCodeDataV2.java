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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/NativePromoCodeDataV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "promoCode", "", "promoMsg", "isPromoCodeValid", "", "promoCodeTypeName", "promoCodeMsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getPromoCode", "()Ljava/lang/String;", "getPromoMsg", "()Z", "getPromoCodeTypeName", "getPromoCodeMsg", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativePromoCodeDataV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("isPromoCodeValid")
    private final boolean isPromoCodeValid;

    @SerializedName("promoCode")
    private final String promoCode;

    @SerializedName("promoCodeMsg")
    private final String promoCodeMsg;

    @SerializedName("promoCodeTypeName")
    private final String promoCodeTypeName;

    @SerializedName("promoMsg")
    private final String promoMsg;

    public NativePromoCodeDataV2() {
        this(null, null, false, null, null, 31, null);
    }

    public static /* synthetic */ NativePromoCodeDataV2 copy$default(NativePromoCodeDataV2 nativePromoCodeDataV2, String str, String str2, boolean z10, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nativePromoCodeDataV2.promoCode;
        }
        if ((i10 & 2) != 0) {
            str2 = nativePromoCodeDataV2.promoMsg;
        }
        if ((i10 & 4) != 0) {
            z10 = nativePromoCodeDataV2.isPromoCodeValid;
        }
        if ((i10 & 8) != 0) {
            str3 = nativePromoCodeDataV2.promoCodeTypeName;
        }
        if ((i10 & 16) != 0) {
            str4 = nativePromoCodeDataV2.promoCodeMsg;
        }
        String str5 = str4;
        boolean z11 = z10;
        return nativePromoCodeDataV2.copy(str, str2, z11, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPromoCode() {
        return this.promoCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPromoMsg() {
        return this.promoMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPromoCodeValid() {
        return this.isPromoCodeValid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPromoCodeTypeName() {
        return this.promoCodeTypeName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPromoCodeMsg() {
        return this.promoCodeMsg;
    }

    public final NativePromoCodeDataV2 copy(String promoCode, String promoMsg, boolean isPromoCodeValid, String promoCodeTypeName, String promoCodeMsg) {
        return new NativePromoCodeDataV2(promoCode, promoMsg, isPromoCodeValid, promoCodeTypeName, promoCodeMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativePromoCodeDataV2)) {
            return false;
        }
        NativePromoCodeDataV2 nativePromoCodeDataV2 = (NativePromoCodeDataV2) other;
        return Intrinsics.areEqual(this.promoCode, nativePromoCodeDataV2.promoCode) && Intrinsics.areEqual(this.promoMsg, nativePromoCodeDataV2.promoMsg) && this.isPromoCodeValid == nativePromoCodeDataV2.isPromoCodeValid && Intrinsics.areEqual(this.promoCodeTypeName, nativePromoCodeDataV2.promoCodeTypeName) && Intrinsics.areEqual(this.promoCodeMsg, nativePromoCodeDataV2.promoCodeMsg);
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final String getPromoCodeMsg() {
        return this.promoCodeMsg;
    }

    public final String getPromoCodeTypeName() {
        return this.promoCodeTypeName;
    }

    public final String getPromoMsg() {
        return this.promoMsg;
    }

    public int hashCode() {
        String str = this.promoCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promoMsg;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isPromoCodeValid)) * 31;
        String str3 = this.promoCodeTypeName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.promoCodeMsg;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isPromoCodeValid() {
        return this.isPromoCodeValid;
    }

    public String toString() {
        return "NativePromoCodeDataV2(promoCode=" + this.promoCode + ", promoMsg=" + this.promoMsg + ", isPromoCodeValid=" + this.isPromoCodeValid + ", promoCodeTypeName=" + this.promoCodeTypeName + ", promoCodeMsg=" + this.promoCodeMsg + ")";
    }

    public /* synthetic */ NativePromoCodeDataV2(String str, String str2, boolean z10, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }

    public NativePromoCodeDataV2(String str, String str2, boolean z10, String str3, String str4) {
        this.promoCode = str;
        this.promoMsg = str2;
        this.isPromoCodeValid = z10;
        this.promoCodeTypeName = str3;
        this.promoCodeMsg = str4;
    }
}
