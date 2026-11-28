package net.one97.paytm.nativesdk.instruments.savedCard.listeners;

import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface SavedCardClickListener extends BaseViewActions {
    void changeArrowIcon(boolean z10);

    void changeRemainingAmt(String str);

    void closeKeyboard();

    String getCardHash();

    void sendBulkOfferEvent();

    void showAnimation(boolean z10);

    void updateEmiEligibility();
}
