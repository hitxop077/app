package net.one97.paytm.nativesdk.common.view.bankOffersNew.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/BankOffersListChildItem;", "", "paymodeTitle", "", SDKConstants.KEY_OFFER_DETAILS, "", "Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/OfferDetails;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPaymodeTitle", "()Ljava/lang/String;", "getOfferDetails", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankOffersListChildItem {
    public static final int $stable = 8;
    private final List<OfferDetails> offerDetails;
    private final String paymodeTitle;

    public BankOffersListChildItem(String paymodeTitle, List<OfferDetails> list) {
        Intrinsics.checkNotNullParameter(paymodeTitle, "paymodeTitle");
        this.paymodeTitle = paymodeTitle;
        this.offerDetails = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankOffersListChildItem copy$default(BankOffersListChildItem bankOffersListChildItem, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankOffersListChildItem.paymodeTitle;
        }
        if ((i10 & 2) != 0) {
            list = bankOffersListChildItem.offerDetails;
        }
        return bankOffersListChildItem.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymodeTitle() {
        return this.paymodeTitle;
    }

    public final List<OfferDetails> component2() {
        return this.offerDetails;
    }

    public final BankOffersListChildItem copy(String paymodeTitle, List<OfferDetails> offerDetails) {
        Intrinsics.checkNotNullParameter(paymodeTitle, "paymodeTitle");
        return new BankOffersListChildItem(paymodeTitle, offerDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankOffersListChildItem)) {
            return false;
        }
        BankOffersListChildItem bankOffersListChildItem = (BankOffersListChildItem) other;
        return Intrinsics.areEqual(this.paymodeTitle, bankOffersListChildItem.paymodeTitle) && Intrinsics.areEqual(this.offerDetails, bankOffersListChildItem.offerDetails);
    }

    public final List<OfferDetails> getOfferDetails() {
        return this.offerDetails;
    }

    public final String getPaymodeTitle() {
        return this.paymodeTitle;
    }

    public int hashCode() {
        int iHashCode = this.paymodeTitle.hashCode() * 31;
        List<OfferDetails> list = this.offerDetails;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "BankOffersListChildItem(paymodeTitle=" + this.paymodeTitle + ", offerDetails=" + this.offerDetails + ")";
    }
}
