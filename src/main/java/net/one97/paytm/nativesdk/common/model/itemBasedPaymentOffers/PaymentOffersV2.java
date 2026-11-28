package net.one97.paytm.nativesdk.common.model.itemBasedPaymentOffers;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR2\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/itemBasedPaymentOffers/PaymentOffersV2;", "", "midLevelCache", "", "items", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/itemBasedPaymentOffers/Items;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/Boolean;Ljava/util/ArrayList;)V", "getMidLevelCache", "()Ljava/lang/Boolean;", "setMidLevelCache", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getItems", "()Ljava/util/ArrayList;", "setItems", "(Ljava/util/ArrayList;)V", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/ArrayList;)Lnet/one97/paytm/nativesdk/common/model/itemBasedPaymentOffers/PaymentOffersV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentOffersV2 {
    public static final int $stable = 8;

    @SerializedName("items")
    private ArrayList<Items> items;

    @SerializedName("midLevelCache")
    private Boolean midLevelCache;

    public PaymentOffersV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentOffersV2 copy$default(PaymentOffersV2 paymentOffersV2, Boolean bool, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = paymentOffersV2.midLevelCache;
        }
        if ((i10 & 2) != 0) {
            arrayList = paymentOffersV2.items;
        }
        return paymentOffersV2.copy(bool, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getMidLevelCache() {
        return this.midLevelCache;
    }

    public final ArrayList<Items> component2() {
        return this.items;
    }

    public final PaymentOffersV2 copy(Boolean midLevelCache, ArrayList<Items> items) {
        return new PaymentOffersV2(midLevelCache, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentOffersV2)) {
            return false;
        }
        PaymentOffersV2 paymentOffersV2 = (PaymentOffersV2) other;
        return Intrinsics.areEqual(this.midLevelCache, paymentOffersV2.midLevelCache) && Intrinsics.areEqual(this.items, paymentOffersV2.items);
    }

    public final ArrayList<Items> getItems() {
        return this.items;
    }

    public final Boolean getMidLevelCache() {
        return this.midLevelCache;
    }

    public int hashCode() {
        Boolean bool = this.midLevelCache;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ArrayList<Items> arrayList = this.items;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setItems(ArrayList<Items> arrayList) {
        this.items = arrayList;
    }

    public final void setMidLevelCache(Boolean bool) {
        this.midLevelCache = bool;
    }

    public String toString() {
        return "PaymentOffersV2(midLevelCache=" + this.midLevelCache + ", items=" + this.items + ")";
    }

    public PaymentOffersV2(Boolean bool, ArrayList<Items> arrayList) {
        this.midLevelCache = bool;
        this.items = arrayList;
    }

    public /* synthetic */ PaymentOffersV2(Boolean bool, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : arrayList);
    }
}
