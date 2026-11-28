package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bk\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u0012J\u001d\u0010%\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bHÆ\u0003J\u001d\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003Jt\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b2\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\nHÖ\u0001R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R2\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R2\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R \u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR&\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00062"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/MerchantLimitInfoV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "remainingLimit", "", "merchantRemainingLimits", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/MerchantRemainingLimitsV2;", "Lkotlin/collections/ArrayList;", "excludedPaymodes", "", "message", "merchantPaymodesLimits", "", "Lnet/one97/paytm/scanner/models/singleapi/MerchantPaymodesLimits;", "<init>", "(Ljava/lang/Double;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/List;)V", "getRemainingLimit", "()Ljava/lang/Double;", "setRemainingLimit", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getMerchantRemainingLimits", "()Ljava/util/ArrayList;", "setMerchantRemainingLimits", "(Ljava/util/ArrayList;)V", "getExcludedPaymodes", "setExcludedPaymodes", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getMerchantPaymodesLimits", "()Ljava/util/List;", "setMerchantPaymodesLimits", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/List;)Lnet/one97/paytm/scanner/models/singleapi/MerchantLimitInfoV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MerchantLimitInfoV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("excludedPaymodes")
    private ArrayList<String> excludedPaymodes;

    @SerializedName("merchantPaymodesLimits")
    private List<MerchantPaymodesLimits> merchantPaymodesLimits;

    @SerializedName("merchantRemainingLimits")
    private ArrayList<MerchantRemainingLimitsV2> merchantRemainingLimits;

    @SerializedName("message")
    private String message;

    @SerializedName("remainingLimit")
    private Double remainingLimit;

    public /* synthetic */ MerchantLimitInfoV2(Double d10, ArrayList arrayList, ArrayList arrayList2, String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, (i10 & 2) != 0 ? null : arrayList, (i10 & 4) != 0 ? null : arrayList2, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MerchantLimitInfoV2 copy$default(MerchantLimitInfoV2 merchantLimitInfoV2, Double d10, ArrayList arrayList, ArrayList arrayList2, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = merchantLimitInfoV2.remainingLimit;
        }
        if ((i10 & 2) != 0) {
            arrayList = merchantLimitInfoV2.merchantRemainingLimits;
        }
        if ((i10 & 4) != 0) {
            arrayList2 = merchantLimitInfoV2.excludedPaymodes;
        }
        if ((i10 & 8) != 0) {
            str = merchantLimitInfoV2.message;
        }
        if ((i10 & 16) != 0) {
            list = merchantLimitInfoV2.merchantPaymodesLimits;
        }
        List list2 = list;
        ArrayList arrayList3 = arrayList2;
        return merchantLimitInfoV2.copy(d10, arrayList, arrayList3, str, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getRemainingLimit() {
        return this.remainingLimit;
    }

    public final ArrayList<MerchantRemainingLimitsV2> component2() {
        return this.merchantRemainingLimits;
    }

    public final ArrayList<String> component3() {
        return this.excludedPaymodes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<MerchantPaymodesLimits> component5() {
        return this.merchantPaymodesLimits;
    }

    public final MerchantLimitInfoV2 copy(Double remainingLimit, ArrayList<MerchantRemainingLimitsV2> merchantRemainingLimits, ArrayList<String> excludedPaymodes, String message, List<MerchantPaymodesLimits> merchantPaymodesLimits) {
        return new MerchantLimitInfoV2(remainingLimit, merchantRemainingLimits, excludedPaymodes, message, merchantPaymodesLimits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchantLimitInfoV2)) {
            return false;
        }
        MerchantLimitInfoV2 merchantLimitInfoV2 = (MerchantLimitInfoV2) other;
        return Intrinsics.areEqual((Object) this.remainingLimit, (Object) merchantLimitInfoV2.remainingLimit) && Intrinsics.areEqual(this.merchantRemainingLimits, merchantLimitInfoV2.merchantRemainingLimits) && Intrinsics.areEqual(this.excludedPaymodes, merchantLimitInfoV2.excludedPaymodes) && Intrinsics.areEqual(this.message, merchantLimitInfoV2.message) && Intrinsics.areEqual(this.merchantPaymodesLimits, merchantLimitInfoV2.merchantPaymodesLimits);
    }

    public final ArrayList<String> getExcludedPaymodes() {
        return this.excludedPaymodes;
    }

    public final List<MerchantPaymodesLimits> getMerchantPaymodesLimits() {
        return this.merchantPaymodesLimits;
    }

    public final ArrayList<MerchantRemainingLimitsV2> getMerchantRemainingLimits() {
        return this.merchantRemainingLimits;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Double getRemainingLimit() {
        return this.remainingLimit;
    }

    public int hashCode() {
        Double d10 = this.remainingLimit;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        ArrayList<MerchantRemainingLimitsV2> arrayList = this.merchantRemainingLimits;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.excludedPaymodes;
        int iHashCode3 = (iHashCode2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str = this.message;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<MerchantPaymodesLimits> list = this.merchantPaymodesLimits;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final void setExcludedPaymodes(ArrayList<String> arrayList) {
        this.excludedPaymodes = arrayList;
    }

    public final void setMerchantPaymodesLimits(List<MerchantPaymodesLimits> list) {
        this.merchantPaymodesLimits = list;
    }

    public final void setMerchantRemainingLimits(ArrayList<MerchantRemainingLimitsV2> arrayList) {
        this.merchantRemainingLimits = arrayList;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setRemainingLimit(Double d10) {
        this.remainingLimit = d10;
    }

    public String toString() {
        return "MerchantLimitInfoV2(remainingLimit=" + this.remainingLimit + ", merchantRemainingLimits=" + this.merchantRemainingLimits + ", excludedPaymodes=" + this.excludedPaymodes + ", message=" + this.message + ", merchantPaymodesLimits=" + this.merchantPaymodesLimits + ")";
    }

    public MerchantLimitInfoV2(Double d10, ArrayList<MerchantRemainingLimitsV2> arrayList, ArrayList<String> arrayList2, String str, List<MerchantPaymodesLimits> list) {
        this.remainingLimit = d10;
        this.merchantRemainingLimits = arrayList;
        this.excludedPaymodes = arrayList2;
        this.message = str;
        this.merchantPaymodesLimits = list;
    }
}
