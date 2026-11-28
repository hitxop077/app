package net.one97.paytm.nativesdk.common.helpers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.common.model.AppliedOfferDisplayItem;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.BankOfferDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Item;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.ItemOfferDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/AppliedOfferHelper;", "", "<init>", "()V", "extractVoucherOffers", "", "Lnet/one97/paytm/nativesdk/common/model/AppliedOfferDisplayItem;", "items", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Item;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppliedOfferHelper {
    public static final int $stable = 0;
    public static final AppliedOfferHelper INSTANCE = new AppliedOfferHelper();

    private AppliedOfferHelper() {
    }

    public final List<AppliedOfferDisplayItem> extractVoucherOffers(List<Item> items) {
        List<BankOfferDetail> bankOfferDetails;
        ArrayList arrayList = new ArrayList();
        if (items != null) {
            for (Item item : items) {
                ItemOfferDetails itemOfferDetails = item.getItemOfferDetails();
                if (itemOfferDetails == null || (bankOfferDetails = itemOfferDetails.getBankOfferDetail()) == null) {
                    bankOfferDetails = item.getBankOfferDetails();
                }
                if (bankOfferDetails != null) {
                    for (BankOfferDetail bankOfferDetail : bankOfferDetails) {
                        String offerText = bankOfferDetail.getOfferText();
                        if (bankOfferDetail.isVoucherOffer() && offerText != null && !StringsKt.isBlank(offerText)) {
                            if (!arrayList.isEmpty()) {
                                Iterator it2 = arrayList.iterator();
                                do {
                                    if (it2.hasNext()) {
                                    }
                                } while (!Intrinsics.areEqual(((AppliedOfferDisplayItem) it2.next()).getOfferText(), offerText));
                            }
                            arrayList.add(new AppliedOfferDisplayItem(offerText, bankOfferDetail.getTnc(), true, false, 8, null));
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
