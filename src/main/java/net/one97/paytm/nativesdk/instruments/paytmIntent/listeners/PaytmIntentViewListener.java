package net.one97.paytm.nativesdk.instruments.paytmIntent.listeners;

import android.content.Context;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmIntent/listeners/PaytmIntentViewListener;", "Lnet/one97/paytm/nativesdk/common/listeners/BaseViewActions;", "deselectView", "", "getContext", "Landroid/content/Context;", "hideLoaderOnPayButton", "getTransactionProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PaytmIntentViewListener extends BaseViewActions {
    void deselectView();

    Context getContext();

    TransactionProcessor getTransactionProcessor();

    void hideLoaderOnPayButton();
}
