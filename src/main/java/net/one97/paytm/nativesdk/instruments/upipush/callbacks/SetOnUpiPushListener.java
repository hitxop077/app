package net.one97.paytm.nativesdk.instruments.upipush.callbacks;

import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface SetOnUpiPushListener extends BaseViewActions {
    void clearAllSelection();

    void hasSufficientBalance();

    void selectedView();

    void updateCheckBalanceLayout();
}
