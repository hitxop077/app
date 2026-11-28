package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003JE\u0010\u0011\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R2\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR2\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/GroupedMerchantPayOption;", "Lnet/one97/paytm/nativesdk/common/model/MerchantPayOption;", "paytmFeatured", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "Lkotlin/collections/ArrayList;", "otherOptions", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getPaytmFeatured", "()Ljava/util/ArrayList;", "setPaytmFeatured", "(Ljava/util/ArrayList;)V", "getOtherOptions", "setOtherOptions", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GroupedMerchantPayOption extends MerchantPayOption {
    public static final int $stable = 8;

    @SerializedName("other_options")
    private ArrayList<PaymentModes> otherOptions;

    @SerializedName("paytm_featured")
    private ArrayList<PaymentModes> paytmFeatured;

    public GroupedMerchantPayOption() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupedMerchantPayOption copy$default(GroupedMerchantPayOption groupedMerchantPayOption, ArrayList arrayList, ArrayList arrayList2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = groupedMerchantPayOption.paytmFeatured;
        }
        if ((i10 & 2) != 0) {
            arrayList2 = groupedMerchantPayOption.otherOptions;
        }
        return groupedMerchantPayOption.copy(arrayList, arrayList2);
    }

    public final ArrayList<PaymentModes> component1() {
        return this.paytmFeatured;
    }

    public final ArrayList<PaymentModes> component2() {
        return this.otherOptions;
    }

    public final GroupedMerchantPayOption copy(ArrayList<PaymentModes> paytmFeatured, ArrayList<PaymentModes> otherOptions) {
        return new GroupedMerchantPayOption(paytmFeatured, otherOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupedMerchantPayOption)) {
            return false;
        }
        GroupedMerchantPayOption groupedMerchantPayOption = (GroupedMerchantPayOption) other;
        return Intrinsics.areEqual(this.paytmFeatured, groupedMerchantPayOption.paytmFeatured) && Intrinsics.areEqual(this.otherOptions, groupedMerchantPayOption.otherOptions);
    }

    public final ArrayList<PaymentModes> getOtherOptions() {
        return this.otherOptions;
    }

    public final ArrayList<PaymentModes> getPaytmFeatured() {
        return this.paytmFeatured;
    }

    public int hashCode() {
        ArrayList<PaymentModes> arrayList = this.paytmFeatured;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<PaymentModes> arrayList2 = this.otherOptions;
        return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final void setOtherOptions(ArrayList<PaymentModes> arrayList) {
        this.otherOptions = arrayList;
    }

    public final void setPaytmFeatured(ArrayList<PaymentModes> arrayList) {
        this.paytmFeatured = arrayList;
    }

    @Override // net.one97.paytm.nativesdk.common.model.MerchantPayOption
    public String toString() {
        return "GroupedMerchantPayOption(paytmFeatured=" + this.paytmFeatured + ", otherOptions=" + this.otherOptions + ")";
    }

    public /* synthetic */ GroupedMerchantPayOption(ArrayList arrayList, ArrayList arrayList2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : arrayList, (i10 & 2) != 0 ? null : arrayList2);
    }

    public GroupedMerchantPayOption(ArrayList<PaymentModes> arrayList, ArrayList<PaymentModes> arrayList2) {
        this.paytmFeatured = arrayList;
        this.otherOptions = arrayList2;
    }
}
