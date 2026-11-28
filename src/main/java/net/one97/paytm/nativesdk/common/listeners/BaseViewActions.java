package net.one97.paytm.nativesdk.common.listeners;

import android.content.BroadcastReceiver;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface BaseViewActions {
    boolean checkValidatePromoText(boolean z10);

    void clearChargesAndOffer();

    void disableProceedButton();

    void enableProceedButton();

    void fetchChargesAndOffer();

    boolean getViewSelected();

    void isViewSelected(boolean z10);

    void registerBroadcastReceiver(BroadcastReceiver broadcastReceiver);

    void updateBottomSheetHeader();

    void updateProceedButtonState(ProceedButtonState proceedButtonState);
}
