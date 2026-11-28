package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R*\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/SubOffers;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "upiCCOffers", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/CashBackOfferInfo;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getUpiCCOffers", "()Ljava/util/ArrayList;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubOffers implements IJRDataModel {

    @SerializedName("UPI_CC")
    private final ArrayList<CashBackOfferInfo> upiCCOffers;

    public SubOffers(ArrayList<CashBackOfferInfo> arrayList) {
        this.upiCCOffers = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubOffers copy$default(SubOffers subOffers, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = subOffers.upiCCOffers;
        }
        return subOffers.copy(arrayList);
    }

    public final ArrayList<CashBackOfferInfo> component1() {
        return this.upiCCOffers;
    }

    public final SubOffers copy(ArrayList<CashBackOfferInfo> upiCCOffers) {
        return new SubOffers(upiCCOffers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SubOffers) && Intrinsics.areEqual(this.upiCCOffers, ((SubOffers) other).upiCCOffers);
    }

    public final ArrayList<CashBackOfferInfo> getUpiCCOffers() {
        return this.upiCCOffers;
    }

    public int hashCode() {
        ArrayList<CashBackOfferInfo> arrayList = this.upiCCOffers;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    public String toString() {
        return "SubOffers(upiCCOffers=" + this.upiCCOffers + ")";
    }
}
