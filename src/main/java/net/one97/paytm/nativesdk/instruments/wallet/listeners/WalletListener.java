package net.one97.paytm.nativesdk.instruments.wallet.listeners;

import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface WalletListener extends BaseViewActions {
    void changeBehaviour(boolean z10);

    void changeOutsidePaytmWallet(boolean z10);

    void closeCachierSheet();

    void deselectView();

    void disableView(boolean z10);

    void loadInstruments(boolean z10);

    void setSelectedView();

    void showInsufficientBalanceText(boolean z10);
}
