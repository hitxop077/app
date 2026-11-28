package net.one97.paytm.nativesdk.instruments.upicircle.callbacks;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicircle/callbacks/SetOnUpiCircleListener;", "Lnet/one97/paytm/nativesdk/common/listeners/BaseViewActions;", "clearAllSelection", "", "selectedView", "updateAvailableLimitLayout", "hasSufficientBalance", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SetOnUpiCircleListener extends BaseViewActions {
    void clearAllSelection();

    void hasSufficientBalance();

    void selectedView();

    void updateAvailableLimitLayout();
}
