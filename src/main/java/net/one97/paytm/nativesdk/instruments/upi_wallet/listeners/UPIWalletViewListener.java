package net.one97.paytm.nativesdk.instruments.upi_wallet.listeners;

import android.content.Context;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upi_wallet/listeners/UPIWalletViewListener;", "Lnet/one97/paytm/nativesdk/common/listeners/BaseViewActions;", "deselectView", "", "disableView", "balanceLoaderStart", "balanceLoaderStop", "getContext", "Landroid/content/Context;", "updateView", "changeErrorMessageColor", "isInsufficientBalance", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UPIWalletViewListener extends BaseViewActions {
    void balanceLoaderStart();

    void balanceLoaderStop();

    void changeErrorMessageColor(boolean isInsufficientBalance);

    void deselectView();

    void disableView();

    Context getContext();

    void updateView();
}
