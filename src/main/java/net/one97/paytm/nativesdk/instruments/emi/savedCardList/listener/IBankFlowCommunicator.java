package net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\nH&J\b\u0010\u0018\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/OpenItemBreakupBottomSheetListener;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/BottomSheetTitleChangeListener;", "showLoaderEmiBankFlow", "", "hideLoaderEmiBankFlow", "addFragmentEmibankFlow", "fragment", "Landroidx/fragment/app/Fragment;", Item.KEY_TAG, "", "showProceedButton", "show", "", "isDisabled", "proceedForPayment", "savedCard", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "selectedEmiPlan", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "newCard", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", "onErrorOccurred", "errorMessage", "popBackStack", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IBankFlowCommunicator extends OpenItemBreakupBottomSheetListener, BottomSheetTitleChangeListener {
    void addFragmentEmibankFlow(Fragment fragment, String tag);

    void hideLoaderEmiBankFlow();

    void onErrorOccurred(String errorMessage);

    void popBackStack();

    void proceedForPayment(SavedInstruments savedCard, EmiDetailsModel selectedEmiPlan);

    void proceedForPayment(EmiListNewCardModel newCard, EmiDetailsModel selectedEmiPlan);

    void showLoaderEmiBankFlow();

    void showProceedButton(boolean show, boolean isDisabled);
}
