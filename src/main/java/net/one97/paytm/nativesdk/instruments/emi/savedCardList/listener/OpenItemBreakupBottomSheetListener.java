package net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/OpenItemBreakupBottomSheetListener;", "", "openItemInfoBottomSheet", "", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "isPayButtonVisible", "", "isDisabled", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OpenItemBreakupBottomSheetListener {
    static /* synthetic */ void openItemInfoBottomSheet$default(OpenItemBreakupBottomSheetListener openItemBreakupBottomSheetListener, EmiDetailsModel emiDetailsModel, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openItemInfoBottomSheet");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        openItemBreakupBottomSheetListener.openItemInfoBottomSheet(emiDetailsModel, z10, z11);
    }

    void openItemInfoBottomSheet(EmiDetailsModel emiDetailsModel, boolean isPayButtonVisible, boolean isDisabled);
}
