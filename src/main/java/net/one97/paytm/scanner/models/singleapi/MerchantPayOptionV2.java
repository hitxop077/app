package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\rJ\u001d\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JD\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0003\u0010\r\"\u0004\b\u000e\u0010\u000fR2\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/MerchantPayOptionV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "isRecentPayModeAtTop", "", "paymentModes", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/PaymentModesV2;", "Lkotlin/collections/ArrayList;", "tpapProfile", "Lnet/one97/paytm/scanner/models/singleapi/TpapProfile;", "<init>", "(Ljava/lang/Boolean;Ljava/util/ArrayList;Lnet/one97/paytm/scanner/models/singleapi/TpapProfile;)V", "()Ljava/lang/Boolean;", "setRecentPayModeAtTop", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getPaymentModes", "()Ljava/util/ArrayList;", "setPaymentModes", "(Ljava/util/ArrayList;)V", "getTpapProfile", "()Lnet/one97/paytm/scanner/models/singleapi/TpapProfile;", "setTpapProfile", "(Lnet/one97/paytm/scanner/models/singleapi/TpapProfile;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/util/ArrayList;Lnet/one97/paytm/scanner/models/singleapi/TpapProfile;)Lnet/one97/paytm/scanner/models/singleapi/MerchantPayOptionV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MerchantPayOptionV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("isRecentPayModeAtTop")
    private Boolean isRecentPayModeAtTop;

    @SerializedName("paymentModes")
    private ArrayList<PaymentModesV2> paymentModes;

    @SerializedName("tpapProfile")
    private TpapProfile tpapProfile;

    public MerchantPayOptionV2() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MerchantPayOptionV2 copy$default(MerchantPayOptionV2 merchantPayOptionV2, Boolean bool, ArrayList arrayList, TpapProfile tpapProfile, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = merchantPayOptionV2.isRecentPayModeAtTop;
        }
        if ((i10 & 2) != 0) {
            arrayList = merchantPayOptionV2.paymentModes;
        }
        if ((i10 & 4) != 0) {
            tpapProfile = merchantPayOptionV2.tpapProfile;
        }
        return merchantPayOptionV2.copy(bool, arrayList, tpapProfile);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsRecentPayModeAtTop() {
        return this.isRecentPayModeAtTop;
    }

    public final ArrayList<PaymentModesV2> component2() {
        return this.paymentModes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TpapProfile getTpapProfile() {
        return this.tpapProfile;
    }

    public final MerchantPayOptionV2 copy(Boolean isRecentPayModeAtTop, ArrayList<PaymentModesV2> paymentModes, TpapProfile tpapProfile) {
        return new MerchantPayOptionV2(isRecentPayModeAtTop, paymentModes, tpapProfile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchantPayOptionV2)) {
            return false;
        }
        MerchantPayOptionV2 merchantPayOptionV2 = (MerchantPayOptionV2) other;
        return Intrinsics.areEqual(this.isRecentPayModeAtTop, merchantPayOptionV2.isRecentPayModeAtTop) && Intrinsics.areEqual(this.paymentModes, merchantPayOptionV2.paymentModes) && Intrinsics.areEqual(this.tpapProfile, merchantPayOptionV2.tpapProfile);
    }

    public final ArrayList<PaymentModesV2> getPaymentModes() {
        return this.paymentModes;
    }

    public final TpapProfile getTpapProfile() {
        return this.tpapProfile;
    }

    public int hashCode() {
        Boolean bool = this.isRecentPayModeAtTop;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ArrayList<PaymentModesV2> arrayList = this.paymentModes;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        TpapProfile tpapProfile = this.tpapProfile;
        return iHashCode2 + (tpapProfile != null ? tpapProfile.hashCode() : 0);
    }

    public final Boolean isRecentPayModeAtTop() {
        return this.isRecentPayModeAtTop;
    }

    public final void setPaymentModes(ArrayList<PaymentModesV2> arrayList) {
        this.paymentModes = arrayList;
    }

    public final void setRecentPayModeAtTop(Boolean bool) {
        this.isRecentPayModeAtTop = bool;
    }

    public final void setTpapProfile(TpapProfile tpapProfile) {
        this.tpapProfile = tpapProfile;
    }

    public String toString() {
        return "MerchantPayOptionV2(isRecentPayModeAtTop=" + this.isRecentPayModeAtTop + ", paymentModes=" + this.paymentModes + ", tpapProfile=" + this.tpapProfile + ")";
    }

    public /* synthetic */ MerchantPayOptionV2(Boolean bool, ArrayList arrayList, TpapProfile tpapProfile, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : arrayList, (i10 & 4) != 0 ? null : tpapProfile);
    }

    public MerchantPayOptionV2(Boolean bool, ArrayList<PaymentModesV2> arrayList, TpapProfile tpapProfile) {
        this.isRecentPayModeAtTop = bool;
        this.paymentModes = arrayList;
        this.tpapProfile = tpapProfile;
    }
}
